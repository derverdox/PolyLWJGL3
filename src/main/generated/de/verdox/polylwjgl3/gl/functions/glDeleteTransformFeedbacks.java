package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glDeleteTransformFeedbacks {

    public void nglDeleteTransformFeedbacks(int n, long ids);

/**
 * <a href="https://docs.gl/es3/glDeleteTransformFeedbacks">Reference Page</a>
 */
    public void glDeleteTransformFeedbacks(@NativeType("GLuint const *") IntBuffer ids);

/**
 * <a href="https://docs.gl/es3/glDeleteTransformFeedbacks">Reference Page</a>
 */
    public void glDeleteTransformFeedbacks(@NativeType("GLuint const *") int id);

/**
 * Array version of: {@link #glDeleteTransformFeedbacks DeleteTransformFeedbacks}
 *
 * @see <a href="https://docs.gl/es3/glDeleteTransformFeedbacks">Reference Page</a>
 */
    public void glDeleteTransformFeedbacks(@NativeType("GLuint const *") int[] ids);

}
