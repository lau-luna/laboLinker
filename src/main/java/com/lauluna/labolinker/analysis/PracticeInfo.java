package com.lauluna.labolinker.analysis;

import java.util.Arrays;
import java.util.HashMap;

public class PracticeInfo {
    // TODO: Corregir códigos marcados como -1
    private static HashMap<String, String[]> tabla = new HashMap<>(){{
        put("calc-bi", new String[] {"133", "Calcemia"});
        put("fosf-bi", new String[] {"-1", "Fostemia"});
        put("hdlfast", new String[] {"1035", "Colesterol HDL total"});
        put("alb", new String[] {"-1", "Albuminemia"});
        put("alpl", new String[] {"357", "Fosfatasa Alcalina"});
        put("ami", new String[] {"-1", "Amilasemia"});
        put("bdl", new String[] {"110", "Bilirrubina Directa"});
        put("bdt", new String[] {"110", "Bilirrubina Total"});
        put("ckl", new String[] {"190", "Creatina Fosfoquinasa"});
        put("coll", new String[] {"174", "Colesterol Total"});
        put("crel", new String[] {"192", "Creatininemia"});
        put("fos", new String[] {"-1", "Fosfatemia"});
        put("ggtl", new String[] {"420", "Gamma-Glutamil Transpeptidasa"});
        put("glul", new String[] {"412", "Glucemia"});
        put("gotl", new String[] {"873", "Transaminasa Glutámico Oxalacética"});
        put("gptl", new String[] {"874", "Transaminasa Glutámico Pirúvica"});
        put("ldhl", new String[] {"594", "Lactato deshidrogenasa"});
        put("pt", new String[] {"-1", "Proteínas Totales"});
        put("tgl", new String[] {"876", "Triglicéridos"});
        put("urel", new String[] {"902", "Uremia"});
        put("uril", new String[] {"904", "Uricemia"});
        put("ldl", new String[] {"1040", "Colesterol LDL"});
    }};

    public static String[] getInfo(String practiceAcronym) {
        String[] info = new String[2];

        practiceAcronym = practiceAcronym.toLowerCase();

        // Intentar buscar siglas-claves en el mapa
        if (!tabla.containsKey(practiceAcronym))
            throw new RuntimeException("La sigla '" + practiceAcronym + "' no es válida.");

        info = tabla.get(practiceAcronym);

        return info;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(PracticeInfo.getInfo("gptl")));
    }
}
