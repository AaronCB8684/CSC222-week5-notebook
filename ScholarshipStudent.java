public class ScholarshipStudent extends Student{
    //What is the first thing we need to do to make this a child? add extends Student above
    private double scholarshipAmout; //example 15000
    private String scholarshipName;

    public ScholarshipStudent(String name, String major, String email, String phone, double scholarshipAmout, String scholarshipName){

        //use our parent/super for it's attributes
        super(name, major, email, phone);
        this.scholarshipAmout = scholarshipAmout;
        this.scholarshipName = scholarshipName;

    }// ends our constructor



}//ends our ScholarshipStudent class
