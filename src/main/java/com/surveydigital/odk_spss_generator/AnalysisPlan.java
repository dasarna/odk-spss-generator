/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.surveydigital.odk_spss_generator;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Dasarna
 */
public class AnalysisPlan {
    private List <AnalysisRecord> arList;
    
    public AnalysisPlan () {
        //
    }
    
    public AnalysisPlan (String filePath) throws Exception {
        this.arList = null;
        
        arList = new ArrayList <> ();
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            // Assuming the first line is the header (optional)
            line = br.readLine(); 
            
            if (!line.contains("id") || !line.contains("type") || !line.contains("name") || !line.contains("ct") || 
                    !line.contains("mt") || !line.contains("mtc") || !line.contains("label")) throw new InvalidAPException ("Invalid file structure ...");
            
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                
                int n = 0;
                for (int i=0;i<line.length();i++) if (line.charAt(i) == ',') n++;
                if (n != 6) throw new InvalidAPException ("Invalid file structure ...");
                
                if (values.length >= 1) { // Ensure all fields are present
                    try {
                        int id = Integer.parseInt(values[0]);
                        String type = values.length > 1 ? values[1] : ""; 
                        String name = values.length > 2 ? values[2] : "";
                        String ct = values.length > 3 ? values[3] : "";
                        String mt = values.length > 4 ? values[4] : "";
                        String mtc = values.length > 5 ? values[5] : "";
                        String label = values.length > 6 ? values[6] : "";
                        arList.add(new AnalysisRecord(id, type, name, ct, mt, mtc,label));
                    } catch (NumberFormatException e) {
                        throw new Exception ("Error parsing line: " + line + " - " + e.getMessage());
                    }
                } else {
                    throw new Exception ("Invalid line format: " + line);
                }
            }
        }
    }
    
    public List <AnalysisRecord> getARList() {
        return this.arList;
    }
    
    public void getSPSSFrequency (StringBuilder sb,String ctl1) {
        sb.append("* Encoding: UTF-8.");
        
        for (AnalysisRecord ar : arList) {
            if ("y".equals(ar.ct)) {
                String variable = (ar.type.contains("select_multiple")) ? ("$" + ar.name) : ar.name;
                sb.append("\n\nCTABLES\n");
                sb.append("\t/VLABELS VARIABLES=").append(variable).append(" ").append(ctl1).append(" DISPLAY=LABEL\n");
                sb.append("\t/TABLE ").append(variable).append(" [COUNT F40.0, COLPCT.COUNT PCT40.0] BY ").append(ctl1);
                sb.append("\n\t/CATEGORIES VARIABLES=").append(variable).append(" ").append(ctl1).append(" ORDER=A KEY=VALUE EMPTY=INCLUDE TOTAL=YES POSITION=AFTER\n");
                sb.append("\t/CRITERIA CILEVEL=95\n");
                sb.append("\t\t/TITLES\n");
                sb.append("\t\tTITLE=\'").append(variable).append(" ").append(ar.label).append(" gf by cross 1\'.");
            }
        }
    }
    
    public void getSPSSFrequency (StringBuilder sb, String ctl1, String ctl2) {
        sb.append("* Encoding: UTF-8.");
        
        for (AnalysisRecord ar : arList) {
            if ("y".equals(ar.ct)) {
                String variable = (ar.type.contains("select_multiple")) ? ("$" + ar.name) : ar.name;
                sb.append("\n\nCTABLES\n");
                sb.append("\t/VLABELS VARIABLES=").append(variable).append(" ").append(ctl1).append(" ").append(ctl2).append(" DISPLAY=LABEL\n");
                sb.append("\t/TABLE ").append(variable).append(" [C][COUNT F40.0, COLPCT.COUNT PCT40.0] BY ").append(ctl1).append(" [C] > ").append(ctl2);
                sb.append("\n\t/CATEGORIES VARIABLES=").append(variable).append(" ").append(ctl1).append(" ").append(ctl2).append(" ORDER=A KEY=VALUE EMPTY=INCLUDE TOTAL=YES POSITION=AFTER\n");
                sb.append("\t/CRITERIA CILEVEL=95\n");
                sb.append("\t\t/TITLES\n");
                sb.append("\t\tTITLE=\'").append(variable).append(" ").append(ar.label).append(" gf by cross 2\'.");
            }
        }
    }
    
    public void getSPSSFrequency (StringBuilder sb, String ctl1, String ctl2, String ctl3) {
        sb.append("* Encoding: UTF-8.");
        
        for (AnalysisRecord ar : arList) {
            if ("y".equals(ar.ct)) {
                String variable = (ar.type.contains("select_multiple")) ? ("$" + ar.name) : ar.name;
                sb.append("\n\nCTABLES\n");
                sb.append("\t/VLABELS VARIABLES=").append(variable).append(" ").append(ctl1).append(" ").append(ctl2).append(" ").append(ctl3).append(" DISPLAY=LABEL\n");
                sb.append("\t/TABLE ").append(variable).append(" [C][COUNT F40.0, COLPCT.COUNT PCT40.0] BY ").append(ctl1).append(" [C] > ").append(ctl2).append(" [C] > ").append(ctl3);
                sb.append("\n\t/CATEGORIES VARIABLES=").append(variable).append(" ").append(ctl1).append(" ").append(ctl2).append(" ").append(ctl3).append(" ORDER=A KEY=VALUE EMPTY=INCLUDE TOTAL=YES POSITION=AFTER\n");
                sb.append("\t/CRITERIA CILEVEL=95\n");
                sb.append("\t\t/TITLES\n");
                sb.append("\t\tTITLE=\'").append(variable).append(" ").append(ar.label).append(" gf by cross 3\'.");
            }
        }
    }
    
    public void getSPSSMeans (StringBuilder sb, String ctl1) throws Exception {
        AnalysisRecord ar = null;
        
        sb.append("* Encoding: UTF-8.\n");
        sb.append("* Custom Tables.");
        
        for (int i=0;i<this.arList.size();) {
            ar = this.arList.get(i);
            
            if ("y".equals(ar.mt)) {
                if ("".equals(ar.mtc)) { 
                    System.out.println(ar.id+"\n");
                    sb.append("\n\nCTABLES");
                    sb.append("\n\t/VLABELS VARIABLES=").append(ar.name).append(" ").append(ctl1);
                    sb.append("\n\t\tDISPLAY=LABEL");
                    sb.append("\n\t/TABLE ").append(ar.name).append(" [S][MEAN F40.2, VALIDN F40.0]").append(" BY ").append(ctl1);
                    sb.append("\n\t/CATEGORIES VARIABLES=").append(ctl1).append(" ORDER=A KEY=VALUE EMPTY=INCLUDE TOTAL=YES POSITION=AFTER");
                    sb.append("\n\t/CRITERIA CILEVEL=95\n\t/TITLES");
                    sb.append("\n\t\tTITLE=\'").append(ar.name).append(" ").append(ar.label).append(" Mean Score\'.");
                    i++;
                } else {
                    try {
                        int mtc = Integer.parseInt(ar.mtc);
                        int j;
                        
                        sb.append("\n\nCTABLES");
                        sb.append("\n\t/VLABELS VARIABLES=");
                        
                        for (j=0;j<mtc;j++) 
                        {
                            sb.append(this.arList.get(i+j).name).append(" ");                            
                        } sb.append(ctl1);
                        
                        sb.append("\n\t\tDISPLAY=LABEL");
                        
                        sb.append("\n\t/TABLE ").append(this.arList.get(i).name).append(" [S][MEAN F40.2, VALIDN F40.0] ");

                        for (j=1;j<mtc;j++) 
                        {
                            sb.append("\n\t\t+ ").append(this.arList.get(i+j).name).append(" [S][MEAN F40.2, VALIDN F40.0] ");                            
                        } sb.append("BY ").append(ctl1);
                        sb.append("\n\t/CATEGORIES VARIABLES=").append(ctl1).append(" ORDER=A KEY=VALUE EMPTY=INCLUDE TOTAL=YES POSITION=AFTER");
                        sb.append("\n\t/CRITERIA CILEVEL=95\n\t/TITLES");
                        sb.append("\n\t\tTITLE=\'").append(ar.name).append(" ").append(ar.label).append(" Attributes\'.");
                        
                        i+=j;
                    } catch (Exception e) {
                        throw new Exception (e.toString() + "Number parcing exception: " + ar.name);
                    }
                }
            } else i++;
        }
    }
    
    public void getSPSSMeans (StringBuilder sb, String ctl1, String ctl2) throws Exception {
        AnalysisRecord ar = null;
        
        sb.append("* Encoding: UTF-8.\n");
        sb.append("* Custom Tables.");
        
        for (int i=0;i<this.arList.size();) {
            ar = this.arList.get(i);
            
            if ("y".equals(ar.mt)) {
                if ("".equals(ar.mtc)) { 
                    System.out.println(ar.id+"\n");
                    sb.append("\n\nCTABLES");
                    sb.append("\n\t/VLABELS VARIABLES=").append(ar.name).append(" ").append(ctl1).append(" ").append(ctl2);
                    sb.append("\n\t\tDISPLAY=LABEL");
                    sb.append("\n\t/TABLE ").append(ar.name).append(" [S][MEAN F40.2, VALIDN F40.0]").append(" BY ").append(ctl1).append(" [C] > ").append(ctl2);
                    sb.append("\n\t/CATEGORIES VARIABLES=").append(ctl1).append(" ").append(ctl2).append(" ORDER=A KEY=VALUE EMPTY=INCLUDE TOTAL=YES POSITION=AFTER");
                    sb.append("\n\t/CRITERIA CILEVEL=95\n\t/TITLES");
                    sb.append("\n\t\tTITLE=\'").append(ar.name).append(" ").append(ar.label).append(" Mean Score\'.");
                    i++;
                } else {
                    try {
                        int mtc = Integer.parseInt(ar.mtc);
                        int j;
                        
                        sb.append("\n\nCTABLES");
                        sb.append("\n\t/VLABELS VARIABLES=");
                        
                        for (j=0;j<mtc;j++) 
                        {
                            sb.append(this.arList.get(i+j).name).append(" ");                            
                        } sb.append(ctl1).append(" ").append(ctl2);
                        
                        sb.append("\n\t\tDISPLAY=LABEL");
                        
                        sb.append("\n\t/TABLE ").append(this.arList.get(i).name).append(" [S][MEAN F40.2, VALIDN F40.0] ");

                        for (j=1;j<mtc;j++) 
                        {
                            sb.append("\n\t\t+ ").append(this.arList.get(i+j).name).append(" [S][MEAN F40.2, VALIDN F40.0] ");                            
                        } sb.append("BY ").append(ctl1).append(" [C] > ").append(ctl2);
                        sb.append("\n\t/CATEGORIES VARIABLES=").append(ctl1).append(" ").append(ctl2).append(" ORDER=A KEY=VALUE EMPTY=INCLUDE TOTAL=YES POSITION=AFTER");
                        sb.append("\n\t/CRITERIA CILEVEL=95\n\t/TITLES");
                        sb.append("\n\t\tTITLE=\'").append(ar.name).append(" ").append(ar.label).append(" Attributes\'.");
                        
                        i+=j;
                    } catch (Exception e) {
                        throw new Exception (e.toString() + "Number parcing exception: " + ar.name);
                    }
                }
            } else i++;
        }
    }
    
    public void getSPSSMeans (StringBuilder sb, String ctl1, String ctl2, String ctl3) throws Exception {
        AnalysisRecord ar = null;
        
        sb.append("* Encoding: UTF-8.\n");
        sb.append("* Custom Tables.");
        
        for (int i=0;i<this.arList.size();) {
            ar = this.arList.get(i);
            
            if ("y".equals(ar.mt)) {
                if ("".equals(ar.mtc)) { 
                    System.out.println(ar.id+"\n");
                    sb.append("\n\nCTABLES");
                    sb.append("\n\t/VLABELS VARIABLES=").append(ar.name).append(" ").append(ctl1).append(" ").append(ctl2).append(" ").append(ctl3);
                    sb.append("\n\t\tDISPLAY=LABEL");
                    sb.append("\n\t/TABLE ").append(ar.name).append(" [S][MEAN F40.2, VALIDN F40.0]").append(" BY ").append(ctl1).append(" [C] > ").append(ctl2).append(" [C] > ").append(ctl3);
                    sb.append("\n\t/CATEGORIES VARIABLES=").append(ctl1).append(" ").append(ctl2).append(" ").append(ctl3).append(" ORDER=A KEY=VALUE EMPTY=INCLUDE TOTAL=YES POSITION=AFTER");
                    sb.append("\n\t/CRITERIA CILEVEL=95\n\t/TITLES");
                    sb.append("\n\t\tTITLE=\'").append(ar.name).append(" ").append(ar.label).append(" Mean Score\'.");
                    i++;
                } else {
                    try {
                        int mtc = Integer.parseInt(ar.mtc);
                        int j;
                        
                        sb.append("\n\nCTABLES");
                        sb.append("\n\t/VLABELS VARIABLES=");
                        
                        for (j=0;j<mtc;j++) 
                        {
                            sb.append(this.arList.get(i+j).name).append(" ");                            
                        } sb.append(ctl1).append(" ").append(ctl2).append(" ").append(ctl3);
                        
                        sb.append("\n\t\tDISPLAY=LABEL");
                        
                        sb.append("\n\t/TABLE ").append(this.arList.get(i).name).append(" [S][MEAN F40.2, VALIDN F40.0] ");

                        for (j=1;j<mtc;j++) 
                        {
                            sb.append("\n\t\t+ ").append(this.arList.get(i+j).name).append(" [S][MEAN F40.2, VALIDN F40.0] ");                            
                        } sb.append("BY ").append(ctl1).append(" [C] > ").append(ctl2).append(" [C] > ").append(ctl3);
                        sb.append("\n\t/CATEGORIES VARIABLES=").append(ctl1).append(" ").append(ctl2).append(" ").append(ctl3).append(" ORDER=A KEY=VALUE EMPTY=INCLUDE TOTAL=YES POSITION=AFTER");
                        sb.append("\n\t/CRITERIA CILEVEL=95\n\t/TITLES");
                        sb.append("\n\t\tTITLE=\'").append(ar.name).append(" ").append(ar.label).append(" Attributes\'.");
                        
                        i+=j;
                    } catch (Exception e) {
                        throw new Exception (e.toString() + "Number parcing exception: " + ar.name);
                    }
                }
            } else i++;
        }
    }
}
