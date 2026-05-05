/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.tut.model;

/**
 *
 * @author skosa
 */
public class EncryptionClass {
    private String plainText;

    public EncryptionClass(String plainText) {
        this.plainText = plainText;
    }
    
    public String encryptedMessage(String plainText){
        String encrypted=" ";
        
        for (int i = 0; i <plainText.length(); i++) {
            char sent=plainText.charAt(i);
            if(Character.isLetterOrDigit(sent)){
                encrypted+=(char)(sent+3);
            }
            else{
                encrypted+=sent;
            }
        }
       return encrypted; 
    }
    
}
