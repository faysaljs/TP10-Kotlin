
fun addition(a: Int, b: Int, callback: (Int) -> Unit) {
    val result = a + b
    callback(result)
}

fun main() {
    addition(5, 7) { result ->
        println("Résultat de l'addition = $result")
    }
}