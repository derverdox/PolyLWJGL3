package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glDeleteQueries {

    public void nglDeleteQueries(int n, long ids);

/**
 * <a href="https://docs.gl/es3/glDeleteQueries">Reference Page</a>
 */
    public void glDeleteQueries(@NativeType("GLuint const *") IntBuffer ids);

/**
 * <a href="https://docs.gl/es3/glDeleteQueries">Reference Page</a>
 */
    public void glDeleteQueries(@NativeType("GLuint const *") int id);

/**
 * Array version of: {@link #glDeleteQueries DeleteQueries}
 *
 * @see <a href="https://docs.gl/es3/glDeleteQueries">Reference Page</a>
 */
    public void glDeleteQueries(@NativeType("GLuint const *") int[] ids);

}
