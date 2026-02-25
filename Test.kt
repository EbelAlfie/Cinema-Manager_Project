package cinema

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class CinemaTest {

    @Test
    fun testDisplaySeats() {
        val map = mutableListOf(
            mutableListOf("S", "S", "S"),
            mutableListOf("S", "S", "S")
        )
        val expectedOutput = "Cinema:\n  1 2 3 \n1 S S S \n2 S S S "
        assertEquals(expectedOutput, captureDisplaySeats(map))
    }

    @Test
    fun testBuyTicket() {
        val map = mutableListOf(
            mutableListOf("S", "S", "S"),
            mutableListOf("S", "S", "S")
        )
        var totalPurchasedTicket = 0

        assertEquals(10, buyTicket(map, 3))
        totalPurchasedTicket += 10
        assertEquals(20, buyTicket(map, 3))
        totalPurchasedTicket += 20

        val expectedOutput = "Cinema:\n  1 2 3 \n1 B S S \n2 S B S "
        assertEquals(expectedOutput, captureDisplaySeats(map))

        assertEquals(10, buyTicket(map, 3))
    }

    @Test
    fun testShowStatistics() {
        var totalPurchasedTicket = 0
        var custTotal = 0

        val expectedOutput = "Number of purchased tickets: 2\nPercentage: 6.67%\nCurrent income: $10\nTotal income: $20"
        assertEquals(expectedOutput, captureShowStatistics(custTotal, totalPurchasedTicket))
    }

    @Test
    fun testMain() {
        val input = listOf("3", "3", "1", "2", "1", "1", "3", "0")
        val expectedOutput = "Cinema:\n  1 2 3 \n1 S S S \n2 S S S \n1 B S S \n2 S B S \nNumber of purchased tickets: 2\nPercentage: 6.67%\nCurrent income: $10\nTotal income: $20"

        assertEquals(expectedOutput, captureMain(input))
    }

    private fun captureDisplaySeats(map: MutableList<MutableList<String>>): String {
        val originalPrint = System.out
        val outputStream = java.io.ByteArrayOutputStream()
        System.setOut(java.io.PrintStream(outputStream))
        displaySeats(map)
        System.setOut(originalPrint)
        return outputStream.toString().trim()
    }

    private fun captureShowStatistics(custTotal: Int, totalPurchasedTicket: Int): String {
        val originalPrint = System.out
        val outputStream = java.io.ByteArrayOutputStream()
        System.setOut(java.io.PrintStream(outputStream))
        showStatistics(custTotal, 6.67, totalPurchasedTicket, 20)
        System.setOut(originalPrint)
        return outputStream.toString().trim()
    }

    private fun captureMain(input: List<String>): String {
        val originalReadln = ::readln
        val inputStream = input.joinToString("\n").toByteArray()
        val reader = java.io.ByteArrayInputStream(inputStream)
        val reader2 = java.io.InputStreamReader(reader)
        System.setIn(reader2)

        val originalPrint = System.out
        val outputStream = java.io.ByteArrayOutputStream()
        System.setOut(java.io.PrintStream(outputStream))

        main()

        System.setOut(originalPrint)
        return outputStream.toString().trim()
    }
}