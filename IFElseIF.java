class IFElseIF
{

    public static void main(String[] args) {

        int marks = 68;

        if (marks >= 90) {
            System.out.println("Grade A - Excellent");
        } 
        else if (marks >= 75) {
            System.out.println("Grade B - Very Good");
        } 
        else if (marks >= 60) {
            System.out.println("Grade C - Good");
        } 
        else if (marks >= 50) {
            System.out.println("Grade D - Pass");
        } 
        else if (marks >= 35) {
            System.out.println("Just Pass");
        } 
        else {
            System.out.println("Fail");
        }

    }
}
