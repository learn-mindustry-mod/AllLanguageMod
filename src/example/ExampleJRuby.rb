java_import 'arc.util.Log'
java_import 'mindustry.type.Category'
java_import 'mindustry.type.ItemStack'
java_import 'mindustry.world.blocks.defense.Wall'

class ExampleJRubyWall < Wall
  def initialize(name)
    super(name)
    requirements(Category.defense, ItemStack.with())
    Log.info('JRuby here')
  end
end
