public class Cuenta {
    private String codCuenta = "cta-";
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;
    private static int cantCuentasCreadas = 0; // debe ser estático porque es compartido

    public Cuenta(String nombreCuentaHabiente, double pSaldo) {
        this.nombreCuentaHabiente = nombreCuentaHabiente;
        this.saldo = pSaldo;
        cantCuentasCreadas++;
        this.codCuenta = this.codCuenta + cantCuentasCreadas; // cta-1, cta-2...
        this.fechaCreacion = java.time.LocalDate.now().toString();
    }

    public Cuenta(double pSaldo) {
        this.saldo = pSaldo;
        cantCuentasCreadas++;
        this.codCuenta = this.codCuenta + cantCuentasCreadas;
        this.fechaCreacion = java.time.LocalDate.now().toString();
    }

    public void setNombreCuentaHabiente(String pNombreCuentaHabiente) {
        this.nombreCuentaHabiente = pNombreCuentaHabiente;
    }

    public String getCodCuenta() {
        return codCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public static int getCantCuentasCreadas() {
        return cantCuentasCreadas;
    }

    public double depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            cantDepositosRealizados++;
        }
        return saldo;
    }

    public double retirar(double monto) {
        if (validarRetiro(monto)) {
            saldo -= monto;
            cantRetirosExitososRealizados++;
        }
        return saldo;
    }

    public boolean validarRetiro(double monto) {
        return (monto > 0 && monto <= saldo);
    }

    @Override
    public String toString() {
        return "Cuenta: " + codCuenta +
               "\nSaldo: " + saldo +
               "\nNombre del cuenta habiente: " + nombreCuentaHabiente +
               "\nFecha de creación: " + fechaCreacion +
               "\nDepósitos realizados: " + cantDepositosRealizados +
               "\nRetiros exitosos: " + cantRetirosExitososRealizados +
               "\nTotal cuentas creadas: " + cantCuentasCreadas;
    }
}
