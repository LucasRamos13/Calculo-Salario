
/**
 * Write a description of class Funcionario here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Funcionario
{
    // Armazena informações básicas de todos funcionários
    protected String nome;
    protected int carteira;
    
    public Funcionario(String nome, int carteira)
    {
        this.nome = nome;
        this.carteira = carteira;
    }
    
    // Função para ser sobrescrita pela individual do funcionário
    public double calcularSalario()
    {
        return 0;
    }
}
