//compact function also called single line expression function.
fun compact_function(name: String): String=name;
//You can also define small functions using lambdas:
val add = { a: Int, b: Int -> a + b }
//This isn’t declared with fun, but it’s still a compact function.
fun main(){
    println(compact_function("muhammad munir"))
    println(add(2,3))
}