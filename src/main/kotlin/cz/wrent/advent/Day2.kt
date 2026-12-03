package cz.wrent.advent

fun main() {
    println(Day2.partOne(input))
    println(Day2.partTwo(input))
}

object Day2 {

    private const val PATTERN = "roygbv"
    private val sortOrder = (PATTERN.drop(1) + PATTERN[0]).reversed()

    fun partOne(input: String): Int {
        val program = input.split("").filter { it.isNotEmpty() }
        var index = 0
        program.forEachIndexed { i, c ->
            val next = PATTERN.indexOf(c)
            val step = (next - (index % PATTERN.length)).let { if (it <= 0) it + PATTERN.length else it }
            index += step
        }
        return index
    }

    fun partTwo(input: String): Int {
        return partOne(rearrange(input))
    }

    fun rearrange(input: String): String {
        return input.toCharArray().sortedBy { sortOrder.indexOf(it) }.joinToString("")
    }
}

private const val input = """yvrybrryrbobrovvbrbrvovooyvrvrbbbvybborrbrbbbrryoyorbrbybrbvbvbrobrobrvoorbrvyvvvboboborvvvrryrobyovvobbyyyrorryvyvoyovybbrvrvvbyvroyrvvobvobvoyyrrvbooobbvovbvbboroobbvbbvvbryybrooybrvryobroboovrvvrbobbryrobvobbborrovyvvvbrrrybrvvvyrovvvvoororvoobbbbbyvooyvvovvooroovvvrybbvvrrbyvrooororboyyrvooyvboorvobbbbobrrrbvobvvbrvvvorrrvobvyovvvbyrrovbbboroovrroovoyrrrrvooybrbybrbbvboooobvvobyvyrrrbvbobbrybovbbvbvoobbvbrrvbyvobbbboorrvyorvvvvobrrvroovrrrrrbbobbvyrbvvrrvoorvrvrovobybvrbbvbbyvrvbrrbbyooroybbboorrrvbvbvoybyvbbyborrvvrbboyvrrvrbbvybrbvbyvybyybvbrbrvrbyrbrobobrbrovbvvvyvbyobrvobvrvryryvvrbvyrobbovbovryooroybbbvvvbbbbrvybbbrrorvvorrbobyybbrovyvrbbbrorvvyvvvvrrobyvrvbyvbbbrroorvvbvvvbbrrbyrrrbvbvrbrybroboobrrvbbvbrobyrbvbbbvbbybborrvbrrryyrrvbvybyorbbvoyrbyboobrbybroobbvbbbobbybovoooroovvvobyrovrybryovrryyorrbbbrbbyrrrroorrvvbovvvorbbyroybvrrobyvroyoyyrryrorrrbvvbyvobbbovbybyrvrryrvvbobbyobyybroyvvrrvrvboyvorvyyoboobryvbobbbrvbvyvrvyvb"""
