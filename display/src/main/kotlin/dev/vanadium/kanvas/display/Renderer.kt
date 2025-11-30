package dev.vanadium.kanvas.display

import org.lwjgl.glfw.GLFW
import org.lwjgl.opengl.GL
import org.lwjgl.opengl.GL11

class Renderer(val window: Window) {

    fun start() {
        GL.createCapabilities()
        while (!window.shouldClose) {
            GL11.glClearColor(.3f, .3f, .3f, 0f)
            GL11.glClear(GL11.GL_COLOR_BUFFER_BIT or GL11.GL_DEPTH_BUFFER_BIT)

            GLFW.glfwSwapBuffers(window.handle)
            GLFW.glfwPollEvents()
        }
    }

}