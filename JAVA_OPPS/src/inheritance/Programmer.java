package inheritance;

class Programmer extends Employee {
    int bonus = 10000;

    public static void main(String[] args) {
        Programmer p = new Programmer();
        System.out.println("PROGRAMMER SALARY IS " + p.salary);
        System.out.println("PROGRAMMER BONUS IS " + p.bonus);
    }
}
