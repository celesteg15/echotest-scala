package edu.luc.cs.cs371.echo
package main

object Main:
  def main(args: Array[String]): Unit =
    val echos = Seq(new impl.SimpleEcho, new impl.DoubleEcho)
    val out = java.lang.System.out // ensure EchoJUnit's System.setOut captures output
    echos.foreach(e => out.println(e.echo("hello")))
    out.flush()
    // for e <- echos do
      //println(e.echo("hello"))
end Main
