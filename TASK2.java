import java.util.*;
class Student
{
	
	private int ID;
	private String Name;
	private int Marks;
	public Student(int ID,String Name,int Marks)
	{
		this.ID=ID;
		this.Name=Name;
		this.Marks=Marks;
	}
	public String toString()
	{
			return "ID: "+ID+", NAME: "+Name+", MARKS:"+Marks;
	}
	public int getID()
	{
		return ID;
	}
	public String getName()
	{
		return Name;
	}
	public int getMarks()
	{
		return Marks;
	}
	public void setID(int ID)
	{
		this.ID=ID;
	}
	public void setName(String Name)
	{
		this.Name=Name;
	}
	public void setMarks(int Marks)
	{
		this.Marks=Marks;
	}
}
class StudentManageMentSystem
{
	private static List<Student> students=new ArrayList<>();
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args)
	{
		
	    	while(true)
		{
		  System.out.println("Student ManageMent System Operations");
		  System.out.println("1. Add Student");
	          System.out.println("2. View Students");
	          System.out.println("3. Update Student");
	          System.out.println("4. Delete Student");
	          System.out.println("5. Exit");
	          System.out.print("Enter choice: ");
	          int n=sc.nextInt();
	          switch(n)
	          {
	          	case 1:
	          	{
	          		addStudents();
	          		break;
	          	}
	          	case 2:
	          	{
	          		viewStudents();
	          		break;
	          	}
	          	case 3:
	          	{
	          		updateStudents();
	          		break;
	          	}
	          	case 4:
	          	{
	          		removeStudents();
	          		break;
	          	}
	          	case 5:
	          	{
	          		System.exit(0);
	          	}
	          	default:
	          	{
	          		System.out.println("INVALID CHOICE");
	          	}
	          }
	    }
	}
	private static void addStudents()
	{
		System.out.print("Enter Student ID:");
		int id=sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Student Name:");
		String name=sc.nextLine();
		System.out.print("Enter Student Marks:");
		int marks=sc.nextInt();
		students.add(new Student(id,name,marks));
		System.out.println("Student Details Added Succesfully!!!");
	}
	private static void viewStudents()
	{
		if(students.isEmpty())
		{
			System.out.println("NO Student Records In The List Because List Empty ");
		}
		else
		{
			for(Student s:students)
			{
				System.out.println(s);
			}
		}
	}
	private static void updateStudents()
	{
		System.out.print("Enter ID Of Student To Update:");
		int id=sc.nextInt();
		int found=0;
		for(Student s:students)
		{
			if(s.getID()==id)
			{
				found++;
				sc.nextLine();
				System.out.print("Enter Student Name:");
				String name=sc.nextLine();
				System.out.print("Enter Student Marks:");
				int marks=sc.nextInt();
				s.setName(name);
				s.setMarks(marks);
				return;
			}
		}
		if(found==0)
		{
			System.out.println("No Student Is Found With That ID");
		}
	}
	private static void removeStudents()
	{
	    System.out.print("Enter Student ID To Delete:");
	    int id=sc.nextInt();
	    int remove=0;
	    Iterator<Student> itr = students.iterator();
	    while (itr.hasNext())
	    {
	    	Student s = itr.next();
	    	if (s.getID() == id)
	    	{
	    		itr.remove();
	    		remove++;
	    		System.out.println("Student deleted successfully!");
	    		break;
	    	}
	    }
	    if(remove==0)
    	    {
    		System.out.println("No Student is Found With That ID");
    	    }
	}
}

