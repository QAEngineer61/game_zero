fun nechya() {
    println("Потратим еще немного времени?")
    Thread.sleep(3000)
    println("А сыграем еще?")
    Thread.sleep(2000)
    println("Если хочешь сыграть, введи 1 ")
    var povtor = readln().toString()
    if (povtor == "1") {
        main()
    } else {
        print("Ну и иди нахер")
        System.exit(0)
    }
}