import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner bg = new Scanner(System.in);
        int choix;

        do {

            do {
                System.out.println("1 : Frais Kilometriques");
                System.out.println("2 : Consommation electrique");
                System.out.println("3 : Somme des N premiers nombres");
                System.out.println("4 : Factorielle");
                System.out.println("5 : Lignes d'etoile");
                System.out.println("6 : Rectangles d'etoile");
                System.out.println("7 : Table de Multiplication");
                System.out.println("8 : Jeu de la Fourchette");
                System.out.println("9 : Bonjour utilisateur");
                System.out.println("10 : Calcul de la somme");
                System.out.println("11 : Conversion Celsius → Fahrenheit");
                System.out.println("12 : Majeur ou mineur");
                System.out.println("0 : Aurevoir!! ");
                System.out.print("Faite votre Choix : ");
                choix = bg.nextInt();
            } while (choix < 0 || choix > 12);

            switch (choix) {
                case 1:
                    int kilometre;
                    double fraisKilo;
                    do {
                        System.out.println("Nombre de Kilometre parcourus ? : ");
                        kilometre = bg.nextInt();
                    }while (kilometre <= 0);
                    if (kilometre < 25000){
                        fraisKilo = kilometre * 0.32;
                    }else {
                        fraisKilo = kilometre * 0.22;
                    }
                    System.out.println("Vos frais Kilometriques sont de : "+ fraisKilo);
                    break;
                case 2:
                    int anReleve;
                    int nvReleve;
                    int conso;
                    double facture = 0;

                    do {
                        System.out.print("Votre Ancien relevé : ");
                        anReleve = bg.nextInt();
                    } while (anReleve < 0);

                    do{
                        System.out.print("Votre Nouveau relevé : ");
                        nvReleve = bg.nextInt();
                    }while (nvReleve < anReleve);

                    conso = nvReleve - anReleve;

                    if (conso <= 100) {
                        facture = conso * 0.083;
                    } else if (conso <= 200) {
                        facture = (100 * 0.083) + ((conso - 100) * 0.076);
                    } else {
                        facture = (100 * 0.083) + (100 * 0.076) + ((conso - 200) * 0.06);
                    }

                    System.out.println("Votre consommation est de : " + conso + " kWh");
                    System.out.println("Votre facture est de : " + (facture) + " $");
                    break;
                case 3:
                    int n;
                    int somme = 0;
                    do {
                        System.out.println("Entrer un entier : ");
                        n = bg.nextInt();
                    }while (n <= 0);

                    for (int i = 1; i <= n; i++) { // Boucle connue
                        somme = somme + i;
                    }
                    System.out.println("La somme de 1 à " + n + " est : " + somme);
                    break;
                case 4:
                    int n2;
                    do {
                        System.out.print("Votre nombre : ");
                        n2 = bg.nextInt();
                    } while (n2 < 0);

                    int fact = 1;
                    for (int i = 1; i <= n2; i++) {
                        fact *= i;
                    }

                    System.out.println("La factorielle est de : " + fact);
                    break;
                case 5:
                    int nbEtoile;
                    do {
                        System.out.print("Nombre d'étoiles : ");
                        nbEtoile = bg.nextInt();
                    } while (nbEtoile <= 0);

                    for (int i = 0; i < nbEtoile; i++) {
                        System.out.print("*");
                    }
                    System.out.println();
                    break;
                case 6:
                    int lignes;
                    int colonnes;

                    do {
                        System.out.print("Nombre de lignes : ");
                        lignes = bg.nextInt();
                    } while (lignes <= 0);

                    do {
                        System.out.print("Nombre de colonnes : ");
                        colonnes = bg.nextInt();
                    } while (colonnes <= 0);

                    for (int i = 0; i < lignes; i++) {
                        for (int j = 0; j < colonnes; j++) {
                            System.out.print("* ");
                        }
                        System.out.println();
                    }
                    break;
                case 7:
                    System.out.println("Exo7");

                    int debut;
                    int fin;
                    int n3;

                    System.out.println("Table de Multiplication de : ");
                    n3 = bg.nextInt();

                    do {
                        System.out.print("Du : ");
                        debut = bg.nextInt();
                    }while(debut<0);

                    do {
                        System.out.print("Jusqu'à : ");
                        fin = bg.nextInt();
                    }while (fin<0);

                    for (int i = debut; i <= fin; i++) {
                        System.out.println(i + " * " + n3 + " = " + (i * n3));
                    }
                    break;
                case 8:
                    System.out.println("Exo8");
                    Random rand = new Random();

                    int nombreMystere = rand.nextInt(100) + 1; // entre 1 et 100
                    int tentative = 0;
                    final int MAX_ESSAIS = 5;
                    boolean trouve = false;

                    System.out.println("L'ordinateur a choisi un nombre entre 1 et 100...");

                    while (tentative < MAX_ESSAIS && !trouve) {
                        System.out.print("Votre nombre : ");
                        int choix2 = bg.nextInt();
                        tentative++;

                        if (choix2 < 1 || choix2 > 100) {
                            System.out.println("Veuillez entrer un nombre entre 1 et 100.");
                            continue;
                        }

                        if (choix2 < nombreMystere) {
                            System.out.println(choix2 + " : trop petit");
                        } else if (choix2 > nombreMystere) {
                            System.out.println(choix2 + " : trop grand");
                        } else {
                            System.out.println("Bravo, vous avez trouvé en " + tentative + " coup(s) !");
                            trouve = true;
                        }
                    }
                    if (!trouve) {
                        System.out.println("Perdu, il fallait trouver le nombre " + nombreMystere);
                    }
                    break;

                case 9:
                    String prenom;
                    System.out.println("Ecrivez votre prenom SVP ");
                    bg.nextLine();
                    prenom = bg.nextLine();
                    System.out.println("Bonjour " + prenom + " !");
                    break;

                    case 10:
                        int nb;
                        int nb2;
                        int resultat;
                        do {
                            System.out.println("Ecrivez un 1er nombre SVP ");
                            nb = bg.nextInt();
                        }while (nb < 0);

                        do {
                            System.out.println("Ecrivez un 2eme nombre SVP ");
                            nb2 = bg.nextInt();
                        }while (nb2 < 0);

                        resultat = nb + nb2;
                        System.out.println("Leur Somme est : " + resultat);
                        break;

                case 11:
                    int celsius;
                    int fahrenheit;
                    do {
                        System.out.println("Ecrivez une temperature Celsius SVP ");
                        celsius = bg.nextInt();
                    }while (celsius < 0);

                    fahrenheit = celsius * 9/5 + 32;
                    System.out.println("Voici votre temperature Celius en Fahrenheit : " + fahrenheit);
                    break;

                case 12:
                    int age;
                    do {
                        System.out.println("Ecrivez votre Age SVP ");
                        age = bg.nextInt();
                    }while (age < 0);
                    if (age >= 18)
                    {
                        System.out.println("Vous etes Majeur");
                    }else
                    {
                        System.out.println("Vous etes Mineur");
                    }
                    break;
            }
        }while (choix != 0); // Tant que choix n'est pas 0

    }
}