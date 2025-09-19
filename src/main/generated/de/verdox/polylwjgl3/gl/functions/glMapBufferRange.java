package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.jetbrains.annotations.*;
import org.lwjgl.system.*;

public interface glMapBufferRange {

    public long nglMapBufferRange(int target, long offset, long length, int access);

/**
 * <a href="https://docs.gl/es3/glMapBufferRange">Reference Page</a>
 */
@Nullable
@NativeType("void *")
    public ByteBuffer glMapBufferRange(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("GLsizeiptr") long length, @NativeType("GLbitfield") int access);

/**
 * <a href="https://docs.gl/es3/glMapBufferRange">Reference Page</a>
 */
@Nullable
@NativeType("void *")
    public ByteBuffer glMapBufferRange(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("GLsizeiptr") long length, @NativeType("GLbitfield") int access, @Nullable ByteBuffer old_buffer);

}
