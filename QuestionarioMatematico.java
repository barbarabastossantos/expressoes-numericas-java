/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package expressoes_numericas;

import java.util.Scanner;

/**
 *
 * @author usuario
 */
public class QuestionarioMatematico {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("""
                           ==============================================
                           ==============================================
                           
                           Bem vindo(a) ao Questionario Matematico!
                            
                           Te desafiaremos com 3 questoes de expressao numerica 
                           Daremos algumas opcoes para cada
                           expressao, LEMBRANDO QUE, CADA PERGUNTA TERA APENAS UMA 
                           RESPOSTA POSSIVEL DIGITE O NUMERO INDICADO DE 1 A 3.
                           
                           
                           Preparado(a)? Entao vamos la...
                          
                           """);
        
        System.out.println("""
                                        PRIMEIRA 
                           
                           10 + 2 * 3
                           
                        1) 36
                        2) 16
                        3) 12
                           
                           """);
        int resposta=sc.nextInt();
        if(resposta==2){
            System.out.println("Muito bem! A multiplicacao vem ntes da soma.");
        }else{
            System.out.println(" Errado! A multiplicaco vem antes da soma.");
        }
        
        
        System.out.println("""
                            
                                    SEGUNDA 
                           
                                 (10 + 2) * 3
                           
                           1) 16
                           2) 30
                           3) 36
                           
                           """);
        int resposta2=sc.nextInt();
        
        if(resposta2==3){
            System.out.println(" Muito bem! Os parenteses tem prioridade maxima. ");
        }else{
            System.out.println(" Errado! Os parenteses tem prioridade maxima.");
        }
        
        System.out.println("""
                           
                              TERCEIRA 
                           
                           20 / 4 + 2 * 3
                           
                        1) 11
                        2) 10
                        3) 21
                           
                           """);
        int resposta3=sc.nextInt();
        
        if(resposta3==1){
            System.out.println(" Muito bem! Tanto a divisao quanto a multiplicacao tem mesma prioridade,\n a que aparecer primeiro voce resolve");
            
        }else{
            System.out.println(" Errado! Entre a divisao e multiplicacao tem mesma prioridade , resolvemos a que aparecer primeiro");
        }
        
        
        
        
        
        
        sc.close();
    }
}
