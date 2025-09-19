package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGenTransformFeedbacks {

    public void nglGenTransformFeedbacks(int n, long ids);

/**
 * <a href="https://docs.gl/es3/glGenTransformFeedbacks">Reference Page</a>
 */
    public void glGenTransformFeedbacks(@NativeType("GLuint *") IntBuffer ids);

/**
 * <a href="https://docs.gl/es3/glGenTransformFeedbacks">Reference Page</a>
 */
@NativeType("void")
    public int glGenTransformFeedbacks();

/**
 * Array version of: {@link #glGenTransformFeedbacks GenTransformFeedbacks}
 *
 * @see <a href="https://docs.gl/es3/glGenTransformFeedbacks">Reference Page</a>
 */
    public void glGenTransformFeedbacks(@NativeType("GLuint *") int[] ids);

}
