/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopagina.pkg517;

/**
 *
 * @author TOMAS
 */
public class Empleado {

    private String nombre;
    private String apellidos;
    private double salarioDía;
    private double otrosIngresos;
    private double pagosSalud;
    private double aportePensiones;
    private int díasTrabajados;
    private TipoCargo cargo;
    private TipoGenero género;

    public Empleado(String nombre, String apellidos, TipoCargo cargo,
            TipoGenero género, double salarioDía, int díasTrabajados,
            double otrosIngresos, double pagosSalud,
            double aportePensiones) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cargo = cargo;
        this.género = género;
        this.salarioDía = salarioDía;
        this.díasTrabajados = díasTrabajados;
        this.otrosIngresos = otrosIngresos;
        this.pagosSalud = pagosSalud;
        this.aportePensiones = aportePensiones;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public TipoCargo getCargo() {
        return cargo;
    }

    public TipoGenero getGénero() {
        return género;
    }

    public double getSalarioDía() {
        return salarioDía;
    }

    public int getDíasTrabajados() {
        return díasTrabajados;
    }

    public double getOtrosIngresos() {
        return otrosIngresos;
    }

    public double getAportePensiones() {
        return aportePensiones;
    }

    public double calcularNómina() {
        return ((salarioDía * díasTrabajados) + otrosIngresos
                - pagosSalud - aportePensiones);
    }

    public double getPagosSalud() {
        return pagosSalud;
    }
}
