package cinema

fun main() {
    var map: MutableList<MutableList<String>> = mutableListOf(
        mutableListOf("S", "S", "B"),
        mutableListOf("S", "S", "S"),
        mutableListOf("S", "S", "S")
    )

    val seats = 9

    // Test displaySeats function
    println("Test displaySeats:")
    displaySeats(map)
    println()

    // Test buyTicket function
    println("Test buyTicket:")
    var totalPurchasedTicket = 0
    var custTotal = 0

    var choice: Int
    do {
        println("1. Show the seats")
        println("2. Buy a ticket")
        println("3. Statistics")
        println("0. Exit")
        choice = readln().toInt()
        when (choice) {
            1 -> displaySeats(map)
            2 -> {
                totalPurchasedTicket += buyTicket(map, seats)
                custTotal++
            }
            3 -> {
                var totalIncome = if (seats > 60) ((9 / 2) * (seats / 9) * 10) + (((9 / 2) + 9 % 2) * (seats / 9) * 8) else 10 * seats
                var percentage = (custTotal.toDouble() / seats) * 100.0
                showStatistics(custTotal, percentage, totalPurchasedTicket, totalIncome)
            }
            0 -> break
            else -> println("Wrong input")
        }
    } while (choice != 0)

    // Expected output after buying a ticket
    println("Expected displaySeats:")
    val expectedMap = mutableListOf(
        mutableListOf("S", "B", "B"),
        mutableListOf("S", "S", "S"),
        mutableListOf("S", "S", "S")
    )
    displaySeats(expectedMap)
}