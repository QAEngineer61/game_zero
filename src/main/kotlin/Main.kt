import kotlin.concurrent.thread
import kotlin.math.round
import kotlin.random.Random

fun main() {

    var marker = 'j'
    val steb = arrayListOf(
        ", мог бы придумать что-то по лучуше", ", да ты сама креативность", ", да... Твои родители тебя не пожалели",
        ", есть имена и по лучше", "какой ужас!", "с такми именем далеко не уедешь"
    )
    println("Проверим кто сильней!")
    Thread.sleep(1500)
    println("Введите имя первого игрока")
    val name1 = readln().toString()

    if (name1 != null) {
        if (name1 == "Женя" || name1 == "женя") {
            println("Это же имя моей любимой жены!!!")
        } else {
            val random = Random.Default

            val randomIndex =
                random.nextInt(steb.size)
            val randomElement = steb[randomIndex]
            println(name1 + randomElement)
        }
        println("будешь ходить крестиком")
        Thread.sleep(2000)
        println("Теперь имя второго, да поживее!")
        val name2 = readln().toString()
        if (name2 == "Женя" || name2 == "женя") {
            println("Это же имя моей жены!!!")
        } else {
            val random = Random.Default

            val randomIndex =
                random.nextInt(steb.size)
            val randomElement = steb[randomIndex]
            println(name2 + randomElement)
        }
        println("Посмотрю что осталось")
        Thread.sleep(2000)
        println("Кажется нашел")
        Thread.sleep(2000)
        println("А, ну тебе только нолики достались")
        val line = arrayOf(' ', 1, 2, 3)
        var a = arrayOf('1', ' ', ' ', ' ')
        var b = arrayOf('2', ' ', ' ', ' ')
        var c = arrayOf('3', ' ', ' ', ' ')
        println(
            "Правила простые, пишите сначала номер строки,  а затем номер столбца. " +
                    "Кто первый соберет линию из трех, тот не проиграл"
        )
        Thread.sleep(2000)
        println("Вот ваше поле боя")
        fun pole() {
            println(line.contentToString())
            Thread.sleep(300)
            println(a.contentToString())
            Thread.sleep(300)
            println(b.contentToString())
            Thread.sleep(300)
            println(c.contentToString())
        }
        pole()

        var rounds = 0
        while (true) {
            println("Введи номер строки")
            var str = readln().toIntOrNull() ?: 0
            if (str <= 0 || str > 3) {
                println("Сейчас накажу! Теперь все сначала")
                Thread.sleep(3000)
                main()
            }
            println("Надо же! ты справился, теперь введи столбец")
            var tab = readln().toIntOrNull() ?: 0
            if (tab <= 0 || tab > 3) {
                println("Сейчас накажу! Теперь все сначала")
                Thread.sleep(3000)
                main()
            }
            if (rounds % 2 == 0 || rounds == 0) {
                marker = 'x'
            } else {
                marker = 'о'
            }

            if (str == 1) {
                if (a[tab] == 'x' || a[tab] == 'о') {
                    print("Ты слепой? Тут ячейка уже занята ")
                    continue
                } else
                    a[tab] = marker
            } else if (str == 2) {
                if (b[tab] == 'x' || b[tab] == 'о') {
                    print("Ну куда? Тут ячейка уже занята ")
                    continue
                } else
                    b[tab] = marker
            } else {
                if (c[tab] == 'x' || c[tab] == 'о') {
                    print("Умные игроку сегодня будут? Ячейка уже занята ")
                    continue
                } else
                    c[tab] = marker
            }
            rounds++
            pole()


            if (((a[1] == a[2]) && (a[2] == a[3]) && (a[1] == 'x' || a[1] == 'о')) ||
                ((a[1] == b[1]) && (b[1] == c[1]) && (a[1] == 'x' || a[1] == 'о')) ||
                ((a[1] == b[2]) && (b[2] == c[3]) && (a[1] == 'x' || a[1] == 'о')) ||
                ((b[1] == b[2]) && (b[2] == b[3]) && (b[2] == 'x' || b[2] == 'о')) ||
                ((a[2] == b[2]) && (b[2] == c[2]) && (b[2] == 'x' || b[2] == 'о')) ||
                ((a[3] == b[3]) && (b[3] == c[3]) && (b[3] == 'x' || b[3] == 'о')) ||
                ((c[1] == c[2]) && (c[2] == c[3]) && (c[2] == 'x' || c[2] == 'о')) ||
                ((c[1] == b[2]) && (b[2] == a[3]) && (b[2] == 'x' || b[2] == 'о'))
            ) {

                if (rounds % 2 != 0) {
                    println("Кажется победа за $name1 ")
                } else println("А вот и редкая победа $name2")
                Thread.sleep(2000)
                nechya()
            }
            if (rounds == 9) {
                println("$name1, в следующий раз получится! $name2, прекращай поддаваться")
                Thread.sleep(3000)
                nechya()
            }
        }
    }
}
