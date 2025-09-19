package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.IntBuffer;

public interface glCreateSamplers {

    /**
     * Unsafe version of: {@link #glCreateSamplers CreateSamplers}
     *
     * @param n the number of sampler object names to create
     */
    void nglCreateSamplers(int n, long samplers);

    /**
     * Returns {@code n} previously unused sampler names in {@code samplers}, each representing a new sampler object.
     *
     * @param samplers the buffer in which to return the created sampler object names
     * @see <a href="https://docs.gl/gl4/glCreateSamplers">Reference Page</a>
     */
    void glCreateSamplers(@NativeType("GLuint *") IntBuffer samplers);

    /**
     * Returns {@code n} previously unused sampler names in {@code samplers}, each representing a new sampler object.
     *
     * @see <a href="https://docs.gl/gl4/glCreateSamplers">Reference Page</a>
     */
    @NativeType("void")
    int glCreateSamplers();

    /**
     * Array version of: {@link #glCreateSamplers CreateSamplers}
     *
     * @see <a href="https://docs.gl/gl4/glCreateSamplers">Reference Page</a>
     */
    default void glCreateSamplers(@NativeType("GLuint *") int[] samplers) {
        glCreateSamplers(IntBuffer.wrap(samplers));
    }

}
