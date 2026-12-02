//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    PersonalUniversitario[] plantel = {
            new ProfesorTitular("Ricardo Sosa", 1001, 15, 20, "A"),
            new Investigador("Elena Ruiz", 2002, 10, 8, 5000000),
            new AyudanteCatedra("Julián Torres", 3003, 2, 3),
            new AyudanteCatedra("Camila Ríos", 3004, 5, 2)
    };

    System.out.println("=== REPORTE INSTITUCIONAL DE PERSONAL ===\n");
    double totalSalarios = 0;
    for (PersonalUniversitario p : plantel) {
        System.out.println(p);
        totalSalarios += p.calcularSalarioBruto();
    }

    System.out.println("\n------------------------------------");
    System.out.println("Personal total: " + plantel.length);
    System.out.printf("Masa salarial bruta: $%.2f%n", totalSalarios);
    System.out.printf("Salario bruto promedio: $%.2f%n", totalSalarios / plantel.length);

}

