object Main extends App {
  val numbers = List(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
  val squaredEvens = squareEvenNumbers(numbers)
  println(squaredEvens)

  def squareEvenNumbers(numbers: List[Int]): List[Int] = {
    numbers.filter(_ % 2 == 0).map(n => n * n)
  }
}