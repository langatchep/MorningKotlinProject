 open class Cow{
  open  fun sound(){
        println("Moo!! Moo!!")
    }
}

class Lion(){
    override  fun sound(){
        p                                       rintln("Roar!")
    }

}

fun main() {

    var c = Cow()
    c.sound()
    
    var l = Lion()
    l.sound()

}