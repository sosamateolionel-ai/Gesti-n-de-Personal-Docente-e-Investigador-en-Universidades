public abstract class PersonalUniversitario {
    private static final double BONO_ANTIGUEDAD_POR_ANIO = 0.01; // 1% por año
    private static final double TOPE_BONO_ANTIGUEDAD = 0.30;     // máximo 30%

    protected String nombre;
    protected int legajo;
    protected int antiguedadAnios;

    public PersonalUniversitario(String nombre, int legajo, int antiguedadAnios) {
        this.nombre = nombre;
        this.legajo = legajo;
        this.antiguedadAnios = antiguedadAnios;
    }

    public String getNombre() { return nombre; }
    public int getLegajo() { return legajo; }
    public int getAntiguedadAnios() { return antiguedadAnios; }

    public abstract String getTipo();

    // Cada tipo de personal aplica sus propios bonos
    public abstract double calcularSalarioBruto();

    // Bono común a todo el personal, calculado sobre el sueldo base de cada tipo
    protected double calcularBonoAntiguedad(double sueldoBase) {
        double porcentaje = Math.min(antiguedadAnios * BONO_ANTIGUEDAD_POR_ANIO, TOPE_BONO_ANTIGUEDAD);
        return sueldoBase * porcentaje;
    }

    @Override
    public String toString() {
        return "[" + getTipo() + "] Legajo: " + legajo +
                " | Nombre: " + nombre +
                " | Antigüedad: " + antiguedadAnios + (antiguedadAnios == 1 ? " año" : " años");
    }
}