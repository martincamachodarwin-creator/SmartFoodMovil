package com.tarea.productos2.Utiles;

public class Enums {
    public static class Roles {
        public static String Usuario = "USUARIO";
        public static String Administrador = "ADMINISTRADOR";
    }

    public static class Genero {
        public static String Masculino = "M";
        public static String Femenino = "F";
    }

    public static class UnidadMedida {
        public static String Kilogramo = "Kg";
        public static String Gramo = "G";
        public static String Litro = "L";
        public static String MiliLitro = "ml";
        public static String Unidad = "u";
    }

    public static class TipoAlimento {
        public static String Frescos = "FRESCOS";
        public static String Conservas = "CONSERVAS";
        public static String Congelados = "CONGELADOS";

    }

    public static class LugarDeAlmacenaje {
        public static String Despensa = "DESPENSA";
        public static String Nevera = "NEVERA";
        public static String Congelador = "CONGELADOR";
        public static String Encimera = "ENCIMERA";
    }
    public static class Categoria {
        public static String pan = "PAN, PASTA, CEREALES Y AZÚCAR";
        public static String grassas = "GRASAS, ACEITES Y MANTEQUILLAS";
        public static String carnes = "CARNES, PESCADOS Y HUEVOS";
        public static String frutas = "FRUTAS";
        public static String lacteos = "LACTEOS";
        public static String verduras = "VERDURAS Y HORTALIZAS";
    }
}
