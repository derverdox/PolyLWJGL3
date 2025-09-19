package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGetSamplerParameteriv {

    public void nglGetSamplerParameteriv(int sampler, int pname, long params);

/**
 * <a href="https://docs.gl/es3/glGetSamplerParameter">Reference Page</a>
 */
    public void glGetSamplerParameteriv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params);

/**
 * Array version of: {@link #glGetSamplerParameteriv GetSamplerParameteriv}
 *
 * @see <a href="https://docs.gl/es3/glGetSamplerParameter">Reference Page</a>
 */
    public void glGetSamplerParameteriv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params);

}
