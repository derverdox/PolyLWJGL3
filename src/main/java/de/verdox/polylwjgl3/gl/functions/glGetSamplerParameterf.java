package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glGetSamplerParameterf {

/**
 * <a href="https://docs.gl/es3/glGetSamplerParameter">Reference Page</a>
 */
@NativeType("void")
    public float glGetSamplerParameterf(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname);

}
