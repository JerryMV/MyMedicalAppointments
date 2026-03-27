
package model;


public class Nurse extends User {
    
    //Atributos
    private String speciality;
    
    //Constructor
    public Nurse(String name, String email){
        super(name, email);
}
    
//Getter y Setters
public String getSpeciality(){
    return speciality;
}

public void setSpeciality(String speciality) {
    this.speciality = speciality;
}

    @Override
    public void showDataUser(){
        
        System.out.println("Empleados del Hospital Santa Clara");
        System.out.println("Departamento: Pediatria, ONcologia");
        System.out.println("Historial completo desde nacimiento");
    }

}
