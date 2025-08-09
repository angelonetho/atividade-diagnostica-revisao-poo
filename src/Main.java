static List<MenuItem> menuList = new ArrayList<>();

public static void main(String[] args) {
    seedMenu();

    Scanner scanner = new Scanner(System.in);
    int selectedOption = -1;

    while (selectedOption != 2) {
        printMenu();
        selectedOption = scanner.nextInt();
        scanner.nextLine();

        if (selectedOption == 1) {
            order(scanner);
        }
    }

    scanner.close();
}

private static void seedMenu() {
    menuList.add(new MenuItem(1, "Pizza de Chocolate", 40.0));
    menuList.add(new MenuItem(2, "Pizza Salgada", 50.0));
}

private static void order(Scanner scanner) {

    //Registra o cliente
    System.out.println("Digite seu nome: ");

    String name = scanner.nextLine();
    Client client = new Client(name);

    Order order = new Order(client);

    //Realiza o pedido
    while (true) {
        printMenuItems();
        System.out.println("0 - Finalizar pedido");
        System.out.println("Digite o ID do item: ");

        int menuOption = scanner.nextInt();
        if (menuOption == 0) {
            break;
        }

        boolean itemFound = false;

        for (MenuItem menuItem : menuList) {
            if (menuItem.getId() == menuOption) {
                order.addItem(menuItem);
                itemFound = true;
                break;
            }
        }

        if (!itemFound) {
            System.out.println("Item não encontrado.");
        }
    }

    //Finaliza o pedido
    executePayment(order, scanner);

}

private static void printMenuItems() {
    for (MenuItem menuItem : menuList) {
        System.out.println(menuItem);
    }
}

private static void printMenu() {
    System.out.println("1 - Fazer Pedido");
    System.out.println("2 - Sair");
}

private static void executePayment(Order order, Scanner scanner) {
    List<MenuItem> orders = order.getMenuItems();
    for (MenuItem menuItem : orders) {
        System.out.println(menuItem);
    }
    System.out.println("Taxa de serviço: " + order.getServiceTax());
    System.out.println("Total do pedido: " + order.getTotalNominal() + " + " + order.getServiceTax() + " = " + order.getTotal());

    double totalPayed = 0;
    double totalOrder = order.getTotal();

    while (totalPayed < totalOrder) {
        System.out.print("Insira o valor pago: ");
        double valorInserido = scanner.nextDouble();
        totalPayed += valorInserido;

        if (totalPayed < totalOrder) {
            double remainingBalance = totalOrder - totalPayed;
            System.out.printf("Faltam R$ %.2f%n", remainingBalance);
        }
    }

    double change = totalPayed - totalOrder;
    if (change > 0) {
        System.out.printf("Troco: R$ %.2f%n", change);
        calculateChange(change);

    } else {
        System.out.println("Pagamento realizado com sucesso.");
    }
}

private static void calculateChange(double change) {
    while (change > 0) {
        double usedValue;

        if (change >= 200) {
            usedValue = 200;
        } else if (change >= 100) {
            usedValue = 100;
        } else if (change >= 50) {
            usedValue = 50;
        } else if (change >= 20) {
            usedValue = 20;
        } else if (change >= 10) {
            usedValue = 10;
        } else if (change >= 5) {
            usedValue = 5;
        } else if (change >= 2) {
            usedValue = 2;
        } else if (change >= 1) {
            usedValue = 1;
        } else if (change >= 0.50) {
            usedValue = 0.50;
        } else if (change >= 0.25) {
            usedValue = 0.25;
        } else if (change >= 0.10) {
            usedValue = 0.10;
        } else if (change >= 0.05) {
            usedValue = 0.05;
        } else {
            usedValue = 0.01;
        }

        change -= usedValue;
        change = Math.round(change * 100.0) / 100.0;

        if (usedValue > 1) {
            System.out.println("* Imprimindo nota de " + (int) usedValue + " reais");
        } else {
            System.out.printf("* Ejetando moeda de R$%.2f%n", usedValue);
        }
    }
}


