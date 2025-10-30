import java.io.File
import java.text.SimpleDateFormat
import java.util.*

data class Tarefa(
    val id: Int,
    var descricao: String,
    var concluida: Boolean = false,
    val dataCriacao: String = obterDataHoraAtual(),
    var dataConclusao: String? = null
)
//Função para gerar data e hora formatadas
fun obterDataHoraAtual(): String {
    val formato = SimpleDateFormat("dd/MM/yyyy HH:mm:ss")
    return formato.format(Date())
}

class ListaDeTarefas {
    private val tarefas = mutableListOf<Tarefa>()
    private var proximoId = 1

    fun adicionarTarefa(descricao: String) {
        val tarefa = Tarefa(proximoId++, descricao)
        tarefas.add(tarefa)
        println("> Tarefa adicionada: \"${tarefa.descricao}\"")
    }

    fun listarTarefas() {
        if (tarefas.isEmpty()) {
            println("> Nenhuma tarefa cadastrada.")
                return
        }
        println("\n> Lista de Tarefas:")
            for (tarefa in tarefas) {
                val status = if (tarefa.concluida) "Concluída" else " Pendente"
                println("${tarefa.id}. ${tarefa.descricao} - $status")
            }
    }

    fun concluirTarefa(id: Int) {
        val tarefa = tarefas.find { it.id == id }
        if (tarefa != null) {
            tarefa.concluida = true
            tarefa.dataConclusao = obterDataHoraAtual()
            println("> Tarefa \"${tarefa.descricao}\" marcada como concluída!")
        } else {
            println("> Tarefa com ID $id não encontrada.")
        }
    }

    fun removerTarefa(id: Int) {
        val removida = tarefas.removeIf { it.id == id }
        if (removida) {
            println("> Tarefa $id removida com sucesso.")
        } else {
            println("> Nenhuma tarefa com esse ID.")
        }
    }

    //Função para salvar todas as tarefas em arquivo .txt
    fun salvarEmArquivoTxt() {
        val conteudo = buildString {
            appendLine("===== LISTA DE TAREFAS =====")
            for (tarefa in tarefas) {
                appendLine("${tarefa.id}. ${tarefa.descricao}")
                appendLine("   Criada em: ${tarefa.dataCriacao}")
                appendLine("   Status: ${if (tarefa.concluida) "Concluída" else "Pendente"}")
                if (tarefa.dataConclusao != null)
                    appendLine("   Concluída em: ${tarefa.dataConclusao}")
                appendLine()
            }
        }

        File("tarefas.txt").writeText(conteudo)
        println("\n> Tarefas salvas em 'tarefas.txt'")
    }
}

fun main() {
    val scanner = Scanner(System.`in`)
    val lista = ListaDeTarefas()
    while (true) {
        println(
            """
            ------------------------
            >>> MENU TO-DO LIST <<<
            1. Adicionar tarefa
            2. Listar tarefas
            3. Concluir tarefa
            4. Remover tarefa
            0. Sair
            ------------------------
        """.trimIndent()
        )
        print("Escolha uma opcao: ")
        val opcao = scanner.nextInt()
        scanner.nextLine()
        when (opcao) {
            1 -> {
                print("> Digite a descricao da tarefa: ")
                val desc = scanner.nextLine()
                lista.adicionarTarefa(desc)
            }
            2 -> lista.listarTarefas()
            3 -> {
                print("> Digite o ID da tarefa a concluir: ")
                val id = scanner.nextInt()
                lista.concluirTarefa(id)
            }
            4 -> {
                print("> Digite o ID da tarefa a remover: ")
                val id = scanner.nextInt()
                lista.removerTarefa(id)
            }
            0 -> {
                lista.salvarEmArquivoTxt()
                println("> Saindo do sistema. Até logo!")
                    break
            }
            else -> println("> Opcao invalida, tente novamente.")
        }
    }
}