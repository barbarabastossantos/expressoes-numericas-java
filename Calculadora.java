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
public class Calculadora {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("""
                         ==========================================
                         ==========================================
                           
                              Bem vindo(a) a Calculadora Digital Bastos!
                           
                           Temos disponiveis as seguintes operacoes numericas:
                           
                           [1] Adicao
                           [2] Subtracao
                           [3] Multiplicacao
                           [4] Divisao
                           [5] Raiz Quadrada
                           [6] Porcentagem
                           
                           Digite o numero correspondente a operacao numerica indicada 
                           entre parenteses desejada : 
                         
                           Mais um adendo, caso escolha porcentagem o primeiro numero sera o valor
                           Ja o segundo sera a porcentagem 
                           
                           
                           """);
        int operacao=sc.nextInt();
        double resultado;
        
        System.out.println(" Agora digite o primeiro numero : ");
        double n1=sc.nextDouble();
        
        System.out.println(" ");
        
        System.out.println(" Exelente, prafinalizar digite o segundo numero e aguarde o resulado : ");
        double n2=sc.nextDouble();
        
        System.out.println( " ");
        
        switch(operacao){
            case 1:
                resultado= n1+n2;
                System.out.println(" Pronto! \n O resultado dessa adicao "+n1+" + "+ n2+ " = "+resultado);
                break;
                
            case 2:
                resultado=n1-n2;
                System.out.println(" Pronto! \n O resultado dessa subtracao "+n1+" - "+ n2+ " = "+resultado);
                break;
                
            case 3:
                resultado=n1*n2;
                System.out.println(" Pronto! \n O resultado dessa multiplicacao "+n1+" * "+ n2+ " = "+resultado);
                break;
            
            case 4:
                if(n2!=0){
                     resultado=n1/n2;
                System.out.println(" Pronto! \n O resultado dessa divisao "+n1+" / "+ n2+ " = "+resultado);
                }else{
                    System.out.println("Erro de divisao! O divisor nao pode ser 0");
                }
                
                break;
                
            case 5:
                resultado=Math.sqrt(n1);
                double resultado2=Math.sqrt(n2);
                 
                System.out.println(" Pronto! \n O resultado da raiz quadrada do numero "+n1+" e "+resultado);
                System.out.println(" Ja o resultado para a raiz quadrada do numero "+n2+" e "+resultado2);
                break;
                
            case 6:
               resultado=n1*n2/100;
                System.out.println(" Pronto! \n O resultado da porcentagem de "+n2+" % do numero "+n1+" e de "+resultado);
                break;
                
            default:
                System.out.println("Opcao invalida!");
                
                
        }
        
        System.out.println(" ");
        System.out.println("==============================================\n=========================================");
        
        
        sc.close();
    }
}
