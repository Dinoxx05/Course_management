package serviceimpl;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.exceptionsHandling.BatchNotFoundException;
import com.exceptionsHandling.CourseNotFoundException;
import com.exceptionsHandling.FacultyNotAvailableException;
import com.exceptionsHandling.StudentNotFoundException;

import models.Batch;
import models.Course;
import models.Faculty;
import models.Student;
import services.Servicescms;

public class ServicecmsImpl implements Servicescms {
	Scanner sc = new Scanner(System.in);
	List<Course> clist = new ArrayList<Course>();
	List<Faculty> flist = new ArrayList<Faculty>();
	List<Batch> blist = new ArrayList<Batch>();
	List<Student> slist = new ArrayList<Student>();

	@Override 
	public void addCourse() {
		System.out.println("Enter how many courses you want to add:-");
		int n = 0;
		try {
			n = sc.nextInt();
		} catch (InputMismatchException e) {
			System.out.println("Please enter a valid number!!");
			sc.nextLine();
			return;
		}

		for (int i = 0; i < n; i++) {
			Course c = new Course();
			System.out.println("Enter cid:-");
			int cid = sc.nextInt();
			c.setCid(cid);
			System.out.println("Enter cname:-");
			sc.nextLine(); // clear buffer
			String cname = sc.nextLine();

			c.setCname(cname);
			clist.add(c);

		}
		System.out.println("courses added succesfully..");

	}

	@Override
	public void DisplayCourse() {
		System.out.println("Course Details:-");
		for (Course c : clist) {
			System.out.println(c);
		}

	}

	@Override
	public void addFaculty() {

		if (clist.isEmpty()) {
			throw new CourseNotFoundException("Cannot add faculty bcoz no course is available.Please add course ");

		}
		System.out.println("Enter how many facutly you want to add:-");
		int n = 0;
		try {
			n = sc.nextInt();
		} catch (InputMismatchException e) {
			System.out.println("Please enter a valid number!!");
			sc.nextLine();
			return;
		}

		for (int i = 0; i < n; i++) {
			Faculty f = new Faculty();
			System.out.println("Enter fid:-");
			int fid = sc.nextInt();
			f.setFid(fid);
			System.out.println("Enter fname:-");
			String fname = sc.next();
			f.setFname(fname);
			System.out.println("Enter the below cid from mentioned course list that will get added to faculty..");
			DisplayCourse();
			int cid = sc.nextInt();
			for (Course course : clist) {
				if (cid == course.getCid()) {
					f.setCourse(course);
					break;
				} else {
					continue;
				}
			}
			flist.add(f);

		}
		System.out.println("faculty added succesfully..");

	}

	@Override
	public void DisplayFaculty() {
		System.out.println("Faculty Details:-");
		for (Faculty f : flist) {
			System.out.println(f);
		}

	}

	@Override
	public void addBatch() {
		if (flist.isEmpty()) {
			throw new FacultyNotAvailableException("Cannot add Batch bcoz no Faculty is available.Please add Faculty ");

		}
		System.out.println("Enter how many Batches you want to add:-");
		int n = 0;

		try {
			n = sc.nextInt();
		} catch (InputMismatchException e) {
			System.out.println("Please enter a valid number!!");
			sc.nextLine();
			return;
		}
		for (int i = 0; i < n; i++) {
			Batch b = new Batch();
			System.out.println("Enter bid:-");
			int bid = sc.nextInt();
			b.setBid(bid);
			System.out.println("Enter bname:-");
			String bname = sc.next();
			b.setBname(bname);
			System.out.println("Enter the fid from below mentioned faculty list that will get added to batch");
			DisplayFaculty();
			int fidIn = sc.nextInt();
			for (Faculty f : flist) {
				if (f.getFid() == fidIn && f != null) {
					b.setFaculty(f);
				}
				blist.add(b);
			}
			System.out.println("Batches added succesfully");

		}
	}

	@Override
	public void DisplayBatch() {
		System.out.println("Batch Details:-");
		for (Batch b : blist) {
			System.out.println(b);
		}

	}

	@Override
	public void addStudent() {
		if (blist.isEmpty()) {
			throw new BatchNotFoundException("Cannot add Student bcoz no batches is available.Please add Batch ");

		}

		System.out.println("Enter how many Students you want to add:-");
		int n = 0;

		try {
			n = sc.nextInt();
		} catch (InputMismatchException e) {
			System.out.println("Please enter a valid number!!");
			sc.nextLine();
			return;
		}
		for (int i = 0; i < n; i++) {
			Student s = new Student();
			System.out.println("Enter sid:-");
			int sid = sc.nextInt();
			s.setSid(sid);
			System.out.println("Enter sname:-");
			String sname = sc.next();
			s.setSname(sname);
			System.out.println("Enter the bid from below mentioned Batch list that will get added to student");
			DisplayBatch();
			int bidIn = sc.nextInt();
			for (Batch b : blist) {
				if (b.getBid() == bidIn && b != null) {
					s.setBatch(b);
				}
				slist.add(s);
			}
			System.out.println("Student added succesfully");
		}

	}

	@Override
	public void DisplayStudent() {
		System.out.println("Student detials:-");
		for (Student s : slist) {
			System.out.println(s);
		}

	}

	@Override
	public void UpdateStudent() {
		if (slist.isEmpty()) {
			throw new StudentNotFoundException(
					"Cannot add update Student details bcoz no Student is available.Please add Student first ");

		}

		System.out.println("Enter the Student id for which you want to update..");
		int sid = 0;

		try {
			sid = sc.nextInt();
		} catch (InputMismatchException e) {
			System.out.println("Please enter a valid number!!");
			sc.nextLine();
			return;
		}
		boolean flag = true;

		while (flag) {
			System.out.println("------update Details--------");
			System.out.println("\n1.Update Student Details");
			System.out.println("\n2.Update Batch Details");
			System.out.println("\n1.Update Faculty Details");
			System.out.println("\n1.Update Course Details");
			System.out.println("\n4.Exit..");
			System.out.println("Enter your choice");
			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				for (Student s : slist) {
					if (s.getSid() == sid && s != null) {
						System.out.println("Enter the name of student to update");
						s.setSname(sc.next());
						System.out.println("Name updated succesfully..");
						break;

					}
				}
				break;

			case 2:
				for (Student s : slist) {
					if (s.getSid() == sid && s != null) {
						System.out.println("Enter the name of batch to update");
						s.getBatch().setBname(sc.next());
						System.out.println("Batch updated succesfully..");
						break;
					}

				}
				break;

			case 3:
				for (Student s : slist) {
					if (s.getSid() == sid && s != null) {
						System.out.println("Enter the name of batch to update");
						s.getBatch().setBname(sc.next());
						System.out.println("Batch updated succesfully..");
						break;
					}

				}
				break;

			case 4:
				for (Student s : slist) {
					if (s.getSid() == sid && s != null) {
						System.out.println("Enter the Course name you want to update");
						s.getBatch().getFaculty().getCourse().setCname(sc.next());
						System.out.println("Course updated succesfully..");
						break;
					}

				}
				break;

			case 5:
				flag = false;
				System.out.println("Exiting from menu...");
				break;

			default:
				System.out.println("You are entering wrong choce!!");
				break;
			}

		}
	}

	@Override
	public void Deletestudent() {
		System.out.println("Enter the Student id you want to remove..");
		int sid = 0;
		try {
			 sid = sc.nextInt();
		} catch (InputMismatchException e) {
			System.out.println("Enter a valid sid!!");
		}
		
		Student delete_student =null;
		
		
		for(Student student:slist) {
			if(student.getSid() == sid) {
				delete_student = student;
				
			}
			
		}
		slist.remove(delete_student);
		System.out.println("Student deleted succesfullyy....");

	}

}
