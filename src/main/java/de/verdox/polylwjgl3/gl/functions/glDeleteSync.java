package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glDeleteSync {

    public void nglDeleteSync(long sync);

/**
 * <a href="https://docs.gl/es3/glDeleteSync">Reference Page</a>
 */
    public void glDeleteSync(@NativeType("GLsync") long sync);

}
