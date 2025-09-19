package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glVertexAttribIPointer {

    public void nglVertexAttribIPointer(int index, int size, int type, int stride, long pointer);

/**
 * <a href="https://docs.gl/es3/glVertexAttribIPointer">Reference Page</a>
 */
    public void glVertexAttribIPointer(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer);

/**
 * <a href="https://docs.gl/es3/glVertexAttribIPointer">Reference Page</a>
 */
    public void glVertexAttribIPointer(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer);

/**
 * <a href="https://docs.gl/es3/glVertexAttribIPointer">Reference Page</a>
 */
    public void glVertexAttribIPointer(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer);

/**
 * <a href="https://docs.gl/es3/glVertexAttribIPointer">Reference Page</a>
 */
    public void glVertexAttribIPointer(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer);

}
