import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class Cuenta {

    private String codCuenta = "cta-";
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;
    private static int cantCuentasCreadas = 0;

    public Cuenta(String nombreCuentaHabiente, double saldo) {
        this.nombreCuentaHabiente = nombreCuentaHabiente;
        this.saldo = saldo;

        cantCuentasCreadas++;
        this.codCuenta = codCuenta + cantCuentasCreadas;

        this.fechaCreacion = obtenerFecha();
    }

    public Cuenta(double saldo) {
        this.saldo = saldo;

        cantCuentasCreadas++;
        this.codCuenta = codCuenta + cantCuentasCreadas;

        this.fechaCreacion = obtenerFecha();
    }

    private String obtenerFecha() {
        Date fecha = new Date(System.currentTimeMillis());
        DateFormat formato = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        return formato.format(fecha);
    }

    public void setNombreCuentaHabiente(String nombre) {
        this.nombreCuentaHabiente = nombre;
    }
    
    public String getCodCuenta() {
        return codCuenta;
    }
    
        public double getSaldo() {
        return saldo;
    }

    public double depositar(double monto) {
        saldo += monto;
        cantDepositosRealizados++;
        return saldo;
    }

    public double retirar(double monto) {
        if (monto > saldo) {
            System.out.println("Fondos insuficientes.");
        } else if (monto <= 0) {
            System.out.println("Monto inválido.");
        } else {
            saldo -= monto;
            cantRetirosExitososRealizados++;
        }
        return saldo;
    }

    public static int getCantCuentasCreadas() {
        return cantCuentasCreadas;
    }

    public String toString() {
        return "Código: " + codCuenta +
               " | Nombre: " + nombreCuentaHabiente +
               " | Saldo: " + saldo +
               " | Fecha creación: " + fechaCreacion +
               " | Depósitos: " + cantDepositosRealizados +
               " | Retiros: " + cantRetirosExitososRealizados;
    }
}