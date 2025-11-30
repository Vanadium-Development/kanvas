package dev.vanadium.kanvas.display.shader

import org.lwjgl.opengl.GL20
import java.io.File

class Shader(
    vertexSource: String,
    fragmentSource: String
) {
    private val vertexHandle = compileShader(vertexSource, GL20.GL_VERTEX_SHADER)
    private val fragmentHandle = compileShader(fragmentSource, GL20.GL_FRAGMENT_SHADER)
    val program = createProgram()

    companion object {
        fun createShader(shaderName: String): Shader {
            val directoryPath = "/shaders/$shaderName"
            val vertexSource = File(directoryPath, "$shaderName.vert.glsl")
            if (!vertexSource.exists() || !vertexSource.isFile) {
                throw RuntimeException("Vertex shader source does not exist: ${vertexSource.path}")
            }
            val fragmentSource = File(directoryPath, "$shaderName.frag.glsl")
            if (!fragmentSource.exists() || !fragmentSource.isFile) {
                throw RuntimeException("Fragment shader source does not exist: ${fragmentSource.path}")
            }
            return Shader(vertexSource.readText(), fragmentSource.readText())
        }
    }

    private fun compileShader(
        source: String,
        shaderType: Int
    ): Int {
        val shaderHandle = GL20.glCreateShader(shaderType)
        GL20.glShaderSource(shaderHandle, source)
        GL20.glCompileShader(shaderHandle)
        if (GL20.glGetShaderi(shaderHandle, GL20.GL_COMPILE_STATUS) == GL20.GL_FALSE) {
            throw RuntimeException(GL20.glGetShaderInfoLog(shaderHandle))
        }
        return shaderHandle
    }

    private fun createProgram(): Int {
        val program = GL20.glCreateProgram()
        GL20.glAttachShader(program, vertexHandle)
        GL20.glAttachShader(program, fragmentHandle)
        GL20.glLinkProgram(program)
        if (GL20.glGetProgrami(program, GL20.GL_LINK_STATUS) == GL20.GL_FALSE) {
            throw RuntimeException(GL20.glGetProgramInfoLog(program))
        }
        GL20.glDetachShader(program, vertexHandle)
        GL20.glDetachShader(program, fragmentHandle)
        GL20.glDeleteShader(vertexHandle)
        GL20.glDeleteShader(fragmentHandle)
        return program
    }

}