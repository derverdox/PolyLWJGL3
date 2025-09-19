package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glUniform3uiv {

    public void nglUniform3uiv(int location, int count, long value);

/**
 * <a href="https://docs.gl/es3/glUniform">Reference Page</a>
 */
    public void glUniform3uiv(@NativeType("GLint") int location, @NativeType("GLuint const *") IntBuffer value);

/**
 * Array version of: {@link #glUniform3uiv Uniform3uiv}
 *
 * @see <a href="https://docs.gl/es3/glUniform">Reference Page</a>
 */
    public void glUniform3uiv(@NativeType("GLint") int location, @NativeType("GLuint const *") int[] value);

}
