package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glGetQueryi {

/**
 * <a href="https://docs.gl/es3/glGetQuery">Reference Page</a>
 */
@NativeType("void")
    public int glGetQueryi(@NativeType("GLenum") int target, @NativeType("GLenum") int pname);

}
