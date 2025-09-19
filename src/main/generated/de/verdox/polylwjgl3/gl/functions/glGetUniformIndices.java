package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

public interface glGetUniformIndices {

    public void nglGetUniformIndices(int program, int uniformCount, long uniformNames, long uniformIndices);

/**
 * <a href="https://docs.gl/es3/glGetUniformIndices">Reference Page</a>
 */
    public void glGetUniformIndices(@NativeType("GLuint") int program, @NativeType("GLchar const * const *") PointerBuffer uniformNames, @NativeType("GLuint *") IntBuffer uniformIndices);

/**
 * Array version of: {@link #glGetUniformIndices GetUniformIndices}
 *
 * @see <a href="https://docs.gl/es3/glGetUniformIndices">Reference Page</a>
 */
    public void glGetUniformIndices(@NativeType("GLuint") int program, @NativeType("GLchar const * const *") PointerBuffer uniformNames, @NativeType("GLuint *") int[] uniformIndices);

}
