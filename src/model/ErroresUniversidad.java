package model;


public class ErroresUniversidad {

    /**
     * Excepción que se lanza cuando un estudiante intenta inscribir
     * una materia que no existe en el catálogo de materias.
     */
    public static class MateriaNoExisteException extends Exception {
        public MateriaNoExisteException(String mensaje) {
            super(mensaje);
        }
    }

    /**
     * Excepción que se lanza cuando un estudiante intenta cancelar una materia
     * pero no tiene ninguna inscrita.
     */
    public static class SinMateriasInscritasException extends Exception {
        public SinMateriasInscritasException(String mensaje) {
            super(mensaje);
        }
    }
}


