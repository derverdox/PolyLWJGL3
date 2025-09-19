package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glFenceSync {

/**
 * <a href="https://docs.gl/es3/glFenceSync">Reference Page</a>
 */
@NativeType("GLsync")
    public long glFenceSync(@NativeType("GLenum") int condition, @NativeType("GLbitfield") int flags);

}
