from arc.util import Log
from mindustry.type import Category, ItemStack
from mindustry.world.blocks.defense import Wall

class ExampleJythonWall(Wall):
    def __init__(self, name):
        Wall.__init__(self, name)
        self.requirements(Category.defense, ItemStack.with())
        Log.info("Jython here")
