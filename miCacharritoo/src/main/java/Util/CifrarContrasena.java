package Util;

import java.util.Base64;

public class CifrarContrasena {

    public static String cifrar(String contrasena) {
        return Base64.getEncoder().encodeToString(contrasena.getBytes());
    }

    public static String decodificar(String contrasenaCifrada) {
        byte[] decodedBytes = Base64.getDecoder().decode(contrasenaCifrada);
        return new String(decodedBytes);
    }

    public static boolean verificar(String contrasenaSinCifrar, String contrasenaCifrada) {
        return contrasenaSinCifrar.equals(decodificar(contrasenaCifrada));
    }
}