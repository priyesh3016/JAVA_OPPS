package Throws_Throw;

public class Together {

    public void check(String string) throws Exception {
        throw new Exception("Error occurred");
    }

    public static void main(String[] args) {
        Together obj = new Together();

        try {
            obj.check("ttt");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}