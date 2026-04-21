import java.awt.print.Printable
//FUNÇÕES PARTE 1
fun criaMenu(): String {
    return "\nBem vindo ao Campo DEISIado\n\n" + "1 - Novo Jogo\n" + "2 - Ler Jogo\n" + "0 - Sair\n"
}

fun validaNome(nome: String, tamanhoMinimo: Int = 7): Boolean {
    var posicao1 = 0
    var posicao2 = 0
    var primeiroNome = ""
    var segundoNome = ""

// aqui valida o input e incrementa primeiroNome com as chars que não são espaços
    if ((nome != "") && (nome[0] != ' ') && (nome.length >= tamanhoMinimo)) {
        while (posicao1 < nome.length && nome[posicao1] != ' ') {
            primeiroNome += nome[posicao1]
            posicao1++
        }
// posicao1 + 1 para saltar a posição do char espaço
        posicao2 = posicao1 + 1

        while (posicao2 < nome.length && nome[posicao2] != ' ') {
            segundoNome += nome[posicao2]
            posicao2++
        }
    } else {return false}
//evita o prob. de "index out of range"
    if (primeiroNome != "" && segundoNome != "" && (primeiroNome.length + segundoNome.length + 1 == nome.length)) {
        if ((primeiroNome[0].isUpperCase()) && (segundoNome[0].isUpperCase())
            && (primeiroNome.length >= 3) && (segundoNome.length >= 3)
        ) {return true}
            else {return false}
    } else {return false}

}


fun validaNumeroDeMinas(linhas: Int, colunas: Int, numMinas: Int) : Boolean {
    val maximo = (linhas * colunas) - 2
    if (numMinas in 1..maximo) {return true}
        else {return false}
}


fun calculaNumeroDeMinas(linhas: Int, colunas: Int): Int {
    val espacosDisponiveis = (linhas * colunas) - 2
    when{
        espacosDisponiveis==1 -> return 1
        espacosDisponiveis in 2..5 -> return 2
        espacosDisponiveis in 6..10 -> return 3
        espacosDisponiveis in 11..20 -> return 6
        espacosDisponiveis in 21..50 -> return 10
        espacosDisponiveis > 51 -> return 15
        else -> return 0
    }
}

fun criaLegenda(colunas: Int): String {
    val stringVazio = ""
    val espacos = "   "
    var legenda = ""
    var caractere = 'A'
    var count = 1

    if (colunas in 1..26) {
        while (count <= colunas) {
            if (count < colunas) {
                legenda += caractere + espacos
            } else {
                legenda += caractere
            }
            count++
            caractere++
        }
        return legenda
    } else return stringVazio
}

//ALTERAR PARA PARTE 2
//fun criaTerreno(linhas: Int, colunas: Int, numMinas: Int, mostraLegenda: Boolean): String {
//    var countLinhas = 1
//    var terreno = ""
//    val espaco = " "
//    val pipe = '|'
//    val mina = '*'
//    var posicaoLinha = 1
//    val casaPartida = 'J'
//    val casaChegada = 'f'
//
//    while (countLinhas <= linhas && mostraLegenda == true){
//        var countColunas = 1
//        var numMinasDummy = 1
//        while (countColunas <= colunas){
//            when{
//                countLinhas == 1 && countColunas == 1 -> {
//                    terreno += espaco+espaco+espaco+espaco+criaLegenda(colunas)+espaco+espaco+espaco+espaco+"\n"+ espaco+
//                            posicaoLinha.toString()+ espaco +espaco+ casaPartida + espaco + pipe
//                    posicaoLinha++
//                }
//                countLinhas == 1 && countColunas > 1 && numMinasDummy <= numMinas ->{
//                    terreno += espaco+mina+espaco+pipe
//                    numMinasDummy++
//                }
//                countColunas < colunas -> {
//                    if (countColunas==1 && countLinhas<10){
//                        terreno += espaco+posicaoLinha.toString()+espaco+espaco+espaco+espaco+pipe
//                        posicaoLinha++
//                    }   else if (countColunas==1 && countLinhas>9){
//                        terreno += espaco+posicaoLinha.toString()+espaco+espaco+espaco+pipe
//                        posicaoLinha++
//
//                    } else{terreno +=espaco+espaco+espaco+pipe}
//
//                }
//                countColunas == colunas ->{if (countLinhas==linhas){
//                        terreno += espaco+casaChegada+espaco+espaco+espaco+espaco
//                    } else{terreno += espaco+espaco+espaco+"\n"}
//                }
//            }
//            countColunas++
//        }
//        countLinhas++
//    }
//    while (countLinhas <= linhas && mostraLegenda == false){
//        var countColunas = 1
//        var numMinasDummy = 1
//        while (countColunas <= colunas){
//            when{
//                countLinhas == 1 && countColunas == 1 -> {terreno += espaco+casaPartida+espaco+pipe}
//                countLinhas == 1 && countColunas > 1 && numMinasDummy <= numMinas ->{terreno += espaco+mina+espaco+pipe
//                    numMinasDummy++}
//                countColunas < colunas -> {terreno += espaco+espaco+espaco+pipe}
//                countColunas == colunas ->{
//                    if (countLinhas==linhas){terreno += espaco+casaChegada+espaco}
//                        else{terreno += espaco+espaco+espaco+"\n"}
//                }
//            }
//            countColunas++
//        }
//        countLinhas++
//    }
//return terreno
//}

fun validaEscolhaLegenda(escolha:String): Boolean{
    if (escolha == "s" || escolha == "S" || escolha == "n" || escolha == "N" || escolha == ""){
        return true
    } else return false
}

//alterar na parte 2
fun verificaLinhasParte1(linhas:Int): Boolean {
    if (linhas > 0){return true}
        else return false
}

fun verificaColunas(colunas:Int): Boolean {
    if (colunas in 1..26){ return true}
    else return false
}

//FUNÇÕES PARTE 2

fun obtemCoordenadas(coordenadas : String?): Pair<Int, Int>? {
    if(coordenadas.length)
    return Pair(0, 0)
}

fun validaCoordenadasDentroTerreno(coordenadas: Pair<Int, Int>, numLinhas: Int, numColunas: Int): Boolean {
    return false
}

fun validaMovimentoJogador(origem: Pair<Int, Int>, destino: Pair<Int, Int>): Boolean {
    return false
}

fun quadradoAVoltaDoPonto(linha: Int, coluna: Int, numLinhas: Int, numColunas: Int): Pair<Pair<Int, Int>, Pair<Int, Int>> {
    return Pair(Pair(0, 0), Pair(0, 0))
}

fun contaMinasPerto (terreno : Array<Array<Pair<String, Boolean>>>, linhas: Int, colunas: Int) : Int{
    return 0
}

fun geraMatrizTerreno (numLinhas: Int, numColunas: Int, numMinas: Int) : Array<Array<Pair<String, Boolean>>>{
    return Array(numLinhas) {
        Array(numColunas) { Pair("", false) }
    }
}

fun preencheNumMinasNoTerreno (tabuleiro : Array<Array<Pair<String, Boolean>>>) : Array<Array<Pair<String, Boolean>>>{
    return tabuleiro
}

fun revelaMatriz (tabuleiro: Array<Array<Pair<String, Boolean>>>, linhas: Int, colunas: Int) : Array<Array<Pair<String, Boolean>>> {
    return tabuleiro
}

fun celulaTemNumeroMinasVisivel(tabuleiro: Array<Array<Pair<String, Boolean>>>, linha: Int, coluna: Int): Boolean {
    return true
}

fun escondeMatriz ( tabuleiro: Array<Array<Pair<String, Boolean>>>) : Array<Array<Pair<String, Boolean>>> {
    return tabuleiro
}

fun criaTerreno(tabuleiro: Array<Array<Pair<String, Boolean>>>, mostraLegenda: Boolean, mostraCoordenadas: Boolean): String {
    return ""
}

fun lerFicheiroJogo(nomeFicheiro: String, numLinhas: Int, numColunas: Int): Array<Array<Pair<String, Boolean>>> {
    return Array(numLinhas) { Array(numColunas) { Pair(" ", false) } }
}

fun validaTerreno(tabuleiro: Array<Array<Pair<String, Boolean>>>): Boolean {
    return false
}



//fun main() {
//
//
//    do {
//        print(criaMenu()+"\n")
//        val escolhaDeMenu = readln()
//        if (escolhaDeMenu=="2"){print("NAO IMPLEMENTADO\n")}
//        if (escolhaDeMenu=="0"){return}
//        if (escolhaDeMenu!="1" && escolhaDeMenu!="2"){print("Resposta invalida.\n")}
//    }while (escolhaDeMenu != "1")
//
//    do {
//        print("Introduz o nome do jogador"+"\n")
//        val nomeJogador = readln()
//        if (!validaNome(nomeJogador)){print("Resposta invalida.\n")}
//    }while (!validaNome(nomeJogador))
//
//
//    var inputLegenda:Boolean = true
//    do {
//        print("Mostrar legenda (s/n)?\n")
//        val leLegenda=readln()
//
//        if (!validaEscolhaLegenda(leLegenda)){
//            print("Resposta invalida\n")
//        } else if (leLegenda == "s" || leLegenda == "S" || leLegenda == ""){
//            inputLegenda = true
//        } else if (leLegenda == "n" || leLegenda == "N"){
//            inputLegenda = false
//        }
//
//    } while (!validaEscolhaLegenda(leLegenda))
//
//    var inputLinhas:Int = -1
//    do {
//        print("Quantas linhas?\n")
//        val leLinhas=readln().toIntOrNull()
//        if (leLinhas != null && verificaLinhasParte1(leLinhas)){inputLinhas = leLinhas}
//        else {print("Resposta invalida."+"\n")}
//    }while (!verificaLinhasParte1(inputLinhas))
//
//    var inputColunas:Int = -1
//    do {
//        print("Quantas colunas?\n")
//        val leColunas = readln().toIntOrNull()
//        if (leColunas != null && verificaColunas(leColunas)){inputColunas = leColunas}
//    }while (!verificaColunas(inputColunas))
//
//    var inputMinas:Int = -1
//    do {
//        print("Quantas minas (ou enter para o valor por omissao)?\n")
//        val leMinas = readln()
//        when{
//            leMinas == "" -> inputMinas=calculaNumeroDeMinas(inputLinhas,inputColunas)
//            leMinas != "" -> inputMinas=leMinas.toIntOrNull()?:calculaNumeroDeMinas(inputLinhas,inputColunas)
//        }
//        }while (validaNumeroDeMinas(inputLinhas,inputColunas,inputMinas)==false)
//
//    print(criaTerreno(inputLinhas,inputColunas,inputMinas,inputLegenda)+"\n")
//}

fun main() {

}