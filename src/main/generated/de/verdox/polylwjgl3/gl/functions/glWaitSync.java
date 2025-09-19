package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glWaitSync {

    public void nglWaitSync(long sync, int flags, long timeout);

/**
 * <a href="https://docs.gl/es3/glWaitSync">Reference Page</a>
 */
    public void glWaitSync(@NativeType("GLsync") long sync, @NativeType("GLbitfield") int flags, @NativeType("GLuint64") long timeout);

}
