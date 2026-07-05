//Name: Faiza Abdirahman Abdulle
//ID : C6240272
//Class : CNS243


import java.util.Scanner;

public class EVCPlus_Project {

    // Simulated Database
    static String[] phoneNumbers = {"252770793276", "0615111111", "0615222222"};
    static String[] pins = {"1234", "1111", "2222"};
    static double[] balances = {100.00, 150.50, 45.00};

    // Variables
    static String lastAction = "$.1 Ayaad u wareejisay 25261880359, Taariikh: 05/07/26 09:46:41";
    static String lastTransfer = "$.1 Ayaad u wareejisay 25261880359, Taariikh: 05/07/26 09:46:41";
    static String lastMerchant = "Ma jiro wax ku libso ah oo aad samaysay weli.";


    static String smsHistory = "$.1 Ayaad u wareejisay 252618933376, Taariikh: 05/07/26 07:20:18";

    static int loggedInIndex = -1;
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Geli koodhka adeegga (Tusaale: *770#): ");
        String ussdCode = input.next();

        if (ussdCode.equals("*770#")) {
            loginProcess();
        } else {
            System.out.println("Koodh khaldan! Adeeggan lama heli karo.");
        }
    }

    public static void loginProcess() {
        System.out.println("-EVCPLUS-");
        System.out.print("Fadlan geli PIN-kaaga (Enter PIN): ");
        String enteredPin = input.next();

        for (int i = 0; i < pins.length; i++) {
            if (pins[i].equals(enteredPin)) {
                loggedInIndex = i;
                break;
            }
        }

        if (loggedInIndex != -1) {
            showMainMenu();
        } else {
            System.out.println("number ka sirta ah wa qalad");
        }
    }

    // ------------------- MENU-GA WEYN -------------------
    public static void showMainMenu() {
        boolean running = true;

        while (running) {
            System.out.println("\nEVCPlus");
            System.out.println("1. Itus Haraaga");
            System.out.println("2. Kaarka hadalka");
            System.out.println("3. Bixi Biil");
            System.out.println("4. U wareeji EVCPlus");
            System.out.println("5. Warbixin Kooban");
            System.out.println("6. Salaam Bank");
            System.out.println("7. Maareynta");
            System.out.println("8. Bill Payment");
            System.out.print("Dooro doorashadaada (Geli 0 si aad u baxdo): ");

            int choice = input.nextInt();

            if (choice == 0) {
                System.out.println("Waad ku mahadsantahay isticmaalka EVC Plus. Macsalaamo!");
                break;
            }

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    airtimeMenu();
                    break;
                case 3:
                    billPaymentMenu();
                    break;
                case 4:
                    transferEVCPlusMenu();
                    break;
                case 5:
                    statementMenu();
                    break;
                case 6:
                    salaamBankMenu();
                    break;
                case 7:
                    managementMenu();
                    break;
                case 8:
                    billPaymentServiceMenu();
                    break;
                default:
                    System.out.println("\nfadlan dooro number sax ah");
            }
        }
    }

    // 1. ITUS HARAAGA
    public static void checkBalance() {
        System.out.println("\n<-EVCPlus-> Haraagaagu waa $" + balances[loggedInIndex]);
    }

    // 2. KAARKA HADALKA
    public static void airtimeMenu() {
        System.out.println("\nKaarka hadalka");
        System.out.println("1. Ku Shubo Airtime");
        System.out.println("2. Ugu Gantay Airtime");
        System.out.println("3. MIFI Packages");
        System.out.println("4. Ku shubo Internet");
        System.out.println("5. Ugu shub qof kale (MMT)");
        System.out.print("Dooro: ");
        int airtimeChoice = input.nextInt();

        if (airtimeChoice == 1) {
            System.out.print("\nFadlan Geli lacagta\n");
            double amount = input.nextDouble();

            System.out.println("\nMa hubtaa inaad $" + amount + " ugu shubtid?");
            System.out.println("1. Haa");
            System.out.println("2. Maya");
            System.out.print("Dooro: ");
            int confirm = input.nextInt();

            if (confirm == 1) {
                if (amount > 0 && amount <= balances[loggedInIndex]) {
                    balances[loggedInIndex] -= amount;
                    System.out.println("\n<-EVCPlus-> Waxaad $" + amount + " ugu shubtay " + phoneNumbers[loggedInIndex] + ", Haraagaagu waa $" + balances[loggedInIndex] + ".");
                    lastAction = "$" + amount + " Ayaad u shubatay Airtime, Taariikh: 05/07/26 08:30:15";
                } else {
                    System.out.println("\n Khalad: Haraagaagu kuma filna!");
                }
            } else if (confirm == 2) {
                System.out.println("\nMahadsanid!.");
            } else {
                System.out.println("\nfadlan dooro number sax ah");
            }

        } else if (airtimeChoice == 2) {
            input.nextLine();
            System.out.println("\nFadlan Geli Mobile-ka");
            String targetPhone = input.nextLine();

            if (targetPhone.contains(" ") || !targetPhone.matches("[0-9]+") || targetPhone.isEmpty()) {
                System.out.println("\nInvalid input format(dataType)\nFadlan Geli Mobile-ka");
                return;
            }

            System.out.println("\nFadlan Geli lacagta");
            double amount = input.nextDouble();

            System.out.println("\nMa hubtaa inaad $" + amount + " ugu shubtid " + targetPhone + "?");
            System.out.println("1. Haa");
            System.out.println("2. Maya");
            System.out.print("Dooro: ");
            int confirm = input.nextInt();

            if (confirm == 1) {
                if (amount > 0 && amount <= balances[loggedInIndex]) {
                    balances[loggedInIndex] -= amount;
                    System.out.println("\n<-EVCPlus-> Waxaad $" + amount + " ugu shubtay " + targetPhone + ", Haraagaagu waa $" + balances[loggedInIndex] + ".");
                    lastAction = "$" + amount + " Ayaad ugu shubtay Airtime " + targetPhone + ", Taariikh: 05/07/26 08:31:22";
                } else {
                    System.out.println("\n Khalad: Haraagaagu kuma filna!");
                }
            } else if (confirm == 2) {
                System.out.println("\nMahadsanid!.");
            } else {
                System.out.println("\nfadlan dooro number sax ah");
            }

        } else if (airtimeChoice == 3) {
            mifiMenu();
        } else if (airtimeChoice == 4) {
            internetMenu();
        } else if (airtimeChoice == 5) {
            input.nextLine();
            System.out.println("\nFadlan Geli Mobile-ka");
            String targetPhone = input.nextLine();

            if (targetPhone.contains(" ") || !targetPhone.matches("[0-9]+") || targetPhone.isEmpty()) {
                System.out.println("\nInvalid input format(dataType)\nFadlan Geli Mobile-ka");
                return;
            }

            System.out.println("\nFadlan Geli lacagta");
            double amount = input.nextDouble();

            System.out.println("\nMa hubtaa inaad $" + amount + " ugu shubtid " + targetPhone + "?");
            System.out.println("1. Haa");
            System.out.println("2. Maya");
            System.out.print("Dooro: ");
            int confirm = input.nextInt();

            if (confirm == 1) {
                if (balances[loggedInIndex] >= amount) {
                    balances[loggedInIndex] -= amount;
                    System.out.println("\nMahadsanid!.");
                    lastAction = "$" + amount + " Ayaad u wareejisay " + targetPhone + ", Taariikh: 05/07/26 08:35:40";
                    lastTransfer = lastAction;
                } else {
                    System.out.println("\n Khalad: Haraagaagu kuma filna!");
                }
            } else if (confirm == 2) {
                System.out.println("\nMahadsanid!.");
            } else {
                System.out.println("\nfadlan dooro number sax ah");
            }
        } else {
            System.out.println("\nfadlan dooro number sax ah");
        }
    }

    public static void mifiMenu() {
        System.out.println("\nMifi Packages");
        System.out.println("1. Isbuucle");
        System.out.println("2. Maalinle");
        System.out.println("3. Bille");
        System.out.print("Dooro: ");
        int mifiChoice = input.nextInt();

        double price = 0;

        if (mifiChoice == 1) {
            System.out.println("\nIsbuucle");
            System.out.println("1. $10 20GB");
            System.out.println("2. $15 40GB");
            System.out.println("3. $5 7GB");
            System.out.print("Dooro: ");
            int subChoice = input.nextInt();
            if (subChoice == 1) price = 10;
            else if (subChoice == 2) price = 15;
            else if (subChoice == 3) price = 5;
            else { System.out.println("\nfadlan dooro number sax ah"); return; }
        } else if (mifiChoice == 2) {
            System.out.println("\nMaalinle");
            System.out.println("1. $1 2GB");
            System.out.println("2. $2 5GB");
            System.out.print("Dooro: ");
            int subChoice = input.nextInt();
            if (subChoice == 1) price = 1;
            else if (subChoice == 2) price = 2;
            else { System.out.println("\nfadlan dooro number sax ah"); return; }
        } else if (mifiChoice == 3) {
            System.out.println("\nBille");
            System.out.println("1. $25 70GB");
            System.out.println("2. $35 110GB");
            System.out.println("3. $50 180GB");
            System.out.print("Dooro: ");
            int subChoice = input.nextInt();
            if (subChoice == 1) price = 25;
            else if (subChoice == 2) price = 35;
            else if (subChoice == 3) price = 50;
            else { System.out.println("\nfadlan dooro number sax ah"); return; }
        } else {
            System.out.println("\nfadlan dooro number sax ah");
            return;
        }

        input.nextLine();
        System.out.println("\nFadlan Geli MiFi User-kaaga");
        String mifiUser = input.nextLine();

        if (mifiUser.trim().isEmpty()) {
            System.out.println("\nfadlan dooro number sax ah");
            return;
        }

        if (balances[loggedInIndex] >= price) {
            balances[loggedInIndex] -= price;
            System.out.println("\nMahadsanid!.");
            lastAction = "$" + price + " Ayaad ku shubatay MiFi Package, Taariikh: 05/07/26 08:38:11";
        } else {
            System.out.println("\n Khalad: Haraagaagu kuma filna xirmadan!");
        }
    }

    public static void internetMenu() {
        System.out.println("\nInternet");
        System.out.println("1. Ku Shubo Internet");
        System.out.println("2. Ugu Shub Internet (MMT)");
        System.out.print("Dooro: ");
        int internetChoice = input.nextInt();

        if (internetChoice == 1) {
            System.out.println("\nKu Shubo Internet");
            System.out.println("1. $1 2GB");
            System.out.println("2. $2 5GB");
            System.out.println("3. $5 14GB");
            System.out.println("4. $10 30GB");
            System.out.println("5. $20 65GB");
            System.out.println("6. $40 140GB");
            System.out.print("Dooro: ");
            int packageChoice = input.nextInt();

            double price = 0;
            String packageName = "";

            if (packageChoice == 1) { price = 1; packageName = "$1 2GB"; }
            else if (packageChoice == 2) { price = 2; packageName = "$2 5GB"; }
            else if (packageChoice == 3) { price = 5; packageName = "$5 14GB"; }
            else if (packageChoice == 4) { price = 10; packageName = "$10 30GB"; }
            else if (packageChoice == 5) { price = 20; packageName = "$20 65GB"; }
            else if (packageChoice == 6) { price = 40; packageName = "$40 140GB"; }
            else { System.out.println("\nfadlan dooro number sax ah"); return; }

            System.out.println("\nMa hubtaa inaad u shubtid " + packageName + "?");
            System.out.println("1. Haa");
            System.out.println("2. Maya");
            System.out.print("Dooro: ");
            int confirm = input.nextInt();

            if (confirm == 1) {
                if (balances[loggedInIndex] >= price) {
                    balances[loggedInIndex] -= price;
                    System.out.println("\nMahadsanid!.");
                    lastAction = "$" + price + " Ayaad ku shubatay Internet, Taariikh: 05/07/26 08:40:02";
                } else {
                    System.out.println("\n[X] Khalad: Haraagaagu kuma filna xirmadan!");
                }
            } else if (confirm == 2) {
                System.out.println("\nMahadsanid!.");
            } else {
                System.out.println("\nfadlan dooro number sax ah");
            }

        } else if (internetChoice == 2) {
            input.nextLine();
            System.out.println("\nFadlan Geli Mobile-ka");
            String targetPhone = input.nextLine();

            if (targetPhone.contains(" ") || !targetPhone.matches("[0-9]+") || targetPhone.isEmpty()) {
                System.out.println("\nInvalid input format(dataType)\nFadlan Geli Mobile-ka");
                return;
            }

            System.out.println("\nFadlan Geli lacagta");
            double amount = input.nextDouble();

            System.out.println("\nMa hubtaa inaad $" + amount + " ugu shubtid " + targetPhone + "?");
            System.out.println("1. Haa");
            System.out.println("2. Maya");
            System.out.print("Dooro: ");
            int confirm = input.nextInt();

            if (confirm == 1) {
                if (balances[loggedInIndex] >= amount) {
                    balances[loggedInIndex] -= amount;
                    System.out.println("\nMahadsanid!.");
                    lastAction = "$" + amount + " Ayaad ugu shubtay Internet " + targetPhone + ", Taariikh: 05/07/26 08:42:19";
                } else {
                    System.out.println("\n Khalad: Haraagaagu kuma filna!");
                }
            } else if (confirm == 2) {
                System.out.println("\nMahadsanid!.");
            } else {
                System.out.println("\nfadlan dooro number sax ah");
            }
        } else {
            System.out.println("\nfadlan dooro number sax ah");
        }
    }

    // 3. BIXI BIIL
    public static void billPaymentMenu() {
        System.out.println("\nBixi Biil");
        System.out.println("1. Post Paid");
        System.out.println("2. Ku libso");
        System.out.print("Dooro: ");
        int mainChoice = input.nextInt();

        if (mainChoice == 1) {
            System.out.println("\nPost Paid");
            System.out.println("1. Ogow Biilka.");
            System.out.println("2. Bixi Biil.");
            System.out.println("3. Ka Bixi Biil");
            System.out.print("Dooro: ");
            int postPaidChoice = input.nextInt();

            if (postPaidChoice == 1) {
                System.out.println("\nerror occurred, please try again later");
            } else if (postPaidChoice == 2) {
                System.out.println("\nFadlan Geli lacagta");
                double amount = input.nextDouble();

                String formattedAmount = String.format("%02d", (int) amount);
                System.out.println("\nMa Hubtaa inaad bixisid bill lacagtiisu tahay: $" + formattedAmount + " ?");
                System.out.println("1 Haa");
                System.out.println("2 Maya");
                System.out.print("Dooro: ");
                int confirm = input.nextInt();

                if (confirm == 1) {
                    if (balances[loggedInIndex] >= amount) {
                        balances[loggedInIndex] -= amount;
                        System.out.println("\nMahadsanid!.");
                        lastAction = "$" + amount + " Ayaad u bixisay Post Paid Bill, Taariikh: 05/07/26 08:45:00";
                    } else {
                        System.out.println("\nKhalad: Haraagaagu kuma filna biilkan!");
                    }
                } else if (confirm == 2) {
                    System.out.println("\nMahadsanid!.");
                } else {
                    System.out.println("\nfadlan dooro number sax ah");
                }
            } else if (postPaidChoice == 3) {
                input.nextLine();
                System.out.println("\nFadlan Geli Mobile-ka");
                String targetPhone = input.nextLine();

                if (targetPhone.contains(" ") || !targetPhone.matches("[0-9]+") || targetPhone.isEmpty()) {
                    System.out.println("\nInvalid input format(dataType)\nFadlan Geli Mobile-ka");
                    return;
                }

                System.out.println("\nFadlan Geli lacagta");
                double amount = input.nextDouble();

                String formattedAmount = String.format("%02d", (int) amount);
                System.out.println("\nMa Hubtaa inaad bixisid bill lacagtiisu tahay: $" + formattedAmount + " oo laga rabo tel No " + targetPhone + " ?");
                System.out.println("1 Haa");
                System.out.println("2 Maya");
                System.out.print("Dooro: ");
                int confirm = input.nextInt();

                if (confirm == 1) {
                    if (balances[loggedInIndex] >= amount) {
                        balances[loggedInIndex] -= amount;
                        System.out.println("\nMahadsanid!.");
                        lastAction = "$" + amount + " Ayaad ka bixisay Biil nambarka " + targetPhone + ", Taariikh: 05/07/26 08:46:12";
                    } else {
                        System.out.println("\n Khalad: Haraagaagu kuma filna biilkan!");
                    }
                } else if (confirm == 2) {
                    System.out.println("\nMahadsanid!.");
                } else {
                    System.out.println("\nfadlan dooro number sax ah");
                }
            } else {
                System.out.println("\nfadlan dooro number sax ah");
            }

        } else if (mainChoice == 2) {
            input.nextLine();
            System.out.println("\nFadlan Geli Aqoonsiga Ganacsiga");
            String merchantId = input.nextLine();

            if (merchantId.contains(" ") || !merchantId.matches("[0-9]+") || merchantId.isEmpty()) {
                System.out.println("\nInvalid input format(dataType)\nFadlan Geli Aqoonsiga Ganacsiga");
                return;
            }

            System.out.println("\nFadlan Geli lacagta");
            double amount = input.nextDouble();

            String formattedAmount = String.format("%02d", (int) amount);
            System.out.println("\nMa Hubtaa inaad bixisid bill lacagtiisu tahay: $" + formattedAmount + " oo loo bixinayo Ganacsiga " + merchantId + " ?");
            System.out.println("1 Haa");
            System.out.println("2 Maya");
            System.out.print("Dooro: ");
            int confirm = input.nextInt();

            if (confirm == 1) {
                if (balances[loggedInIndex] >= amount) {
                    balances[loggedInIndex] -= amount;
                    System.out.println("\nMahadsanid!.");
                    lastAction = "$" + amount + " Ayaad u bixisay Ganacsiga " + merchantId + ", Taariikh: 05/07/26 08:48:30";
                    lastMerchant = lastAction;
                } else {
                    System.out.println("\n Khalad: Haraagaagu kuma filna biilkan!");
                }
            } else if (confirm == 2) {
                System.out.println("\nMahadsanid!.");
            } else {
                System.out.println("\nfadlan dooro number sax ah");
            }
        } else {
            System.out.println("\nfadlan dooro number sax ah");
        }
    }

    // 4. U WAREEJI EVCPLUS
    public static void transferEVCPlusMenu() {
        input.nextLine();
        System.out.println("\nFadlan Geli Mobile-ka");
        String targetPhone = input.nextLine();

        if (targetPhone.contains(" ") || !targetPhone.matches("[0-9]+") || targetPhone.isEmpty()) {
            System.out.println("\nInvalid input format(dataType)\nFadlan Geli Mobile-ka");
            return;
        }

        System.out.println("\nFadlan Geli lacagta");
        double amount = input.nextDouble();

        String formattedAmount = String.format("%02d", (int) amount);
        System.out.println("\nMa hubtaa inaad $" + formattedAmount + " u wareejisid " + targetPhone + "?");
        System.out.println("1. Haa");
        System.out.println("2. Maya");
        System.out.print("Dooro: ");
        int confirm = input.nextInt();

        if (confirm == 1) {
            if (balances[loggedInIndex] >= amount) {
                balances[loggedInIndex] -= amount;
                System.out.println("\nMahadsanid!.");
                System.out.println("[Notice] Waxaad $" + formattedAmount + " u wareejisay nambarka " + targetPhone + ".");

                lastAction = "$" + formattedAmount + " Ayaad u wareejisay " + targetPhone + ", Taariikh: 05/07/26 09:46:41";
                lastTransfer = lastAction;
            } else {
                System.out.println("\n Khalad: Haraagaagu kuma filna wareejintan!");
            }
        } else if (confirm == 2) {
            System.out.println("\nMahadsanid!.");
        } else {
            System.out.println("\nfadlan dooro number sax ah");
        }
    }

    // 5. WARBIXIN KOOBAN
    public static void statementMenu() {
        System.out.println("\nWarbixin Kooban");
        System.out.println("1. Last Action");
        System.out.println("2. Wareejintii u dambsay");
        System.out.println("3. Iibsashadii u dambeysay");
        System.out.println("4. Last 3 Actions");
        System.out.println("5. Email Me My Activity");
        System.out.print("Dooro: ");
        int statementChoice = input.nextInt();

        switch (statementChoice) {
            case 1:
                System.out.println("\n" + lastAction);
                break;
            case 2:
                System.out.println("\nStatementiga :");
                System.out.println("1.U dirtay");
                System.out.println("2.Kaheshay");
                System.out.print("Dooro: ");
                int transChoice = input.nextInt();

                if (transChoice == 1) {
                    input.nextLine();
                    System.out.println("\nFadlan Geli Mobile-ka");
                    String phoneLog = input.nextLine();
                    System.out.println("\noperation succeeded\nNo Transactions to display!");
                } else if (transChoice == 2) {
                    input.nextLine();
                    System.out.println("\nFadlan Geli Mobile-ka");
                    String phoneLog = input.nextLine();
                    System.out.println("\noperation succeeded\nNo Transactions to display!");
                } else {
                    System.out.println("\nfadlan dooro number sax ah");
                }
                break;
            case 3:
                input.nextLine();
                System.out.println("\nFadlan Geli aqoonsiga ganacsiga");
                String merchantLogId = input.nextLine();

                if (merchantLogId.contains(" ") || !merchantLogId.matches("[0-9]+") || merchantLogId.isEmpty()) {
                    System.out.println("\nInvalid input format(dataType)\nFadlan Geli aqoonsiga ganacsiga");
                    break;
                }
                System.out.println("\n" + lastMerchant);
                break;
            case 4:
                System.out.println("\nYour mini statement has been sent as SMS to your registered mobile no");
                System.out.println("OK");

                System.out.println("\n--- [SMS Message Received] ---");
                System.out.println("Sender: 192");
                System.out.println("Message: " + smsHistory);
                System.out.println("------------------------------");
                break;
            case 5:
                input.nextLine();
                System.out.println("\nFadlan Geli email kaaga");
                String userEmail = input.nextLine();

                System.out.println("\nFadlan Geli taariikhda hore (MAALIN/BISHA/SANAD, e.g: 01/04/2017)");
                String startDate = input.nextLine();

                System.out.println("\nFadlan Geli taariikhda danbe (MAALIN/BISHA/SANAD, e.g: 30/04/2017)");
                String endDate = input.nextLine();

                System.out.println("\nyour request is being processed and the activity will be emailed to " + userEmail);
                System.out.println("OK");
                break;
            default:
                System.out.println("\nfadlan dooro number sax ah");
        }
    }

    // 6. SALAAM BANK
    public static void salaamBankMenu() {
        System.out.println("\nSalaam Bank");
        System.out.println("1. Itus Haraaga");
        System.out.println("2. Lacag dhigasho");
        System.out.println("3. Lacag qaadasho");
        System.out.println("4. Ka Wareeji EVCPlus");
        System.out.print("Dooro: ");
        int bankChoice = input.nextInt();

        if (bankChoice >= 1 && bankChoice <= 3) {
            System.out.println("\nAccounts Not Found");
            System.out.println("OK");
        } else if (bankChoice == 4) {
            System.out.println("\nFadlan dooro xisaabta Bangiga");
            System.out.println("1. SALAAM SOMALI BANK");
            System.out.println("2. Salaam Sch");
            System.out.println("3. Bank Beeraha");
            System.out.println("4. MyBank");
            System.out.println("5. Bulsho Development Bank");
            System.out.println("6. Idman Community Bank");
            System.out.println("7. Galaxy International Bank");
            System.out.print("Dooro: ");
            int selectedBank = input.nextInt();

            if (selectedBank >= 1 && selectedBank <= 7) {
                String bankName = "";
                switch (selectedBank) {
                    case 1: bankName = "SALAAM SOMALI BANK";
                    break;
                    case 2: bankName = "Salaam Sch";
                    break;
                    case 3: bankName = "Bank Beeraha";
                    break;
                    case 4: bankName = "MyBank";
                    break;
                    case 5: bankName = "Bulsho Development Bank";
                    break;
                    case 6: bankName = "Idman Community Bank";
                    break;
                    case 7: bankName = "Galaxy International Bank";
                    break;
                }

                input.nextLine();
                System.out.println("\nFadlan Geli xisaabta (Account Number):");
                String accountNumber = input.nextLine();

                if (accountNumber.trim().isEmpty() || !accountNumber.matches("[0-9]+")) {
                    System.out.println("\nInvalid Account Number!");
                    return;
                }

                System.out.println("\nFadlan Geli lacagta:");
                double amount = input.nextDouble();

                if (amount <= 0 || amount > balances[loggedInIndex]) {
                    System.out.println("\n Khalad: Haraagaagu kuma filna!");
                    return;
                }

                System.out.println("\nMa hubtaa inaad $" + amount + " u wareejiso Koontada: " + accountNumber + " ee " + bankName + "?");
                System.out.println("1. Haa");
                System.out.println("2. Maya");
                System.out.print("Dooro: ");
                int confirm = input.nextInt();

                if (confirm == 1) {
                    balances[loggedInIndex] -= amount;
                    System.out.println("\nMahadsanid!.");
                    System.out.println("Waxaad $" + amount + " u wareejisay " + bankName + " (Account: " + accountNumber + ").");
                    lastAction = "$" + amount + " Ayaad u wareejisay bangiga " + bankName + ", Taariikh: 05/07/26 09:20:00";
                } else {
                    System.out.println("\nMahadsanid!.");
                }
            } else {
                System.out.println("\nfadlan dooro number sax ah");
            }
        } else {
            System.out.println("\nfadlan dooro number sax ah");
        }
    }

    // 7. MAAREYNTA
    public static void managementMenu() {
        System.out.println("\nMaareynta");
        System.out.println("1. Bedel PIN");
        System.out.println("2. Bedel Luqadda");
        System.out.println("3. Wakiilada");
        System.out.println("4. Kala bixidda Lacagta");
        System.out.println("5. Ku xir Adeeg");
        System.out.print("Dooro: ");
        int mgmtChoice = input.nextInt();

        switch (mgmtChoice) {
            case 1:
                input.nextLine();
                System.out.println("\nFadlan geli PIN-kaaga hore:");
                String oldPin = input.nextLine();

                if (!oldPin.equals(pins[loggedInIndex])) {
                    System.out.println("\nPIN-kaaga hore waa khaldan yahay!");
                    break;
                }

                System.out.println("\nFadlan geli PIN-ka cusub (4 nambar):");
                String newPin = input.nextLine();
                System.out.println("\nFadlan ku celi PIN-ka cusub:");
                String confirmNewPin = input.nextLine();

                if (newPin.equals(confirmNewPin) && newPin.matches("[0-9]{4}")) {
                    pins[loggedInIndex] = newPin;
                    System.out.println("\nPIN-kaaga si guul leh ayaa loo bedelay!");
                    System.out.println("OK");
                } else {
                    System.out.println("\nPIN-ku isma laha ama qaabka ayaa khaldan!");
                }
                break;

            case 2:
                System.out.println("\nFadlan dooro luqadda / Choose Language:");
                System.out.println("1. Somali");
                System.out.println("2. English");
                System.out.print("Dooro: ");
                int langChoice = input.nextInt();
                if (langChoice == 1 || langChoice == 2) {
                    System.out.println("\nLuqadda si guul leh ayaa loo bedelay!");
                    System.out.println("OK");
                } else {
                    System.out.println("\nfadlan dooro number sax ah");
                }
                break;

            case 3:
                System.out.println("\nAdeegga Wakiilada");
                System.out.println("1. Raadi Wakiilka u dhow");
                System.out.println("2. Liiska Wakiiladaada");
                System.out.print("Dooro: ");
                int agentChoice = input.nextInt();
                System.out.println("\nAdeeggan hadda diyaar ma aha, fadlan isku day dib laek.");
                System.out.println("OK");
                break;

            case 4:
                input.nextLine();
                System.out.println("\nFadlan geli aqoonsiga Agent-ka (Agent ID):");
                String agentId = input.nextLine();
                System.out.println("\nFadlan geli lacagta aad la baxayso:");
                double cashOutAmount = input.nextDouble();

                if (cashOutAmount > 0 && cashOutAmount <= balances[loggedInIndex]) {
                    balances[loggedInIndex] -= cashOutAmount;
                    System.out.println("\nKala bixidda lacagta waa lagu guuleystay. Waxaad la baxday $" + cashOutAmount);
                    System.out.println("OK");
                    lastAction = "$" + cashOutAmount + " Ayaad ugala baxday Agent " + agentId + ", Taariikh: 05/07/26 09:25:11";
                } else {
                    System.out.println("\nHaraagaagu kuma filna!");
                }
                break;

            case 5:
                System.out.println("\nKu xir Adeegyo kale");
                System.out.println("1. Kaarka Shidaalka");
                System.out.println("2. Adeegga Daryeel");
                System.out.print("Dooro: ");
                int serviceChoice = input.nextInt();
                System.out.println("\nCodsigaaga waa la diwaangeliyey.");
                System.out.println("OK");
                break;

            default:
                System.out.println("\nfadlan dooro number sax ah");
        }
    }

    // 8. BILL PAYMENT (KORONTO & BIYO)
    public static void billPaymentServiceMenu() {
        System.out.println("\nBill Payment");
        System.out.println("1. Ku shubo koronto");
        System.out.println("2. Ka bixi Koronto");
        System.out.println("3. Bixi Biilka biyaha");
        System.out.print("Dooro: ");
        int billChoice = input.nextInt();

        switch (billChoice) {
            case 1:
                input.nextLine();
                System.out.println("\nFadlan geli nambarka Mitirka (Meter No):");
                String meterNo1 = input.nextLine();

                if (meterNo1.trim().isEmpty() || !meterNo1.matches("[0-9]+")) {
                    System.out.println("\nNambarka Mitirku waa khaldan yahay!");
                    break;
                }

                System.out.println("\nFadlan geli lacagta:");
                double amount1 = input.nextDouble();

                if (amount1 <= 0 || amount1 > balances[loggedInIndex]) {
                    System.out.println("\n Khalad: Haraagaagu kuma filna!");
                    break;
                }

                System.out.println("\nMa hubtaa inaad $" + amount1 + " ugu shubto Mitirka: " + meterNo1 + "?");
                System.out.println("1. Haa");
                System.out.println("2. Maya");
                System.out.print("Dooro: ");
                int confirm1 = input.nextInt();

                if (confirm1 == 1) {
                    balances[loggedInIndex] -= amount1;
                    long token = (long) (Math.random() * 9000000000000000L) + 1000000000000000L;
                    System.out.println("\nMahadsanid!.");
                    System.out.println("EVCPlus: Waxaad ku shubatay $" + amount1 + " oo Koronto ah.");
                    System.out.println("Token-kaaga waa: " + token);
                    lastAction = "$" + amount1 + " Ayaad ku shubatay Koronto Mitirka " + meterNo1 + ", Taariikh: 05/07/26 09:30:00";
                } else {
                    System.out.println("\nMahadsanid!.");
                }
                break;

            case 2:
                input.nextLine();
                System.out.println("\nFadlan geli nambarka Mitirka qofka kale:");
                String meterNo2 = input.nextLine();

                if (meterNo2.trim().isEmpty() || !meterNo2.matches("[0-9]+")) {
                    System.out.println("\nNambarka Mitirku waa khaldan yahay!");
                    break;
                }

                System.out.println("\nFadlan geli lacagta:");
                double amount2 = input.nextDouble();

                if (amount2 <= 0 || amount2 > balances[loggedInIndex]) {
                    System.out.println("\n Khalad: Haraagaagu kuma filna!");
                    break;
                }

                System.out.println("\nMa hubtaa inaad ka bixiso $" + amount2 + " Mitirka nambarkiisu yahay " + meterNo2 + "?");
                System.out.println("1. Haa");
                System.out.println("2. Maya");
                System.out.print("Dooro: ");
                int confirm2 = input.nextInt();

                if (confirm2 == 1) {
                    balances[loggedInIndex] -= amount2;
                    System.out.println("\nMahadsanid!.");
                    System.out.println("EVCPlus: Waxaad $" + amount2 + " ka bixisay korontada Mitirka " + meterNo2);
                    lastAction = "$" + amount2 + " Ayaad ka bixisay Koronto Mitirka " + meterNo2 + ", Taariikh: 05/07/26 09:32:15";
                } else {
                    System.out.println("\nMahadsanid!.");
                }
                break;

            case 3:
                input.nextLine();
                System.out.println("\nFadlan geli Nambarka Macmiilka biyaha (Account No):");
                String waterAcc = input.nextLine();

                if (waterAcc.trim().isEmpty() || !waterAcc.matches("[0-9]+")) {
                    System.out.println("\nNambarka xisaabtu waa khaldan yahay!");
                    break;
                }

                System.out.println("\nFadlan geli lacagta:");
                double amount3 = input.nextDouble();

                if (amount3 <= 0 || amount3 > balances[loggedInIndex]) {
                    System.out.println("\n Khalad: Haraagaagu kuma filna!");
                    break;
                }

                System.out.println("\nMa hubtaa inaad bixiso $" + amount3 + " oo biilka biyaha Account: " + waterAcc + "?");
                System.out.println("1. Haa");
                System.out.println("2. Maya");
                System.out.print("Dooro: ");
                int confirm3 = input.nextInt();

                if (confirm3 == 1) {
                    balances[loggedInIndex] -= amount3;
                    System.out.println("\nMahadsanid!.");
                    System.out.println("EVCPlus: Waxaad si guul leh u bixisay biilka biyaha oo ah $" + amount3);
                    lastAction = "$" + amount3 + " Ayaad u bixisay Biilka Biyaha (Acc: " + waterAcc + "), Taariikh: 05/07/26 09:34:00";
                } else {
                    System.out.println("\nMahadsanid!.");
                }
                break;

            default:
                System.out.println("\nfadlan dooro number sax ah");
        }
    }
}