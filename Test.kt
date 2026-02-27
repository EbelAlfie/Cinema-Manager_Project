import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class CinemaTest {
    @Test
    fun testDisplaySeats() {
        val map = mutableListOf(
            mutableListOf("S", "S", "S"),
            mutableListOf("S", "S", "S")
        )
        val output = captureOutput {
            displaySeats(map)
        }
        assertEquals("Cinema:\n  1 2 3 \n1 S S S\n2 S S S\n", output.out)
    }

    @Test
    fun testBuyTicket() {
        val map = mutableListOf(
            mutableListOf("S", "S", "S"),
            mutableListOf("S", "B", "S")
        )
        var totalPurchasedTicket = 0

        buyTicket(map, 9)
        assertEquals(1, totalPurchasedTicket)

        buyTicket(map, 9)
        assertEquals(1, totalPurchasedTicket)
    }

    @Test
    fun testShowStatistics() {
        val output = captureOutput {
            showStatistics(2, 20.0, 20, 40)
        }
        assertEquals("Number of purchased tickets: 2\nPercentage: 20.00%\nCurrent income: $20\nTotal income: $40\n", output.out)
    }

    private fun captureOutput(block: () -> Unit): OutputCapture {
        val originalOut = System.out
        val outContent = ByteArrayOutputStream()
        System.setOut(PrintStream(outContent))
        block()
        System.setOut(originalOut)
        return object : OutputCapture {
            override val out: String = outContent.toString().trimEnd()
        }
    }

    interface OutputCapture {
        val out: String
    }
}