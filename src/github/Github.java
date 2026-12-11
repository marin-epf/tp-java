/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package github;

/**
 *
 * @author marin
 */
public class Github {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Projet TP Java");
        System.out.println("3+3=" + (3 + 3));
        afficherBienvenue("Marin");
        System.out.println("Somme 10 + 15 = " + additionner(10, 15));
        
    }
   public static void afficherBienvenue(String nom) {
        System.out.println("Bienvenue " + nom + " sur le TP Java !");
    }
   
   
   public static int additionner(int a, int b) {
    return a + b;
    }
}
