package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glDeleteSamplers {

    public void nglDeleteSamplers(int count, long samplers);

/**
 * <a href="https://docs.gl/es3/glDeleteSamplers">Reference Page</a>
 */
    public void glDeleteSamplers(@NativeType("GLuint const *") IntBuffer samplers);

/**
 * <a href="https://docs.gl/es3/glDeleteSamplers">Reference Page</a>
 */
    public void glDeleteSamplers(@NativeType("GLuint const *") int sampler);

/**
 * Array version of: {@link #glDeleteSamplers DeleteSamplers}
 *
 * @see <a href="https://docs.gl/es3/glDeleteSamplers">Reference Page</a>
 */
    public void glDeleteSamplers(@NativeType("GLuint const *") int[] samplers);

}
