 class AgeException {

    static void checkAge(int age) {
        if(age < 18)
            throw new ArithmeticException("Age must be 18 or above");
        else
            System.out.println("Access Granted");
    }

    public static void main(String[] args) {

        checkAge(16);
    }
}