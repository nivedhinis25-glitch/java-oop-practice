package constructors;
 
public class StudentFee {
	String name;
	int subjects;
	double feePerSubject;
	boolean isScholarship;
	boolean isHosteller;
	double totalFee;
	
	StudentFee(String name, int subjects){
		this(name,subjects,1000,false,false);
	}
	
	StudentFee(String name, int subjects, double feePerSubject){
		this(name,subjects,feePerSubject,false,false);
	}
	
	StudentFee(String name, int subjects, boolean isScholarship){
		this(name,subjects,1000,isScholarship,false);
		
	}
	
	StudentFee(String name, int subjects, double feePerSubject, boolean isScholarship, boolean isHosteller){
		this.name=name;
		this.subjects=subjects;
		this.feePerSubject =feePerSubject;
		this.isScholarship=isScholarship;
		this.isHosteller=isHosteller;
		
		calculateFee();
	}
		void calculateFee() {
			totalFee= subjects* feePerSubject;
			if(isScholarship) {
				totalFee*= 0.8;
			}
			if(isHosteller) {
				totalFee+=5000;
			}
		}
		
	
	void displayDetails() {
		System.out.println("Name: " + name);
		System.out.println("Subjects: "+ subjects);
		System.out.println("Total Fees: "+ totalFee);
		System.out.println("------------------------");
		}
	
	public static void main(String[] args) {
		StudentFee s1 = new StudentFee("Nivi", 5);
		s1.displayDetails();
		StudentFee s2 = new StudentFee("Naveen", 10, 500);
		s2.displayDetails();
		StudentFee s3 = new StudentFee("Nishu", 2, false);
		s3.displayDetails();
		StudentFee s4 = new StudentFee("Nishi", 2, true);
		s4.displayDetails();
		StudentFee s5 = new StudentFee("Nishwin", 3, 250, false, true);
		s5.displayDetails();
	}
	
}