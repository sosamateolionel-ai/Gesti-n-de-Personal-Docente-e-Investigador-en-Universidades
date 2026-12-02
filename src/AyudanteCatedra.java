public class AyudanteCatedra extends PersonalUniversitario {
    private static final double SUELDO_BASE = 350000;
    private static final double PAGO_POR_PRACTICA = 40000;

    private int practicasAsignadas;

    public AyudanteCatedra(String nombre, int legajo, int antiguedadAnios, int practicasAsignadas) {
        super(nombre, legajo, antiguedadAnios);
        this.practicasAsignadas = practicasAsignadas;
    }

    public int getPracticasAsignadas() { return practicasAsignadas; }

    @Override
    public String getTipo() { return "AYUDANTE DE CÁTEDRA"; }

    @Override
    public double calcularSalarioBruto() {
        double bonoPracticas = practicasAsignadas * PAGO_POR_PRACTICA;
        return SUELDO_BASE + bonoPracticas + calcularBonoAntiguedad(SUELDO_BASE);
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Prácticas asignadas: " + practicasAsignadas +
                " | Salario bruto: $" + String.format("%.2f", calcularSalarioBruto());
    }
}