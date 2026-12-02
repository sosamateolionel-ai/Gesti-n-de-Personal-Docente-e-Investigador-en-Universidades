public class ProfesorTitular extends PersonalUniversitario {
    private static final double VALOR_HORA_MENSUAL = 45000; // por cada hora semanal frente a alumnos

    private int horasFrenteAlumnos; // horas semanales
    private String categoriaDocencia; // "A", "B" o "C"

    public ProfesorTitular(String nombre, int legajo, int antiguedadAnios,
                           int horasFrenteAlumnos, String categoriaDocencia) {
        super(nombre, legajo, antiguedadAnios);
        this.horasFrenteAlumnos = horasFrenteAlumnos;
        this.categoriaDocencia = categoriaDocencia.toUpperCase();
    }

    public int getHorasFrenteAlumnos() { return horasFrenteAlumnos; }
    public String getCategoriaDocencia() { return categoriaDocencia; }

    // Bono por docencia según la categoría
    private double getPorcentajeCategoria() {
        switch (categoriaDocencia) {
            case "A": return 0.20;
            case "B": return 0.10;
            default:  return 0.0;
        }
    }

    @Override
    public String getTipo() { return "PROFESOR TITULAR"; }

    @Override
    public double calcularSalarioBruto() {
        double sueldoBase = horasFrenteAlumnos * VALOR_HORA_MENSUAL;
        double bonoDocencia = sueldoBase * getPorcentajeCategoria();
        return sueldoBase + bonoDocencia + calcularBonoAntiguedad(sueldoBase);
    }

    @Override
    public String toString() {
        return super.toString() +
                " | Horas frente a alumnos: " + horasFrenteAlumnos +
                " | Categoría: " + categoriaDocencia +
                " | Salario bruto: $" + String.format("%.2f", calcularSalarioBruto());
    }
}