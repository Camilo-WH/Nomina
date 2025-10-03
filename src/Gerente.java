public class Gerente extends Empleado{
    protected double bonoFijo;
    protected int empleadosACargo;

    public Gerente() {

    }

    public Gerente(String id, String nombre, double salarioBase, double bonoFijo, int empleadosACargo) {
        super(id, nombre, salarioBase);
        this.bonoFijo = bonoFijo;
        this.empleadosACargo = empleadosACargo;
    }

    public double getBonoFijo() {
        return bonoFijo;
    }

    public void setBonoFijo(double bonoFijo) {
        this.bonoFijo = bonoFijo;
    }

    public int getEmpleadosACargo() {
        return empleadosACargo;
    }

    public void setEmpleadosACargo(int empleadosACargo) {
        this.empleadosACargo = empleadosACargo;
    }

    @Override
    public String toString() {
        return "Gerente{" +
                "bonoFijo=" + bonoFijo +
                ", empleadosACargo=" + empleadosACargo +
                ", id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", salarioBase=" + salarioBase +
                '}';
    }

    public double calcularIncentivoLiderazgo(){
        if (empleadosACargo>10){
            return salarioBase*(5/100);

        }
        return 0;
    }
    @Override
    public double calcularSalario(){
       return salarioBase = salarioBase + bonoFijo + calcularIncentivoLiderazgo();
    }
    @Override
    public String info(){
        return super.info() + "Bono fijo: "+ bonoFijo + "Empleados a cargo: " + empleadosACargo + "Incentivo de liderazgo: " +
                calcularIncentivoLiderazgo() + "Salario" + calcularSalario();
    }
}

