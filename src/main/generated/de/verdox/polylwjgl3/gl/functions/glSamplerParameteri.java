package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glSamplerParameteri {

/**
 * <a href="https://docs.gl/es3/glSamplerParameteri">Reference Page</a>
 */
    public void glSamplerParameteri(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLint") int param);

}
