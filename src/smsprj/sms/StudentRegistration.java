package smsprj.sms;

import java.util.*;

public class StudentRegistration {

	static private HashMap<Integer, Student> sms = new HashMap<Integer, Student>();

	void addStudent()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student Details:");
		System.out.println("Enter Student Id:");
		int id=sc.nextInt();
		System.out.println("Enter Student Name:");
		String name=sc.next();
		System.out.println("Enter Student usn:");
		String usn=sc.next();
		System.out.println("Enter Student Sem:");
		String sem=sc.next();
		System.out.println("Enter Student email:");
		String email=sc.next();
		System.out.println("Enter Student contact:");
		long contact=sc.nextLong();
		System.out.println("Enter Department Details:");
		int deId=sc.nextInt();
		System.out.println("Enter Department Name:");
		String deptName=sc.next();
		Dept dpt = new Dept(deId, deptName);
		Student std = new Student(id, name, usn, deId, email, contact, dpt);
		if(!sms.containsKey(id))
			sms.put(id, std);
		else
			System.out.println("Student Already registered");
	}
	void removeStudent(int stdId) 
	{
		if(sms.containsKey(stdId))
		{
			sms.remove(stdId);

		}
		else
			System.out.println("Student doesn't exist");
	}
	Student searchStd(int stdId)
	{
		return sms.get(stdId); 
	}
	void printStd()
	{
		System.out.println(sms);
	}
	List<Student> seachBydept(String deptName)
	{
		List<Student> ls = new ArrayList<Student>();
		for(Student std:sms.values())
		{
			if(std.getStdDept().getDeptName().equalsIgnoreCase(deptName))
			ls.add(std);
		}
		return ls;
	}
	public static void main(String[] args) {
		StudentRegistration s=new StudentRegistration();
		Scanner in=new Scanner(System.in);
		while(true)
		{
			System.out.println("\n1 Add Student");
			System.out.println("\n2 Remove Student");
			System.out.println("\n3 Search Student by Id");
			System.out.println("\n4 Print Student");
			System.out.println("\n5 Search by Dept");
			System.out.println("\n6 Exit");
			System.out.println("Enter Your Choice");
			int ch=in.nextInt();
			in.nextLine();
			switch(ch)
			{
			case 1:
			{
				s.addStudent();
				break;
			}

			case 2:
			{
				System.out.println("enter the Student id: ");
				int id=in.nextInt();
				s.removeStudent(id);
				break;
			}
			
			case 3:
			{
				System.out.println("Enter the Student ID");
				int id=in.nextInt();
				Student std= s.searchStd(id);
				if(std!=null)
				{
					System.out.println(std);
				}
				else
					System.out.println("No student found");
				break;
			}
			
			case 4:
			{
				s.printStd();
				break;

			}
			case 5:
			{
				System.out.println("Enter the Student Dept");
				String deptId=in.nextLine();
				List<Student> std=s.seachBydept(deptId);
				if(std!=null)
				{
					for(Student s1:std)
					{
						System.out.println(s1);
					}
				}
				break;
			}
			
			case 6:
			{
				System.out.println("You have Exited");
				System.exit(0);
			}
			default:
			{
				System.out.println("invalid choice try again!");
			}
			}
		}
	}

}
