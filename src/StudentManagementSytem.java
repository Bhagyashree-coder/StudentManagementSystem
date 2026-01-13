import java.lang.*;
import java.util.Scanner;

class StudentManagementSytem
{


    public static void main(String ar[])
    {

        int input;
        do {
            System.out.println("1 : Insert in Students");
            System.out.println("2 : Update in Stuents");
            System.out.println("3 : Delete in Students");
            System.out.println("4 : Select in Students");
            System.out.println("5 : Insert in Course");
            System.out.println("6 : Update in Course");
            System.out.println("7 : Delete in Course");
            System.out.println("8 : Select in Curse");
            System.out.println("9 : View Students with Course Details.");
            System.out.println("10 : Exit");


            Scanner scan = new Scanner(System.in);

            System.out.println("Enter operation : ");
            input = scan.nextInt();

            Students obj = new Students();
            Courses obj1 = new Courses();



            switch (input) {
                case 1:
                    System.out.println("Enter student_id : ");
                     obj.id= scan.nextInt();

                    System.out.println("Enter student name : ");
                    obj.name = scan.next();

                    System.out.println("Enter student's email : ");
                    obj.email = scan.next();

                   System.out.println("Enter student's  phonr : ");
                   obj.phone = scan.nextLong();


                    System.out.println("Enter student's  age : ");
                    obj.age = scan.nextInt();



                    System.out.println("Enter course id for students table : ");
                    obj.course_id = scan.nextInt();



                    StudentDAO.insertData(obj.id, obj.name, obj.email, obj.phone,obj.age,obj.course_id);
                    break;

                case 2:

                    System.out.println("Enter student id for Updation : ");
                     obj.id = scan.nextInt();

                    System.out.println("Enter student's age for Updation : ");
                    obj.age = scan.nextInt();

                    StudentDAO.updateData(obj.id, obj.age);
                    break;

                case 3:

                    System.out.println("Enter student id for Deletion : ");
                    obj.id = scan.nextInt();

                    StudentDAO.deleteData(obj.id);
                    break;

                case 4:

                    System.out.println("Enter student id for Selection : ");
                    obj.id = scan.nextInt();

                    StudentDAO.selectData(obj.id);
                    break;

                case 5:
                    System.out.println("Enter courseId : ");
                    obj1.id = scan.nextInt();

                    System.out.println("Enter  course name : ");
                    obj1.name = scan.next();


                    System.out.println("Enter course duration : ");
                    obj1.duration = scan.nextInt();


                    CourseDAO.insertDataintoCourse(obj1.id,obj1.name,obj1.duration);
                    break;

                case 6:

                    System.out.println("Enter course id for Updation : ");
                     obj1.id = scan.nextInt();

                    System.out.println("Enter course duration for Updation : ");
                    obj1.duration = scan.nextInt();

                    CourseDAO.updateDatainCourse(obj1.id, obj1.duration);
                    break;



                case 7:

                    System.out.println("Enter course id for Deletion : ");
                    obj1.id = scan.nextInt();

                    CourseDAO.deleteDatafromCourse(obj1.id);
                    break;


                case 8:

                    System.out.println("Enter course id for Selection : ");
                    obj1.id = scan.nextInt();

                    CourseDAO.selectDatafromCourse(obj1.id);
                    break;



                case 9:

                    System.out.println("Students with Courses information :");
                    JOINQueries.selectDatafromStudentsCourses();
                    break;



                    default:
                    System.out.println("No operation selected to perform.");

            }
        } while (input != 10);
    }
}






