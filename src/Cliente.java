public class Cliente extends Persona {

    public Cliente(String nombre, String cedula, String direccion, String telefono) {
        super(nombre, cedula, direccion, telefono);
    }

    public boolean ingresarAlSistema() {
        System.out.println("Cliente ingresó al sistema.");
        return true;
    }

    public void verResumenFinanciero() {
        System.out.println("Mostrando resumen financiero...");
        System.out.println("Nombre: " + nombre);
        System.out.println("Cédula: " + cedula);
    }

    @Override
    public void mostrarRol() {
        System.out.println("Rol: CLIENTE");
    }
}
