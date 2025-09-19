package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glInvalidateFramebuffer {

    public void nglInvalidateFramebuffer(int target, int numAttachments, long attachments);

/**
 * <a href="https://docs.gl/es3/glInvalidateFramebuffer">Reference Page</a>
 */
    public void glInvalidateFramebuffer(@NativeType("GLenum") int target, @NativeType("GLenum const *") IntBuffer attachments);

/**
 * <a href="https://docs.gl/es3/glInvalidateFramebuffer">Reference Page</a>
 */
    public void glInvalidateFramebuffer(@NativeType("GLenum") int target, @NativeType("GLenum const *") int attachment);

/**
 * Array version of: {@link #glInvalidateFramebuffer InvalidateFramebuffer}
 *
 * @see <a href="https://docs.gl/es3/glInvalidateFramebuffer">Reference Page</a>
 */
    public void glInvalidateFramebuffer(@NativeType("GLenum") int target, @NativeType("GLenum const *") int[] attachments);

}
