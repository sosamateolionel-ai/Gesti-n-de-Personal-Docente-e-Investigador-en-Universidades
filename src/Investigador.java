public class Investigador extends PersonalUniversitario {
    private static final double SUELDO_BASE = 1000000;     // tiempo completo
    private static final double BONO_POR_PAPER = 30000;
    private static final double PORCENTAJE_SUBSIDIO = 0.02; // 2% del subsidio gestionado

    private int papersPublicados;
    private double subsidioAsignado;

    public Investigador(String nombre, int legajo, int antiguedadAnios,
                        int papersPublicados, double subsidioAsignado) {
        super(nombre, legajo, antiguedadAnios);
        this.papersPublicados = papersPublicados;
        this.subsidioAsignado = subsidioAsignado;
    }

    public int getPapersPublicados() { return papersPublicados; }
    public double getSubsidioAsignado() { return subsidioAsignado; }

    @Override
    public String getTipo() { return "INVESTIGADOR"; }

    @Override
    public double calcularSalarioBruto() {
        double bonoProductividad = papersPublicados * BONO_POR_PAPER;
        double bonoSubsidio = subsidioAsignado * PORCENTAJE_SUBSIDIO;
        return SUELDO_BASE + bonoProductividad + bonoSubsidio + calcularBonoAntiguedad(SUELDO_BASE);
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Papers: " + papersPublicados +
                " | Subsidio: $" + String.format("%.2f", subsidioAsignado) +
                " | Salario bruto: $" + String.format("%.2f", calcularSalarioBruto());
    }
}