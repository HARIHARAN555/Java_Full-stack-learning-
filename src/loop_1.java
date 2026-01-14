void main() {
    int i = 0;
    for (; i < 10; ) {
        i++;// i = i+1;
        IO.println(i);
    }
//    for (;;) {
//        IO.println("Hari");
//    }
    Scanner value = new Scanner(System.in);
    IO.print("Enter the Value :");
    int j = value.nextInt();
    for (;j<10;++j){
        IO.println(j);
    }
    IO.println();
    IO.print("Enter the Value :");
    int k = value.nextInt();
    for (;k>1;--k){
        IO.println(k);
    }
}
