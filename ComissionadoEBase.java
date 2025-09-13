
/**
 * Write a description of class ComissionadoEBase here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ComissionadoEBase extends Comissionado
{
    private double salarioBase;

    public ComissionadoEBase(String nome, int carteira, double valorVendas, double porcentagemComissao, double salarioBase)
    {
        super(nome, carteira, valorVendas, porcentagemComissao);//chama construtor de comissionado
        this.salarioBase = salarioBase;
    }

    //Retorna o salário do funcionário (e imprime informações extra, apesar de opcional)
    public double calcularSalario()
    {
        System.out.println("Valor vendas: "+valorVendas);
        System.out.println("porcentagem de comissão: "+porcentagemComissao);
        return salarioBase + ((porcentagemComissao/100)*valorVendas);
    }
}
