package cz.wrent.advent

import org.junit.jupiter.api.Assertions.*
import kotlin.test.Test

class Day2Test {

    @Test
    fun partOne() {
        assertEquals(1, Day2.partOne("o"))
        assertEquals(4, Day2.partOne("ob"))
        assertEquals(10, Day2.partOne("obb"))
        assertEquals(16, Day2.partOne("obbvb"))
        assertEquals(11, Day2.partOne("roygbv"))
        assertEquals(30, Day2.partOne("vbgyor"))
        assertEquals(35, Day2.partOne("vvvvvv"))
    }

    @Test
    fun partTwo() {
        assertEquals(32, Day2.partTwo("rybryb"))
        assertEquals("rrbbyy", Day2.rearrange("rybryb"))

        assertEquals(33, Day2.partTwo("vrvbvg"))
        assertEquals("rvvvbg", Day2.rearrange("vrvbvg"))

        assertEquals(55, Day2.partTwo("groovyyoyo"))

        assertEquals(103, Day2.partTwo("roygbvroygbvroygbv"))
    }
}
