package com.banistmo.reto.utils;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;

public class PdfUtils {

    private PdfUtils() {}

    public static Path descargarPdfDesdeUrl(String urlPdf, Path carpetaDestino, String nombreArchivo) {
        try {
            Files.createDirectories(carpetaDestino);

            HttpClient client = HttpClient.newBuilder()
                    .followRedirects(HttpClient.Redirect.ALWAYS)
                    .build();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlPdf))
                    .GET()
                    .build();

            HttpResponse<byte[]> response = client.send(request, HttpResponse.BodyHandlers.ofByteArray());

            if (response.statusCode() >= 400) {
                throw new RuntimeException("No se pudo descargar PDF. Status: " + response.statusCode());
            }

            Path archivo = carpetaDestino.resolve(nombreArchivo);
            Files.write(archivo, response.body());
            return archivo;

        } catch (Exception e) {
            throw new RuntimeException("Error descargando PDF desde URL: " + urlPdf, e);
        }
    }

    public static String extraerTextoPdf(Path archivoPdf) {
        try (InputStream is = Files.newInputStream(archivoPdf);
             PDDocument document = PDDocument.load(is)) {

            PDFTextStripper stripper = new PDFTextStripper();
            stripper.setSortByPosition(true);
            return stripper.getText(document);

        } catch (Exception e) {
            throw new RuntimeException("Error leyendo PDF: " + archivoPdf, e);
        }
    }

    public static void validarQueContiene(Path pdf, String... textosEsperados) {
        String texto = extraerTextoPdf(pdf);
        String textoLower = texto.toLowerCase();

        for (String esperado : textosEsperados) {
            if (!textoLower.contains(esperado.toLowerCase())) {
                throw new AssertionError("El PDF NO contiene el texto esperado: '" + esperado + "'");
            }
        }
    }

    public static void validarTamanoMinimo(Path pdf, long bytesMinimos) {
        try {
            long size = Files.size(pdf);
            if (size < bytesMinimos) {
                throw new AssertionError("El PDF parece incompleto. Tamaño: " + size + " bytes");
            }
        } catch (IOException e) {
            throw new RuntimeException("No se pudo leer el tamaño del PDF", e);
        }
    }
}
