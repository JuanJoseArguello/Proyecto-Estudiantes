package model;

/**
 * Clase que agrupa las excepciones personalizadas del sistema universitario.
 * Permite manejar errores especificos de la logica de negocio.
 */
public class ErroresUniversidad {

    /**
     * Excepcion que se lanza cuando un estudiante intenta inscribir
     * una materia que no existe en el catalogo de materias.
     */
    public static class MateriaNoExisteException extends Exception {
        public MateriaNoExisteException(String mensaje) {
            super(mensaje);
        }
    }

    /**
     * Excepcion que se lanza cuando un estudiante intenta cancelar una materia
     * pero no tiene ninguna inscrita.
     */
    public static class SinMateriasInscritasException extends Exception {
        public SinMateriasInscritasException(String mensaje) {
            super(mensaje);
        }
    }
}


