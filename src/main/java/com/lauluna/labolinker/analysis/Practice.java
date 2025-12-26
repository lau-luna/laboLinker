package com.lauluna.labolinker.analysis;

import com.lauluna.labolinker.errors.ErrorHandler;

import java.util.Arrays;

public class Practice {
    private final String code;
    private final String practiceAcronym;
    private final String practiceName;
    private String value;

    // TODO: Once created the class PracticeInfo, complete this constructor using getInfo().
    public Practice(String practiceAcronym, String value){
        try{
            String[] practiceInfo = getPracticeInfo(practiceAcronym);
            this.practiceAcronym = practiceAcronym;
            this.code = practiceInfo[0];
            this.practiceName = practiceInfo[1];
            this.value = value;
        } catch (Exception e) {
            ErrorHandler.showErrorWindow(e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }

    /**
     * @param practiceAcronym
     * @return un arreglo con el código y el nombre completo de la practica
     */
    private static String[] getPracticeInfo(String practiceAcronym){
        return PracticeInfo.getInfo(practiceAcronym);
    }

    /**
     * @return un arreglo con toda la información particular de la práctica
     */
    public String[] getInfo() {
        return new String[] {this.code, this.practiceAcronym, this.practiceName, this.value};
    }

    // Getters & Setters
    public String getCode() {
        return code;
    }

    public String getPracticeAcronym() {
        return practiceAcronym;
    }

    public String getPracticeName() {
        return practiceName;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public static void main(String[] args) {
        Practice p1 = new Practice("gplsd","150");
        System.out.println(Arrays.toString(p1.getInfo()));
    }
}
