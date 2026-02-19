const jsWall = extend(Wall, "js-wall", {
init(){
Log.info("JavaScript Here")
}
})
jsWall.requirement(Category.defense, ItemStack.with())