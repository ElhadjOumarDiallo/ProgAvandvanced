package miage.TDIntrospection;


import miage.exemple.Adresse;
import miage.exemple.Etudiant;
import miage.exemple.Personne;

/**
 * @author Frédéric Mallet et Philippe Lahire
 * 
 */
public class GenericToString {
	StringBuffer sb;

	public String toString(Object o) {
		return toString(o, 1);
	}
	
	public String toString(Object o, int profondeur) {
		sb = new StringBuffer();
		buildString(o, profondeur);
		return sb.toString();
	}

	private void buildString(Object o, int profondeur) {
		if(o==null) { sb.append("null"); return; }
		if(profondeur <= 0) { sb.append(o.toString()); return; }

		// A compléter (prendre en compte les tableaux, les chaines de caractère, les types primitifs, les objets et leurs champs)
	}

	//

	static public void main(String[] args) { 
		Adresse a = new Adresse("Nice", "Valrose", 28);
		Personne p = new Personne("Martin", "jean", a);
		Personne m = new Personne("Martin", "jeanne", a);
		Etudiant e = new Etudiant("Dupond", 15, p, m);
		System.out.println("classic:" + e.toString());
		System.out.println("deep:" + new GenericToString2().toString(e, 4));

		Object o2 = new Object() {
			Object[] t = { new Adresse("Marseille", "le vieux port", 24), null, new int[] { 23, 24 } };
			private int v = 12;
			String nom = "Paul";
			Object self = this;
		};
		System.out.println("classic:" + o2.toString());
		
		System.out.println("deep: " + new GenericToString2().toString(o2, 3));
		System.out.println("deep: " + new GenericToString2().toString(o2, 4));
	}
}
