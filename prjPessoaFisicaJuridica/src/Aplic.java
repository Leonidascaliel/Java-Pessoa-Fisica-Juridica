
import fatec.poo.model.PessoaFisica;
import fatec.poo.model.PessoaJuridica;

//@Autor Leonidas Caliel
public class Aplic {

    public static void main(String[] args) {
        PessoaFisica pF = new PessoaFisica("Carlos Andrade","491.936.679.82",2024);
        PessoaJuridica pJ = new PessoaJuridica("Lucas Santos","48541",2023);
        
        System.out.println("\n\nPessoa Fisica: ");
        System.out.println("Nome: " + pF.getNome());
        System.out.println("CPF: " + pF.getCpf());
        System.out.println("Ano Inscricao: " + pF.getAnoInscricao());
        pF.setBase(2500);
        System.out.println("Base: " + pF.getBase());
        pF.addCompras(13000);
        System.out.println("Total Compras: " + pF.getTotalCompras());
        System.out.println("Valor Bonus: " + pF.calcBonus(2026));
        
        System.out.println("\n\nPessoa Juridica: ");
        System.out.println("Nome: " + pJ.getNome());
        System.out.println("CGC: " + pJ.getCgc());
        System.out.println("Ano Inscricao: " + pJ.getAnoInscricao());
        pJ.setTaxaIncentivo(5); //em porcentagem
        System.out.println("Taxa de Incentivo: " + pJ.getTaxaIncentivo());
        pJ.addCompras(13000);
        System.out.println("Total Compras: " + pJ.getTotalCompras());
        System.out.println("Valor Bonus: " + pJ.calcBonus(2026));
    }
    
}
