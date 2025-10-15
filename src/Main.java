import java.util.*;

// СТРАТЕГИЯ

interface PaymentMethod {
    void pay(double amount);
}

class CardPayment implements PaymentMethod {
    private String card;

    public CardPayment(String card) {
        this.card = card;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Оплачено " + amount + " тенге картой: " + card);
    }
}

class PayPalPayment implements PaymentMethod {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(double amount) {
        System.out.println(";3 Оплачено " + amount + " тенге через PayPal (" + email + ")");
    }
}

// Оплата криптой
class CryptoPayment implements PaymentMethod {
    private String wallet;

    public CryptoPayment(String wallet) {
        this.wallet = wallet;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Переведено " + amount + " тенге с криптокошелька: " + wallet);
    }
}

class PaymentProcessor {
    private PaymentMethod method;

    public void setMethod(PaymentMethod method) {
        this.method = method;
    }

    public void process(double amount) {
        if (method == null) {
            System.out.println("Способ оплаты не выбран!");
        } else {
            method.pay(amount);
        }
    }
}

//НАБЛЮДАТЕЛЬ


// Интерфейс наблюдателя
interface Observer {
    void update(double usd, double eur);
}

interface Subject {
    void addObserver(Observer obs);
    void removeObserver(Observer obs);
    void notifyObservers();
}

// Класс хранит курсы валют и сообщает изменения
class ExchangeCenter implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private double usdRate;
    private double eurRate;

    @Override
    public void addObserver(Observer obs) {
        observers.add(obs);
    }

    @Override
    public void removeObserver(Observer obs) {
        observers.remove(obs);
    }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(usdRate, eurRate);
        }
    }

    public void changeRates(double usd, double eur) {
        usdRate = usd;
        eurRate = eur;
        System.out.println("Курсы изменились! USD = " + usd + ", EUR = " + eur);
        notifyObservers();
    }
}

// Несколько наблюдателей
class MobileApp implements Observer {
    @Override
    public void update(double usd, double eur) {
        System.out.println("Мобильное приложение: USD = " + usd + ", EUR = " + eur);
    }
}

class WebSite implements Observer {
    @Override
    public void update(double usd, double eur) {
        System.out.println("Сайт показывает новые курсы: USD = " + usd + ", EUR = " + eur);
    }
}

class BankSystem implements Observer {
    @Override
    public void update(double usd, double eur) {
        System.out.println("Банк обновил данные: USD = " + usd + ", EUR = " + eur);
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        System.out.println("Программа по шаблонам проектирования ");

        while (running) {
            System.out.println("\n-------------------------");
            System.out.println("1. Демонстрация 'Стратегия'");
            System.out.println("2. Демонстрация 'Наблюдатель'");
            System.out.println("0. Выход");
            System.out.print("Ваш выбор: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    showStrategy(sc);
                    break;
                case 2:
                    showObserver();
                    break;
                case 0:
                    running = false;
                    System.out.println("Завершение программы...");
                    break;
                default:
                    System.out.println("Неверный ввод!");
            }
        }
    }

    //стратегия\\\\
    private static void showStrategy(Scanner sc) {
        PaymentProcessor processor = new PaymentProcessor();

        System.out.println("\nВыберите способ оплаты:");
        System.out.println("1. Банковская карта");
        System.out.println("2. PayPal");
        System.out.println("3. Криптовалюта");
        System.out.print("Ваш выбор: ");
        int option = sc.nextInt();

        switch (option) {
            case 1:
                processor.setMethod(new CardPayment("1234-5678-9876-5432"));
                break;
            case 2:
                processor.setMethod(new PayPalPayment("studentka@example.com"));
                break;
            case 3:
                processor.setMethod(new CryptoPayment("0xSTUDENT123ABC"));
                break;
            default:
                System.out.println("Неизвестный способ!");
                return;
        }

        System.out.print("Введите сумму оплаты: ");
        double sum = sc.nextDouble();
        processor.process(sum);
    }

    //для наблюдателя"
    private static void showObserver() {
        ExchangeCenter center = new ExchangeCenter();

        Observer app = new MobileApp();
        Observer site = new WebSite();
        Observer bank = new BankSystem();

        center.addObserver(app);
        center.addObserver(site);
        center.addObserver(bank);

        center.changeRates(485.20, 512.15);

        center.removeObserver(site);
        System.out.println("Сайт отписался от уведомлений.");

        center.changeRates(486.70, 514.00);
    }
}
