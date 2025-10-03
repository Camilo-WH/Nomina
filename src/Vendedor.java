public class Vendedor extends Empleado{

    protected double ventasMensuales;
    protected double porcentajeComision;

    public Vendedor() {
    }

    public Vendedor(String id, String nombre, double salarioBase, double ventasMensuales, double porcentajeComision) {
        super(id, nombre, salarioBase);
        this.ventasMensuales = ventasMensuales;
        this.porcentajeComision = porcentajeComision;
    }

    public double getVentasMensuales() {
        return ventasMensuales;
    }

    public void setVentasMensuales(double ventasMensuales) {
        this.ventasMensuales = ventasMensuales;
    }

    public double getPorcentajeComision() {
        return porcentajeComision;
    }

    public void setPorcentajeComision(double porcentajeComision) {
        this.porcentajeComision = porcentajeComision;
    }

    @Override
    public String toString() {
        return super.toString() + "Vendedor{" +
                "ventasMensuales=" + ventasMensuales +
                ", porcentajeComision=" + porcentajeComision +
                ", id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", salarioBase=" + salarioBase +
                '}';
    }
    public double calcularBonificacionPorMeta(){
        if (ventasMensuales>5000000){
            return ventasMensuales/10;
        }
        return 0;
    }
    @Override

    public double calcularSalario(){
        return salarioBase  + (ventasMensuales * porcentajeComision) + calcularBonificacionPorMeta();
    }
    @Override
    public String info(){
        return super.info()+ "mensuales" + ventasMensuales + "Porcentaje de comision" + porcentajeComision + "Bonificacion" + calcularBonificacionPorMeta() +
                "Salario" + calcularSalario();

    }

}
