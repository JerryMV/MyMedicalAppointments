
package UI;

import java.util.ArrayList;
import java.util.Scanner;
import model.Doctor;
import model.Patient;
import model.AppointmentDoctor;

public class UIMenu {
    
    public static final String[] MONTHS = {"Enero","Febrero","Marzo","Abril","Mayo","Junio","Julio",
        "Agosto","Octubre","Noviembre","Diciembre"};
    
    public static Doctor doctorLogged;
    public static Patient patientLogged;
    
    //Métodos
    //Mostrar menu
    
    public static ArrayList<AppointmentDoctor> appointments = new ArrayList<>();
    
    public static void showMenu() {
        System.out.println ("Bienvenido a My Appointments");
        System.out.println ("Selecciona la opción deseada");

        int response = 0;
        do{
            System.out.println("1. Doctor");
            System.out.println("2. Patient");
            System.out.println("0. Salir");
            Scanner sc = new Scanner (System.in); 
            response = Integer.parseInt(sc.nextLine());
    
                switch (response) {
                    case 1: {
                        System.out.println ("Doctor");
                        authUser(1);
                        response = 0;
                }
                    case 2: {
                        authUser(2);
                        response = 0;
                }
                    case 0: 
                        System. out.println("Gracias por la visita");
                    default: 
                        System.out.println ("Por favor seleccione una opción correcta");
                }
    } while (response !=0);
}

    public static void showPatientMenu() {
        int response = 0;
        do{
        System.out.println("\n\n");
        System.out.println("model. Patient");
        System.out.println("1. Reservar una cita");
        System.out.println("Mis citas");
        System.out.println ("Regresar");
        
        Scanner sc = new Scanner (System.in); 
       response = Integer.parseInt(sc.nextLine());
    
        switch (response) {
                    case 1: {
                        System.out.println("Reservar una cita");
                        for (int i = 0; i < 3; i++){
                            System.out.println(i + ". "+ MONTHS[i]);
                        }
                }
                        
                    case 2:  {
                        System.out.println("Mis citas");
                    }
                    case 0:  {
                        showMenu();
                    }
                }
    } while (response !=0);
}
    private static void authUser(int userType){
        
        /*
        userType = 1 --> Doctor
        userType = 2 --> Patient
        */
        
        ArrayList<Doctor> doctors = new ArrayList<>();
        doctors.add(new Doctor("Julian Romero", "julian@santaclara.com"));
        doctors.add(new Doctor("Karen Sosa", "karen@santaclara.com"));
        doctors.add(new Doctor("Rocio Gomez", "rocio@santaclara.com"));
        
        ArrayList<Patient> patients = new ArrayList<>();
        patients.add(new Patient("Andres Lopez", "andres@hotmail.com"));
        patients.add(new Patient("Manuela Ortiz", "manuela@hotmail.com"));
        patients.add(new Patient("Roberto Ortega", "roberto@hotmail.com"));
        
         boolean isEmailCorrect= false;
         do{
             
             System.out.println("Insertar tu Email:[user@hotmail.com]");
             Scanner scanner = new Scanner(System.in);
            String email = scanner.nextLine();
            
            if(userType == 1){
                for(Doctor doctor: doctors) {
                    if(doctor.getEmail().equals(email)){
                        isEmailCorrect = true;
                        
                        //OBtener el usuario logueado
                        doctorLogged = doctor;
                        
                        //Mostrar menú del Doctor
                        UIDoctorMenu.showDoctorMenu();
                    }
                }
            } else if(userType == 2) {
                for(Patient patient: patients) {
                    if(patient.getEmail().equals(email)){
                        isEmailCorrect = true;
                        
                        //Obtener el usuario logueado
                        patientLogged = patient;
                        
                        //Motrar el menú del Paciente
                        UIPatientMenu.showPatientMenu();
                    }
                }
            }   
         } while(!isEmailCorrect);
    }
}
