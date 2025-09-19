package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGenSamplers {

    public void nglGenSamplers(int count, long samplers);

/**
 * <a href="https://docs.gl/es3/glGenSamplers">Reference Page</a>
 */
    public void glGenSamplers(@NativeType("GLuint *") IntBuffer samplers);

/**
 * <a href="https://docs.gl/es3/glGenSamplers">Reference Page</a>
 */
@NativeType("void")
    public int glGenSamplers();

/**
 * Array version of: {@link #glGenSamplers GenSamplers}
 *
 * @see <a href="https://docs.gl/es3/glGenSamplers">Reference Page</a>
 */
    public void glGenSamplers(@NativeType("GLuint *") int[] samplers);

}
