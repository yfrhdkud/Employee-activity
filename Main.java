class Employess{
    int empo;
    String name;
    double sal;

    Employess(int empo, String name, double sal){
        System.out.println("******");
        this.empo = empo;
        this.name = name;
        this.sal = sal;
    }

    void displayDetails(){
        System.out.println(empo + " | " + name + " | " + sal);
    }
}

public class Main{
    public static void main(String[] args){
        Employess emp1 = new Employess(101, "Sam", 15924.19);
        Employess emp2 = new Employess(107, "Dean", 45890.47);
        Employess emp3 = new Employess(727, "AM", 130982.04);

        emp1.displayDetails();
        emp2.displayDetails();
        emp3.displayDetails();
    }
}
