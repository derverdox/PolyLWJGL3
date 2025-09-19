package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glSamplerParameterfv {

    public void nglSamplerParameterfv(int sampler, int pname, long param);

/**
 * <a href="https://docs.gl/es3/glSamplerParameter">Reference Page</a>
 */
    public void glSamplerParameterfv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer param);

/**
 * Array version of: {@link #glSamplerParameterfv SamplerParameterfv}
 *
 * @see <a href="https://docs.gl/es3/glSamplerParameter">Reference Page</a>
 */
    public void glSamplerParameterfv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] param);

}
