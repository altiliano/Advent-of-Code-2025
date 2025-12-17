import java.io.File

fun main() {
    firstPart()
}

private fun firstPart() {
    val key = mutableListOf<Int>()
    for (i in 0..99) {
        key.add(i)
    }
    val lines = File("inputs/input_day_1.txt").readLines()

    var currentPosition = 50
    var password = 0
    for (line in lines) {
        val parts = line.trim().split("  ")
        val steps = parts[0].split(Regex("[RL]"))[1].toInt()
        val order = Regex("[RL]").find(parts[0])!!.value

        currentPosition = getPosition(key, currentPosition, steps, order)
        if (currentPosition == 0) {
            password++
        }
        println(currentPosition)
    }
    println("This is the password: $password")
}

fun getPosition(key: MutableList<Int>, starPointer: Int, steps: Int, order: String): Int {
    var position = starPointer
    if (order == "L") {
        for (i in 0..<steps) {
            if (position - 1 < 0) {
                position = key.size - 1
            } else {
                position -= 1
            }
        }
        return position
    } else {
        for (i in 0..<steps) {
            if (position + 1 > key.size - 1) {
                position = 0
            } else {
                position += 1
            }
        }
        return  position
    }
}