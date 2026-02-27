package cinema

import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class CinemaTest {
    
    @Test
    fun testDisplaySeats() {
        val map = mutableListOf(
            mutableListOf("S", "S"),
            mutableListOf("S", "S")
        )
        
        val expectedOutput = """Cinema:
  1 2 
1 S S 
2 S S """
        
        // Capture the print output by using a ByteArrayOutputStream
        val originalOut = System.out
        val baos = java.io.ByteArrayOutputStream()
        System.setOut(java.io.PrintStream(baos))
        
        displaySeats(map)
        
        // Reset the system's standard output stream
        System.setOut(originalOut)
        
        assertEquals(expectedOutput, baos.toString())
    }
    
    @Test
    fun testBuyTicket_Success() {
        val map = mutableListOf(
            mutableListOf("S", "S"),
            mutableListOf("S", "S")
        )
        val seats = 4
        
        // Buy a ticket and capture the output
        val originalOut = System.out
        val baos = java.io.ByteArrayOutputStream()
        System.setOut(java.io.PrintStream(baos))
        
        buyTicket(map, seats)
        
        // Reset the system's standard output stream
        System.setOut(originalOut)
        
        assertTrue(baos.toString().contains("That ticket has already been purchased!"))
    }
    
    @Test
    fun testBuyTicket_InvalidInput() {
        val map = mutableListOf(
            mutableListOf("S", "S"),
            mutableListOf("S", "S")
        )
        val seats = 4
        
        // Simulate invalid input
        val originalReadLine = System.`in`.useDelimiter("\n")
        System.setIn(java.io.ByteArrayInputStream("abc\n123\n".toByteArray()))
        
        buyTicket(map, seats)
        
        // Reset the system's standard input stream
        System.setIn(originalReadLine)
    }
    
    @Test
    fun testShowStatistics() {
        val custTotal = 5
        val totalPurchased = 60
        val totalIncome = 120
        
        val expectedOutput = """Number of purchased tickets: $custTotal
Percentage: 25.00%
Current income: $totalPurchased
Total income: $totalIncome"""
        
        // Capture the print output by using a ByteArrayOutputStream
        val originalOut = System.out
        val baos = java.io.ByteArrayOutputStream()
        System.setOut(java.io.PrintStream(baos))
        
        showStatistics(custTotal, 25.0, totalPurchased, totalIncome)
        
        // Reset the system's standard output stream
        System.setOut(originalOut)
        
        assertEquals(expectedOutput, baos.toString())
    }
}