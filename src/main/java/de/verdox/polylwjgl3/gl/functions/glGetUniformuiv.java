package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGetUniformuiv {

    public void nglGetUniformuiv(int program, int location, long params);

/**
 * <a href="https://docs.gl/es3/glGetUniform">Reference Page</a>
 */
    public void glGetUniformuiv(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint *") IntBuffer params);

/**
 * Array version of: {@link #glGetUniformuiv GetUniformuiv}
 *
 * @see <a href="https://docs.gl/es3/glGetUniform">Reference Page</a>
 */
    public void glGetUniformuiv(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint *") int[] params);

}
