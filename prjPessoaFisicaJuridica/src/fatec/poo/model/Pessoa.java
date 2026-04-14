//@autor Leonidas Caliel
package fatec.poo.model;

public abstract class Pessoa {
    private String nome;
    int anoInscricao;
    double totalCompras;
    
    public Pessoa (String nome, int anoInscricao){
        this.nome = nome;
        this.anoInscricao = anoInscricao;
    }
    
    abstract public double calcBonus(int anoAtual);
    
    public void addCompras(double compras){
        totalCompras += compras;
    }
    
    public String getNome(){
        return nome;
    }
    
    public int getAnoInscricao(){
        return anoInscricao;
    }
    
    public double getTotalCompras(){
        return totalCompras;
    }
    
    
}
