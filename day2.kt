/*
 * Variables: 
 * 	- mutable: they are dynamic in nature: => var
 * 	- immutable: CONSTANTS => val
 * 
 * Parts Of variable: 
 * - key word (var or val)
 * - variable name 
 * - Datatype
 * - value
 * 
 * Data Types:
 * - Numbers: Int, Long, Float, Double
 * - Strings: ""
 * - Characters: ''
 * - Boolean: true or false
 * */


/*
 * FUNCTION: 
 *  - does one core task ( fetch data, format texts etc)
 * Types:
 * - paramterized: 
 * - non-parameterized:
 * 
 * Parts:
 * - key word
 * - function name
 * - parenthesis
 * - data type (use this when you are returning a value)
 * - curly braces
 * 
 * */

 var name:String = "John Doe"

 // function definition
 fun greetings(){
     println("Welcome to SafariLAB!")
 }
 
 // parametrized function ( the parameters are automatically set to constants)
 fun afternoonGreetings(name:String){
 //     name = "John Kamau" // returns an
 //      error since parameters are constants in natures 
     println("GoodAfternoon $name")
 }
 
 fun getSumOfNumbers(num1:Int, num2:Int):Int{
     return num1+num2    
 }
 
 fun welcomeMessage(){
     println("Welcome home!")
 }
 
 fun condition(i:Int) = i<=10 
 
 // "==============================================="
 
 fun addOperation(num1:Int , num2:Int):Int{
         return num1 + num2 
 }
 
 fun multiplyOperation(num1:Int, num2:Float){
     println(num1 * num2)
 } 
 
 fun toggleLights(lightsOn:String){
     if(lightsOn =="ON" ){
         println("Switching lights OFF")
     }else{
         println("Switching lights ON")        
     }
 }
 
 
 /*
  * LOOPS:
  * - while
  * - do...while
  * - for..in (list of ITEMS and RANGE) 
  * 
  * parts:
  * - statements
  * - conditions
  * 
  * */
 
  var start:Int = 10 
  var fruits = listOf("apple","mango", "banana","pear")
  
  
  
 // statements & expressions
 fun main() {    
     
     while(start< 20){
 //         println(start)
         start++
     }
     start = 0
     
     do{
 //         println("Hello World #$start")
         start+=1
     } while(start<=10)
     
     
     
     for (fruit in fruits){
 //         println(fruit)
     }
     
     for (number in 1..10){
 //         print("$number ")
     }
     
     println()
     
     for (number in 1 until 10){
 //         print("$number ")
     }
     
     println()
     
     for (number in 10 downTo -10){
 //         print("$number ")
     }
     
     
     for (letter in 'a'..'z'){
         print(letter)
     }
     println()
     
     for (letter in "jnskhm"){
         print(letter)
     }
     println()
        for (letter in "jnskhm"){
         print(letter +1)
     }
      println()
      
          for (letter in "derrick"){
             print(letter)
         }
 
     
     
     
     
     
     
     
     
 //     println(addOperation(10,12))
 //     println(multiplyOperation(12,12.12f))
 //     println(Integer.MAX_VALUE)
 //     println(Long.MAX_VALUE)
 //     println("===================")
 //     println(Float.MAX_VALUE)
 //     println(Double.MAX_VALUE)  
 //    greetings() // calling the function
 //    afternoonGreetings("John Doe")
 //    println(getSumOfNumbers(12,18))
     
 //    if(condition(10)) {
 //        println("This is 10")
 //    }else{
 //        println("This is not 10")
 //    }
    
 //    println(name)
 //    name = 12
 //    println(name)
 //    welcomeMessage() // call the function
 }
 
 
 
 
 
 
 