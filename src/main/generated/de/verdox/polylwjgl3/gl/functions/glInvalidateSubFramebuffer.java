package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glInvalidateSubFramebuffer {

    public void nglInvalidateSubFramebuffer(int target, int numAttachments, long attachments, int x, int y, int width, int height);

/**
 * <a href="https://docs.gl/es3/glInvalidateSubFramebuffer">Reference Page</a>
 */
    public void glInvalidateSubFramebuffer(@NativeType("GLenum") int target, @NativeType("GLenum const *") IntBuffer attachments, @NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height);

/**
 * <a href="https://docs.gl/es3/glInvalidateSubFramebuffer">Reference Page</a>
 */
    public void glInvalidateSubFramebuffer(@NativeType("GLenum") int target, @NativeType("GLenum const *") int attachment, @NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height);

/**
 * Array version of: {@link #glInvalidateSubFramebuffer InvalidateSubFramebuffer}
 *
 * @see <a href="https://docs.gl/es3/glInvalidateSubFramebuffer">Reference Page</a>
 */
    public void glInvalidateSubFramebuffer(@NativeType("GLenum") int target, @NativeType("GLenum const *") int[] attachments, @NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height);

}
