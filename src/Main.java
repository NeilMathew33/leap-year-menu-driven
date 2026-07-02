void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int choice;

    do
    {
        System.out.println("Leap Year Checker Menu");
        System.out.println("1. Check Leap Year");
        System.out.println("2. Exit");
        System.out.println("Select an Option");
        choice = scanner.nextInt();
        switch (choice)
        {
            case 1:
                System.out.println("Enter Year");
                int num1 = scanner.nextInt();
                System.out.println("Enter 2nd Number");
                int num2 = 4;
                int num3 = num1 % num2;
                if (num3 == 0)
                {
                    System.out.println("It is a Leap Year");
                }
                else
                {
                    System.out.println("It is not a Leap Year");
                }
                break;

            case 2:
                System.out.println("Exiting Application");
                break;

            default:
                System.out.println("Invalid Selection");
                break;
        }
    } while(choice != 2);
}