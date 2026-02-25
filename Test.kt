```kotlin
package cinema

fun main() {
    var map: MutableList<MutableList<String>> = mutableListOf(
        mutableListOf("S", "S", "S", "S", "B"),
        mutableListOf("B", "S", "S", "B", "S"),
        mutableListOf("S", "S", "B", "S", "S")
    )
    
    var totalPurchasedTicket = 3
    var custTotal = 1

    val choice: Int = 2 // Simulating user input for buying a ticket
    
    when (choice) {
        1 -> displaySeats(map)
        2 -> {
            totalPurchasedTicket += buyTicket(map, map.size * map[0].size)
            custTotal++
        }
        3 -> showStatistics(custTotal, 10.0, totalPurchasedTicket, 48)
        else -> "Wrong input"
    }
}
```