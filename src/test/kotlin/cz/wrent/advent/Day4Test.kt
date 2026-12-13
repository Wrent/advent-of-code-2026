package cz.wrent.advent

import cz.wrent.advent.Day4.countInstructions
import cz.wrent.advent.Day4.matchesLine
import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.Assertions.*
import kotlin.test.Test

class Day4Test {

    @Test
    fun matchesLine() {
        assertEquals(1, "vr".matchesLine("?rv"))
    }

    @Test
    fun matchesLineTrimming() {
        assertEquals(2, "y".matchesLine("??y??b"))
        assertEquals(0, "yyy".matchesLine("??y??b"))
    }

    @Test
    fun partOne() = runBlocking {
        assertEquals(2, countInstructions("??y??b"))

        assertEquals(3, countInstructions("rgbrgbrgbr"))
        assertEquals(2, countInstructions("?rv"))
        assertEquals(5, countInstructions("o??v???y"))
        assertEquals(4, countInstructions("??bg?v??"))
        assertEquals(1, countInstructions("??b?????"))
        assertEquals(1, countInstructions("???"))
        assertEquals(1, countInstructions("gg?"))
        assertEquals(1, countInstructions("?bb"))
        assertEquals(1, countInstructions("??????"))
        assertEquals(5, countInstructions("oo?v???g"))
        assertEquals(1, countInstructions("v?"))
        assertEquals(4, countInstructions("r??o?ov?"))
        assertEquals(5, countInstructions("v?r?v?y"))

        assertEquals(16, Day4.partOne("""rgbrgbrgbr
?rv
o??v???y
??bg?v??
??b?????
???"""))
    }

    @Test
    fun partTwo() {
        assertEquals(16, Day4.partTwo("""rro??
?g
?g???
??r?????
??g?
??
yy?v?o
???v
b?g??
?y??v?or
????r?o
??
?????
?r??v?r"""))

    }

    //12: 0: null, 2: 279936 (
    //rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r
    //rrorrrgrgrrr****rrorrrgrgrrr****rrorrrgrgrrr****rrorrrgrgrrr****
    //rrovbrgogryybvro
}
