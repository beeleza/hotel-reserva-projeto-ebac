public class Reserva {
    private String nomeHospede;
    private String tipoQuarto;
    private int    numeroDias;
    private double valorDiaria;

    public Reserva(String nomeHospede, String tipoQuarto, int numeroDias, double valorDiaria) {
        this.nomeHospede = nomeHospede;
        this.tipoQuarto  = tipoQuarto;
        setNumeroDias(numeroDias);
        setValorDiaria(valorDiaria);
    }

    public Reserva(String nomeHospede, String tipoQuarto) {
        this(nomeHospede, tipoQuarto, 1, 0.0);
    }

    public String getNomeHospede() {
        return this.nomeHospede;
    }

    public void setNomeHospede(String nomeHospede) {
        this.nomeHospede = nomeHospede;
    }

    public String getTipoQuarto() {
        return this.tipoQuarto;
    }

    public void setTipoQuarto(String tipoQuarto) {
        this.tipoQuarto = tipoQuarto;
    }

    public int getNumeroDias() {
        return this.numeroDias;
    }

    public void setNumeroDias(int numeroDias) {
        if (numeroDias < 1) {
            throw new IllegalArgumentException("O número de dias não pode ser menor que 1.");
        }
        this.numeroDias = numeroDias;
    }

    public double getValorDiaria() {
        return this.valorDiaria;
    }

    public void setValorDiaria(double valorDiaria) {
        if (valorDiaria <= 0) {
            throw new IllegalArgumentException("O valor da diária deve ser maior que zero.");
        }
        this.valorDiaria = valorDiaria;
    }

    public double calcularValorTotal() {
        return this.numeroDias * this.valorDiaria;
    }

    @Override
    public String toString() {
        return String.format(
                "┌─────────────────────────────────────┐\n" +
                "│  Hóspede  : %-24s │\n" +
                "│  Quarto   : %-24s │\n" +
                "│  Dias     : %-24d │\n" +
                "│  Diária   : R$ %-21.2f │\n" +
                "│  TOTAL    : R$ %-21.2f │\n" +
                "└─────────────────────────────────────┘",
                this.nomeHospede,
                this.tipoQuarto,
                this.numeroDias,
                this.valorDiaria,
                calcularValorTotal()
        );
    }
}