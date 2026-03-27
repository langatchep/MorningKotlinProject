class Dog(var breed:String, var age: Int, var gender:String)

fun bark(){
    println("Woof!! Woof!!")
}

fun main() {

    var dog1  = Dog("german Shepherd" , 3,"female")
    println(dog1.breed)

    var dog2  = Dog("Siberian Husky",4,"male")
}