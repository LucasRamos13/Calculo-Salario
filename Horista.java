
/**
 * Write a description of class Horista here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Horista extends Funcionario
{
    private int horasTrabalhadas;
    private double valorPorHora;

    public Horista(String nome, int carteira, int horasTrabalhadas, double valorPorHora)
    {
        super(nome, carteira);
        this.horasTrabalhadas = horasTrabalhadas;
        this.valorPorHora = valorPorHora;
    }
    
    //Retorna o salário do funcionário (e imprime informações extra, apesar de opcional)
    public double calcularSalario()
    {
        System.out.println("Horas trabalhadas: "+horasTrabalhadas);
        System.out.println("Valor por hora: "+valorPorHora);
        return valorPorHora*horasTrabalhadas;
    }
}
