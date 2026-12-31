from decimal import Decimal, InvalidOperation


def add_expense(expenses):
    name = input("Expense name: ").strip()
    if not name:
        print("Expense name cannot be empty.")
        return

    try:
        amount = Decimal(input("Amount: "))
    except InvalidOperation:
        print("Enter a valid amount.")
        return

    if not amount.is_finite() or amount <= 0:
        print("Amount must be a positive number.")
        return

    if amount > Decimal("999999999.99"):
        print("Amount is too large.")
        return

    if amount != amount.quantize(Decimal("0.01")):
        print("Use at most two decimal places.")
        return

    expenses.append((name, amount))
    print("Expense added.")


def view_expenses(expenses):
    if not expenses:
        print("No expenses yet.")
        return

    for index, (name, amount) in enumerate(expenses, start=1):
        print(f"{index}. {name} - Rs. {amount:.2f}")


def show_total(expenses):
    total = Decimal("0.00")
    for name, amount in expenses:
        total += amount
    print(f"Total expenses: Rs. {total:.2f}")


def main():
    expenses = []
    print("Expense Tracker")
    print("Expenses are kept only until you exit.")

    while True:
        print("\n1. Add expense")
        print("2. View expenses")
        print("3. Total expenses")
        print("4. Exit")
        choice = input("Enter your choice: ").strip()

        if choice == "1":
            add_expense(expenses)
        elif choice == "2":
            view_expenses(expenses)
        elif choice == "3":
            show_total(expenses)
        elif choice == "4":
            print("Goodbye!")
            break
        else:
            print("Invalid choice.")


if __name__ == "__main__":
    main()
