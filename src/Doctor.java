public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor(){
        super();
        this.specialization="Not Assigned";
        this.salary=0.00;
    }
    public Doctor(String name,int age,String specialization,double salary){
        super(name, age);
setSpecialization(specialization);
setSalary(salary);
    }
public void setSpecialization(String specialization){
        if(specialization !=null && !specialization.isBlank()){
            this.specialization=specialization;

        }
        else System.out.println("Not Assigned");

}
public void setSalary(double salary){
        if(salary>=0.00 && Double.isFinite(salary)){
            this.salary=salary;
        }
        else {
            System.out.println(0);
        }
}
    public String getSpecialization() {
        return specialization;
    }
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Specialization"+specialization);
        System.out.println("Salary"+salary);
    }
    @Override
    public String toString(){
        return super.toString() + "Specialization"+specialization+" "+"Salary"+salary;}


}
