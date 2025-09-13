import java.util.Scanner;
public class Principal
{
    public static void main(String[] args){
        Scanner le = new Scanner(System.in);
        
        Carro[] novoCarro = new Carro[1];
        
        System.out.println("Formulário de escolha/customização do carro: ");
        System.out.println("Modelos disponíveis (Strada/Polo/HB20)");
        System.out.println();
        
        
        for (int i = 0; i < novoCarro.length; i++){
            
            System.out.print("Modelo do carro: ");
            String modelo = le.nextLine();
            
            System.out.println("Itens opcionais(Sim/Não)");
            
            System.out.print("Ar Condicionado? ");
            String resposta = le.nextLine();
            boolean arCondicionado = resposta.equalsIgnoreCase("Sim");
            
            System.out.print("Câmbio automático? ");
            resposta = le.nextLine();
            boolean cambioAutomatico = resposta.equalsIgnoreCase("Sim");
            
            System.out.print("Alarme? ");
            resposta = le.nextLine();
            boolean alarme = resposta.equalsIgnoreCase("Sim");
            
            System.out.print("Pintura especial? ");
            resposta = le.nextLine();
            boolean pinturalEspecial = resposta.equalsIgnoreCase("Sim");
            
            System.out.print("Teto solar? ");
            resposta = le.nextLine();
            boolean tetoSolar = resposta.equalsIgnoreCase("Sim");
            
            System.out.print("Kit multimídia? ");
            resposta = le.nextLine();
            boolean kitMultimidia = resposta.equalsIgnoreCase("Sim");
            
            System.out.print("Motor 1.0? ");
            resposta = le.nextLine();
            boolean ehMotor1 = resposta.equalsIgnoreCase("Sim");
            
            System.out.print("Carro importado? ");
            resposta = le.nextLine();
            boolean ehImportado = resposta.equalsIgnoreCase("Sim");
            System.out.println("------------------------------");
            
            novoCarro[i] = new Carro(modelo, arCondicionado, cambioAutomatico, alarme, pinturalEspecial, tetoSolar, kitMultimidia, ehMotor1, ehImportado); 
            
        }
        
        for (int i = 0; i < novoCarro.length; i++){
            System.out.println(novoCarro[i].modelo);
            if (novoCarro[i].arCondicionado)
            System.out.println("Ar-condicionado ativado");
            if (novoCarro[i].cambioAutomatico)
            System.out.println("Câmbio automático ativado");
            if (novoCarro[i].alarme)
            System.out.println("Alarme ativado");
            if (novoCarro[i].pinturalEspecial)
            System.out.println("Pintural especial ativada");
            if (novoCarro[i].tetoSolar)
            System.out.println("Teto solar ativado");
            if (novoCarro[i].kitMultimidia)
            System.out.println("Kit multimídia ativada");
            if (novoCarro[i].ehMotor1)
            System.out.println("Motor 1.0");
            if (novoCarro[i].ehImportado)
            System.out.println("Carro importado");
            
            System.out.println("Valor final do carro: R$ " + novoCarro[i].calcularValorFinal()); 
            System.out.println();
        }
    }
}