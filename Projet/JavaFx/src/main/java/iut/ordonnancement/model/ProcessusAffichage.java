package iut.ordonnancement.model;

public class ProcessusAffichage {

        private final String id;
        private final int soumission;
        private final int debut;
        private final int fin;
        private final int ram;
        private final int duree;

        public ProcessusAffichage(
                String id,
                int soumission,
                int debut,
                int fin,
                int ram,
                int duree) {

            this.id = id;
            this.soumission = soumission;
            this.debut = debut;
            this.fin = fin;
            this.ram = ram;
            this.duree = duree;
        }

        public String getId() {
            return id;
        }

        public int getSoumission() {
            return soumission;
        }

        public int getDebut() {
            return debut;
        }

        public int getFin() {
            return fin;
        }

        public int getRam() {
            return ram;
        }

        public int getDuree() {
            return duree;
        }
    }

