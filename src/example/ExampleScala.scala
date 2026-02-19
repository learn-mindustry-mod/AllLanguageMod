package example

import arc.util.Log
import mindustry.`type`.{Category, ItemStack}
import mindustry.world.blocks.defense.Wall

class ExampleScala(name: String) extends Wall(name) {
  requirements(Category.defense, ItemStack.`with`())
  Log.info("Scala here")
}
