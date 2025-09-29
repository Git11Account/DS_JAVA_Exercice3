/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.ds_java_exercice3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.*;

/**
 *
 * @author ebaser
 */
public class Program {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        //La HashMap principale : chaque lecteur associe une liste d'emprunts
        HashMap<String, ArrayList<Emprunt>> lecteursEmprunts = null;
        //Creation de la liste d'emprunts pour le premier lecteur
        List<Emprunt> listeEmprunts1 = new ArrayList<>();
        
        listeEmprunts1.add(new Emprunt("Harry Potter", "01/09/2023"));
        listeEmprunts1.add(new Emprunt("Le Petit Prince", "05/09/2023"));
        
        
        List<Emprunt> listeEmprunts2 = new ArrayList<>();
        listeEmprunts2.add(new Emprunt("1984", "03/09/2023" ));
        listeEmprunts2.add(new Emprunt("Les Misérables", "07/09/2023"));
        
        List<Emprunt> listeEmprunts3 = new ArrayList<>();
        listeEmprunts3.add(new Emprunt("Le Seigneur des Anneaux", "02/09/2023"));
        
        lecteursEmprunts.put("Alice", (ArrayList<Emprunt>) listeEmprunts1);
        lecteursEmprunts.put("Bob", (ArrayList<Emprunt>) listeEmprunts2);
        lecteursEmprunts.put("Charlie", (ArrayList<Emprunt>) listeEmprunts3);
        
        
       
        
    }
    
     public void empruntsLecteur(String nom){
            if (!lecteursEmprunts.containsKey(nom)){
                System.out.println("Le lecteur n'existe pas");
                
            }else{
                for (String nom1 : lecteursEmprunts.keyValue()){
                    System.out.println("Lecteur" + nom + "Emprunt : " + lecteursEmprunts.get(nom));
                }
            }
        }
    
}
