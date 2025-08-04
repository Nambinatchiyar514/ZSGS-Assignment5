import java.util.Scanner;
//assignment 5
/*1. Design a Java program to maintain hospital medical records.
Create a base class named MedicalRecord that includes common attributes:
--- recordId, patientName, dateOfVisit, and diagnosis.
--- inputRecordDetails() – to input common record information.
--- override displayRecord() – to display the common record details.
Create a subclass InPatientRecord that extends MedicalRecord and adds:
--- roomNumber, numberOfDaysAdmitted, roomCharges.
--- calculateTotalCharges() – to compute and return total inpatient cost.
--- displayRecord() – to include all details, including total charges.
Create another subclass OutPatientRecord that extends MedicalRecord and adds:
--- doctorName, consultationFee.
--- override displayRecord() – to include all outpatient-specific details.
Include all the necessary classes if it's needed.*/



class MedicalRecord {
    protected int recordId;
    protected String patientName;
    protected String dateOfVisit;
    protected String diagnosis;

    public void inputRecordDetails(Scanner sc) {
        System.out.print("Enter Record ID: ");
        recordId = sc.nextInt();
        sc.nextLine();  
        System.out.print("Enter Patient Name: ");
        patientName = sc.nextLine();
        System.out.print("Enter Date of Visit (dd-mm-yyyy): ");
        dateOfVisit = sc.nextLine();
        System.out.print("Enter Diagnosis: ");
        diagnosis = sc.nextLine();
    }

    public void displayRecord() {
        System.out.println("Record ID: " + recordId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Date of Visit: " + dateOfVisit);
        System.out.println("Diagnosis: " + diagnosis);
    }
}


class InPatientRecord extends MedicalRecord {
    private int roomNumber;
    private int numberOfDaysAdmitted;
    private double roomCharges;

    public void inputInPatientDetails(Scanner sc) {
        inputRecordDetails(sc);
        System.out.print("Enter Room Number: ");
        roomNumber = sc.nextInt();
        System.out.print("Enter Number of Days Admitted: ");
        numberOfDaysAdmitted = sc.nextInt();
        System.out.print("Enter Daily Room Charges: ");
        roomCharges = sc.nextDouble();
    }

    public double calculateTotalCharges() {
        return numberOfDaysAdmitted * roomCharges;
    }

    @Override
    public void displayRecord() {
        super.displayRecord();
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Days Admitted: " + numberOfDaysAdmitted);
        System.out.println("Room Charges per Day: " + roomCharges);
        System.out.println("Total Charges: " + calculateTotalCharges());
    }
}


class OutPatientRecord extends MedicalRecord {
    private String doctorName;
    private double consultationFee;

    public void inputOutPatientDetails(Scanner sc) {
        inputRecordDetails(sc);
        sc.nextLine();  
        System.out.print("Enter Doctor Name: ");
        doctorName = sc.nextLine();
        System.out.print("Enter Consultation Fee: ");
        consultationFee = sc.nextDouble();
    }

    @Override
    public void displayRecord() {
        super.displayRecord();
        System.out.println("Consulting Doctor: " + doctorName);
        System.out.println("Consultation Fee: " + consultationFee);
    }
}


 class HospitalRecordSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Add In-Patient Record");
        System.out.println("2. Add Out-Patient Record");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            InPatientRecord ipr = new InPatientRecord();
            ipr.inputInPatientDetails(sc);
            System.out.println("\n----- In-Patient Record -----");
            ipr.displayRecord();
        } else if (choice == 2) {
            OutPatientRecord opr = new OutPatientRecord();
            opr.inputOutPatientDetails(sc);
            System.out.println("\n----- Out-Patient Record -----");
            opr.displayRecord();
        } else {
            System.out.println("Invalid choice.");
        }

        sc.close();
    }
}
//2. Can we override private method, constructor, static method, final method? Illustrate with an example.
 
 class Parent {
    private void privateMethod(){
		System.out.println("parent : privateMethod()");
	}
	public final void finalMethod(){
		System.out.println("parent : finalMethod()");
	}
	public static void staticMethod(){
		System.out.println("parent:staticMethod()");
	}
	public Parent(){
		System.out.println("parent constructor");
	}
	public void normalMethod() {
		System.out.println("parent : normalMethod()");
	}
 }
 class Child extends Parent{
	private void privateMethod(){
		System.out.println("Child :privateMethod()");
	}
	public static void staticMethod(){
		System.out.println("Child : staticMethod()");
	}
	public Child(){
		System.out.println("Child : constructor");
	}
	//@Override
	public void normalMethod(){
		System.out.println("Child: normalMethod()");
	}
 }
 class Methods{
	public static void main(String[] args){
		Parent p = new Child();
		p.normalMethod();
		p.finalMethod();
		p.staticMethod();
		
		Child.staticMethod();
	}
 }
 /*3. Create a Java application to manage employees in a company. Define a base class Employee with a method
calculateSalary(). Then create two subclasses FullTimeEmployee, PartTimeEmployee and ContractEmployee that
override calculateSalary() method based on their working type.*/

abstract class Employee {
	protected String name;
	protected int id ;
	
	public void inputDetails(Scanner sc){
		System.out.println("Enter Employee Id : ");
		id = sc.nextInt();
		sc.nextLine();
		System.out.println(" Enter Employee Name : ");
		name = sc.nextLine();
	}
	public abstract double calculateSalary();
	public void displayDetails(){
	    System.out.println("Employee ID : " + id );
		System.out.println(" Employee Name : " + name);
	}
}
class FullTimeEmployee extends Employee{
	private double basicSalary,hra,da;
	public void inputFullTimeDetails(Scanner sc){
		inputDetails(sc);
		System.out.print("enter basic salary: ");
		basicSalary = sc.nextDouble();
		System.out.print("enter HRA: ");
		hra = sc.nextDouble();
		System.out.print("enter DA:");
		da = sc.nextDouble();
	}
	//@override
	public double calculateSalary(){
		return basicSalary + hra + da;
	}
	public void displayDetails(){
		super.displayDetails();
		System.out.println(" full-time salary: " + calculateSalary());
	}
}
class PartTimeEmployee extends Employee{
	private int hoursWorked;
	private double ratePerHour;
public void inputPartTimeDetails(Scanner sc ){
	inputDetails(sc);
	System.out.print("enter Hours worked : ");
	hoursWorked = sc.nextInt();
	System.out.print("Enter rate per hour: ");
	ratePerHour = sc.nextDouble();
	}
	//@override
	public double calculateSalary(){
		return hoursWorked * ratePerHour;
	}
	//@override
	public void displayDetails(){
		super.displayDetails();
		System.out.println("part-time salary: " + calculateSalary());
	}
}
class ContractEmployee extends Employee{
	private double fixtedPayment;
	public void inputContractDetail(Scanner sc){
		inputDetails(sc);
		System.out.println("enter fixted payment: ");
		fixtedPayment = sc.nextDouble();
	}
	//@override
	public double calculateSalary(){
		return fixtedPayment;
	}
	//@override
	public void displayDetails(){
		super.displayDetails();
		System.out.println("contract salary: " + calculateSalary());
	}
}
class EmployeeManagement {
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		 System.out.println("1.full-time employees");
		 System.out.println("2.part-time employees");
		 System.out.println("3.contract employees");
		 System.out.print("choose employee type :");
		 int choice = sc.nextInt();
		switch (choice){
			case 1:
			FullTimeEmployee fte = new FullTimeEmployee();
			fte.inputFullTimeDetails(sc);
			System.out.println("/n---Employee Detail ---");
			fte.displayDetails();
			break;
		    case 2:
		    PartTimeEmployee pte = new PartTimeEmployee();
			pte.inputPartTimeDetails(sc);
			System.out.println("\n ---Employee Details ---");
			pte.displayDetails();
			break;
		    case 3:
		    ContractEmployee ce = new ContractEmployee();
			ce.inputContractDetail(sc);
			System.out.println("\n--- employee details ---");
			ce.displayDetails();
			break;
		default:
		  System.out.println("invaild choice.");
		}
	 sc.close();
	}
}

/*4. Design a Java Ticket Booking System using polymorphism where Bus, Train, and Flight tickets share a common
method but implement booking differently.*/

abstract class Ticket{
	protected String passengerName;
	public Ticket(String passengerName){
		this.passengerName = passengerName;
	}
	public abstract void bookTicket();
  }
  class Bus extends Ticket{
	  public Bus(String passengerName){
		   super(passengerName);
	  }
	//@override
	public void bookTicket(){
		System.out.println("booking bus ticket for: "+ passengerName);
		System.out.println("seat confirmed in Ac bus.boarding point: central bus stand.");
	}
}
  class Train extends Ticket {
	public Train(String passengerName){
		super(passengerName);
	}
	//@override
	public void bookTicket(){
		System.out.println("Booking train ticket for : " + passengerName);
		System.out.println("seat confirmed in sleeper class.coach: s4.platform: .");
	}
}
  class Flight extends Ticket {
	public Flight(String passengerName){
		super(passengerName);
	}
	//@override
	public void bookTicket(){
		System.out.println("booking flight ticket for: " + passengerName);
		System.out.println("seat confirmed in economy class.gate no : 12.terminal: T3.");
	}
 }
 class TicketBookingSystem {
    public static void main(String[] args) {
        
        Ticket t;

        t = new Bus("nandhini");
        t.bookTicket();

        System.out.println();

 
        t = new Train("laks");
        t.bookTicket();

        System.out.println();

     
        t = new Flight("laks");
        t.bookTicket();
    }
}
 
	
