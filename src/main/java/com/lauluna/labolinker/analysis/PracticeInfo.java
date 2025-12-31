package com.lauluna.labolinker.analysis;

import java.util.Arrays;
import java.util.HashMap;

public class PracticeInfo {
    // TODO: Corregir códigos marcados como -1
    private static HashMap<String, String[]> tabla = new HashMap<>(){{
        put("cal", new String[] {"133", "Calcemia"});
        put("hdl", new String[] {"1035", "Colesterol HDL total"});
        put("alb", new String[] {"-1", "Albuminemia"});
        put("alp", new String[] {"357", "Fosfatasa Alcalina"});
        put("ami", new String[] {"-1", "Amilasemia"});
        put("bdl", new String[] {"110", "Bilirrubina Directa"});
        put("bdt", new String[] {"110", "Bilirrubina Total"});
        put("ckl", new String[] {"190", "Creatina Fosfoquinasa"});
        put("col", new String[] {"174", "Colesterol Total"});
        put("cre", new String[] {"192", "Creatininemia"});
        put("fos", new String[] {"-1", "Fosfatemia"});
        put("ggt", new String[] {"420", "Gamma-Glutamil Transpeptidasa"});
        put("glu", new String[] {"412", "Glucemia"});
        put("got", new String[] {"873", "Transaminasa Glutámico Oxalacética"});
        put("gpt", new String[] {"874", "Transaminasa Glutámico Pirúvica"});
        put("ldh", new String[] {"594", "Lactato deshidrogenasa"});
        put("pt", new String[] {"-1", "Proteínas Totales"});
        put("tgl", new String[] {"876", "Triglicéridos"});
        put("ure", new String[] {"902", "Uremia"});
        put("uri", new String[] {"904", "Uricemia"});
        put("ldl", new String[] {"1040", "Colesterol LDL"});
    }};

    public static String[] getInfo(String practiceAcronym) {
        String[] info = new String[2];

        practiceAcronym = practiceAcronym.toLowerCase();

        String formattedAcronym = practiceAcronym.substring(0, 3);

        if (formattedAcronym.length() == 0 || formattedAcronym.isEmpty() || formattedAcronym.length() > 3)
            throw new RuntimeException("Error en el formateo de la sigla '" + practiceAcronym + "' a '" + " '" + formattedAcronym +"'.");

        // Intentar buscar siglas-claves en el mapa
        if (!tabla.containsKey(formattedAcronym))
            throw new RuntimeException("La sigla '" + practiceAcronym + "' no es válida.");

        info = tabla.get(formattedAcronym);

        return info;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(PracticeInfo.getInfo("gptl")));
    }
}
