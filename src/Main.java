public class Main {
    public static void main(String[] args) {
        User u1 = new User("Алексей", "alexeytsoy06@gmail.com", "User");
        User u2 = new User("Amir", "Amir2007@gmail.com", "Admin");

        UserManager manager = new UserManager();

        manager.addUser(u1);
        manager.addUser(u2);

        System.out.println("=== СПИСОК ПОЛЬЗОВАТЕЛЕЙ ===");
        for (User u : manager.getUsers()) {
            System.out.println(u.getName() + " | " + u.getEmail() + " | роль: " + u.getRole());
        }

        System.out.println("\n=== ОБНОВЛЕНИЕ ПОЛЬЗОВАТЕЛЯ ===");
        User updatedU1 = new User("Алексей", "alexeytsoy06@gmail.com", "User");
        manager.updateUser(u1, updatedU1);

        for (User u : manager.getUsers()) {
            System.out.println(u.getName() + " | " + u.getEmail() + " | роль: " + u.getRole());
        }

        System.out.println("\n=== УДАЛЕНИЕ ПОЛЬЗОВАТЕЛЯ ===");
        manager.removeUser(u2);

        for (User u : manager.getUsers()) {
            System.out.println(u.getName() + " | " + u.getEmail() + " | роль: " + u.getRole());
        }
    }
}