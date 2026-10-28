import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

fun main() {
    // Criando uma primeira corrotina com launch
    // Exemplo 1. Lança a corrotina, mas a main termina antes
    val coroutine = CoroutineScope(Dispatchers.Default).launch {
        println(getMessage())
    }

    // Exemplo 2. Usa join para esperar a corrotina terminar antes de continuar
    //coroutine.join()

    // Exemplo 3. Imprime o status da corrotina e cancela ela antes do términco
    // Testar com e sem comentar a chamada do join acima
    println("BEFORE")
    println("Coroutine active: ${coroutine.isActive}")
    println("Coroutine completed: ${coroutine.isCompleted}")
    println("Coroutine canceled: ${coroutine.isCancelled}")

    coroutine.cancel()

    println("AFTER")
    println("Coroutine active: ${coroutine.isActive}")
    println("Coroutine completed: ${coroutine.isCompleted}")
    println("Coroutine canceled: ${coroutine.isCancelled}")
}

suspend fun getMessage(): String {
    delay(3000)
    return "Hello World"
}