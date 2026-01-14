void main(){
    int age = 21;
    int Hariharan = 25;
    int Charan = 23;
    int Fyas = 24;


    if (age >=Hariharan){
        String h = "Eligible";
        IO.println(h);
    }
    IO.println();

    if (age<=Charan){
        String j = "Eligible";
        IO.println(j);
    }
    else{
        String k ="Not Eligible";
        IO.println(k);
    }
    IO.println();


    if (age>Fyas){
        String l = "Eligible";
        IO.println(l);
    }
    else if (age>=Fyas){
        String M = "Waiting list";
        IO.println(M);
    }
    else{
        String N = "Not Eligible";
        IO.println(N);
    }
    }