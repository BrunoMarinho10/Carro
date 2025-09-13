public class Carro
{
    String modelo;
    boolean arCondicionado;
    boolean cambioAutomatico;
    boolean alarme;
    boolean pinturalEspecial;
    boolean tetoSolar;
    boolean kitMultimidia;
    boolean ehMotor1;
    boolean ehImportado;
    
    public Carro(String modelo, boolean arCondicionado, boolean cambioAutomatico, boolean alarme, boolean pinturalEspecial, boolean tetoSolar, boolean kitMultimidia, boolean ehMotor1, boolean ehImportado){
        this.modelo = modelo;
        this.arCondicionado = arCondicionado;
        this.cambioAutomatico = cambioAutomatico;
        this.alarme = alarme;
        this.pinturalEspecial = pinturalEspecial;
        this.tetoSolar = tetoSolar;
        this.kitMultimidia = kitMultimidia;
        this.ehMotor1 = ehMotor1;
        this.ehImportado = ehImportado;
    }
    
    public double calculoModelo(){
        
        if (modelo.equalsIgnoreCase("Strada")){
            return 110000;
        }
        
        if (modelo.equalsIgnoreCase("Polo")){
            return 55000;
        }
        
        if (modelo.equalsIgnoreCase("hb20")){
            return 35000;
        }
        return 0;     
    }
    
    public double arCondicionado(){
        if(arCondicionado){
            return 3000;
        }else{
            return 0;
        }
    }
    
    public double cambioAutomatico(){
        if(cambioAutomatico){
            return 5000;
        }else{
            return 0;
        }
    }
    
    public double alarme(){
        if(alarme){
            return 800;
        }else {
            return 0;
        }
    }
    
    public double pinturalEspecial(){
        if(pinturalEspecial){
            return 2500;
        }else {
            return 0;
        }
    }
    
    public double tetoSolar(){
        if (tetoSolar){
            return 4000;
        }else{
            return 0;
        }
    }
    
    public double kitMultimidia(){
        if (kitMultimidia){
            return 1800;
        }else{
            return 0;
        }
    }
    
    public double calculoIpi(){
        if(ehMotor1){
            return 1.10;
        }else{
            return 1.20;
        }
    }
    
    public double calcularImportacao(){
        if(ehImportado){
             return 1.30;
        }else{
            return 1.0;
        }
    }
    
    public double calcularValorFinal(){
        double valorFinal =  (calculoModelo() + arCondicionado() + cambioAutomatico() + alarme() + pinturalEspecial() + tetoSolar() + kitMultimidia()) * calculoIpi() ;
        return valorFinal * calcularImportacao();
    }
}