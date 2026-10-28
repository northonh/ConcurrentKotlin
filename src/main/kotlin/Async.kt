import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay

suspend fun main() {
    val coroutineScope = CoroutineScope(Dispatchers.Default)

    // Exemplo 1
    // Dispara as duas corrotinas em paralelo
    val hello = coroutineScope.async {
        getHello() // última linha retorna o resultado T do Deferred
    }

    val world = coroutineScope.async {
        getWorld()
    }

    // É necessário que ambas terminem para continuar
    println("${hello.await()} ${world.await()}")
}

suspend fun getHello(): String {
    delay(5000)
    return "Hello"
}

suspend fun getWorld(): String {
    delay(500)
    return "World"
}