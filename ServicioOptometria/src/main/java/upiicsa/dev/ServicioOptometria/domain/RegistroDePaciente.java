package upiicsa.dev.ServicioOptometria.domain;

import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.Date;

//Clase POJO
@Setter
@Getter
public class RegistroDePaciente {
    //Atributos

    //Getter and Setter
    private int ID_Sujeto;

    private String Nombre;

    private String Apellido_Paterno;

    private String Apellido_Materno;

    private String CURP;

    private Date Fecha_Nacimiento;

    private char Genero;

    private int ID_Estatus;

    private String Creado_Por;

    private Timestamp Fecha_Creacion;

    private String Modificado_Por;

    private  Timestamp Fecha_Modificacion;


    //Constructor
    public RegistroDePaciente(int ID_Sujeto, String nombre, String apellido_Paterno, String apellido_Materno, String CURP, Date fecha_Nacimiento, char genero, int ID_Estatus, String creado_Por, Timestamp fecha_Creacion, String modificado_Por, Timestamp fecha_Modificacion) {
        this.ID_Sujeto = ID_Sujeto;
        Nombre = nombre;
        Apellido_Paterno = apellido_Paterno;
        Apellido_Materno = apellido_Materno;
        this.CURP = CURP;
        Fecha_Nacimiento = fecha_Nacimiento;
        Genero = genero;
        this.ID_Estatus = ID_Estatus;
        Creado_Por = creado_Por;
        Fecha_Creacion = fecha_Creacion;
        Modificado_Por = modificado_Por;
        Fecha_Modificacion = fecha_Modificacion;
    }


}

