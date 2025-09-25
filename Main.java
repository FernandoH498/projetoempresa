public class Main {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario("João", 30, 2000.0);

        funcionario.setQuantidadeVendas(10);         // 10 vendas
        funcionario.setQuantidadeHorasExtra(5);      // 5 horas extras
        funcionario.setHoraBase(50.0);               // valor base da hora extra

        double salarioFinal = funcionario.consultarSalario();

        System.out.println("Salário final: " + salarioFinal);
    }
}       