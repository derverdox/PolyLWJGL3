package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glUniform2uiv {

    public void nglUniform2uiv(int location, int count, long value);

/**
 * <a href="https://docs.gl/es3/glUniform">Reference Page</a>
 */
    public void glUniform2uiv(@NativeType("GLint") int location, @NativeType("GLuint const *") IntBuffer value);

/**
 * Array version of: {@link #glUniform2uiv Uniform2uiv}
 *
 * @see <a href="https://docs.gl/es3/glUniform">Reference Page</a>
 */
    public void glUniform2uiv(@NativeType("GLint") int location, @NativeType("GLuint const *") int[] value);

}
