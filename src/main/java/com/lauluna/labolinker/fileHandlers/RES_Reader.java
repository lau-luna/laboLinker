package com.lauluna.labolinker.fileHandlers;

import com.lauluna.labolinker.analysis.Practice;
import com.lauluna.labolinker.analysis.Sample;
import com.lauluna.labolinker.errors.ErrorHandler;
import com.lauluna.labolinker.utilities.Paths;

import java.io.*;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.ArrayList;
import java.util.Date;
import java.util.zip.DataFormatException;

public class RES_Reader {
    private String resPath;
    private ArrayList<String> lines;

    /**
     * Class constructor.
     * You must send the path to the .RES file to link it to the object.
     * @param resPath
     */
    public RES_Reader(String resPath){
        this.resPath = resPath;
        this.lines = new ArrayList<>();
    }

    // Getters y setters
    public ArrayList<String> getLines() {
        return lines;
    }

    public String getResPath() {
        return resPath;
    }

    /**
     * Adds a new String (line) to the end of the line list.
     * @param line
     */
    public void setLine(String line) {
        this.lines.add(line);
    }

    /**
     * Removes the last line from the line list.
     */
    public void removeLastLine() {
        this.lines.removeLast();
    }

    private void readFile() {
        this.resPath = this.resPath.trim();

        if (this.resPath == null || this.resPath.isEmpty())
            throw new IllegalStateException("Ruta de archivo inválida.");

        // Para archivos en src/main/resource

        URL resourceUrl = getClass().getResource(this.resPath);
        if (resourceUrl == null) {
            throw new RuntimeException("No se encontró el archivo: " + this.resPath);
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(resourceUrl.openStream(), StandardCharsets.ISO_8859_1))){
            String line;
            // mientras la linea siguiente no sea null
            while ((line = br.readLine()) != null) {
                this.lines.add(line);
            }
        } catch (RuntimeException e) {
            throw new RuntimeException("No se encontró el archivo." + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * @return List of Strings read straight from the RES file
     */
    public ArrayList<String> getRawLines() {
        // Si no se ha leído anteriormente del archivo, leer.
        if (this.lines.isEmpty()) {
            try {
                this.readFile();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        return this.lines;
    }

    public void printSamples() {
        // Si no se ha leído anteriormente del archivo, leer.
        if (this.lines.isEmpty()) {
            try {
                this.readFile();
            } catch (Exception e) {
                ErrorHandler.showErrorWindow(e.getMessage());
                throw new RuntimeException(e);
            }
        }

        for (String line : this.lines) {
            String[] lineItems = line.split(";");

            // Trimmear todos los elementos de lineItems
            for (int i = 0; i < lineItems.length; i++) {
                lineItems[i] = lineItems[i].trim();
            }

            System.out.println("________________________________________");
            System.out.println("   Tubo: " + lineItems[0] + ". Fecha: " + lineItems[6]);
            System.out.println("   Paciente: " + lineItems[2]);
            for (int i = 10; i < lineItems.length; i=i+3) {
                System.out.println(lineItems[i] + ": " + lineItems[i+1] + " " + lineItems[i+2]);
            }
        }
    }

    public ArrayList<Sample> getSamples(){
        // Si no se ha leído anteriormente del archivo, leer.
        if (this.lines.isEmpty()) {
            try {
                this.readFile();
            } catch (Exception e) {
                ErrorHandler.showErrorWindow(e.getMessage());
                throw new RuntimeException(e);
            }
        }

        ArrayList<Sample> samples = new ArrayList<>();

        for (String line : this.lines) {
            String[] lineItems = line.split(";");

            // Trimmear todos los elementos de lineItems
            for (int i = 0; i < lineItems.length; i++) {
                lineItems[i] = lineItems[i].trim();
            }

            // Obtener datos
            int number;
            String name;
            LocalDate date;
            try {
                number = Integer.parseInt(lineItems[0]);
                name = lineItems[2];

                // Parsear fecha
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yy");
                date = LocalDate.parse(lineItems[6], formatter);

            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            }

            ArrayList<Practice> practices = new ArrayList<>();

            for (int i = 10; i < lineItems.length; i = i + 3) {
                String practiceAcronym = lineItems[i];
                String value = lineItems[i + 1];
                try {
                    practices.add(new Practice(practiceAcronym, value));
                } catch (Exception e) {
                    throw new RuntimeException(e.getMessage());
                }
            }

            samples.add(new Sample(number, name, date, samples));
        }

        return samples;
    }

    public void printLines(){
        for(String line : lines)
            System.out.println(line);
    }

    public static void main(String[] args) throws IOException {
        RES_Reader r1 = new RES_Reader(Paths.FILES + "26-12-25.RES");

        r1.readFile();
        r1.printLines();
        r1.printSamples();
        r1.getSamples();


    }
}
