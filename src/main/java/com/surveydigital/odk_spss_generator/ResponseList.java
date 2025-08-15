/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.surveydigital.odk_spss_generator;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 *
 * @author dasarna
 */
public class ResponseList {
    private String name;
    private List <Response> responses;

    public ResponseList() {
        this.name = "";
        this.responses = null;
    }
    
    public ResponseList(String name, List<Map <String, String>> choicesData) throws Exception {
        this.name = name.trim();
        this.responses = new ArrayList <> ();
        int i = findResponseList(choicesData);
        
        if (i >= 0) {
            while (choicesData.get(i).get("list_name").trim().equals(this.name)) {
                responses.add(new Response(this.name,choicesData.get(i).get("name"),choicesData.get(i).get("label::English (en)")));
                i++;
                if (i == choicesData.size()) break;
            }
        } else throw new Exception (this.name + ": List not found in choices sheet ...");
    }
    
    private int findResponseList(List <Map <String,String>> choicesData) {
        int i = 0;
        for (Map <String,String> row : choicesData) {
            if (row.get("list_name").trim().equals(this.getName())) return i;
            else i++;
        }
        
        return -1;
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @return the responses
     */
    public List <Response> getResponses() {
        return responses;
    }
    
    public void print() {
        for (Response r : this.responses) r.print();
    }

}
