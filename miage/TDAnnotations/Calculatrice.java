package miage.TDAnnotations;

@InfosGen(nom="DIALLO", prenom="Elhadj Oumar", seance=3, groupe=GroupeTD.TROIS)
public class Calculatrice {

    @InfosDev(etat=Etat.complete, test=true, genereAuto=true)
    @InfosGen(nom="DIALLO", prenom="Elhadj Oumar", seance=3, groupe=GroupeTD.TROIS)
	public Calculatrice(){
		dernierResultat = 0;
	}
	
    @InfosGen(nom="DIALLO", prenom="Elhadj Oumar", seance=3, groupe=GroupeTD.TROIS)
	private double dernierResultat;
	
    @InfosDev(etat=Etat.complete, test=true, genereAuto=true)
    @InfosGen(nom="DIALLO", prenom="Elhadj Oumar", seance=3, groupe=GroupeTD.TROIS)
	public void resetDernierResultat () {
		dernierResultat = 0;
	}

    @InfosGen(nom="DIALLO", prenom="Elhadj Oumar", seance=3, groupe=GroupeTD.TROIS)
    @InfosDev()
	public double getDernierResultat () {
		return dernierResultat ;
	}
	
    // M�thode pour additionner deux nombres
    @InfosGen(nom="DIALLO", prenom="Elhadj Oumar", seance=3, groupe=GroupeTD.TROIS)
    @InfosDev(etat=Etat.complete, test=true, genereAuto=true)
	public void additionner(double a, double b) {
    	dernierResultat = a + b;
    	System.out.println ("R�sultat = " + dernierResultat);
    }

    // M�thode pour soustraire deux nombres
	public void soustraire(double a, double b) {
        dernierResultat = a - b;
        System.out.println ("R�sultat = " + dernierResultat);
    }

    // M�thode pour multiplier deux nombres
	public void multiplier(double a, double b) {
    	dernierResultat =  a * b;
    	System.out.println ("R�sultat = " + dernierResultat);
    }

    // M�thode pour diviser deux nombres
	public void diviser(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division par z�ro");
        }
        dernierResultat =  a / b;
        System.out.println ("R�sultat = " + dernierResultat);
    }

    public static void main(String[] args) {
       Calculatrice calc = new Calculatrice();
       calc.additionner(5, 3);
       calc.soustraire(5, 3);
       calc.multiplier(5, 3);
       calc.diviser(6, 3);
    }
}
