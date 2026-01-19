//void main() {
//     Scanner activity = new Scanner(System.in);
//     Char positiveScore = "p1" ;
//     Char negativeScore = "n1" ;
//     if (p1.equals("y")){
//         int p1 = +5;
//     }else if (n1.equals("n")){
//         int n1 = +10;
//     }
//
//     IO.print("Wake up early (y/n) : ");
//     char toDo1 = activity.next().chars(0);
//     if (toDo1.equals("y")) {
//         "p1";
//     }else if (toDo1.equals("n")) {
//         n1;
//     }
//    IO.print("Help people (y/n) : ");
//    char toDo2 = activity.next().chars(0);
//    if (toDo2.equals("y")) {
//        p1;
//    }else if (toDo2.equals("n")) {
//        n1;
//    }
//    IO.print("Walk Today (y/n) : ");
//    char toDo3 = activity.next().chars(0);
//    if (toDo3.equals("y")) {
//        p1;
//    }else if (toDo3.equals("n")) {
//        n1;
//    }
//    IO.print("Take a Car for ride (y/n) : ");
//    char toDo4 = activity.next().chars(0);
//    if (toDo4.equals("y")) {
//        p1;
//    }else if (toDo4.equals("n")) {
//        n1;
//    }
//    IO.print("Kind to Someone (y/n) : ");
//    char toDo5 = activity.next().chars(0);
//    if (toDo5.equals("y")) {
//        p1;
//    }else if (toDo5.equals("n")) {
//        n1;
//    }
//    IO.print("Eat Early (y/n) : ");
//    char toDo6 = activity.next().chars(0);
//    if (toDo6.equals("y")) {
//        p1;
//    }else if (toDo6.equals("n")) {
//        n1;
//    }
//    IO.print("Sleep Early (y/n) : ");
//    char toDo7 = activity.next().chars(0);
//    if (toDo7.equals("y")) {
//        p1;
//    }else if (toDo7.equals("n")) {
//        n1;
//    }
//    IO.println("Positive Score :" +p1);
//    IO.println("Negative Score :" + (n1));
//    if (n1 >= 20){
//        IO.println("Improve Yourself");
//    }else {
//        IO.println("good work");
//    }
//
//
//}
//
//

void main (){

    Scanner activity = new Scanner(System.in);
    String[] questions = {
            "Wake up early ",
            "Help people ",
            "Walk Today ",
            "Kill bill ",
            "testing ",
            "Take a Car for ride ",
            "Kind to Someone ",
            "Eat Early ",
            "Sleep Early ",
    };

    int positiveScore = 0;
    int negativeScore = 0;

    for (String question : questions){
        IO.print(question+ "y/n : ");
        String answer = activity.next();

        if (answer.equals("y")){
            positiveScore += 5;
        }else if (answer.equals("n")){
            negativeScore -= 10;
        } else {
            IO.println("Invalid input, please enter y or n");
        }
    }
    IO.println("Total Positive Score: " + positiveScore);
    IO.println("Total Negative Score: " + negativeScore);

    int totalScore = negativeScore+positiveScore;
    IO.println("Total Score " + totalScore);

}

