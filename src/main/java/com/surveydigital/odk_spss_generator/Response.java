/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.surveydigital.odk_spss_generator;

/**
 *
 * @author dasarna
 */
public class Response {
    private String list;
    private String name;
    private String label;

    public Response() {
        this.list = "";
        this.name = "";
        this.label = "";
    }

    public Response(String list, String name, String label) {
        this.list = list;
        this.name = name;
        this.label = label;
    }
    
    public void print () {
        System.out.println("{"+list+","+name+","+label+"}");
    }

    /**
     * @return the list
     */
    public String getList() {
        return list;
    }

    /**
     * @param list the list to set
     */
    public void setList(String list) {
        this.list = list;
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the label
     */
    public String getLabel() {
        return label;
    }

    /**
     * @param label the label to set
     */
    public void setLabel(String label) {
        this.label = label;
    }
    
    
    
}
