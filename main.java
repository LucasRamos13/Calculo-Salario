
/**
 * Write a description of class main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

import java.util.ArrayList;
public class main
{
    public static void main(String[] args)
    {
        //Cria lista de funcionários do exercício
        ArrayList<Funcionario> listaFunc = new ArrayList<Funcionario>();
        listaFunc.add(new Comissionado("Manoel", 565725, 10, 10000));
        listaFunc.add(new ComissionadoEBase("Luiza", 664756, 12, 8500, 1000));
        listaFunc.add(new Horista("José", 256458, 44, 8.45));
        listaFunc.add(new Assalariado("Maria", 345687, 2300));
        listaFunc.add(new porProducao("Joaquim", 465789, 3200, 1100));
        
        //Imprime as informações de todos da lista criada
        for(Funcionario func : listaFunc){
            System.out.println("Nome: "+func.nome);
            System.out.println("Número carteira: "+func.carteira);
            System.out.println("Salário: "+func.calcularSalario());
            System.out.println();
        }
    }
}
