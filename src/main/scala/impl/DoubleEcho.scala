package edu.luc.cs.cs371.echo
package impl

class DoubleEcho extends main.Echo:
  def echo(msg: String): String =
    if msg.isEmpty then " " else s"$msg $msg"
end DoubleEcho
