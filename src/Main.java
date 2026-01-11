import ru.netology.company.Company;
import ru.netology.taxes.UsnIncome;
import ru.netology.taxes.UsnProfit;


public class Main {
    public static void main(String[] args) {
        Company company1 = new Company("ИП Пупкин с УСН по доходам", new UsnIncome());
        Company company2 = new Company("ИП Пупкин с УСН по расходам", new UsnProfit());

        company1.shiftMoney(100000);
        company1.shiftMoney(-50000);
        company1.shiftMoney(30000);
        company1.payTaxes();

        company2.shiftMoney(200000);
        company2.shiftMoney(-150000);
        company2.payTaxes();

        System.out.println("\n=== Тестирование смены системы налогообложения ===");
        company1.setTaxSystem(new UsnProfit());
        company1.shiftMoney(100000);
        company1.shiftMoney(-80000);
        company1.payTaxes();
    }
}
