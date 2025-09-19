package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glGetSamplerParameteri {

/**
 * <a href="https://docs.gl/es3/glGetSamplerParameter">Reference Page</a>
 */
@NativeType("void")
    public int glGetSamplerParameteri(@NativeType("GLuint") int sampler, @NativeType("GLenum") int pname);

}
