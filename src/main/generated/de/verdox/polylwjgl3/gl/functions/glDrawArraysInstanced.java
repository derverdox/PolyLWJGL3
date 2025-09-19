package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glDrawArraysInstanced {

/**
 * <a href="https://docs.gl/es3/glDrawArraysInstanced">Reference Page</a>
 */
    public void glDrawArraysInstanced(@NativeType("GLenum") int mode, @NativeType("GLint") int first, @NativeType("GLsizei") int count, @NativeType("GLsizei") int instancecount);

}
