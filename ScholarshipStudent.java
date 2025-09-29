public class ScholarshipStudent extends Student{
    //What is the first thing we need to do to make this a child? add extends Student above
    private double scholarshipAmount; //example 15000
    private String scholarshipName;

    public ScholarshipStudent(String name, String major, String email, String phone, double scholarshipAmout, String scholarshipName){

        //use our parent/super for it's attributes
        super(name, major, email, phone);
        this.scholarshipAmount = scholarshipAmout;
        this.scholarshipName = scholarshipName;

    }// ends our constructor

    //creates an overload constructor in case no phone
    public ScholarshipStudent(
            String name,
            String major,
            String email,
            double scholarshipAmount,
            String scholarshipName
    ) {
        super(name, major, email); // call Student's 4-arg constructor
        this.scholarshipAmount = scholarshipAmount;
        this.scholarshipName = scholarshipName;

    } // end constructor ScholarshipStudent(... + phone + ...)

    @Override
    public void displayStudent() {
        System.out.println("Type: Scholarship Student");
        super.displayStudent(); // prints base Student info
        System.out.println("Scholarship Name: " + scholarshipName);
        System.out.println("Scholarship Amount: " + scholarshipAmount);
        System.out.println("----------------------");
    } // end displayStudent (override)

}//ends our ScholarshipStudent class
