import java.io.File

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
    } else {
        return false
    }
//evita o prob. de "index out of range"
    if (primeiroNome != "" && segundoNome != "" && (primeiroNome.length + segundoNome.length + 1 == nome.length)) {
        if ((primeiroNome[0].isUpperCase()) && (segundoNome[0].isUpperCase())
            && (primeiroNome.length >= 3) && (segundoNome.length >= 3)
        ) {
            return true
        } else {
            return false
        }
    } else {
        return false
    }

}

fun validaNumeroDeMinas(linhas: Int, colunas: Int, numMinas: Int): Boolean {
    val maximo = (linhas * colunas) - 2
    if (numMinas in 1..maximo) {
        return true
    } else {
        return false
    }
}

fun calculaNumeroDeMinas(linhas: Int, colunas: Int): Int {
    val espacosDisponiveis = (linhas * colunas) - 2
    when {
        espacosDisponiveis == 1 -> return 1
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

fun validaEscolhaLegenda(escolha: String): Boolean {
    if (escolha == "s" || escolha == "S" || escolha == "n" || escolha == "N" || escolha == "") {
        return true
    } else return false
}

fun verificaColunas(colunas: Int): Boolean {
    if (colunas in 1..26) {
        return true
    } else return false
}

//FUNÇÕES PARTE 2

fun obtemCoordenadas(coordenadas: String?): Pair<Int, Int>? {

    if (coordenadas != null && coordenadas.length == 2 && coordenadas[0].isDigit() && coordenadas[0].digitToInt() > 0 &&
        coordenadas[1].isLetter()
    ) {

        val posicaoLinha = coordenadas[0].digitToInt() - 1
        var posicaoColuna = 0
        val coordenadas1 = coordenadas[1].lowercase()

        when (coordenadas1) {
            "a" -> posicaoColuna = 0
            "b" -> posicaoColuna = 1
            "c" -> posicaoColuna = 2
            "d" -> posicaoColuna = 3
            "e" -> posicaoColuna = 4
            "f" -> posicaoColuna = 5
            "g" -> posicaoColuna = 6
            "h" -> posicaoColuna = 7
            "i" -> posicaoColuna = 8
            "j" -> posicaoColuna = 9
            "k" -> posicaoColuna = 10
            "l" -> posicaoColuna = 11
            "m" -> posicaoColuna = 12
            "n" -> posicaoColuna = 13
            "o" -> posicaoColuna = 14
            "p" -> posicaoColuna = 15
            "q" -> posicaoColuna = 16
            "r" -> posicaoColuna = 17
            "s" -> posicaoColuna = 18
            "t" -> posicaoColuna = 19
            "u" -> posicaoColuna = 20
            "v" -> posicaoColuna = 21
            "w" -> posicaoColuna = 22
            "x" -> posicaoColuna = 23
            "y" -> posicaoColuna = 24
            "z" -> posicaoColuna = 25
        }
        return Pair(posicaoLinha, posicaoColuna)
    } else {
        return null
    }
}

fun validaMovimentoJogador(pairOrigem: Pair<Int, Int>, pairDestino: Pair<Int, Int>): Boolean {
    if ((pairDestino.first in pairOrigem.first..pairOrigem.first + 2 ||
                pairDestino.first in pairOrigem.first - 2..pairOrigem.first) &&
        (pairDestino.second in pairOrigem.second..pairOrigem.second + 2 ||
                pairDestino.second in pairOrigem.second - 2..pairOrigem.second)
    ) {
        return true
    } else {
        return false
    }
}

fun quadradoAVoltaDoPonto(linha: Int,coluna: Int,numLinhas: Int,numColunas: Int): Pair<Pair<Int, Int>, Pair<Int, Int>> {
    var quadradoPonto = Pair(Pair(0, 0), Pair(0, 0))

    when {
        //canto sup esquerdo
        linha == 0 && coluna == 0 -> quadradoPonto = Pair(Pair(linha, coluna), Pair(linha+1, coluna + 1))
        //canto sup direito
        linha == 0 && coluna == numColunas - 1 -> quadradoPonto = Pair(Pair(linha, coluna - 1), Pair(linha + 1, coluna))
        //canto inf esquerdo
        linha == numLinhas - 1 && coluna == 0 -> quadradoPonto = Pair(Pair(linha - 1, coluna), Pair(linha, coluna + 1))
        //canto inf direito
        linha == numLinhas - 1 && coluna == numColunas - 1 -> quadradoPonto =
            Pair(Pair(linha - 1, coluna - 1), Pair(linha, coluna))
        //encostado à esquerda
        coluna == 0 && linha - 1 >= 0 && linha + 1 <= numLinhas -> quadradoPonto =
            Pair(Pair(linha - 1, coluna), Pair(linha + 1, coluna + 1))
        //encostado à direita
        coluna == numColunas - 1 && linha - 1 >= 0 && linha + 1 <= numLinhas -> quadradoPonto =
            Pair(Pair(linha - 1, coluna - 1), Pair(linha + 1, coluna))
        //encostado acima mas só com uma linha -> previne index out of bounds
        linha == 0 && linha + 1 >= numLinhas && coluna - 1 >= 0 && coluna + 1 <= numColunas -> quadradoPonto =
            Pair(Pair(linha, coluna - 1), Pair(linha, coluna + 1))
        //encostado acima
        linha == 0 && coluna - 1 >= 0 && coluna + 1 <= numColunas -> quadradoPonto =
            Pair(Pair(linha, coluna - 1), Pair(linha + 1, coluna + 1))
        //encostado abaixo
        linha == numLinhas - 1 && coluna - 1 >= 0 && coluna + 1 <= numColunas -> quadradoPonto =
            Pair(Pair(linha - 1, coluna - 1), Pair(linha, coluna + 1))
        //quadrado grande
        else -> quadradoPonto = Pair(Pair(linha - 1, coluna - 1), Pair(linha + 1, coluna + 1))
    }
    return quadradoPonto
}

fun contaMinasPerto(terreno: Array<Array<Pair<String, Boolean>>>, linha: Int, coluna: Int): Int {
    val quadrado = quadradoAVoltaDoPonto(linha, coluna, terreno.size, terreno[linha].size)
    var contaMinas = 0
    for (linha in quadrado.first.first..quadrado.second.first) {
        for (coluna in quadrado.first.second..quadrado.second.second) {
            if (terreno[linha][coluna].first == "*") {
                contaMinas++
            }
        }
    }
    return contaMinas
}

fun geraMatrizTerreno(numLinhas: Int, numColunas: Int, numMinas: Int): Array<Array<Pair<String, Boolean>>> {
    val matrizTerreno = Array(numLinhas) { Array(numColunas) { Pair(" ", false) } }
    var contaMinas = numMinas

    while (contaMinas > 0) {
        //percorre linhas array matriz Terreno
        for (linha in 0..<matrizTerreno.size) {
            //percorre colunas array matriz Terreno
            for (coluna in 0..<matrizTerreno[linha].size) {
                //gera J em 0,0
                if (linha == 0 && coluna == 0) {
                    matrizTerreno[linha][coluna] = Pair("J", true)
                }
                //gera f na ultíma casa
                if (linha == numLinhas - 1 && coluna == numColunas - 1) {
                    matrizTerreno[linha][coluna] = Pair("f", true)
                }
                //gera "*" ou " " no Pair
                if (contaMinas > 0 && matrizTerreno[linha][coluna].first == " ") {
                    val caracterMina = if ((0..1).random() == 1) {
                        "*"
                    } else {
                        " "
                    }
                    if (caracterMina == "*") {
                        matrizTerreno[linha][coluna] = Pair(caracterMina, false)
                        contaMinas--

                    }
                }

            }
        }
    }

    return matrizTerreno
}

fun preencheNumMinasNoTerreno(tabuleiro: Array<Array<Pair<String, Boolean>>>) {

    for (linha in 0..<tabuleiro.size) {
        for (coluna in 0..<tabuleiro[linha].size) {

            if (tabuleiro[linha][coluna].first == " ") {
                val quantidadeMinas = contaMinasPerto(tabuleiro, linha, coluna).toString()
                //se a qtd de minas à volta for 0 não escreve
                if (quantidadeMinas != "0") {
                    tabuleiro[linha][coluna] = Pair(quantidadeMinas, false)
                }

            }
        }
    }

}

fun revelaMatriz(tabuleiro: Array<Array<Pair<String, Boolean>>>, linha: Int, coluna: Int) {
    val quadrado = quadradoAVoltaDoPonto(linha, coluna, tabuleiro.size, tabuleiro[linha].size)

    for (linha in quadrado.first.first..quadrado.second.first) {
        for (coluna in quadrado.first.second..quadrado.second.second) {
            if (tabuleiro[linha][coluna].first[0].isDigit()) {
                tabuleiro[linha][coluna] = Pair(tabuleiro[linha][coluna].first, true)
            }
        }
    }

}

fun celulaTemNumeroMinasVisivel(tabuleiro: Array<Array<Pair<String, Boolean>>>, linha: Int, coluna: Int): Boolean {
    if (tabuleiro[linha][coluna].first[0].isDigit() && tabuleiro[linha][coluna].second == true) {
        return true
    } else {
        return false
    }
}

fun escondeMatriz(tabuleiro: Array<Array<Pair<String, Boolean>>>) {
    for (linha in 0..<tabuleiro.size) {
        for (coluna in 0..<tabuleiro[linha].size) {
            if (tabuleiro[linha][coluna].first != "J" && tabuleiro[linha][coluna].first != "f") {
                tabuleiro[linha][coluna] = Pair(tabuleiro[linha][coluna].first, false)
            }
        }
    }
}

fun criaTerreno(tabuleiro: Array<Array<Pair<String, Boolean>>>,mostraLegenda: Boolean = true,mostraTudo: Boolean = false): String {
    val legenda = criaLegenda(tabuleiro[0].size)
    var terreno = if (mostraLegenda) {"    " + legenda + "    " + "\n"} else {""}

    var legendaLinhas = 1
    var quebraLinhas = ""
    for (coluna in 0..<tabuleiro[0].size) {
        if (coluna < tabuleiro[0].size - 1) {
            if (coluna == 0 && (mostraLegenda)) {
                quebraLinhas += "   ---+"
            } else {
                quebraLinhas += "---+"
            }
        } else {
            quebraLinhas += "---" + if (mostraLegenda) {
                "   "
            } else {
                ""
            }
        }
    }

    //TERRENO
    for (linha in 0..<tabuleiro.size) {

        for (coluna in 0..<tabuleiro[linha].size) {

            if (coluna == 0 && mostraLegenda) {
                terreno += " ${legendaLinhas.toString()} "
                legendaLinhas++
            }
            //se NÃO estiver na ultima coluna
            if (coluna < tabuleiro[linha].size - 1) {
                //se o pair for true ou mostra tudo == true
                if (tabuleiro[linha][coluna].second == true || mostraTudo) {
                    terreno += " ${tabuleiro[linha][coluna].first} |"
                } else {//se o pair nao for true
                    terreno += "   |"
                }
            } else { //se estiver na ultima coluna
                if (tabuleiro[linha][coluna].second == true || mostraTudo) {
                    //ultima coluna da ultima linha mete espaços "   " e FAZ \n só se MOSTRA LEGENDA==true
                    if (linha == tabuleiro.size - 1 && coluna == tabuleiro[linha].size - 1) {
                        terreno += " ${tabuleiro[linha][coluna].first} " + if (mostraLegenda) {
                            "   " + "\n"
                        } else {
                            ""
                        }
                    } else {//ultima coluna mas NAO FOR ULTIMA CASADO TABULEIRO FAZ \n
                        terreno += " ${tabuleiro[linha][coluna].first} " + if (mostraLegenda) {
                            "   "
                        } else {
                            ""
                        } + "\n" + quebraLinhas + "\n"
                    }
                    //  SE MOSTRA TUDO FALSE ou PAIR FALSE
                } else {
                    terreno += "   " + if (mostraLegenda) {
                        "   "
                    } else {
                        ""
                    } + "\n" + quebraLinhas + "\n"
                }

            }

        }

    }


    return terreno
}

fun lerFicheiroJogo(nomeFicheiro: String, numLinhas: Int, numColunas: Int): Array<Array<Pair<String, Boolean>>>? {
    val ficheiro = File(nomeFicheiro).readLines()
    val terreno = Array(numLinhas){ Array(numColunas){ Pair("",true) } }

    for(numLinha in 0..<ficheiro.size){
       val linha = ficheiro[numLinha].split(",")
        for (numColuna in 0..<linha.size){
            terreno[numLinha][numColuna] = Pair(if (linha[numColuna]==""){" "}else{linha[numColuna]},true)
        }
    }
     if (validaTerreno(terreno) && numLinhas==terreno.size && terreno[0].size==numColunas){
         escondeMatriz(terreno)
         return terreno
     }else {return null}

}

fun validaTerreno(tabuleiro: Array<Array<Pair<String, Boolean>>>): Boolean {
    var contaJeFnaPosicaoCerta = 0
    var contaFeContaJnaPosicaoErrada = 0

    for (linha in 0..<tabuleiro.size) {
        for (coluna in 0..<tabuleiro[linha].size) {
            if (tabuleiro[linha][coluna].first == "J" && linha == 0 && coluna == 0) {
                contaJeFnaPosicaoCerta++
            }
            if (tabuleiro[linha][coluna].first == "f" && linha == tabuleiro.size - 1 && coluna == tabuleiro[linha].size - 1) {
                contaJeFnaPosicaoCerta++
            }
            if (tabuleiro[linha][coluna].first == "J" || tabuleiro[linha][coluna].first == "f") {
                contaFeContaJnaPosicaoErrada++
            }
        }

    }

    if (contaJeFnaPosicaoCerta == 2 && contaJeFnaPosicaoCerta == contaFeContaJnaPosicaoErrada) {
        return true
    } else {
        return false
    }

}

fun validaCoordenadasDentroTerreno(coordenadas: Pair<Int, Int>?, numLinhas: Int, numColunas: Int): Boolean {
    if (coordenadas?.first in 0..<numLinhas && coordenadas?.second in 0..<numColunas) {
        return true
    } else {
        return false
    }
}

fun perdeJogo(origem: Pair<Int, Int>, destino: Pair<Int, Int>, tabuleiro: Array<Array<Pair<String, Boolean>>>): Boolean {
    if (validaMovimentoJogador(origem,destino)&&
        validaCoordenadasDentroTerreno(destino, tabuleiro.size, tabuleiro[0].size)) {
        if (tabuleiro[destino.first][destino.second].first == "*") {
            return true
        } else {
            return false
        }
    }else {return false}
}

fun ganhaJogo (origem: Pair<Int, Int>, destino: Pair<Int, Int>, tabuleiro: Array<Array<Pair<String, Boolean>>>): Boolean{
    if (validaMovimentoJogador(origem,destino)&&
        validaCoordenadasDentroTerreno(destino, tabuleiro.size, tabuleiro[0].size)) {
        if (tabuleiro[destino.first][destino.second].first == "f") {
            return true
        } else {
            return false
        }
    }else {return false}
}

fun criaMatrizJogada(tabuleiro: Array<Array<Pair<String, Boolean>>>,coordenadasOrigem: Pair<Int, Int>,coordenadasDestino: Pair<Int, Int>) {

//apaga o J e mete " "
    tabuleiro[coordenadasOrigem.first][coordenadasOrigem.second] = Pair(" ", false)
    if (tabuleiro[coordenadasDestino.first][coordenadasDestino.second].first[0].isDigit()) {
        if (!tabuleiro[coordenadasDestino.first][coordenadasDestino.second].second) {
            escondeMatriz(tabuleiro)
            revelaMatriz(tabuleiro, coordenadasDestino.first, coordenadasDestino.second)
            tabuleiro[coordenadasDestino.first][coordenadasDestino.second] = Pair("J", true)
        } else {
            escondeMatriz(tabuleiro)
            tabuleiro[coordenadasDestino.first][coordenadasDestino.second] = Pair("J", true)
        }

    } else if (tabuleiro[coordenadasDestino.first][coordenadasDestino.second].first==" "){
        escondeMatriz(tabuleiro)
        revelaMatriz(tabuleiro, coordenadasDestino.first, coordenadasDestino.second)
        tabuleiro[coordenadasDestino.first][coordenadasDestino.second] = Pair("J", true)
    }

}

fun main() {
    do {
        var escolhaMenu: String
        do {
            print(criaMenu() + "\n")
            escolhaMenu = readln()
            if (escolhaMenu == "0") {return}
            if (escolhaMenu != "1" && escolhaMenu != "2") {print("Resposta invalida.\n")}
        } while (escolhaMenu != "1" && escolhaMenu != "2")

        do {
            print("Introduz o nome do jogador" + "\n")
            val nomeJogador = readln()
            if (!validaNome(nomeJogador)) {print("Resposta invalida.\n")}
        } while (!validaNome(nomeJogador))

        var escolhaLegenda = false
        do {
            print("Mostrar legenda (s/n)?\n")
            val leLegenda = readln()

            if (validaEscolhaLegenda(leLegenda)) {
                if (leLegenda == "s" || leLegenda == "S" || leLegenda == "") {escolhaLegenda = true}
                else if (leLegenda == "n" || leLegenda == "N") {escolhaLegenda = false}
            } else {print("Resposta invalida\n")}
        } while (!validaEscolhaLegenda(leLegenda))

        var escolhaLinhas: Int = -1
        do {
            print("Quantas linhas?\n")
            val leLinhas = readln().toIntOrNull()
            if (leLinhas != null) {escolhaLinhas = leLinhas} else {print("Resposta invalida." + "\n")}
        } while (escolhaLinhas <= 0)

        var escolhaColunas: Int = -1
        do {
            print("Quantas colunas?\n")
            val leColunas = readln().toIntOrNull()
            if (leColunas != null) {escolhaColunas = leColunas}
        } while (!verificaColunas(escolhaColunas))

        var origem = Pair(0, 0)
        var destino = Pair(0, 0)
        var abracadabra = false

        var escolhaMinas = -1
        if (escolhaMenu == "1") {
            do {
                print("Quantas minas (ou enter para o valor por omissao)?\n")
                val leMinas = readln()
                if (leMinas == "") {escolhaMinas = calculaNumeroDeMinas(escolhaLinhas, escolhaColunas)}
                else {escolhaMinas = leMinas.toIntOrNull() ?: calculaNumeroDeMinas(escolhaLinhas, escolhaColunas)}
            } while (validaNumeroDeMinas(escolhaLinhas, escolhaColunas, escolhaMinas) == false)
        }

        var tabuleiro = geraMatrizTerreno(escolhaLinhas, escolhaColunas, escolhaMinas)
        var tabuleiro2:  Array<Array<Pair<String, Boolean>>>? = null
        if (escolhaMenu=="2"){
            do {
                print("Qual o ficheiro de jogo a carregar?"+"\n")
                val ficheiro = readln()
                tabuleiro2 = lerFicheiroJogo(ficheiro,escolhaLinhas,escolhaColunas)
                if (tabuleiro2!=null){ tabuleiro = tabuleiro2 }else {print("Ficheiro invalido."+"\n") }
            }while (tabuleiro2==null)
        }

        preencheNumMinasNoTerreno(tabuleiro)
        revelaMatriz(tabuleiro,0,0)
        while ((escolhaMenu=="1"||tabuleiro2!=null)&&(!perdeJogo(origem,destino, tabuleiro) && !ganhaJogo(origem,destino, tabuleiro))){

            print(criaTerreno(tabuleiro, escolhaLegenda, abracadabra) + "\n")

            print("Introduz a celula destino (ex: 2D)" + "\n")
            val jogada = readln()
            if (jogada == "sair") {return}
            if (jogada == "abracadabra") {abracadabra = true}

            val escolhaMovimento = obtemCoordenadas(jogada)

            if (escolhaMovimento!=null){destino = Pair(escolhaMovimento.first, escolhaMovimento.second)}
            if (perdeJogo(origem,destino, tabuleiro)&&validaMovimentoJogador(origem,destino)){
                print("Perdeste o Jogo!" + "\n")
            }else if (ganhaJogo(origem,destino, tabuleiro)&&validaMovimentoJogador(origem,destino)){
                print("Ganhaste o jogo!")
            } else if (escolhaMovimento != null && jogada != "" && validaMovimentoJogador(origem,destino) &&
                validaCoordenadasDentroTerreno(destino, escolhaLinhas, escolhaColunas) && !perdeJogo(origem,destino, tabuleiro) && !ganhaJogo(origem,destino, tabuleiro)){
                criaMatrizJogada(tabuleiro, origem, destino)
                origem = destino
            }else{print("Movimento invalido." + "\n")}
        }
        }while (escolhaMenu!="0")
}


