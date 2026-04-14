//@Autor Leonidas Caliel

package fatec.poo.model;

public class PessoaFisica extends Pessoa {
    private String cpf;
    private double base;
    
    public PessoaFisica (String nome, String cpf, int anoInscricao){
        super(nome, anoInscricao);
        this.cpf = cpf;
    }

    public double calcBonus(int anoAtual) {
        if (totalCompras > 12.000){
           return (anoAtual - anoInscricao)* base;
        }
        else{
            return totalCompras;
        }
    }
    
    public String getCpf(){
        return cpf;
    }
    
    public void setBase(double base){
        this.base = base;
    }
    
    public double getBase(){
        return base;
    }
    
}
