void main() {
    IO.println("--Menu--");
    IO.println("1.Idly");
    IO.println("2.Sambar");
    IO.println("3.Vadi");
    IO.println("4.Coffee");
    IO.println();
    IO.println();
    int choice = 1;

    switch (choice) {
        case 1:
            IO.println("1.Idly");
            IO.println("2.Sambar");
            break;
        case 2:
            IO.println("3.Vadai");
            IO.println("4.Coffee");
            break;
        default:
            IO.println("Tissues");
            break;
    }
    IO.println();
    int overSpeed = 90;
    Scanner scanner = new Scanner(System.in);
    IO.print("Enter speed: ");
    int speed = scanner.nextInt();
    int fine = 0;
    boolean hasLicence = false;
    if(speed >= overSpeed){
        IO.println("Its ⚠️ Danger");
        if (speed == 60) IO.println("speed 60");
        IO.println("Fine : 500 " +"overspeed : " +overSpeed);
    }else if(speed >= overSpeed) {
        IO.println("Safe journey " + speed);
    }else{
            IO.println("Bike problem");
        }
    IO.println();
    if (speed >= overSpeed){ //combination
        int exceedSpeed = speed - overSpeed;
        IO.println("ExceedSpeed : " + exceedSpeed);
    }else if (!hasLicence){
        fine += 500;
        IO.println("Total fine :" + fine);
    }else{
        IO.println("No Fine : Drive Safe");
    }


    String result = "1 St Year";
    String name = "Hariharan";
    int mathsMark = 86;
    int socialMark = 57;
    int computerScienceMark = 75;

    int totalMark = mathsMark+socialMark+computerScienceMark;
    int average = totalMark / 3;

    IO.println("Year :" + result);
    IO.println("Name :" +name);
    IO.println("TotalMark : " +totalMark);
    IO.println("Average : " + average);

    boolean passedAll = mathsMark >= 40 && socialMark >= 40 && computerScienceMark >= 40;
    boolean finalResult = average > 55 && passedAll ;
    boolean topList = mathsMark >=90 && socialMark >=90 && computerScienceMark >=90;
    boolean topResult = average < 90 && topList;
    boolean top10 = average > 90 && topList ;

    if (finalResult) {
        IO.println("Passed");
    }else {
        IO.println("Fail");
    }

    if (topResult) {
        IO.println("Passed");
    }else if (top10){
        IO.println("Top 10 : " + average);
    }else {
        IO.println("Average");
    }
    }




