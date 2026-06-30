public class Book {
    // 1. Приватные поля
    private String title;
    private String author;
    private int year;

    // 2. Конструктор, инициализирующий все поля
    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    // 3. Геттеры
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }

    // 3. Сеттеры
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setYear(int year) { this.year = year; }

    // 4. Метод displayInfo(), выводящий информацию о книге
    public void displayInfo() {
        System.out.println("Название: \"" + title + "\", Автор: " + author + ", Год издания: " + year);
    }

    // 5. Точка входа в программу
    public static void main(String[] args) {
        // Создаём первый объект с помощью конструктора
        Book book1 = new Book("Капитанская дочка", "Александр Пушкин", 1836);
        
        // Создаём второй объект
        Book book2 = new Book("Преступление и наказание", "Фёдор Достоевский", 1866);

        // Демонстрируем работу метода displayInfo()
        System.out.println("--- Список книг (вывод через displayInfo) ---");
        book1.displayInfo();
        book2.displayInfo();

        // Продемонстрируем работу геттеров и сеттеров
        System.out.println("\n--- Изменение данных через сеттер ---");
        System.out.println("Старый год издания первой книги: " + book1.getYear());
        
        // Меняем год у первой книги
        book1.setYear(1837); 
        System.out.println("Новый год издания первой книги: " + book1.getYear());
    }
}