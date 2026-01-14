void main(){
    Scanner value = new Scanner(System.in);
//    IO.print("Enter the Value : ");
//    int i = value.nextInt();
//    while (i<10){
//        i++;
//        IO.println(i);
//    }
//    IO.print("Enter the Value : ");
//    int j = value.nextInt();
//    while (j>1){
//        j--;
//        IO.println(j);
//    }
//    IO.print("Enter the Value : ");
//    int k = value.nextInt();
//    do{
//        k++;
//        IO.println(k);
//    }while (k>10);

//    IO.print("Engine on..? :");
//    int c = value.nextInt();
//     do{
//         c = 1;
//         IO.println("Car started :" + c);
//     }while (c>10);
//    IO.print("Engine on..? :");
//    int c1 = value.nextInt();
//    do{
//        c1 = 1;
//        IO.println("Car already started :" + c1);
//    }while (c1>10);
//    IO.print("Engine on..? :");
//    int c2 = value.nextInt();
//    do {
//        c2 = 2;
//        IO.println("Car already Stopped :" + c2);
//    }while (c2>10);
//check
    int engineStart = 0;
    for (;;) {
            IO.print("Engine on..? :");
            int c = value.nextInt();
        if (c == 1) {
            if (engineStart == 1) {
                IO.println("Car already Started :" + c);
            } else {
                IO.println("Car Started :" + c);
                engineStart = 1;
            }
        }
            else if (c==2) {
                if (engineStart == 2){
                    IO.println("Car already Stopped :" + c);
                }else {
                    IO.println("Car Stopped :" + c);
                    engineStart = 2;
                }
            }else {
            IO.println("Check the car condition");
        }
    }
}