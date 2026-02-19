package example

import arc.util.Log
import mindustry.type.Category
import mindustry.type.ItemStack
import mindustry.world.blocks.defense.Wall

class ExampleGroovy extends Wall {
    ExampleGroovy(String name) {
        super(name)
        requirements(Category.defense, ItemStack.with())
        Log.info("Groovy here")
    }
}
