package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.jetbrains.annotations.*;
import org.lwjgl.system.*;

public interface glGetProgramBinary {

    public void nglGetProgramBinary(int program, int bufSize, long length, long binaryFormat, long binary);

/**
 * <a href="https://docs.gl/es3/glGetProgramBinary">Reference Page</a>
 */
    public void glGetProgramBinary(@NativeType("GLuint") int program, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLenum *") IntBuffer binaryFormat, @NativeType("void *") ByteBuffer binary);

/**
 * Array version of: {@link #glGetProgramBinary GetProgramBinary}
 *
 * @see <a href="https://docs.gl/es3/glGetProgramBinary">Reference Page</a>
 */
    public void glGetProgramBinary(@NativeType("GLuint") int program, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLenum *") int[] binaryFormat, @NativeType("void *") ByteBuffer binary);

}
