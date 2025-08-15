/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.surveydigital.odk_spss_generator;

/**
 *
 * @author Dasarna
 */
public class InvalidAPException extends Exception {
    public InvalidAPException() {
        super(); 
    }

    public InvalidAPException(String message) {
        super(message); 
    }

    public InvalidAPException(String message, Throwable cause) {
        super(message, cause);
    }

    public InvalidAPException(Throwable cause) {
        super(cause); 
    }
}
