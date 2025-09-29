// WorkStudyStudent.java
// ---------------------------------------------------------------------
// ROLE: Child/subclass of Student for students who are also employees.
// TOPICS: Inheritance with "extends", calling parent constructor with
//         "super(...)", and overriding a method to add more details.
// ---------------------------------------------------------------------

public class WorkStudyStudent extends Student {

    // Extra HR-related fields unique to WorkStudyStudent
    private String hireDate;    // e.g., "2025-02-01"
    private String supervisor;  // e.g., "Dr. Carter"
    private double payRate;     // hourly rate, e.g., 12.50

    // -----------------------------------------------------------------
    // Full constructor: includes all Student fields + WorkStudy fields.
    // "super(...)" calls a constructor in the parent (Student) so the
    // parent part of the object is properly initialized.
    // -----------------------------------------------------------------
    public WorkStudyStudent(
            String name,
            String major,
            String email,
            String phone,
            String hireDate,
            String supervisor,
            double payRate
    ) {
        super(name, major, email, phone); // call Student's 4-arg constructor
        this.hireDate = hireDate;
        this.supervisor = supervisor;
        this.payRate = payRate;
    } // end constructor WorkStudyStudent(... + phone + ...)

    // -----------------------------------------------------------------
    // Overloaded constructor: no phone provided.
    // We chain to Student's 3-arg constructor via "super(...)"
    // and still set the WorkStudy-specific fields here.
    // -----------------------------------------------------------------
    public WorkStudyStudent(
            String name,
            String major,
            String email,
            String hireDate,
            String supervisor,
            double payRate
    ) {
        super(name, major, email); // defaults phone to "N/A"
        this.hireDate = hireDate;
        this.supervisor = supervisor;
        this.payRate = payRate;
    } // end constructor WorkStudyStudent(... without phone ...)

    // ---------------------------
    // Getters (accessors)
    // ---------------------------
    public String getHireDate() {
        return hireDate;
    } // end getHireDate

    public String getSupervisor() {
        return supervisor;
    } // end getSupervisor

    public double getPayRate() {
        return payRate;
    } // end getPayRate

    // ---------------------------
    // Setters (mutators)
    // ---------------------------
    public void setHireDate(String hireDate) {
        this.hireDate = hireDate;
    } // end setHireDate

    public void setSupervisor(String supervisor) {
        this.supervisor = supervisor;
    } // end setSupervisor

    public void setPayRate(double payRate) {
        this.payRate = payRate;
    } // end setPayRate

    // -----------------------------------------------------------------
    // OVERRIDE: We still want the base Student details, so we call
    // super.displayStudent() first to print them, then we print the
    // WorkStudy-specific fields. This shows polymorphism.
    // -----------------------------------------------------------------
    @Override
    public void displayStudent() {
        System.out.println("Type: WorkStudyStudent");
        super.displayStudent(); // prints base Student info
        System.out.println("Hire Date: " + hireDate);
        System.out.println("Supervisor: " + supervisor);
        System.out.println("Pay Rate: $" + payRate);
        System.out.println("----------------------");
    } // end displayStudent (override)
} // end class WorkStudyStudent