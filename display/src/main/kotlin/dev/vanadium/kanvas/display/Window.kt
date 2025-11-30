package dev.vanadium.kanvas.display

import org.lwjgl.glfw.GLFW
import org.lwjgl.glfw.GLFWErrorCallback
import org.lwjgl.system.MemoryUtil
import java.awt.SystemColor.window

class Window {
    private var windowHandle: Long = MemoryUtil.NULL
    private var primaryMonitor: Long = MemoryUtil.NULL

    val handle get() = windowHandle
    val shouldClose get() = GLFW.glfwWindowShouldClose(windowHandle)

    init {
        initialize()
    }

    private fun initialize() {
        GLFW.glfwSetErrorCallback(GLFWErrorCallback.createPrint(System.err))

        if (!GLFW.glfwInit()) {
            throw RuntimeException("Could not initialize GLFW")
        }

        GLFW.glfwDefaultWindowHints()
        GLFW.glfwWindowHint(GLFW.GLFW_VISIBLE, GLFW.GLFW_FALSE)
        GLFW.glfwWindowHint(GLFW.GLFW_RESIZABLE, GLFW.GLFW_FALSE)

        primaryMonitor = GLFW.glfwGetPrimaryMonitor()
        if (primaryMonitor == MemoryUtil.NULL) {
            throw RuntimeException("Could not acquire primary monitor")
        }

        val videoMode = GLFW.glfwGetVideoMode(primaryMonitor)
                        ?: throw RuntimeException("Could not get video mode of the monitor")

        windowHandle =
            GLFW.glfwCreateWindow(videoMode.width(), videoMode.height(), "Kanvas", primaryMonitor, MemoryUtil.NULL)

        if (windowHandle == MemoryUtil.NULL) {
            throw RuntimeException("Could not create GLFW window")
        }

        GLFW.glfwMakeContextCurrent(windowHandle)
        GLFW.glfwSwapInterval(1)
    }

    fun show() {
        GLFW.glfwShowWindow(windowHandle)
    }

}