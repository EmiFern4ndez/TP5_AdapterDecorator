package punto_1;

public class MotorAdapter implements Motor{
    private MotorElectrico motor;

    public MotorAdapter(MotorElectrico motor) {
        this.motor = motor;
    }

    @Override
    public void acelerar(){
        this.motor.moverMasRapido();
    }

    @Override
    public void apagar(){
        this.motor.desconectarYdeter();
    }

    @Override
    public void arrancar(){
        this.motor.conectarYactivar();
    }
}
