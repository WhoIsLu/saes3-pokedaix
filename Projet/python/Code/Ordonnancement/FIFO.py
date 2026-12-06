from Ordonnancement.Contraintes import contrainteRAM, contrainteEnergie

def ordonancementFIFO(processus: list, ressources: dict, energie: list) -> tuple:
    """
     Implémentation de l'algorithme FIFO (First In First Out)

     Si l'énergie baisse, les processus en trop sont mis en pause (en commençant par le
     dernier lancé) et repassent en tête de file avec leur temps restant.
     Si l'énergie ne permet plus jamais d'allumer un processeur, l'algorithme s'arrête
     et les processus non terminés sont signalés.

     :param processus: liste de dictionnaires représentant les processus
     :param ressources: dictionnaire représentant les ressources disponibles
     :param energie: liste de dictionnaires représentant l'énergie disponible à chaque instant

     :return: (liste des processus terminés, historique des allocations)
    """

    # Tri initial de le liste : soumission croissante, priorité décroissante
    processus.sort(key=lambda x: (x["date_soumission"], -x["priorite"]))

    # Préparation des listes et copies de processus
    file_attente = []
    termines = []

    # Historique des allocations (un processus mis en pause aura plusieurs allocations)
    historique_allocations = []

    # Processus qui ne pourront jamais tourner : plus de RAM que la RAM totale
    impossibles = [p for p in processus if p["ram_necessaire"] > ressources["ramTotale"]]
    for p in impossibles:
        print(f"{p['id_processus']} demande {p['ram_necessaire']} de RAM (> {ressources['ramTotale']}) : il ne sera jamais exécuté")
    a_executer = [p for p in processus if p not in impossibles]

    # Dernier instant où l'énergie permet d'allumer au moins un processeur
    # (après le dernier instant du fichier, l'énergie vaut 0)
    dernier_instant_utile = -1
    for e in energie:
        if e["energie_disponible"] >= ressources["energieParProc"]:
            dernier_instant_utile = max(dernier_instant_utile, e["instant"])

    # Suivi des processeurs : {"CPU1": None, "CPU2": None}
    cpus = {}
    for cpu in ressources["processeur"]:
        cpus[cpu] = None
    t = 0

    # Boucle principale
    while len(termines) < len(a_executer):
        # Sécurité : l'énergie ne remontera plus, plus rien ne peut avancer
        if t > dernier_instant_utile:
            # Les processus encore sur un CPU sont arrêtés : on garde leur dernière allocation
            for cpu, p in cpus.items():
                if p is not None:
                    historique_allocations.append({
                        "id_processus": p["id_processus"], "processeur": cpu,
                        "date_debut": p["date_debut"], "date_fin": t,
                        "ram_necessaire": p["ram_necessaire"]
                    })
            ids_termines = [p["id_processus"] for p in termines]
            non_termines = [p["id_processus"] for p in a_executer if p["id_processus"] not in ids_termines]
            print(f"Arrêt à t={t} : plus assez d'énergie pour la suite. Processus non terminés : {', '.join(non_termines)}")
            break

        # Fait entrer les processus soumis à l'instant t dans la file d'attente
        for p in a_executer:
            if p["date_soumission"] == t:
                file_attente.append(dict(p, temps_restant=p["duree_execution"], date_debut=None, date_premier_debut=None, date_fin=None, processeur=None))

        # initialise la ram utilisée et le nombre de CPU occupés
        ram_utilisee = 0
        cpus_occupes = 0
        for p in cpus.values():
            if p is not None:
                ram_utilisee += p["ram_necessaire"]
                cpus_occupes += 1

        # Récupération de l'énergie disponible à l'instant t
        energie_actuelle = 0
        for e in energie:
            if e["instant"] == t:
                energie_actuelle = e["energie_disponible"]
                break

        # Calcul du nombre de processeurs disponnibles
        cpus_possibles = contrainteEnergie(energie_actuelle, ressources["energieParProc"], ressources["nbProcesseurs"])

        # Baisse d'énergie : on met en pause les processus en trop, en commençant par
        # le dernier lancé (pour respecter l'ordre FIFO)
        if cpus_occupes > cpus_possibles:
            en_cours = [(cpu, p) for cpu, p in cpus.items() if p is not None]
            en_cours.sort(key=lambda x: x[1]["date_debut"], reverse=True)
            for cpu, p in en_cours[:cpus_occupes - cpus_possibles]:
                historique_allocations.append({
                    "id_processus": p["id_processus"], "processeur": cpu,
                    "date_debut": p["date_debut"], "date_fin": t,
                    "ram_necessaire": p["ram_necessaire"]
                })
                p["date_debut"] = None
                p["processeur"] = None
                cpus[cpu] = None
                ram_utilisee -= p["ram_necessaire"]
                cpus_occupes -= 1
                # Il redevient prioritaire : il était arrivé avant ceux qui attendent
                file_attente.insert(0, p)

        # Parcours de la file d'attente pour assigner les processus aux CPU disponibles
        for p in list(file_attente):
            # Cherche le premier CPU libre
            cpu_libre = None
            for cpu, occupant in cpus.items():
                if occupant is None:
                    cpu_libre = cpu
                    # si on a un cpu de libre, pas besoin d'aller voir les suivants
                    break
            # Si plus de CPU disponible à cet instant, on quite la boucle
            if not cpu_libre:
                break
            # Vérification si il reste assez de CPU et de RAM avant d'assigner le processus
            if cpus_occupes < cpus_possibles and contrainteRAM(ressources, p, ram_utilisee):
                p["date_debut"] = t  # début de ce passage sur le CPU
                if p["date_premier_debut"] is None:
                    p["date_premier_debut"] = t
                p["processeur"] = cpu_libre
                cpus[cpu_libre] = p
                ram_utilisee += p["ram_necessaire"]
                cpus_occupes += 1
                file_attente.remove(p)

        # Pas de temps +1 et libération des CPU pour les processus finis
        t += 1
        for cpu, p in cpus.items():
            if p is not None:
                p["temps_restant"] -= 1
                if p["temps_restant"] == 0:
                    # Ajout de l'allocation à l'historique
                    historique_allocations.append({
                        "id_processus": p["id_processus"], "processeur": cpu,
                        "date_debut": p["date_debut"], "date_fin": t,
                        "ram_necessaire": p["ram_necessaire"]
                    })
                    p["date_fin"] = t
                    p["date_debut"] = p["date_premier_debut"]  # début global = premier passage sur un CPU
                    termines.append(p)
                    cpus[cpu] = None

    return termines, historique_allocations
