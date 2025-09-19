package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glSamplerParameteriv {

    public void nglSamplerParameteriv(int sampler, int pname, long param);

/**
 * <a href="https://docs.gl/es3/glSamplerParameter">Reference Page</a>
 */
    public void glSamplerParameteriv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer param);

/**
 * Array version of: {@link #glSamplerParameteriv SamplerParameteriv}
 *
 * @see <a href="https://docs.gl/es3/glSamplerParameter">Reference Page</a>
 */
    public void glSamplerParameteriv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] param);

}
