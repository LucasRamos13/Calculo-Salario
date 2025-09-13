
/**
 * Write a description of class Assalariado here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Assalariado extends Funcionario
{
    protected double salarioFixo;
    
    public Assalariado(String nome, int carteira, double salarioFixo)
    {
        super(nome, carteira); //chama construtor de funcionário
        this.salarioFixo = salarioFixo;
    }
    
    //Retorna o salário do funcionário (e imprime informações extra, apesar de opcional)
    public double calcularSalario()
    {
        return salarioFixo;
    }
}
