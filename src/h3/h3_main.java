package h3;
public class h3_main {
	public static void main(String[] args) {
		
		int max = 5; 
		int fix = 2; 
		int wartend = 2; 
		boolean istVoll;

		
		int freiePlaetze = max - fix;

		 
		if (freiePlaetze > 0 && wartend > 0) {

		
		int zugewiesenePlaetze = Math.min(freiePlaetze, wartend);

		
		fix = fix + zugewiesenePlaetze;
		wartend = wartend - zugewiesenePlaetze;
		}

		
		if (fix == max) {
		istVoll = true;
		} else {
		istVoll = false;
		}

		
		System.out.println("Max. Teilnehmer: " + max);
		System.out.println("Fixplätze nach Programm: " + fix);
		System.out.println("Wartend nach Programm: " + wartend);
		System.out.println("Ist Voll: " + istVoll);
		}
		}