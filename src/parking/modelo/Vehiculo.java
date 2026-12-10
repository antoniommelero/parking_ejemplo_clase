/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parking.modelo;

/**
 *
 * @author Antonio
 */
public class Vehiculo {
    private String matricula;
    private String propietario;
    private String descripcion;
    private boolean abonado;

    public Vehiculo(String matricula, String propietario, String descripcion, boolean abonado) {
        String mensajeValidarMatricula = matriculaValida(matricula);
        if (!mensajeValidarMatricula.equals("")){
            throw new IllegalArgumentException(mensajeValidarMatricula);
        }
        this.matricula = matricula;
        if (propietario == null || propietario.isEmpty()){
           throw new IllegalArgumentException("Propietario no especificado"); 
        }
        this.propietario = propietario;
        if (descripcion == null || descripcion.isEmpty()){
           throw new IllegalArgumentException("Descripcion de vehiculo no especificada"); 
        }
        this.descripcion = descripcion;
        this.abonado = abonado;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getPropietario() {
        return propietario;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean isAbonado() {
        return abonado;
    }

    @Override
    public String toString() {
        return "Vehiculo{" + "matricula=" + matricula + ", propietario=" + propietario + ", descripcion=" + descripcion + ", abonado=" + (abonado?"Si":"No") + '}';
    }
    
    private static String matriculaValida(String matricula){
        // validacion de matricula
        if (matricula.length() != 7){
            return "Error en longitud de matricula";
        }
        String parteNumerica = matricula.substring(0, 4);
        try{
            int n = Integer.parseInt(parteNumerica);
        } catch (NumberFormatException e){
            return "Los 4 primeros caracteres deben ser números";
        }
        String parteLetras = matricula.substring(4, 7);
        for (char c: parteLetras.toCharArray()){
            if (!Character.isUpperCase(c)){
               return "Tras los cuatro numeros deben ir tres letras mayusculas";
            }
        }
        return ""; // si todo va bien no se devuelve mensaje de error
    }
    
}
