package UI;

import model.Doctor;

import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import model.AppointmentDoctor;

public class UIPatientMenu {
    
    public static void showPatientMenu(){
        
        int response = 0;
        
do {
    System.out.println("\n Paciente:");
    System.out.println("Bienvenido" + UIMenu.patientLogged.getName());
    
    System.out.println("1. Reservar una cita");
    System.out.println("2. Mis citas");
    System.out.println("0. Cerrar sesión");
    
    //Obtener la opción elegida por el paciente
    Scanner scanner = new Scanner(System.in);
    response = Integer.parseInt(scanner.nextLine());
    
    //Evaluar la opción elegida por el doctor
    switch(response) {
    case 1:
        showBookAppointmentMenu();
       break;
    case 2:
       break;
    case 0:
      UIMenu.showMenu();
       break;
    }
} while(response !=0);
    }
    
    private static void showBookAppointmentMenu(){
    
    Map<Integer, Doctor> doctors = new TreeMap<>();
    int index = 1;
    
    for (Doctor doctor : UIDoctorMenu.doctorsAvailableAppointments) {
        for (Doctor.AvailableAppointment ap : doctor.getAvailableAppointments()) {
            
            System.out.println(index + ". " + doctor.getName() + " - " + ap.getDate() + " " + ap.getTime());
            doctors.put(index, doctor);
            index++;
        }
    }
    
    if (doctors.isEmpty()){
        System.out.println("No hay citas disponibles");
        return;
    }
    
    Scanner scanner = new Scanner(System.in);
    int option = Integer.parseInt(scanner.nextLine());
    
    Doctor doctor = doctors.get(option);
    
    AppointmentDoctor appointment = new AppointmentDoctor();
    appointment.setDoctor(doctor);
    appointment.setPatient(UIMenu.patientLogged);
    
    UIMenu.appointments.add(appointment);
    System.out.println("Cita reservada con: " + doctor.getName());
    } 
}
