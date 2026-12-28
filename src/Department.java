public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name,Doctor[] doctors){
        this.name=(name==null||name.isBlank())?"General":name;
    this.doctors=(doctors==null)?new Doctor[0]:doctors;
    }
    public String getName(){return name;}
    public Doctor[] getDoctors(){return doctors;}
    public void displayInfo(){
        System.out.println("Department"+name);
        for (Doctor doctor:doctors){
            if (doctor!=null){
                doctor.displayInfo();
            }
        }
    }
}
