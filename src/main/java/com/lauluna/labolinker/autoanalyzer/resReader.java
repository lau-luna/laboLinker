package com.lauluna.labolinker.autoanalyzer;

import com.lauluna.labolinker.utilities.Paths;

import java.io.*;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class resReader {
    private String resPath;
    private ArrayList<String> lines;

    /**
     * Class constructor.
     * You must send the path to the .RES file to link it to the object.
     * @param resPath
     */
    public resReader(String resPath){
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

    public void readFile() throws IOException{
        this.resPath = this.resPath.trim();

        if (this.resPath == null || this.resPath.isEmpty())
            throw new IllegalStateException("Ruta de archivo inválida.");

        // Para archivos en src/main/resource

        URL resourceUrl = getClass().getResource(this.resPath);
        if (resourceUrl == null) {
            throw new RuntimeException("No se encontró el archivo: " + this.resPath);
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(resourceUrl.openStream(), StandardCharsets.UTF_8))){
            String line;
            // mientras la linea siguiente no sea null
            while ((line = br.readLine()) != null) {
                this.lines.add(line);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException("No se encontró el archivo." + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void printLines(){
        for(String line : lines)
            System.out.println(line);
    }

    public static void main(String[] args) throws IOException {
        resReader r1 = new resReader(Paths.FILES + "26-12-25.RES");
        r1.readFile();
        r1.printLines();
    }
}
