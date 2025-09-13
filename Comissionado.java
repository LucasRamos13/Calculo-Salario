
/**
 * Write a description of class Comissionado here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Comissionado extends Funcionario
{
    // variáveis individuais
    protected double valorVendas;
    protected double porcentagemComissao;

    public Comissionado(String nome, int carteira, double valorVendas, double porcentagemComissao)
    {
       super(nome, carteira); //chama construtor de funcionário
       this.valorVendas = valorVendas;
       this.porcentagemComissao = porcentagemComissao;
    }
    
    //Retorna o salário do funcionário (e imprime informações extra, apesar de opcional)
    public double calcularSalario()
    {
        System.out.println("Valor vendas: "+valorVendas);
        System.out.println("Porcentagem de comissão: "+porcentagemComissao);
        return valorVendas*(porcentagemComissao/100);
    }
}
