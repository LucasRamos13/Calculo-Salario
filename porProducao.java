
/**
 * Write a description of class porProducao here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class porProducao extends Assalariado
{
    private int pecasProduzidas;
    
    public porProducao(String nome, int carteira, double salario, int pecasProduzidas)
    {
        super(nome, carteira, salario); //chama construtor de assalariado
        this.pecasProduzidas = pecasProduzidas;
    }

    //Retorna o salário do funcionário (e imprime informações extra, apesar de opcional)
    public double calcularSalario()
    {
        System.out.println("Peças produzidas: "+pecasProduzidas);
        return (super.salarioFixo)*((double)pecasProduzidas/1000);
    }
}
