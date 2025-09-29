// Student.java
// ------------------------------------------------------------
// ROLE: Base (parent/superclass) for all students in our system.
// FOCUS: Encapsulation, overloaded constructors, display method.
// ------------------------------------------------------------

public class Student {

    // --------------------------------------------------------
    // Instance variables (fields) - private to enforce encapsulation.
    // Each object gets its own copy of these.
    // --------------------------------------------------------
    private String name;
    private String major;
    private String email;
    private String phone;

    // --------------------------------------------------------
    // Full constructor (4-arg): the "most complete" version.
    // All other overloaded constructors will chain to this one
    // so we only have one place that sets fields.
    // --------------------------------------------------------
    public Student(String name, String major, String email, String phone) {
        this.name = name;
        this.major = major;
        this.email = email;
        this.phone = phone;
    } // end constructor Student(name, major, email, phone)

    // --------------------------------------------------------
    // Overloaded constructor (3-arg): no phone provided.
    // Delegates to the full constructor with a default value.
    // --------------------------------------------------------
    public Student(String name, String major, String email) {
        this(name, major, email, "N/A");
    } // end constructor Student(name, major, email)

    // ---------------------------------------------------------
    // Overloaded constructor (2-arg): only name and major.
    // Delegates to the full constructor with defaults.
    // ---------------------------------------------------------
    public Student(String name, String major) {
        this(name, major, "unknown@email.com", "N/A");
    } // end constructor Student(name, major)

    // ---------------------------------------------------------
    // Overloaded constructor (0-arg): all defaults.
    // Useful for demos.
    // ---------------------------------------------------------
    public Student() {
        this("Unknown", "Undeclared", "none@email.com", "N/A");
    } // end constructor Student()

    // ---------------------------
    // Getters (accessors)
    // ---------------------------
    public String getName() {
        return name;
    } // end getName

    public String getMajor() {
        return major;
    } // end getMajor

    public String getEmail() {
        return email;
    } // end getEmail

    public String getPhone() {
        return phone;
    } // end getPhone

    // ---------------------------
    // Setters (mutators)
    // ---------------------------
    public void setName(String name) {
        this.name = name;
    } // end setName

    public void setMajor(String major) {
        this.major = major;
    } // end setMajor

    public void setEmail(String email) {
        this.email = email;
    } // end setEmail

    public void setPhone(String phone) {
        this.phone = phone;
    } // end setPhone

    // --------------------------------------------------------
    // Convenience method to display state in one place.
    // Subclasses can OVERRIDE this to add their own fields.
    // --------------------------------------------------------
    public void displayStudent() {
        System.out.println("Type: Student");
        System.out.println("Name: " + name);
        System.out.println("Major: " + major);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("----------------------");
    } // end displayStudent
} // end class Student