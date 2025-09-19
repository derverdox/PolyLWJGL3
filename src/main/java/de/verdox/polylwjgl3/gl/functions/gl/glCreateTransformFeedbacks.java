package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.IntBuffer;

public interface glCreateTransformFeedbacks {

    /**
     * Unsafe version of: {@link #glCreateTransformFeedbacks CreateTransformFeedbacks}
     *
     * @param n the number of transform feedback object names to create
     */
    void nglCreateTransformFeedbacks(int n, long ids);

    /**
     * Returns {@code n} previously unused transform feedback object names in {@code ids}, each representing a new state vector.
     *
     * @param ids the buffer in which to return the names
     * @see <a href="https://docs.gl/gl4/glCreateTransformFeedbacks">Reference Page</a>
     */
    void glCreateTransformFeedbacks(@NativeType("GLuint *") IntBuffer ids);

    /**
     * Returns {@code n} previously unused transform feedback object names in {@code ids}, each representing a new state vector.
     *
     * @see <a href="https://docs.gl/gl4/glCreateTransformFeedbacks">Reference Page</a>
     */
    @NativeType("void")
    int glCreateTransformFeedbacks();

    /**
     * Array version of: {@link #glCreateTransformFeedbacks CreateTransformFeedbacks}
     *
     * @see <a href="https://docs.gl/gl4/glCreateTransformFeedbacks">Reference Page</a>
     */
    default void glCreateTransformFeedbacks(@NativeType("GLuint *") int[] ids) {
        glCreateTransformFeedbacks(IntBuffer.wrap(ids));
    }

}
