package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGetActiveUniformsiv {

    public void nglGetActiveUniformsiv(int program, int uniformCount, long uniformIndices, int pname, long params);

/**
 * <a href="https://docs.gl/es3/glGetActiveUniforms">Reference Page</a>
 */
    public void glGetActiveUniformsiv(@NativeType("GLuint") int program, @NativeType("GLuint const *") IntBuffer uniformIndices, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params);

/**
 * Array version of: {@link #glGetActiveUniformsiv GetActiveUniformsiv}
 *
 * @see <a href="https://docs.gl/es3/glGetActiveUniforms">Reference Page</a>
 */
    public void glGetActiveUniformsiv(@NativeType("GLuint") int program, @NativeType("GLuint const *") int[] uniformIndices, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params);

}
