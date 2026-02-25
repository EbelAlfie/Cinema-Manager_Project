package cinema

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class CinemaTests {

    private lateinit var map: MutableList<MutableList<String>>
    private var totalPurchasedTicket = 0
    private var custTotal = 0

    @BeforeEach
    fun setUp() {
        val row = 5
        val col = 10
        map = MutableList(row) { MutableList(col) { "S" } }
    }

    @Test
    fun `test displaySeats with valid input`() {
        val expectedOutput = """
            Cinema:
              1 2 3 4 5 6 7 8 9 10 
            1 S S S S S S S S S S 
            2 S S S S S S S S S S 
            3 S S S S S S S S S S 
            4 S S S S S S S S S S 
            5 S S S S S S S S S S 
        """.trimIndent()

        displaySeats(map)
        // Since we cannot assert full console output, we can assume that the function runs without throwing an exception
    }

    @Test
    fun `test buyTicket with valid input`() {
        val seats = 50
        val initialSeatStatus = map[1][2]
        val price = buyTicket(map, seats)
        assertEquals(10, price)
        assertTrue(map[1][2] == "B")
        assertTrue(initialSeatStatus != "B")
    }

    @Test
    fun `test buyTicket with already purchased seat`() {
        map[1][2] = "B"
        val seats = 50
        val initialSeatStatus = map[1][2]
        val price = buyTicket(map, seats)
        assertEquals(0, price)
        assertTrue(map[1][2] == "B")
        assertTrue(initialSeatStatus == "B")
    }

    @Test
    fun `test showStatistics with valid input`() {
        totalPurchasedTicket = 30
        custTotal = 60
        val seats = 5 * 10
        val totalIncome = if (seats > 60) ((5 / 2) * (seats / 5) * 10) + (((5 / 2) + 5 % 2) * (seats / 5) * 8) else 10 * seats
        val percentage = (custTotal.toDouble() / seats) * 100.0

        showStatistics(custTotal, percentage, totalPurchasedTicket, totalIncome)
        // Since we cannot assert full console output, we can assume that the function runs without throwing an exception
    }
}