import model.Asset;
import model.FinancialGoal;
import model.User;
import model.FinancialReport;

import repository.AssetRepository;
import repository.GoalRepository;
import repository.UserRepository;

import service.ReportService;
import service.AuthService;
import service.GoalService;
import service.PortfolioService;
import service.ZakatService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static User currentUser = null;

    private static UserRepository userRepository = new UserRepository();
    private static AssetRepository assetRepository = new AssetRepository();
    private static GoalRepository goalRepository = new GoalRepository();

    private static AuthService authService = new AuthService(userRepository);
    private static PortfolioService portfolioService = new PortfolioService(assetRepository);
    private static GoalService goalService = new GoalService(goalRepository);
    private static ZakatService zakatService = new ZakatService(assetRepository);
    private static ReportService reportService = new ReportService(
            assetRepository, goalRepository, zakatService);

    public static void main(String[] args) {
        System.out.println("Welcome to InvestWise ");

        initializeSampleUsers();

        while (true) {
            if (currentUser == null) {
                showAuthMenu();
            } else {
                showMainMenu();
            }
        }
    }

    private static void showAuthMenu() {
        System.out.println("1. Sign up");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                registerUser();
                break;
            case 2:
                loginUser();
                break;
            case 3:
                System.out.println("Goodbye!");
                System.exit(0);
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }

    private static void showMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Add Asset");
        System.out.println("2. View/Edit Assets");
        System.out.println("3. Add Financial Goal");
        System.out.println("4. View Financial Goals");
        System.out.println("5. Calculate Zakat");
        System.out.println("6. Generate Financial Report");
        System.out.println("7. Logout");
        System.out.print("Choose an option: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        switch (choice) {
            case 1:
                addAsset();
                break;
            case 2:
                manageAssets();
                break;
            case 3:
                addFinancialGoal();
                break;
            case 4:
                viewFinancialGoals();
                break;
            case 5:
                calculateZakat();
                break;
            case 6:
                generateFinancialReport();
                break;
            case 7:
                currentUser = null;
                System.out.println("Logged out successfully.");
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }

    private static void registerUser() {
        System.out.println("\n=== User Registration ===");


        String name;
        while (true) {
            System.out.print("Enter your name: ");
            name = scanner.nextLine();
            if (authService.isValidName(name)) {
                break;
            }
            System.out.println("Invalid name. Name cannot be empty.");
        }


        String email;
        while (true) {
            System.out.print("Enter your email: ");
            email = scanner.nextLine();
            if (authService.isValidEmail(email)) {
                break;
            }
            System.out.println("Invalid email. Please enter a valid Gmail address.");
        }


        String username;
        while (true) {
            System.out.print("Choose a username: ");
            username = scanner.nextLine();
            if (authService.isValidUsername(username)) {
                break;
            }
            System.out.println("Invalid username. Either empty or already taken.");
        }


        String password;
        while (true) {
            System.out.print("Choose a password (min 8 chars): ");
            password = scanner.nextLine();
            if (authService.isValidPassword(password)) {
                break;
            }
            System.out.println("Invalid password. Must be at least 8 characters.");
        }


        String confirmPassword;
        while (true) {
            System.out.print("Confirm Password: ");
            confirmPassword = scanner.nextLine();
            if (authService.doPasswordsMatch(password, confirmPassword)) {
                break;
            }
            System.out.println("Passwords do not match. Please try again.");

            while (true) {
                System.out.print("Choose a password (min 8 chars): ");
                password = scanner.nextLine();
                if (authService.isValidPassword(password)) {
                    break;
                }
                System.out.println("Invalid password. Must be at least 8 characters.");
            }
        }


        boolean success = authService.registerUser(name, email, username, password, confirmPassword);

        if (success) {
            System.out.println("Registration successful! You can now login.");
        } else {
            System.out.println("Registration failed. Please try again.");
        }
    }

    private static void loginUser() {
        System.out.println("\n=== User Login ===");

        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        currentUser = authService.login(username, password);

        if (currentUser != null) {
            System.out.println("Login successful! Welcome, " + currentUser.getName() + ".");
        } else {
            System.out.println("Login failed. Invalid username or password.");
        }
    }

    private static void addAsset() {
        System.out.println("\n=== Add New Asset ===");


        String type;
        while (true) {
            System.out.println("Asset Types: Stocks, Real Estate, Crypto, Gold");
            System.out.print("Enter asset type: ");
            type = scanner.nextLine().trim();
            if (!type.isEmpty()) {
                break;
            }
            System.out.println(" Asset type cannot be empty. Please try again.");
        }


        String name;
        while (true) {
            System.out.print("Enter asset name: ");
            name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                break;
            }
            System.out.println(" Asset name cannot be empty. Please try again.");
        }

        double quantity;
        while (true) {
            System.out.print("Enter quantity: ");
            try {
                quantity = scanner.nextDouble();
                if (quantity > 0) {
                    break;
                }
                System.out.println(" Quantity must be greater than 0. Please try again.");
            } catch (Exception e) {
                System.out.println(" Invalid input. Please enter a valid number.");
                scanner.nextLine(); // Clear invalid input
            }
        }


        double price;
        while (true) {
            System.out.print("Enter purchase price: ");
            try {
                price = scanner.nextDouble();
                if (price > 0) {
                    break;
                }
                System.out.println(" Price must be greater than 0. Please try again.");
            } catch (Exception e) {
                System.out.println(" Invalid input. Please enter a valid number.");
                scanner.nextLine(); // Clear invalid input
            }
        }
        scanner.nextLine(); // consume newline


        LocalDate purchaseDate;
        while (true) {
            System.out.print("Enter purchase date (YYYY-MM-DD): ");
            String dateStr = scanner.nextLine().trim();
            try {
                purchaseDate = LocalDate.parse(dateStr);
                break;
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD format.");
            }
        }

        boolean success = portfolioService.addAsset(
                currentUser.getId(), name, type, quantity, purchaseDate, price);

        if (success) {
            System.out.println("Asset added successfully!");
        } else {
            System.out.println("Failed to add asset. Please try again.");
        }
    }
    private static void manageAssets() {
        while (true) {

            List<Asset> assets = portfolioService.getUserAssets(currentUser.getId());

            if (assets.isEmpty()) {
                System.out.println("You don't have any assets yet.");
                return;
            }

            System.out.println("\n=== Your Assets ===");
            for (int i = 0; i < assets.size(); i++) {
                Asset asset = assets.get(i);
                System.out.printf("%d. %s (%s) - Qty: %.2f, Price: %.2f, Date: %s\n",
                        i + 1, asset.getName(), asset.getType(),
                        asset.getQuantity(), asset.getPurchasePrice(), asset.getPurchaseDate());
            }

            System.out.println("\nOptions:");
            System.out.println("1. Edit Asset");
            System.out.println("2. Remove Asset");
            System.out.println("3. Back to Main Menu");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                case 2:
                    System.out.print("Enter asset number to " + (choice == 1 ? "edit" : "remove") + ": ");
                    int assetIndex;
                    try {
                        assetIndex = scanner.nextInt() - 1;
                        scanner.nextLine(); // consume newline
                    } catch (Exception e) {
                        System.out.println("Invalid asset number.");
                        scanner.nextLine(); // clear invalid input
                        continue;
                    }

                    if (assetIndex < 0 || assetIndex >= assets.size()) {
                        System.out.println("Invalid asset number.");
                        continue;
                    }

                    Asset asset = assets.get(assetIndex);
                    if (choice == 1) {
                        editAsset(asset);
                    } else {
                        boolean success = portfolioService.removeAsset(asset.getId());
                        System.out.println(success ? "Asset removed successfully." : "Failed to remove asset.");

                    }
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    private static void editAsset(Asset asset) {
        System.out.println("\n=== Edit Asset ===");
        System.out.println("Current values:");
        System.out.printf("Name: %s\nType: %s\nQuantity: %.2f\nPrice: %.2f\nDate: %s\n",
                asset.getName(), asset.getType(), asset.getQuantity(),
                asset.getPurchasePrice(), asset.getPurchaseDate());

        System.out.print("Enter new name (leave blank to keep current): ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) asset.setName(name);

        System.out.print("Enter new type (leave blank to keep current): ");
        String type = scanner.nextLine();
        if (!type.isEmpty()) asset.setType(type);

        System.out.print("Enter new quantity (0 to keep current): ");
        double quantity = scanner.nextDouble();
        if (quantity > 0) asset.setQuantity(quantity);

        System.out.print("Enter new price (0 to keep current): ");
        double price = scanner.nextDouble();
        if (price > 0) asset.setPurchasePrice(price);
        scanner.nextLine(); // consume newline

        System.out.print("Enter new date (YYYY-MM-DD, leave blank to keep current): ");
        String dateStr = scanner.nextLine();
        if (!dateStr.isEmpty()) {
            LocalDate newDate = LocalDate.parse(dateStr);
            asset.setPurchaseDate(newDate);
        }

        boolean success = portfolioService.updateAsset(
                asset.getId(), asset.getName(), asset.getType(),
                asset.getQuantity(), asset.getPurchaseDate(), asset.getPurchasePrice());

        if (success) {
            System.out.println("Asset updated successfully!");
        } else {
            System.out.println("Failed to update asset.");
        }
    }

    private static void addFinancialGoal() {
        System.out.println("\n=== Add Financial Goal ===");

        String type;

        System.out.println("Goal Types: Retirement, Wealth Accumulation");
        System.out.print("Enter goal type: ");
        type = scanner.nextLine().trim();

        String name;
        while (true) {
            System.out.print("Enter goal name: ");
            name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                break;
            }
            System.out.println(" Goal name cannot be empty. Please try again.");
        }


        double targetAmount;
        while (true) {
            System.out.print("Enter target amount: ");
            try {
                targetAmount = scanner.nextDouble();
                if (targetAmount > 0) {
                    scanner.nextLine(); // consume newline
                    break;
                }
                System.out.println(" Target amount must be greater than 0. Please try again.");
            } catch (Exception e) {
                System.out.println(" Invalid input. Please enter a valid number.");
                scanner.nextLine(); // Clear invalid input
            }
        }
        LocalDate deadline;
        while (true) {
            System.out.print("Enter deadline (YYYY-MM-DD): ");
            String dateStr = scanner.nextLine().trim();
            try {
                deadline = LocalDate.parse(dateStr);
                if (deadline.isAfter(LocalDate.now())) {
                    break;
                }
                System.out.println(" Deadline must be in the future. Please try again.");
            } catch (Exception e) {
                System.out.println(" Invalid date format. Please use YYYY-MM-DD format.");
            }
        }

        boolean success = goalService.addGoal(
                currentUser.getId(), name, type, targetAmount, deadline);

        if (success) {
            System.out.println("Financial goal added successfully!");
        } else {
            System.out.println("Failed to add goal. Please try again.");
        }
    }

    private static void viewFinancialGoals() {
        List<FinancialGoal> goals = goalService.getUserGoals(currentUser.getId());

        if (goals.isEmpty()) {
            System.out.println("You don't have any financial goals yet.");
            return;
        }

        System.out.println("\n=== Your Financial Goals ===");
        for (FinancialGoal goal : goals) {
            System.out.printf("- %s (%s)\n  Target: %.2f\n  Deadline: %s\n",
                    goal.getName(), goal.getType(), goal.getTargetAmount(),
                    goal.getDeadline());
        }
    }

    private static void calculateZakat() {
        double zakatAmount = zakatService.calculateZakatForUser(currentUser.getId());

        System.out.println("\n=== Zakat Calculation ===");
        System.out.printf("Your estimated zakat obligation is: %.2f EGP\n", zakatAmount);
        System.out.println("(Based on 2.5% of your zakatable assets)");
    }


    private static void generateFinancialReport() {
        System.out.println("\n=== Generate Financial Report ===");

        // Generate the report
        FinancialReport report = reportService.generateFinancialReport(currentUser.getId());

        // Display report summary
        System.out.println("\n=== Report Summary ===");
        System.out.printf("Total Assets Value: %.2f EGP\n", report.getTotalAssetsValue());
        System.out.printf("Zakat Obligation: %.2f EGP\n", report.getZakatObligation());
        System.out.println("Number of Assets: " + report.getAssets().size());
        System.out.println("Number of Goals: " + report.getGoals().size());
        // Export options
        System.out.println("1. Export as TXT");
        System.out.println("2. Back to Main Menu");
        System.out.print("Choose an option: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        if (choice == 1 ) {
            System.out.print("Enter file path without extension (e.g., C:/reports/my_report): ");
            String filePath = scanner.nextLine();

            boolean success = reportService.exportReportToFile(report, filePath);

            if (success) {
                System.out.println("Report exported successfully to: " + filePath + ".txt");
            } else {
                System.out.println("Failed to export report.");
            }
        }
    }

    private static void initializeSampleUsers() {

        User user1 = new User("John Doe", "john@gmail.com", "john", "Password123");
        User user2 = new User("Jane Smith", "gmail@gmail.com", "jane", "SecurePass456");


        userRepository.save(user1);
        userRepository.save(user2);



        initializeSampleData(user1.getId(), user2.getId());
    }


    private static void initializeSampleData(String userId1, String userId2) {

        portfolioService.addAsset(userId1, "Apple Stocks", "Stocks", 10,
                LocalDate.of(2023, 1, 15), 1500.50);
        portfolioService.addAsset(userId1, "Cairo Apartment", "Real Estate", 1,
                LocalDate.of(2022, 5, 20), 500000.0);
        portfolioService.addAsset(userId1, "Bitcoin", "Crypto", 0.5,
                LocalDate.of(2023, 3, 10), 12000.0);


        goalService.addGoal(userId1, "Retirement Fund", "Retirement",
                1000000.0, LocalDate.of(2040, 1, 1));


        portfolioService.addAsset(userId2, "Gold Bar", "Gold", 100,
                LocalDate.of(2023, 2, 5), 65000.0);
        portfolioService.addAsset(userId2, "Tesla Stocks", "Stocks", 5,
                LocalDate.of(2023, 4, 12), 1200.75);


        goalService.addGoal(userId2, "Wealth Building", "Wealth Accumulation",
                500000.0, LocalDate.of(2030, 12, 31));
    }

}
