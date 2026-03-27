
package model;


public class Patient extends User {
    
    //Atributos
    
    private String birthday;
    private double weight;
    private double height;
    private String blood;
    
    
    //Constructor
    public Patient(String name, String email) {
        super(name, email);
    }
    
    //Getters y Setters
    public String getWeight () {
    
    return this.weight + "Kg";
        
}

    public void setWeight(double weight) {
        this.weight = weight;
    }
    public String getHeight () {
    
    return this.height + "Mts";
        
}

    public void setHeight(double height) {
        this.height = height;
    }  
    public String getBirthday () {
    
    return birthday;
        
}

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }  
    public String getBlood() {
    
    return blood;
        
}

    public void setBlood(String blood) {
        this.blood = blood;
}
    //Sobreescritura de métodos
    @Override
    public String toString(){
        
        return super.toString() +
                "Age=" + birthday + '\'' +
                ", weight=" + getWeight() + '\'' +
                ", height=" + getHeight() + '\'' +
                ", blood=" + blood + '\'' +
                ")";
    }
    
    public void showDataUUser(){
        
        System.out.println("Paciente: " + getName());
        System.out.println("Historial completo desde nacimiento");
    }

    @Override
    public void showDataUser() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
