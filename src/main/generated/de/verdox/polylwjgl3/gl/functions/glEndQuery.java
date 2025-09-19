package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glEndQuery {

/**
 * <a href="https://docs.gl/es3/glEndQuery">Reference Page</a>
 */
    public void glEndQuery(@NativeType("GLenum") int target);

}
