fun main() {
    val thread = Thread {
        for (i in 1..10) {
            println(i)
            Thread.sleep(1000) // pause de 1 seconde
        }
    }
    thread.start()
}

















