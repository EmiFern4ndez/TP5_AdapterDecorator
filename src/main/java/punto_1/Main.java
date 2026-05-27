import punto_1.*;

void main() {
    Motor motorComun = new MotorComun();
    Motor motorEconomico = new MotorEconomico();
    Motor motorAdaptado = new MotorAdapter(new MotorElectrico());

    System.out.println("Motor común:");
    motorComun.arrancar();
    motorComun.acelerar();
    motorComun.apagar();

    System.out.println("\nMotor económico:");
    motorEconomico.arrancar();
    motorEconomico.acelerar();
    motorEconomico.apagar();

    System.out.println("\nMotor adaptado (eléctrico):");
    motorAdaptado.arrancar();
    motorAdaptado.acelerar();
    motorAdaptado.apagar();
}