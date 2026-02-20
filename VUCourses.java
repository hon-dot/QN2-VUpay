import java.util.Scanner;

public class VUCourses {
    
    // Variable declarations for module codes
    static String codeBSF = "BSF";
    static String codeBIT = "BIT";
    static String codeBCS = "BCS";
    static String codeBCE = "BCE";
    
    // Variable declarations for module names
    static String nameBSF = "BSc. Software Engineering";
    static String nameBIT = "BSc. Information Technology";
    static String nameBCS = "BSc. Computer Science";
    static String nameBCE = "BSc. Computer Engineering";
    
    // Variable declarations for tuition fees
    static int tuitionBSF = 900000;
    static int tuitionBIT = 750000;
    static int tuitionBCS = 800000;
    static int tuitionBCE = 950000;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter Module Code: ");
        String moduleCode = input.nextLine().toUpperCase();

        if (moduleCode.equals(codeBSF)) {
            System.out.println("Module: " + nameBSF);
            System.out.println("Module Code: " + codeBSF);
            System.out.println("Tuition: UGX " + tuitionBSF);
        }
        else if (moduleCode.equals(codeBIT)) {
            System.out.println("Module: " + nameBIT);
            System.out.println("Module Code: " + codeBIT);
            System.out.println("Tuition: UGX " + tuitionBIT);
        }
        else if (moduleCode.equals(codeBCS)) {
            System.out.println("Module: " + nameBCS);
            System.out.println("Module Code: " + codeBCS);
            System.out.println("Tuition: UGX " + tuitionBCS);
        }
        else if (moduleCode.equals(codeBCE)) {
            System.out.println("Module: " + nameBCE);
            System.out.println("Module Code: " + codeBCE);
            System.out.println("Tuition: UGX " + tuitionBCE);
        }
        else {
            System.out.println("Wrong Module Code details");
        }

        input.close();
    }
}
