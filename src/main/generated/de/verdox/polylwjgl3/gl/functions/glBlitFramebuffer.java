package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glBlitFramebuffer {

/**
 * <a href="https://docs.gl/es3/glBlitFramebuffer">Reference Page</a>
 */
    public void glBlitFramebuffer(@NativeType("GLint") int srcX0, @NativeType("GLint") int srcY0, @NativeType("GLint") int srcX1, @NativeType("GLint") int srcY1, @NativeType("GLint") int dstX0, @NativeType("GLint") int dstY0, @NativeType("GLint") int dstX1, @NativeType("GLint") int dstY1, @NativeType("GLbitfield") int mask, @NativeType("GLenum") int filter);

}
