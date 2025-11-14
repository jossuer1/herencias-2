public class Empleado extends Persona {

    public Empleado(String nombre, String cedula, String direccion, String telefono) {
        super(nombre, cedula, direccion, telefono);
    }

    public boolean autenticarEmpleado(String usuario, String clave) {
        return usuario.equals("admin") && clave.equals("1234");
    }

    public void atenderCliente() {
        System.out.println("Empleado está atendiendo a un cliente por favor esperar :3");
    }

    @Override
    public void mostrarRol() {
        System.out.println("Rol: EMPLEADO");
    }
}
