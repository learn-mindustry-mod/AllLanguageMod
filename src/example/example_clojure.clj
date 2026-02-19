(ns example.example-clojure
  (:import [arc.util Log]
           [mindustry.type Category ItemStack]
           [mindustry.world.blocks.defense Wall]))

(defn create-wall [name]
  (let [wall (proxy [Wall] [name])]
    (.requirements wall Category/defense (ItemStack/with (object-array 0)))
    (Log/info "Clojure here")
    wall))
