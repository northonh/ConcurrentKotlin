import kotlinx.coroutines.*
import kotlin.coroutines.ContinuationInterceptor

suspend fun main() {
    // Exemplo
    // Criando uma corrotina pai com um contexto que será herdado pela corrotina filha
    CoroutineScope(Dispatchers.IO + CoroutineName("CoroutineFamily")).launch {
        println("Current context (upper): $coroutineContext")
        println("Current thread (upper): ${Thread.currentThread().name}")
        println("Current dispatcher (upper): ${coroutineContext[ContinuationInterceptor]}")

        // Criando uma corrotina filha que herda o contexto do pai, exceto no job
        val lowerCoroutine = launch {
            println("Current context (lower): $coroutineContext")
            println("Current thread (lower): ${Thread.currentThread().name}")
            println("Current dispatcher (lower): ${coroutineContext[ContinuationInterceptor]}")
        }

        // Executa parte da corrotina pai em outro Dispatcher
        withContext(Dispatchers.Default) {
            println("Current context (upper): $coroutineContext")
            println("Current thread (upper): ${Thread.currentThread().name}")
            println("Current dispatcher (upper): ${coroutineContext[ContinuationInterceptor]}")
        }
    }.join()
}