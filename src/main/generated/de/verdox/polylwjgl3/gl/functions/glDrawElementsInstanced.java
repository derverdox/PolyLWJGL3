package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glDrawElementsInstanced {

    public void nglDrawElementsInstanced(int mode, int count, int type, long indices, int instancecount);

/**
 * <a href="https://docs.gl/es3/glDrawElementsInstanced">Reference Page</a>
 */
    public void glDrawElementsInstanced(@NativeType("GLenum") int mode, @NativeType("GLsizei") int count, @NativeType("GLenum") int type, @NativeType("void const *") long indices, @NativeType("GLsizei") int instancecount);

/**
 * <a href="https://docs.gl/es3/glDrawElementsInstanced">Reference Page</a>
 */
    public void glDrawElementsInstanced(@NativeType("GLenum") int mode, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer indices, @NativeType("GLsizei") int instancecount);

/**
 * <a href="https://docs.gl/es3/glDrawElementsInstanced">Reference Page</a>
 */
    public void glDrawElementsInstanced(@NativeType("GLenum") int mode, @NativeType("void const *") ByteBuffer indices, @NativeType("GLsizei") int instancecount);

/**
 * <a href="https://docs.gl/es3/glDrawElementsInstanced">Reference Page</a>
 */
    public void glDrawElementsInstanced(@NativeType("GLenum") int mode, @NativeType("void const *") ShortBuffer indices, @NativeType("GLsizei") int instancecount);

/**
 * <a href="https://docs.gl/es3/glDrawElementsInstanced">Reference Page</a>
 */
    public void glDrawElementsInstanced(@NativeType("GLenum") int mode, @NativeType("void const *") IntBuffer indices, @NativeType("GLsizei") int instancecount);

}
