package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glDeleteVertexArrays {

    public void nglDeleteVertexArrays(int n, long arrays);

/**
 * <a href="https://docs.gl/es3/glDeleteVertexArrays">Reference Page</a>
 */
    public void glDeleteVertexArrays(@NativeType("GLuint const *") IntBuffer arrays);

/**
 * <a href="https://docs.gl/es3/glDeleteVertexArrays">Reference Page</a>
 */
    public void glDeleteVertexArrays(@NativeType("GLuint const *") int array);

/**
 * Array version of: {@link #glDeleteVertexArrays DeleteVertexArrays}
 *
 * @see <a href="https://docs.gl/es3/glDeleteVertexArrays">Reference Page</a>
 */
    public void glDeleteVertexArrays(@NativeType("GLuint const *") int[] arrays);

}
