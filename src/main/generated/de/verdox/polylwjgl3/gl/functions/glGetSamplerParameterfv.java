package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glGetSamplerParameterfv {

    public void nglGetSamplerParameterfv(int sampler, int pname, long params);

/**
 * <a href="https://docs.gl/es3/glGetSamplerParameter">Reference Page</a>
 */
    public void glGetSamplerParameterfv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params);

/**
 * Array version of: {@link #glGetSamplerParameterfv GetSamplerParameterfv}
 *
 * @see <a href="https://docs.gl/es3/glGetSamplerParameter">Reference Page</a>
 */
    public void glGetSamplerParameterfv(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params);

}
