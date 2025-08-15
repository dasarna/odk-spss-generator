/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.surveydigital.odk_spss_generator;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author dasarna
 */
public class QuestionList {
    private List <Question> questions;
    
    public QuestionList () {
        this.questions = null;
    }
    
    public QuestionList (List<Map <String, String>> surveyData,List<Map <String, String>> choicesData) throws Exception {
        this.questions = new ArrayList <> ();
        int i = 1;
        
        for (Map <String,String> row : surveyData) {
            String type;
            String label;
            String list;
            String name;
            
            if (!row.get("type").isEmpty()) {
                type = parseType(row.get("type"),i++);
                //System.out.println(row.get("type"));
                switch (type) {
                    case "select_one":
                        list = parseList(row.get("type"));
                        //System.out.println(list);
                        break;
                    case "select_one_from_file":
                        list = parseList(row.get("type"));
                        break;
                    case "select_multiple":
                        list = parseList(row.get("type"));
                        break;
                    case "select_multiple_from_file":
                        list = parseList(row.get("type"));
                        break;
                    default:
                        list = "";
                        break;
                }
                
                name = row.get("name");
                
                label = row.get("label::English (en)");
                
                this.questions.add(new Question(type,name,label,list,choicesData));
            }
        }
    }
    
    public static String removeSpanTag(String htmlString) {
        // Regular expression to match the span tag
        String regex = "<span\\b[^>]*>(.*?)</span>"; 
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(htmlString);

        // Replace the matched span tag with the text inside
        return matcher.replaceAll("$1"); 
    }
    
    private String parseType (String str, int i) throws Exception {
        if (str.contains("select_one_from_file")) return "select_one_from_file";
        else if (str.contains("select_multiple_from_file")) return "select_multiple_from_file";
        else if (str.contains("geoshape")) return "geoshape";
        else if (str.contains("start-geopoint")) return "start-geopoint";
        else if (str.contains("range")) return "range";
        else if (str.contains("image")) return "image";
        else if (str.contains("barcode")) return "barcode";
        else if (str.contains("audio")) return "audio";
        else if (str.contains("background-audio")) return "background-audio";
        else if (str.contains("video")) return "video";
        else if (str.contains("file")) return "file";
        else if (str.contains("datetime")) return "datetime";
        else if (str.contains("time")) return "time";
        else if (str.contains("date")) return "date";
        else if (str.contains("rank")) return "rank";
        else if (str.contains("csv-external")) return "csv-external";
        else if (str.contains("acknowledge")) return "acknowledge";
        else if (str.contains("start")) return "start";
        else if (str.contains("end_repeat")) return "end_repeat";
        else if (str.contains("end_group") || str.contains("end group")) return "end_group";
        else if (str.contains("end")) return "end";
        else if (str.contains("today")) return "today";
        else if (str.contains("deviceid")) return "deviceid";
        else if (str.contains("username")) return "username";
        else if (str.contains("phonenumber")) return "phonenumber";
        else if (str.contains("email")) return "email";
        else if (str.contains("audit")) return "audit";
        else if (str.contains("text")) return "text";
        else if (str.contains("integer")) return "integer";
        else if (str.contains("decimal")) return "decimal";
        else if (str.contains("note")) return "note";
        else if (str.contains("calculate")) return "calculate";
        else if (str.contains("select_one")) return "select_one";
        else if (str.contains("select_multiple")) return "select_multiple";
        else if (str.contains("begin_repeat")) return "begin_repeat";        
        else if (str.contains("begin_group") || str.contains("begin group")) return "begin_group";        
        else if (str.contains("geopoint")) return "geopoint";
        else throw new Exception("Unknown question type at " + i + ": " + str);
    }
    
    private String parseList (String str) {
        return str.split(" ")[1];
    }
    
    public List <Question> getQuestions() {
        return this.questions;
    }
    
    public Question get (int index) throws Exception {
        if (index < this.questions.size()) return this.questions.get(index);
        else throw new Exception("Index out of bounds ...");
    }
    
    public void printList() {
        if (!this.questions.isEmpty()) {
            for (Question q : this.questions) {
                q.print();
                
                switch (q.getType()) {
                    case "select_one":;
                    case "select_multiple":
                        q.getResponseList().print();
                }
            }
        }
    }
    
    public void getSPSSLebeling (StringBuilder sb, LabelParams lp) throws Exception {
        // VARIABLE LABELS
        sb.append("* Encoding: UTF-8.\n");
        sb.append("* Variable Labels\n\n");
        
        for (Question q : this.questions) {
            
            if (q.getLabel().contains("span")) {
                q.setLabel(removeSpanTag(q.getLabel()));
            }
            
            switch (q.getType()) {
                case "select_one_from_file":;
                case "select_multiple_from_file":;
                //case "geoshape":;
                //case "start-geopoint":;
                case "range": if (lp.range) break;
                case "image": if (lp.image) break;;
                case "barcode":;
                //case "audio":;
                //case "background-audio":;
                //case "video":;
                //case "file":;
                case "datetime":;
                case "time":;
                case "date":;
                case "rank":;
                case "csv-external":;
                case "acknowledge":;
                case "start":;
                case "end":;
                case "today":;
                case "deviceid":;
                case "username":;
                case "phonenumber":;
                case "email":;
                case "audit":;
                case "text": if (lp.text) break;;
                case "integer": if (lp.integer) break;;
                case "decimal":;
                //case "note":;
                case "calculate":;
                case "select_one":
                    sb.append("\nVARIABLE LABELS\n");
                    try {
                        if (q.getLabel().isEmpty()) q.setLabel(q.getName());
                        else if (q.getLabel().length() > 70) q.setLabel(q.getLabel().substring(0,70));
                        sb.append("  ").append(q.getName()).append(" \"").append(q.getLabel().replace("\n", "\\n")).append("\".\n");
                    } catch (Exception e) {
                        throw new Exception ("Null label exception.");
                    }
                    break;
                case "select_multiple":
                    //if (q.getLabel().isEmpty()) q.setLabel(q.getName());
                    //sb.append("  ").append(q.getName()).append(" '").append(q.getLabel().replace("\n", "\\n")).append("\'\n");
                    //for (int i=0;i<q.getResponseList().getResponses().size();i++)
                        //sb.append("  ").append(q.getName()).append("_").append(i+1).append(" '").
                                //append(q.getLabel().replace("\n", "\\n")).append(" :: ").
                                //append(q.getResponseList().getResponses().get(i).getLabel().replace("\n", "\\n")).
                                //append("\'\n");
                    break;
                case "geopoint": if (lp.geoPoint) break;
                    sb.append("\nVARIABLE LABELS\n");
                    if (q.getLabel().isEmpty()) q.setLabel(q.getName());
                    sb.append("  ").append(q.getName()).append(" \"").append(q.getLabel().replace("\n", "\\n")).append("\"\n");
                    sb.append("  _").append(q.getName()).append("_latitude \"").append(q.getLabel()).append("_latitude\"\n");
                    sb.append("  _").append(q.getName()).append("_longitude \"").append(q.getLabel()).append("_longitude\"\n");
                    sb.append("  _").append(q.getName()).append("_altitude \"").append(q.getLabel()).append("_altitude\"\n");
                    sb.append("  _").append(q.getName()).append("_precision \"").append(q.getLabel()).append("_precision\".\n");
                    break;
                default: break;
            }
        }
        
        //sb.append("  .");
        // /////////////////////////////////////////////////////////////////////////////////
        
        // MLTIPLE RESPONSE SETS
        sb.append("\n\n* Multiple Response Sets\n");
        for (Question q : this.questions) {
            switch (q.getType()) {
                case "select_multiple":
                    if (q.getLabel().isEmpty()) q.setLabel(q.getName());
                    else if (q.getLabel().length() > 70) q.setLabel(q.getLabel().substring(0,70));
                    
                    if (!q.getLabel().contains(q.getName())) {
                        q.setLabel(q.getName() + ". " + q.getLabel());
                    }
                    
                    sb.append("MRSETS\n");
                    sb.append("  /MCGROUP NAME=$").append(q.getName()).append(" LABEL=\"").
                            append(q.getLabel().replace("\n", "\\n")).append("\" VARIABLES=");
                    for (int i=0;i<q.getResponseList().getResponses().size();i++)
                        sb.append(" ").append(q.getName()).append("_").append(i+1);
                    sb.append("\n  /DISPLAY NAME=[$").append(q.getName()).append("].\n\n");
                    break;
                default: break;
            }
        }
        
        // VALUE LABELS
        sb.append("* Variable Value Labels\n\n");
        
        for (Question q : this.questions) {
            switch (q.getType()) {
                case "select_one":
                    if (q.getLabel().isEmpty()) q.setLabel(q.getName());
                    else if (q.getLabel().length() > 70) q.setLabel(q.getLabel().substring(0,70));
                    
                    sb.append("VALUE LABELS ").append(q.getName());
                    for (int i=0;i<q.getResponseList().getResponses().size();i++) {
                        sb.append("\n  ").append(q.getResponseList().getResponses().get(i).getName()).
                                append(" \"").append(q.getResponseList().getResponses().get(i).getLabel()).
                                append("\"");
                    }
                    sb.append(".\n\n");
                    break;
                case "select_multiple":
                    if (q.getLabel().isEmpty()) q.setLabel(q.getName());
                    else if (q.getLabel().length() > 70) q.setLabel(q.getLabel().substring(0,70));
                    
                    sb.append("VALUE LABELS ").append(q.getName()).append("_1");
                    for (int i=0;i<q.getResponseList().getResponses().size();i++) {
                        sb.append("\n  ").append(q.getResponseList().getResponses().get(i).getName()).
                                append(" \"").append(q.getResponseList().getResponses().get(i).getLabel()).
                                append("\"");
                    }
                    sb.append(".\n\n");
                    break;
                default: break;
            }
        }
    }
}
