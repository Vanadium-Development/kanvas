package dev.vanadium.kanvas

import dev.vanadium.kanvas.display.Renderer
import dev.vanadium.kanvas.display.Window;

fun main() {
    val window = Window()
    window.show()

    val renderer = Renderer(window)
    renderer.start()
}