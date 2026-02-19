package example

import arc.Core
import arc.Events
import arc.func.Cons
import arc.util.{Log, Time}
import clojure.java.api.Clojure
import mindustry.Vars
import mindustry.game.EventType.ClientLoadEvent
import mindustry.mod.Mod
import mindustry.ui.dialogs.BaseDialog
import org.jruby.embed.ScriptingContainer
import org.python.util.PythonInterpreter

import java.nio.charset.StandardCharsets
import scala.io.Source

class ExampleScalaMain extends Mod {
  private val jrubyContainer = new ScriptingContainer()

  private val jythonInterpreter = new PythonInterpreter()

  Log.info("Loaded ExampleScalaMain constructor.")

  Events.on(classOf[ClientLoadEvent], new Cons[ClientLoadEvent] {
    override def get(e: ClientLoadEvent): Unit = {
      Time.runTask(10f, new Runnable {
        override def run(): Unit = {
          val dialog = new BaseDialog("frog")
          dialog.cont.add("behold").row()
          dialog.cont.image(Core.atlas.find("example-java-mod-frog")).pad(20f).row()
          dialog.cont.button("I see", new Runnable {
            override def run(): Unit = dialog.hide()
          }).size(100f, 50f)
          dialog.show()
        }
      })
    }
  })

  override def loadContent(): Unit = {
    Log.info("Loading some example content.")

    new ExampleKotlin("kotlin-wall")
    new ExampleGroovy("groovy-wall")
    new ExampleScala("scala-wall")
    loadJRubyWall("jruby-wall")
    loadJythonWall("jython-wall")
    loadClojureWall("clojure-wall")

    Seq("kotlin-wall", "groovy-wall", "scala-wall", "jruby-wall", "jython-wall", "clojure-wall").foreach(unlockModBlock)
  }

  private def unlockModBlock(localName: String): Unit = {
    Vars.content.block(s"example-java-mod-$localName").alwaysUnlocked = true
  }

  private def loadJRubyWall(name: String): Unit = {
    jrubyContainer.runScriptlet(readResource("/example/ExampleJRuby.rb"))
    jrubyContainer.put("wallName", name)
    jrubyContainer.runScriptlet("ExampleJRubyWall.new(wallName)")
  }

  private def loadJythonWall(name: String): Unit = {
    jythonInterpreter.exec(readResource("/example/ExampleJython.py"))
    jythonInterpreter.set("wall_name", name)
    jythonInterpreter.exec("ExampleJythonWall(wall_name)")
  }

  private def loadClojureWall(name: String): Unit = {
    val previousLoader = Thread.currentThread().getContextClassLoader
    val modLoader = getClass.getClassLoader
    Thread.currentThread().setContextClassLoader(modLoader)
    val require = Clojure.`var`("clojure.core", "require")
    require.invoke(Clojure.read("example.example-clojure"))
    val createWallFunction = Clojure.`var`("example.example-clojure", "create-wall")
    Thread.currentThread().setContextClassLoader(previousLoader)
    createWallFunction.invoke(name)
  }

  private def readResource(path: String): String = {
    val stream = getClass.getResourceAsStream(path)
    val source = Source.fromInputStream(stream, StandardCharsets.UTF_8.name())
    val content = source.mkString
    source.close()
    content
  }
}
