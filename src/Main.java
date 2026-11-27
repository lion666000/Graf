Scanner sc = new Scanner(System.in);
void main() {
    Graf g = new Graf();

    List<String> V = new ArrayList<>(Arrays.asList("A", "B", "C", "D", "E"));
    List<String> E = new ArrayList<>(Arrays.asList("A-B", "A-C", "B-C", "B-D", "C-D", "C-E", "D-E"));

    for (String v : V) {
        g.pridejVrchol(v);
    }

    for (String e : E) {
        String[] parts = e.split("-");
        g.pridejHranu(g.pridejVrchol(parts[0]), g.pridejVrchol(parts[1]));
    }

    while (true){
        System.out.println("1 - Přidat vrchol");
        System.out.println("2 - Přidat hranu");
        System.out.println("3 - Výpis sousedů C");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                System.out.println("Název vrcholu:");
                String newV = sc.nextLine();
                g.pridejVrchol(newV);
                break;
            case 2:
                System.out.println("Vazba hran:");
                String newE = sc.nextLine();
                g.pridejHranu(g.pridejVrchol(newE.split("-")[0]), g.pridejVrchol(newE.split("-")[1]));
                break;
            case 3:
                g.vypisSousedy("C");
                break;
        }
    }


}
