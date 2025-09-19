package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glGetIntegeri {

/**
 * <a href="https://docs.gl/es3/glGetIntegeri_v">Reference Page</a>
 */
@NativeType("void")
    public int glGetIntegeri(@NativeType("GLenum") int target, @NativeType("GLuint") int index);

}
