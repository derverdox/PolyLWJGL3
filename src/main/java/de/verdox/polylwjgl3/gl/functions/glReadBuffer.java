package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glReadBuffer {

/**
 * <a href="https://docs.gl/es3/glReadBuffer">Reference Page</a>
 */
    public void glReadBuffer(@NativeType("GLenum") int src);

}
