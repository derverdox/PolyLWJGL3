package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glBeginQuery {

/**
 * <a href="https://docs.gl/es3/glBeginQuery">Reference Page</a>
 */
    public void glBeginQuery(@NativeType("GLenum") int target, @NativeType("GLuint") int id);

}
