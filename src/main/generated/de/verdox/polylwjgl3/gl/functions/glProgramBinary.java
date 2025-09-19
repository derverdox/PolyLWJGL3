package de.verdox.polylwjgl3.gl.functions;

import java.nio.*;

import org.lwjgl.system.*;

public interface glProgramBinary {

    public void nglProgramBinary(int program, int binaryFormat, long binary, int length);

/**
 * <a href="https://docs.gl/es3/glProgramBinary">Reference Page</a>
 */
    public void glProgramBinary(@NativeType("GLuint") int program, @NativeType("GLenum") int binaryFormat, @NativeType("void const *") ByteBuffer binary);

}
