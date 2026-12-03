package cz.wrent.advent

import org.junit.jupiter.api.Assertions.*
import kotlin.test.Test

class Day1Test {

    @Test
    fun partOne() {
        val input = """57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76"""
        assertEquals(186276, Day1.partOne(input))
    }

    @Test
    fun partTwo() {
        val input = """57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76"""
        assertEquals(193050, Day1.partTwo(input))
    }

}
