from lecture import lire_config, lire_csv, lire_json
from Ordonnancement.FIFO import ordonancementFIFO
from Ordonnancement.RoundRobin import ordonancementRoundRobin
from ecriture import ecrire_resultats

tests = ["Test01", "Test02", "Test03"]

for t in tests:

    dossier_inputs = "Inputs/" + t + "/"
    dossier_outputs = "Outputs/" + t + "/"
   

    #si un fichier d'entrée (ou le dossier du test) n'existe pas, on passe au test suivant
    try:
        #chemin vers config.txt du test
        config = lire_config(dossier_inputs + "config.txt")

        processus = lire_csv(dossier_inputs + config["fichier_processus"])
        # =  processus.csv (chemin vers le fichier de processus)

        ressources = lire_json(dossier_inputs + config["fichier_ressources"])
        # =  ressources.json (chemin vers le fichier de ressources)

        energie = lire_csv(dossier_inputs + config["energie"])
        # =  energie.csv (chemin vers le fichier d'énergie)

        quantum = int(config["quantum"])
        # chemin vers le quantum, le texte est converti en entier

        fichier_metriques = dossier_outputs + config["fichier_metriques"]
        # = metriques.csv (chemin vers le fichier de métriques)
    except FileNotFoundError:
        print("Fichier d'entrée inexistant")
        continue
    except KeyError as e:
        print("Paramètre manquant dans config.txt : " + str(e))
        continue

   
    #si le dossier de sortie du test n'existe pas, on passe au test suivant
    try:
        open(fichier_metriques, "w").close()
    except FileNotFoundError:
        print("Dossier de sortie inexistant : " + dossier_outputs)
        continue

    for algo in config["algorithmes"]:
        historique = None


        if algo == "FIFO":
            resultat, historique = ordonancementFIFO(processus, ressources, energie)
            nom_sortie = "FIFO"

        elif algo == "RR":

            #comme rr renvoie termines, historique alloues
            resultat, historique = ordonancementRoundRobin(processus, ressources, energie, quantum)
            nom_sortie = "RoundRobin"

        else:
            print(f"Algorithme non traité")
            continue
        #chemin vers où écrire le résultat (Outputs/Test01/resultats_fifo_global.csv)
        fichier_global = dossier_outputs + config["fichier_global_" + nom_sortie]

        #mm chose
        fichier_allocations = dossier_outputs + config["fichier_allocations_" + nom_sortie]


        ecrire_resultats(resultat, ressources, energie, algo, fichier_global, fichier_allocations, fichier_metriques, allocations=historique)
