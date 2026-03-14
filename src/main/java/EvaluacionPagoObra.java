import java.util.Scanner;

public class EvaluacionPagoObra {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int nivelRiesgo = 0;

        System.out.println("=== Evaluación de avance de obra ===");

        System.out.print("Discrepancias mayores al 10%? (true/false): ");
        boolean discrepancia = sc.nextBoolean();

        if (discrepancia) {
            System.out.println("Inspección física por parte del director de obra");
            System.out.println("Fin del proceso");
            return;
        }
        else {

            System.out.print("Hubo incidentes graves? (true/false): ");
            boolean incidentes = sc.nextBoolean();

            if (incidentes) {
                nivelRiesgo += 20;

                System.out.print("El contratista tiene plan de mejora? (true/false): ");
                boolean planMejora = sc.nextBoolean();

                if (!planMejora) {
                    System.out.println("Rechazo del pago y suspensión del contratista");
                    return;
                }

            } else {
                nivelRiesgo += 10;
            }
        }

        System.out.print("Avance físico menor al 60%? (true/false): ");
        boolean avanceBajo = sc.nextBoolean();

        if (avanceBajo) {
            nivelRiesgo += 20;

            System.out.print("Promedio histórico de avance mayor al 70%? (true/false): ");
            boolean buenHistorialAvance = sc.nextBoolean();

            if (!buenHistorialAvance) {
                nivelRiesgo += 20;
            }

            System.out.print("Tiene más de 2 contratos incompletos el último año? (true/false): ");
            boolean contratos = sc.nextBoolean();

            if (contratos) {
                System.out.println("Rechazo del pago y suspensión del contratista");
                return;
            }
        }

        System.out.print("Consumo real mayor al 15%? (true/false): ");
        boolean consumoAlto = sc.nextBoolean();

        if (consumoAlto) {
            nivelRiesgo += 20;

            System.out.print("Hubo cambios aprobados? (true/false): ");
            boolean cambios = sc.nextBoolean();

            if (!cambios) {
                nivelRiesgo += 20;
            } else {
                nivelRiesgo -= 20;
            }
        }

        System.out.print("Consumo real menor al 85%? (true/false): ");
        boolean consumoMenor = sc.nextBoolean();

        if (consumoMenor) {
            nivelRiesgo += 20;
        }

        System.out.print("El contratista tiene reportes negativos? (true/false): ");
        boolean reportes = sc.nextBoolean();

        if (reportes) {
            nivelRiesgo += 20;
        }

        System.out.println("Nivel de riesgo final: " + nivelRiesgo);

        if (nivelRiesgo > 80) {
            System.out.println("Pago rechazado y se escala a dirección para revisión");
        }
        else if (nivelRiesgo >= 50) {
            System.out.println("Se aprueba pago parcial del 50%");
        }
        else if (nivelRiesgo >= 30) {
            System.out.println("Pago total con retención del 20%");
        }
        else {
            System.out.println("Pago completo sin retenciones");
        }

        System.out.print("Hay déficit de fondos? (true/false): ");
        boolean deficit = sc.nextBoolean();

        if (deficit) {
            System.out.println("Pago programado para la siguiente semana");
        }
        else {

            System.out.print("Contratista tiene más de 5 años y buen historial? (true/false): ");
            boolean buenHistorial = sc.nextBoolean();

            if (!buenHistorial) {
                System.out.println("Retención del 30% durante los primeros 3 meses");
            }
        }

        System.out.println("Fin del proceso");

        sc.close();
    }
}
