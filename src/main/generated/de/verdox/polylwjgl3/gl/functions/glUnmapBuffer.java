package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glUnmapBuffer {

/**
 * <a href="https://docs.gl/es3/glUnmapBuffer">Reference Page</a>
 */
@NativeType("GLboolean")
    public boolean glUnmapBuffer(@NativeType("GLenum") int target);

}
