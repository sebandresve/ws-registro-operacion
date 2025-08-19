package com.ejemplo.ws_registro_operacion.service;

import com.ejemplo.ws_registro_operacion.dto.ConsultaResponse;
import com.ejemplo.ws_registro_operacion.util.TablasReferenciasException;
import com.ejemplo.ws_registro_operacion.util.Util;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

@Service
public class BinaryLookupService {

    private static final int RECORD_LEN = 9; // 7 + 2
    private static final int REG_LEN = 7;
    private static final int OP_LEN = 2;

    @Value("${app.data.file}")
    private String dataFilePath;

    /*
     * Busca operación en el archivo binario definido en la ruta
     * largo 9 bytes, los primeros 7 bytes corresponden a número de registro
     * los últimos 2 bytes corresponden a la operación
     */
    public ConsultaResponse buscar(long numeroRegistro) throws IOException,
            TablasReferenciasException {
        File file = new File(dataFilePath);
        if (!file.exists()) {
            throw new IOException("Archivo no encontrado en ruta: " +
                    dataFilePath);
        }
        try (RandomAccessFile raf = new RandomAccessFile(file, "r");
                FileChannel channel = raf.getChannel()) {
            long fileSize = channel.size();
            if (fileSize % RECORD_LEN != 0) {
                throw new IOException("Archivo con tamaño inválido. Registro debe ser de 9 bytes.");
            }
            MappedByteBuffer mbb = channel.map(FileChannel.MapMode.READ_ONLY, 0, fileSize);
            byte[] regBytes = new byte[REG_LEN];
            byte[] opBytes = new byte[OP_LEN];
            long total = fileSize / RECORD_LEN;
            for (long i = 0; i < total; i++) {
                mbb.get(regBytes);
                mbb.get(opBytes);
                long reg = Util.valor7bytesToInt(regBytes);
                if (reg == numeroRegistro) {
                    int oper = Util.valor2bytesToInt(opBytes);
                    return new ConsultaResponse(reg, oper);
                }
            }
        }
        // Si la operación no se encuentra en archivo binario, se devuelve operación -1
        return new ConsultaResponse(numeroRegistro, -1);
    }
}