import br.com.alura.loja.imposto.CalculadoraDeImpostos;
import br.com.alura.loja.imposto.ICMS;
import br.com.alura.loja.imposto.ISS;
import br.com.alura.loja.imposto.TipoImposto;
import br.com.alura.loja.orcamento.Orcamento;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Orcamento orcamento = new Orcamento(new BigDecimal(100),2);
        CalculadoraDeImpostos calculadora = new CalculadoraDeImpostos();
        BigDecimal calculoImposto = calculadora.calcular(orcamento,new ICMS());
        System.out.println(calculoImposto);
    }
}