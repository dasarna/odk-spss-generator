/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.surveydigital.odk_spss_generator;

/**
 *
 * @author Dasarna
 * 
 * Structure to store analysis records read from the analysis plan .csv file
 */
public class AnalysisRecord {
    public int id;          // id of the recors
    public String type;     // type of question: select_one, select_multiple etc.
    public String name;     // name of the variable
    public String ct;       // frequency table is required
    public String mt;       // mean-score is required
    public String mtc;      // meanscore clubing variable name
    public String label;    // label to be used
    
    // Constructor
    public AnalysisRecord (int id, String type, String name, String ct, String mt, String mtc, String label) {
        this.id = id;
        this.type = type;
        this.name = name;
        this.ct = ct;
        this.mt = mt;
        this.mtc = mtc;
        this.label = (label.isEmpty()) ? null : label;
    }
}
