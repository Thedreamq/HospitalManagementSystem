public class Patient extends Person implements Billable {
private String diagnosis;
private double outstandingBalance;
public Patient(){
    super();
    this.diagnosis="Not assigned";
    this.outstandingBalance=0.00;
}
public Patient(String name,int age,String diagnosis,double outstandingBalance){
    super(name, age);
    this.diagnosis="Not Assigned";
    this.outstandingBalance=0.00;
    setDiagnosis(diagnosis);
    setOutstandingBalance(outstandingBalance);
}
public String getDiagnosis(){return diagnosis;}
    public double getOutstandingBalance(){
    return outstandingBalance;
    }

    public void setDiagnosis(String diagnosis) {
       if (diagnosis !=null && !diagnosis.isBlank()){
           this.diagnosis = diagnosis;
       }
       else{
           System.out.println("Not Assigned");
       }
    }

    private void setOutstandingBalance(double outstandingBalance) {
    if (outstandingBalance>=0.00 && Double.isFinite(outstandingBalance) ){
        this.outstandingBalance=outstandingBalance;
    }
else {
        System.out.println("0");
    }  }


private boolean isValidPositiveFinite(double amount){
    if (amount <= 0 || !Double.isFinite(amount)) {
        return false;
    }
    return true;
}

public boolean addCharge(double amount) {
    if (!isValidPositiveFinite(amount)) {
        return false;
    }
    double updated = this.outstandingBalance + amount;
    if (Double.isFinite(updated)) {
        this.outstandingBalance = updated;
        return true;
    }
    return false;
}

public boolean payBill(double amount){
    if (!isValidPositiveFinite(amount)) {
        return false;
    }
    double updated=this.outstandingBalance-amount;
    if (updated<0 || !Double.isFinite(updated)){
        return false;
    }
    this.outstandingBalance=updated;
    return true;
}



    public void displayInfo(){
    super.displayInfo();
        System.out.println("Diagnosis"+diagnosis);
        System.out.println("Balance"+outstandingBalance);
    }
@Override
    public String toString(){
    return super.toString() + "diagnosis"+diagnosis+" "+"Balance"+outstandingBalance;}
    String formatSummary() {
        return "#" + id + " " + getName() + " (" + getAge() + ")";
    }


}

