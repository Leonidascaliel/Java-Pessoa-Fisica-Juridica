//@autor Leonidas Caliel
package fatec.poo.model;

public class PessoaJuridica extends Pessoa {
    private String cgc;
    private double taxaIncentivo;
    
    public PessoaJuridica (String nome, String cgc, int anoInscricao){
        super(nome, anoInscricao);
        this.cgc = cgc;
    }
    
    public double calcBonus(int anoAtual){
        return (taxaIncentivo * totalCompras) * (anoAtual - anoInscricao);
    }
    
    public void setTaxaIncentivo(double taxaIncentivo){
        this.taxaIncentivo = taxaIncentivo;
    }
    
    public String getCgc(){
        return cgc;
    }
    
    public double getTaxaIncentivo(){
        return taxaIncentivo;
    }
}
