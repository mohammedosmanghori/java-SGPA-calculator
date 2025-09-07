import java.util.*;

public class Miniproject {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        int totalweighedpoints = 0;
        int totalcredits=0;
        System.out.print("Enter the number of subjects : ");
        int n = sc.nextInt();sc.nextLine();
        for(i=1;i<=n;i++){
            System.out.print("Enter Subject " + i + " name  : ");
            String name = sc.nextLine();
            System.out.print("Enter credits of " + name + " : ");
            int credits = sc.nextInt();sc.nextLine();
            System.out.print("Enter the marks of " + name + " : ");
            int marks = sc.nextInt();sc.nextLine();
            int GradePoint=0;
            if (marks>=90) GradePoint=10;
              else if (marks<90 && marks>80) GradePoint=9;
             else if (marks<80 && marks>=70) GradePoint=8;
             else if (marks<70 && marks>=60 ) GradePoint=7;
             else if (marks<60 && marks>=50) GradePoint=6;
             else if (marks<50 && marks>=45) GradePoint=5;
             else if (marks<45 && marks>=40) GradePoint=4;
             else GradePoint=0;
            totalweighedpoints+=credits*GradePoint;
            totalcredits+=credits;

            
        }
        double SGPA=(double)totalweighedpoints/totalcredits;
        System.out.println("SGPA Is = " + SGPA);
        double Percentage=(SGPA-0.75)*10;
        System.out.println("Percentage Is = " + Percentage);
    
        
    

        
    }
}
