package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glClientWaitSync {

    public int nglClientWaitSync(long sync, int flags, long timeout);

/**
 * <a href="https://docs.gl/es3/glClientWaitSync">Reference Page</a>
 */
@NativeType("GLenum")
    public int glClientWaitSync(@NativeType("GLsync") long sync, @NativeType("GLbitfield") int flags, @NativeType("GLuint64") long timeout);

}
