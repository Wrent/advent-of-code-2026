package cz.wrent.advent

import org.junit.jupiter.api.Assertions.*
import kotlin.test.Test

class Day3Test {

    @Test
    fun partOne() {
        assertEquals(
            1, Day3.partOne(
                """#...#
        .....
        .....
        .....
        #...#""".trimIndent()
            )
        )
        assertEquals(
            1, Day3.partOne(
                """.#..#
        .....
        .....
        .#..#
        .....""".trimIndent()
            )
        )
        assertEquals(
            1, Day3.partOne(
                """#.###
        .##.#
        ##.##
        .#.#.
        .##.#""".trimIndent()
            )
        )
        assertEquals(
            1, Day3.partOne(
                """.....
        .....
        .##..
        .##..
        .....""".trimIndent()
            )
        )

        assertEquals(
            2, Day3.partOne(
                """#..#
.##.
.##.
#..#""".trimIndent()
            )
        )
        assertEquals(
            2, Day3.partOne(
                """#...#
.....
..#.#
.....
#.#.#""".trimIndent()
            )
        )
        assertEquals(
            2, Day3.partOne(
                """#...#..
.......
..#...#
.......
#...#..
.......
..#...#""".trimIndent()
            )
        )
        assertEquals(
            2, Day3.partOne(
                """.##..
.##.#
.....
#.##.
..##.""".trimIndent()
            )
        )

        assertEquals(
            5, Day3.partOne(
                """#.#.#
.....
#.#.#
.....
#.#.#""".trimIndent()
            )
        )

        assertEquals(
            30, Day3.partOne(
                """#####
#####
#####
#####
#####""".trimIndent()
            )
        )
    }

    @Test
    fun partTwo() {
        assertEquals(
            1, Day3.partTwo(
                """.#...
....#
.....
#....
...#.""".trimIndent()
            )
        )
        assertEquals(
            1, Day3.partTwo(
                """..#..
.....
#...#
.....
..#..""".trimIndent()
            )
        )
        assertEquals(
            1, Day3.partTwo(
                """....#..
.......
#......
.......
......#
.......
..#....""".trimIndent()
            )
        )

        assertEquals(
            6, Day3.partTwo(
                """#..#..#
.......
.......
#..#..#
.......
.......
#..#..#""".trimIndent()
            )
        )
        assertEquals(
            6, Day3.partTwo(
                """..#....
....#..
.#....#
...#...
#....#.
..#....
....#..""".trimIndent()
            )
        )

        assertEquals(
            5, Day3.partTwo(
                """#.###
.##.#
##.##
.#.#.
.##.#""".trimIndent()
            )
        )

        assertEquals(
            196, Day3.partTwo(
                """#######
#######
#######
#######
#######
#######
#######""".trimIndent()
            )
        )
    }
}
