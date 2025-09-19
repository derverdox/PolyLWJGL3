package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glSamplerParameterf {

/**
 * <a href="https://docs.gl/es3/glSamplerParameterf">Reference Page</a>
 */
    public void glSamplerParameterf(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname, @NativeType("GLfloat") float param);

}
