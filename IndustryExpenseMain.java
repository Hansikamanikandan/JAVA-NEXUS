import availableamount.ExpenseOne;
import availableamount.ExpenseTwo;
import availableamount.AvailableAmount;

public class IndustryExpenseMain {
    public static void main(String[] args) {
        double availableAmount = 100000.00;

        ExpenseOne expenseOne = new ExpenseOne(25000.00);
        ExpenseTwo expenseTwo = new ExpenseTwo(18000.00);

        double totalExpense = expenseOne.getAmount() + expenseTwo.getAmount();
        AvailableAmount balance = new AvailableAmount(availableAmount);

        System.out.printf("Total available amount : Rs. %.2f%n", balance.getAmount());
        System.out.printf("Expense 1              : Rs. %.2f%n", expenseOne.getAmount());
        System.out.printf("Expense 2              : Rs. %.2f%n", expenseTwo.getAmount());
        System.out.printf("Total expenses         : Rs. %.2f%n", totalExpense);
        System.out.printf("Remaining amount       : Rs. %.2f%n",
                balance.getAmount() - totalExpense);
    }
}
