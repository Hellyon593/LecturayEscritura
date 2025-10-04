/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareasem16;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

/**
 *
 * @author SERVER
 */
public class TareaSem16 {

    public static void main(String[] args) {
        String archivo = "Apuntes.txt";
        //Proceso de escritura
        try (BufferedWriter bw=new BufferedWriter(new FileWriter(archivo))){
        bw.write("Hola");
        bw.newLine();
        bw.write("esta es una prueba del archivo");
        bw.newLine();
        bw.write("Mi nombre es Klever Monteros");
             
        } catch(Exception e){
            System.out.println("tienes un error");
        }
        
        //proceso de lectira
        try (BufferedReader br=new BufferedReader(new FileReader(archivo))){
        String linea;
            while ((linea=br.readLine())!=null){
            System.out.println(linea);
        }
        }catch (Exception e){
        }
    }
}
