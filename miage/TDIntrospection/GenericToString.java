package miage.TDIntrospection;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

import miage.exemple.Adresse;
import miage.exemple.Etudiant;
import miage.exemple.Personne;

/**
 * @author Fr�d�ric Mallet et Philippe Lahire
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

		// A compl�ter (prendre en compte les tableaux, les chaines de caract�re, les types primitifs, les objets et leurs champs)
		Class<?> cl = o.getClass();

		//1. cas des types primitifs, wrappers(Integer, Double, etc.) et String
		if(isPrimitiveOrWrapper(cl) || cl == String.class) {
			sb.append(o.toString());
			return;
		}

		//2. cas des tableaux (ex: int[], String[], Object[])
        if (cl.isArray()) {
            sb.append("[");
            int length = Array.getLength(o);
            for (int i = 0; i < length; i++) {
                Object element = Array.get(o, i);
                buildString(element, profondeur - 1);
                if (i < length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return;
		}

		// 3. Cas des objets complexes : exploration de leurs champs
		sb.append(cl.getSimpleName()).append("[");
        
        Class<?> currentClass = cl;
        boolean premierChamp = true;
        
        while (currentClass != null && currentClass != Object.class) {
            Field[] fields = currentClass.getDeclaredFields();
            for (Field f : fields) {
                // On ignore les attributs statiques
                if (Modifier.isStatic(f.getModifiers())) {
                    continue;
                }
                
                // Rendre accessible les champs privés ou protégés
                f.setAccessible(true);
                
                try {
                    Object valeur = f.get(o);
                    if (!premierChamp) {
                        sb.append(", ");
                    }
                    sb.append(f.getName()).append("=");
                    buildString(valeur, profondeur - 1);
                    premierChamp = false;
                } catch (IllegalAccessException e) {
                    if (!premierChamp) {
                        sb.append(", ");
                    }
                    sb.append(f.getName()).append("=<inaccessible>");
                    premierChamp = false;
                }
            }
            currentClass = currentClass.getSuperclass();
        }
        
        sb.append("]");
	}

	// Méthode utilitaire pour identifier les types de base et leurs wrappers
    private boolean isPrimitiveOrWrapper(Class<?> cl) {
        return cl.isPrimitive() ||
               cl == Boolean.class || cl == Byte.class || cl == Character.class ||
               cl == Short.class || cl == Integer.class || cl == Long.class ||
               cl == Float.class || cl == Double.class;
    }

	//

	static public void main(String[] args) { 
		Adresse a = new Adresse("Nice", "Valrose", 28);
		Personne p = new Personne("Martin", "jean", a);
		Personne m = new Personne("Martin", "jeanne", a);
		Etudiant e = new Etudiant("Dupond", 15, p, m);
		System.out.println("classic:" + e.toString());
		System.out.println("deep:" + new GenericToString().toString(e, 4));

		Object o2 = new Object() {
			Object[] t = { new Adresse("Marseille", "le vieux port", 24), null, new int[] { 23, 24 } };
			private int v = 12;
			String nom = "Paul";
			Object self = this;
		};
		System.out.println("classic:" + o2.toString());
		
		System.out.println("deep: " + new GenericToString().toString(o2, 3));
		System.out.println("deep: " + new GenericToString().toString(o2, 4));
	}
}
