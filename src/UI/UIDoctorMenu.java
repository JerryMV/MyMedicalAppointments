
package UI;

import model.Doctor;
import java.util.ArrayList;
import java.util.Scanner;
import model.AppointmentDoctor;

public class UIDoctorMenu {
    public static ArrayList<Doctor> doctorsAvailableAppointments = new ArrayList<>();
    
public static void showDoctorMenu(){
    int response = 0;
do {
    
    //Mostrar menu
    System.out.println("\n\n");
    System.out.println("Doctor:");
    System.out.println("Bienvenido" + UIMenu.doctorLogged .getName());
    
    System.out.println("1. Agregar cita disponible");
    System.out.println("2. Mis citas programadas");
    System.out.println("0. Cerrar sesión");
    
    //Obtener la opción elegida por el doctor
    Scanner scanner = new Scanner(System.in);
    response = Integer.parseInt(scanner.nextLine());
    
    //Evaluar la opción elegida por el doctor
    switch(response) {
    case 1:
      showAddAvailableAppointmentMenu();
       break;
    case 2:
        showMyAppointments();
       break;
    case 3:
        showBookedAppointments();
        break;
    case 0:
      UIMenu.showMenu();
       break;
        }
    } while(response !=0);
}
    
private static void showMyAppointments (){

    System.out.println("\n Mis citas disponibles:");
    
    if (UIMenu.doctorLogged.getAvailableAppointments().isEmpty()) {
        System.out.println("No tienes citas registradas");
        return;
    }
    
    int i = 1;
    for (Doctor.AvailableAppointment ap : UIMenu.doctorLogged.getAvailableAppointments()) {
        System.out.println(i + ". " + ap.getDate() + " " + ap.getTime());
        i++;
    }
}
private static void showAddAvailableAppointmentMenu(){
    
    System.out.println("Selecciona mes:");
    
    for (int i = 0; i < UIMenu.MONTHS.length; i++) {
        System.out.println((i+1) + ". " + UIMenu.MONTHS[i]);
    }
    
    Scanner scanner = new Scanner (System.in);
    int month = Integer.parseInt(scanner.nextLine());
    
    System.out.println("Fecha (dd/MM/yyyy):");
    String date = scanner.nextLine();
    
    System.out.println("Hora (hh:mm):");
    String time = scanner.nextLine();
    
    UIMenu.doctorLogged.addAvailableAppointment(date, time);
    
    if (!doctorsAvailableAppointments.contains(UIMenu.doctorLogged)){
        doctorsAvailableAppointments.add(UIMenu.doctorLogged);
    }
    
    System.out.println("Cita agregada");
}
private static void showBookedAppointments(){
    
    System.out.println("\n Citas reservadas:");
    
    boolean found = false;
    
    for (AppointmentDoctor ap : UIMenu.appointments) {
        
        if (ap.getDoctor().equals(UIMenu.doctorLogged)){
           
           System.out.println("Paciente: " + ap.getPatient().getName());
           System.out.println("Fecha: " + ap.getDate());
           System.out.println("Hora: " + ap.getTime());
           System.out.println("---------------------");
            
            found = true;
        }
    }
    
    if(!found) {
        System.out.println("No tienes citas reservadas");
    }
}
}