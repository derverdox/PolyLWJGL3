package de.verdox.polylwjgl3.gl.functions.gl;

import java.nio.*;

import org.lwjgl.system.*;

public interface glBindFragDataLocation {

/**
 * Unsafe version of: {@link #glBindFragDataLocation BindFragDataLocation}
 */
    public void nglBindFragDataLocation(int program, int colorNumber, long name);

/**
 * Binds a user-defined varying out variable to a fragment shader color number.
 *
 * @param program     the name of the program containing varying out variable whose binding to modify
 * @param colorNumber the color number to bind the user-defined varying out variable to
 * @param name        the name of the user-defined varying out variable whose binding to modify
 *
 * @see <a href="https://docs.gl/gl4/glBindFragDataLocation">Reference Page</a>
 */
    public void glBindFragDataLocation(@NativeType("GLuint") int program, @NativeType("GLuint") int colorNumber, @NativeType("GLchar const *") ByteBuffer name);

/**
 * Binds a user-defined varying out variable to a fragment shader color number.
 *
 * @param program     the name of the program containing varying out variable whose binding to modify
 * @param colorNumber the color number to bind the user-defined varying out variable to
 * @param name        the name of the user-defined varying out variable whose binding to modify
 *
 * @see <a href="https://docs.gl/gl4/glBindFragDataLocation">Reference Page</a>
 */
    default void glBindFragDataLocation(@NativeType("GLuint") int program, @NativeType("GLuint") int colorNumber, @NativeType("GLchar const *") CharSequence name) {
        glBindFragDataLocation(program, colorNumber, MemoryUtil.memUTF8(name));
    }

}
