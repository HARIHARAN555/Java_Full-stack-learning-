void main() {
    switch ('p'){
        case 'p' :
            String p = "police";
            IO.println(p);
            break;
        case 'c':
            String c = "three";
            IO.println(c);
            break;
        default :
            String f = "Go";
            IO.println(f);
            break;
    }
    switch ('d'){
        case 'p' :
            String p = "police";
            IO.println(p);
            break;
        case 'c':
            String c = "three";
            IO.println(c);
            break;
        default :
            String f2 = "Go";
            IO.println(f2);
            break;
    }
    switch ('h'){
        case 'h' :
            String h = "helmet";
            IO.println(h);
            break;
        case 'd':
            String d = "doubles";
            IO.println(d);
            break;
        default :
            String f3 = "Go";
            IO.println(f3);
            break;
    }
    switch ("A"+"B"){
        case "AB" :
            String AB = "100";
            IO.println(AB);
            break;
        case "BC":
            String BC = "200";
            IO.println(BC);
            break;
        default:
            String f4 = "Go";
            IO.println(f4);
    }
    switch (1+2){
      case 1 :
        int value1 = 100 ;
        IO.println(value1);
        break;
    case 3:
        int value2 = 200;
        IO.println(value2);
        break;
    default :
        int value3 = 300;
        IO.println(value3);
        break;
    }
}