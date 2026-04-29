package Practise;

public class Patient {
	int id;
	int roomNum;
	String patientName;
	
	public Patient(int id,int roomNum,String patientName) {
	this.id=id;//this is Keyword this refers to constructor object or variable 
	this.roomNum=roomNum;
	this.patientName=patientName;
	
	}
	public void display () {
		System.out.println("patient id is:"+id);
		System.out.println("patient roomNum is:"+roomNum);
		System.out.println("patient name is:"+patientName);
		
	}

}
