public class Funcionario extends Pessoa {
    private double salarioFixo;
    private String estadoCivil;
    private int experiencia;
    private String cargo;
    private String setor;
    private int quantidadeVendas;
    private int quantidadeHorasExtra;
    private double horaBase;
    private int cargaHoraria; 

    public Funcionario(String nome, int idade, double salarioFixo) {
        super(nome, idade);
        if (salarioFixo < 0) {
            throw new IllegalArgumentException("O salário não pode ser negativo.");
        }
        this.salarioFixo = salarioFixo;
    }

    // Getter e Setter para cargaHoraria
    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    // Getters e Setters para os novos atributos
    public int getQuantidadeVendas() {
        return quantidadeVendas;
    }

    public void setQuantidadeVendas(int quantidadeVendas) {
        this.quantidadeVendas = quantidadeVendas;
    }

    public int getQuantidadeHorasExtra() {
        return quantidadeHorasExtra;
    }

    public void setQuantidadeHorasExtra(int quantidadeHorasExtra) {
        this.quantidadeHorasExtra = quantidadeHorasExtra;
    }

    public double getHoraBase() {
        return horaBase;
    }

    public void setHoraBase(double horaBase) {
        this.horaBase = horaBase;
    }

    public double consultarValorHoraExtra() {
        return quantidadeHorasExtra * (2 * horaBase);
    }

    public double consultarSalario() {
        double bonusVendas = quantidadeVendas * (0.02 * salarioFixo);
        return salarioFixo + bonusVendas + consultarValorHoraExtra();
    }

        public double getSalarioFixo() {
            return salarioFixo;
    }

    public void setSalarioFixo(double salarioFixo) {
        if (salarioFixo >= 0) {
            this.salarioFixo = salarioFixo;
        } else {
            throw new IllegalArgumentException("O salário não pode ser negativo.");
        }
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }
}