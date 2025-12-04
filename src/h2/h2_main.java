package h2;
public class h2_main {
public static void main(String[] args) {

int jahr = 2000; 
boolean schalt;



if ((jahr % 4 == 0 && jahr % 100 != 0) || (jahr % 400 == 0)) {

schalt = true;
} else {

schalt = false;
}


System.out.println("Das Jahr ist: " + jahr);
System.out.println("Schaltjahr: " + schalt);
}
}