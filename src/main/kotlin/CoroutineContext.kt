import kotlinx.coroutines.*

suspend fun main() {
    // O contexto é criado usando o operador + que cria um mapa indexado por tipo.
    // Posso usar um Job na criação, mas será substituído pelo Job retornado por launch
    // Exemplo 1
    var myCoroutineContext = Dispatchers.Default + Job() + CoroutineName("MyCoroutineContext")
    println("Job created: ${myCoroutineContext.job}")

    val coroutine1 = CoroutineScope(myCoroutineContext).launch {
        delay(1000)
        println("Original Context")
        println(this.coroutineContext.toString())
        println("Job: ${this.coroutineContext.job}")
        println("Job: ${this.coroutineContext[Job]}")
        println("Dispatchers: ${this.coroutineContext[CoroutineDispatcher]}")
        println("Name: ${this.coroutineContext[CoroutineName]}")
    }
    println("Job coroutine 1: $coroutine1")
    coroutine1.join()

    // Alterando o Dispatcher do contexto
    myCoroutineContext += Dispatchers.IO
    val coroutine2 = CoroutineScope(myCoroutineContext).launch {
        delay(1000)
        println("Modified Context to Dispatchers.IO")
        println(this.coroutineContext.toString())
        println("Job: ${this.coroutineContext.job}")
        println("Job: ${this.coroutineContext[Job]}")
        println("Dispatchers: ${this.coroutineContext[CoroutineDispatcher]}")
        println("Name: ${this.coroutineContext[CoroutineName]}")
    }
    println("Job coroutine 2: $coroutine2")
    coroutine2.join()
}