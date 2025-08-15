/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.surveydigital.odk_spss_generator;

import java.util.List;
import java.util.Map;

/**
 *
 * @author dasarna
 */
public class Question {
    private String type;
    private String name;
    private String label;
    private String list;
    private ResponseList responseList;
    
    public Question() {
        this.type = "";
        this.label = "";
        this.list = "";
        this.name = "";
        this.responseList = null;
    }

    public Question(String type, String name, String label, String list, List <Map <String, String>> choicesList) throws Exception {
        this.type = type;
        this.name = name;
        this.label = label;
        this.list = list;
        this.responseList = null;
        
        switch (type) {
            case "select_one":
                responseList = new ResponseList (list,choicesList);
                break;
            case "select_multiple":
                responseList = new ResponseList (list,choicesList);
                break;
            default:
                //list = "";
                break;
        }
    }
    
    public void print() {
        System.out.println("{"+type+","+name+","+label+"}");
    }

    /**
     * @return the type
     */
    public String getType() {
        return type;
    }

    /**
     * @param type the type to set
     */
    public void setType(String type) {
        this.type = type;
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
     * @return the responseList
     */
    public ResponseList getResponseList() {
        return responseList;
    }    
    
}
