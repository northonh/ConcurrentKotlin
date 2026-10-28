import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.coroutines.ContinuationInterceptor

suspend fun main() {

    // Exemplo 1.
    // Desde o kotlin 1.6, IO e Default compartilham o mesmo pool de threads que têm sufixo ce nome DefaultDispatcher-worker-
    // Perceba que há uma mudança, mas o uso do Dispatcher não garante o uso sempre da mesma thread.
    // Apesar de rodar no mesmo pool, a thread fica sujeita aos limites de concorrência do Dispatcher ativo.
    CoroutineScope(Dispatchers.IO).launch {
        println("Before")
        println("Dispatcher: ${this.coroutineContext[ContinuationInterceptor]}")
        println("Running from thread ${Thread.currentThread().name}")

        // Mudando de Dispatcher
        withContext(Dispatchers.Default) {
            println("Inside")
            println("Dispatcher: ${this.coroutineContext[ContinuationInterceptor]}")
            println("Running from thread ${Thread.currentThread().name}")
        }
        println("After")
        println("Dispatcher: ${this.coroutineContext[ContinuationInterceptor]}")
        println("Running from thread ${Thread.currentThread().name}")
    }.join()

    // Exemplo 2 - Troque o Dispatchers.Default por Unconfined
}