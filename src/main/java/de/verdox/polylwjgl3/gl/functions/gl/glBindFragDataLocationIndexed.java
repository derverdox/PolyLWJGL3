package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.NativeType;

import java.nio.ByteBuffer;

public interface glBindFragDataLocationIndexed {

    /**
     * Unsafe version of: {@link #glBindFragDataLocationIndexed BindFragDataLocationIndexed}
     */
    void nglBindFragDataLocationIndexed(int program, int colorNumber, int index, long name);

    /**
     * Binds a user-defined varying out variable to a fragment shader color number and index.
     *
     * @param program     the name of the program containing varying out variable whose binding to modify
     * @param colorNumber the color number to bind the user-defined varying out variable to
     * @param index       the index of the color input to bind the user-defined varying out variable to
     * @param name        the name of the user-defined varying out variable whose binding to modify
     * @see <a href="https://docs.gl/gl4/glBindFragDataLocationIndexed">Reference Page</a>
     */
    void glBindFragDataLocationIndexed(@NativeType("GLuint") int program, @NativeType("GLuint") int colorNumber, @NativeType("GLuint") int index, @NativeType("GLchar const *") ByteBuffer name);

    /**
     * Binds a user-defined varying out variable to a fragment shader color number and index.
     *
     * @param program     the name of the program containing varying out variable whose binding to modify
     * @param colorNumber the color number to bind the user-defined varying out variable to
     * @param index       the index of the color input to bind the user-defined varying out variable to
     * @param name        the name of the user-defined varying out variable whose binding to modify
     * @see <a href="https://docs.gl/gl4/glBindFragDataLocationIndexed">Reference Page</a>
     */
    default void glBindFragDataLocationIndexed(@NativeType("GLuint") int program, @NativeType("GLuint") int colorNumber, @NativeType("GLuint") int index, @NativeType("GLchar const *") CharSequence name) {
        glBindFragDataLocationIndexed(program, colorNumber, index, MemoryUtil.memUTF8(name));
    }
}
