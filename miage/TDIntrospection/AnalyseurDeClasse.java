package miage.TDIntrospection;
import java.lang.reflect.*;

/**
 * @version 1.2 - 5 novembre 2024
 * @author Michel Buffa + am�lioration de Philippe Lahire
 * Inspire par la classe Reflectiontest.java de
 * Cay S. Horstmann & Gary Cornell, publiee dans le livre Core Java, Sun Press
 */

// import des packages n�cessaires

public class AnalyseurDeClasse {

  public static void analyseClasse(String nomClasse, String decalage) throws ClassNotFoundException {
	// R�cup�ration d'un objet de type Class correspondant au nom pass� en param�tre et analyse en plusieurs �tapes

    Class<?> cl = getClasse(nomClasse);// Code � �crire
    
    affichePackageDeLaClasse(cl, decalage); 
    afficheAnnotations(cl, decalage);
   
    afficheEnTeteClasse(cl, decalage);
    
    System.out.println(decalage + "// Inner Classes");
    afficheInnerClasses(cl, decalage);

    System.out.println(decalage + "// Champs");
    afficheAttributs(cl, decalage);

    System.out.println("\n" + decalage + "// Constructeurs");
    afficheConstructeurs(cl, decalage);

    System.out.println(decalage + "\n" + decalage + "// M�thodes");
    afficheMethodes(cl, decalage);

    // L'accolade fermante de fin de classe !
    System.out.println(decalage + "}");
  }

  public static Class<?> getClasse(String nomClasse) throws ClassNotFoundException {
          // Retourne la classe dont le nom est pass� en param�tre
	  // Code � �crire
    return Class.forName(nomClasse);
  }

  private static void afficheAnnotations(AnnotatedElement element, String decalage) {
    for (java.lang.annotation.Annotation annotation : element.getDeclaredAnnotations()) {
      System.out.println(decalage + annotation);
    }
  }

  public static void affichePackageDeLaClasse(Class<?> cl, String decalage) {
	 // Affiche le package de la classe : package.... 
         // Codecrire
    Package pkg = cl.getPackage();
    if (pkg != null) {
        System.out.println(decalage + "package " + pkg.getName() + ";");
    } else {
        System.out.println(decalage + "// Classe sans package");
    }
  }

  public static void afficheEnTeteClasse(Class<?> cl, String decalage) {
	// Affiche l'ent�te d'une classe
        // Cette m�thode affiche par ex "public class Toto extends Tata implements Titi, Tutu {"

	 // Code � �crire :

	//  Affichage du modifier et du nom de la classe 
    String modifier = Modifier.toString(cl.getModifiers());
      if (!modifier.isEmpty()) {
          modifier = modifier + " ";
      }
      
      String typeDecl = cl.isInterface() ? "interface" : "class";

      StringBuilder sb = new StringBuilder();
      sb.append(decalage).append(modifier).append(typeDecl).append(" ").append(cl.getName());

      // Gestion de l'héritage (extends)
      Class<?> superClasse = cl.getSuperclass();
      if (superClasse != null && superClasse != Object.class) {
          sb.append(" extends ").append(superClasse.getName());
      }

      // Gestion des interfaces (implements)
      Class<?>[] interfaces = cl.getInterfaces();
      if (interfaces.length > 0) {
          sb.append(" implements ");
          for (int i = 0; i < interfaces.length; i++) {
              sb.append(interfaces[i].getName());
              if (i < interfaces.length - 1) {
                  sb.append(", ");
              }
          }
      }

      sb.append(" {");
      System.out.println(sb.toString());

  
	// R�cup�ration de la superclasse si elle existe (null si cl est le type Object)
	// On ecrit le "extends " que si la superclasse est non nulle et diff�rente de Object
   	// Affichage des interfaces que la classe implemente (affichage de "implements" s'il y a des interfaces � impl�menter)
	// Accolade ouvrante du d�but de la classe !
   }

  public static void afficheInnerClasses (Class<?> cl, String decalage) throws ClassNotFoundException {
         // Affiche les classes imbriqu�es statiques ou pas (� faire apr�s avoir fait fonctionner le reste)
	// Code � �crire
    Class<?>[] innerClasses = cl.getDeclaredClasses();
    for (Class<?> innerClass : innerClasses) {
        System.out.println(decalage + "  // Inner Class: " + innerClass.getName());
        analyseClasse(innerClass.getName(), decalage + "  ");
    }
  }
  
  public static void afficheAttributs(Class<?> cl, String decalage) {
	// Affichage des attributs de la classe : utilise afficheTypeBasic ou afficheTypeFull
	// Code � �crire
    Field[] fields = cl.getDeclaredFields();
    for (Field f : fields) {
          afficheAnnotations(f, decalage + "    ");
          System.out.print(decalage + "    ");
          String mod = Modifier.toString(f.getModifiers());
          if (!mod.isEmpty()) {
              System.out.print(mod + " ");
          }
          // Utilisation de la version basique du type
          afficheTypeBasic(f.getType(), "");
          System.out.print(" " + f.getName() + ";\n");
    }
    

  }

  private static void afficheTypeBasic(Class<?> cl, String decalage) {
	// Affichage du type de l'attribut : Ne prend pas en compte l'instanciation de types g�n�riques (variante simple)
	// Code � �crire
    System.out.print(decalage + cl.getName());
  }

  private static void afficheTypeFull(Class<?> t, Type gt, String decalage) {
	// Affichage du type de l'attribut : Prend en compte l'instanciation de types g�n�riques (variante plus complexe)
	// Code � �crire
    if (gt instanceof ParameterizedType) {
        System.out.print(decalage + gt.toString());
    } else {
        afficheTypeBasic(t, decalage);
    }
  }
  
  public static void afficheConstructeurs(Class<?> cl, String decalage) {
	// Affichage des constructeurs de la classe : utilise afficheParamsBasic ou afficheParamsFull
	// Code � �crire
    Constructor<?>[] constructors = cl.getDeclaredConstructors();
    for(Constructor<?> c : constructors){
      afficheAnnotations(c, decalage + "    ");
      System.out.print(decalage + "    ");
      String mod = Modifier.toString(c.getModifiers());
      if (!mod.isEmpty()) {
          System.out.print(mod + " ");
      }
      System.out.print(c.getName() + "(");
      afficheParamsBasic(c.getParameterTypes(), "");
      System.out.println(");\n");
    }

  }
  
  public static void afficheMethodes(Class<?> cl, String decalage) {
	// Affichage des m�thodes de la classe : utilise afficheParamsBasic ou afficheParamsFull
	// Code � �crire
    Method[] methods = cl.getDeclaredMethods();
    for(Method m : methods){
      afficheAnnotations(m, decalage + "    ");
      System.out.print(decalage + "    ");
      String mod = Modifier.toString(m.getModifiers());
      if (!mod.isEmpty()) {
          System.out.print(mod + " ");
      }
      afficheTypeBasic(m.getReturnType(), "");
      System.out.print(" " + m.getName() + "(");
      afficheParamsBasic(m.getParameterTypes(), "");
      System.out.println(");\n");
    }
  }

  private static void afficheParamsBasic(Class<?>[] params, String decalage) {
	// Affichage du type de chaque param�tre : Ne prend pas en compte l'instanciation de types g�n�riques (variante simple)
	// Code � �crire
    for (int i = 0; i < params.length; i++) {
        afficheTypeBasic(params[i], decalage);
        if (i < params.length - 1) {
            System.out.print(", ");
        }
    }
  }

  private static void afficheParamsFull(Class<?>[] params, Type[] gparams, String decalage) {
	// Affichage du type de chaque param�tre : Prend en compte l'instanciation de types g�n�riques (variante plus complexe)  
	// Code � �crire
    for (int i = 0; i < params.length; i++) {
        if (gparams[i] instanceof ParameterizedType) {
            System.out.print(decalage + gparams[i].toString());
        } else {
            afficheTypeBasic(params[i], decalage);
        }
        if (i < params.length - 1) {
            System.out.print(", ");
        }
    }
  }

  public static void main(String[] args) {
	// Code � �crire : :
	// R�cup�rer le nom de la classe dans 'args'
	// Lancement de l'analyse de la classe
    if (args.length < 1) {
        System.out.println("Usage: java AnalyseurDeClasse <nomClasse>");
        return;
    }
      try {
          analyseClasse(args[0], "");
      } catch (ClassNotFoundException e) {
          System.out.println("Classe non trouvée : " + args[0]);
      }
  }
}