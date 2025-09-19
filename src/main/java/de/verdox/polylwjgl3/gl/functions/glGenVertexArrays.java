package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGenVertexArrays {

    public void nglGenVertexArrays(int n, long arrays);

/**
 * <a href="https://docs.gl/es3/glGenVertexArrays">Reference Page</a>
 */
    public void glGenVertexArrays(@NativeType("GLuint *") IntBuffer arrays);

/**
 * <a href="https://docs.gl/es3/glGenVertexArrays">Reference Page</a>
 */
@NativeType("void")
    public int glGenVertexArrays();

/**
 * Array version of: {@link #glGenVertexArrays GenVertexArrays}
 *
 * @see <a href="https://docs.gl/es3/glGenVertexArrays">Reference Page</a>
 */
    public void glGenVertexArrays(@NativeType("GLuint *") int[] arrays);

}
