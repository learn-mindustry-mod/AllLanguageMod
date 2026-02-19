package example

import arc.util.Log
import mindustry.type.Category
import mindustry.type.ItemStack
import mindustry.world.blocks.defense.Wall

class ExampleKotlin(name: String) : Wall(name){
    init{
        requirements(Category.defense, ItemStack.with())
        Log.info("Kotlin here")
    }
}
