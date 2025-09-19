package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGenQueries {

    public void nglGenQueries(int n, long ids);

/**
 * <a href="https://docs.gl/es3/glGenQueries">Reference Page</a>
 */
    public void glGenQueries(@NativeType("GLuint *") IntBuffer ids);

/**
 * <a href="https://docs.gl/es3/glGenQueries">Reference Page</a>
 */
@NativeType("void")
    public int glGenQueries();

/**
 * Array version of: {@link #glGenQueries GenQueries}
 *
 * @see <a href="https://docs.gl/es3/glGenQueries">Reference Page</a>
 */
    public void glGenQueries(@NativeType("GLuint *") int[] ids);

}
