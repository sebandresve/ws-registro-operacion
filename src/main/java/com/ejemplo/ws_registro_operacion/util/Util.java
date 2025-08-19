package com.ejemplo.ws_registro_operacion.util;

import java.nio.ByteBuffer;
import static com.ejemplo.ws_registro_operacion.util.Constantes.*;

public final class Util {

    // Invierte un arreglo de bytes
    public static byte[] invertirCadena(final byte[] in) {
        byte[] out = new byte[in.length];
        for (int i = 0; i < in.length; i++) {
            out[i] = in[in.length - 1 - i];
        }
        return out;
    }

    // Metodo que obtiene el numero en long de un arreglo de 7 bytes
    public static final long valor7bytesToInt(final byte[] leidoIn) throws TablasReferenciasException {
        byte[] leido = Util.invertirCadena(leidoIn);
        final int largoValor = MAXIMO_BYTE_TARJETA;
        if (leido.length != largoValor) {
            throw new TablasReferenciasException("Arreglo debe ser de 7 bytes.");
        }

        final byte largoLong = 8;
        byte[] bytes = new byte[largoLong];
        final int indiceValor = 1;
        for (int i = 0; i < largoValor; i++) {
            bytes[indiceValor + i] = leido[0 + i];
        }
        ByteBuffer buffer = ByteBuffer.allocate(Long.BYTES);
        buffer.put(bytes);
        buffer.flip();
        return buffer.getLong();
    }

    // Metodo que obtiene el numero en int de un arreglo de 2 bytes
    public static int valor2bytesToInt(final byte[] leidoIn) throws TablasReferenciasException {
        byte[] leido = Util.invertirCadena(leidoIn);
        final int largoValor = 2;
        if (leido.length != largoValor) {
            throw new TablasReferenciasException("Arreglo debe ser de 2 bytes.");
        }

        final byte largoInt = 4;
        byte[] bytes = new byte[largoInt];
        final int indiceValor = 2;
        bytes[indiceValor] = leido[0];
        bytes[indiceValor + 1] = leido[1];
        ByteBuffer byteBuffer = ByteBuffer.allocate(Integer.BYTES);
        byteBuffer.put(bytes);
        byteBuffer.flip();
        return byteBuffer.getInt();
    }

    // Convierte un arreglo de bytes en un String con su correspondiente representacion hexadecimal
    public static String byteArrayToHexStringSinEspacios(final byte[] bytes) {
        final int desplazamiento = 4;
        char[] hexArray = "0123456789ABCDEF".toCharArray();
        char[] hexChars = new char[bytes.length * 2];
        for (int j = 0; j < bytes.length; j++) {
            int v = bytes[j] & MASK_FF;
            hexChars[j * 2] = hexArray[v >>> desplazamiento];
            final int mascara = 0x0F;
            hexChars[j * 2 + 1] = hexArray[v & mascara];
        }
        return new String(hexChars);
    }
}