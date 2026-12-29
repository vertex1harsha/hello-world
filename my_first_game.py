def play_game():
    secret = int(input("Player 1, enter a secret number from 1 to 100: "))

    while secret < 1 or secret > 100:
        secret = int(input("Enter a number from 1 to 100: "))

    print("Player 2, your turn! No peeking at the secret number.")
    attempts = 0
    guess = 0

    while guess != secret:
        guess = int(input("Guess the number: "))

        if guess < 1 or guess > 100:
            print("Enter a number from 1 to 100.")
        else:
            attempts = attempts + 1

            if guess > secret:
                print("Too high!")
            elif guess < secret:
                print("Too low!")
            else:
                print("Correct!")
                print("Total attempts:", attempts)


choice = ""

while choice != "2":
    print("\nMy First Game in Python")
    print("1. Play")
    print("2. Exit")
    choice = input("Enter your choice: ")

    if choice == "1":
        play_game()
    elif choice == "2":
        print("Thanks for playing!")
    else:
        print("Invalid choice.")
