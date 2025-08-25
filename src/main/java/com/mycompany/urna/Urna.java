
package com.mycompany.urna;

import java.util.Scanner;

public class Urna {

    public static void main(String[] args) {
        Scanner bts = new Scanner(System.in);
        System.out.println("======Escolha o seu Candidato======");
        System.out.println(" (22) Bolsonaro ");
        System.out.println(" (12) Ciro ");
        System.out.println(" (13) Lula ");
        System.out.println(" (0) Nulo ");
        
        int voto = bts.nextInt();
        int votosBolsonaro=0;
        int votosCiro=0;
        int votosLula=0;
        int votosNulo=0;
        int votosTotal=0;
        
        while(voto>=0) {
            if(voto==22) {
                votosBolsonaro++;
                System.out.println("Seu voto foi para o candidato Bolsonaro");
            } else if (voto==12) {
                votosCiro++;
                System.out.println("Seu voto foi para o candidato Ciro");
            } else if (voto==13) {
                votosLula++;
                System.out.println("Seu voto foi para o candidato Lula");
            } else if (voto==0) {
                votosNulo++;
                System.out.println("Você votou Nulo");
            } else {
                System.out.println("Candidato Inexistente, Vote novamente");
            }
            if(voto==22 || voto==12 || voto==13 || voto==0) {
            votosTotal++;
            }
            System.out.println("Vote denovo: ");
            System.out.println("(-1) para Sair");
            voto = bts.nextInt();
    }
        System.out.println("======RESULTADO======");
        System.out.println("Total: " + votosTotal+ "100%"); // votosTotal = 100 
        double porcenBolsonaro = (100*votosBolsonaro)/votosTotal; // candidato == x //(100*candidato)/votosTotal = x
        System.out.println("Bolsonaro: " + porcenBolsonaro + "%"); 
        double porcenCiro = (100*votosCiro)/votosTotal;
        System.out.println("Ciro: " + porcenCiro + "%");
        double porcenLula = (100*votosLula)/votosTotal;
        System.out.println("Lula: " + porcenLula + "%");
        System.out.println("Votos Nulos: ");
bts.close();
        
    }
}
