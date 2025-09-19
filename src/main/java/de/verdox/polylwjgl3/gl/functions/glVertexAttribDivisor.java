package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glVertexAttribDivisor {

/**
 * <a href="https://docs.gl/es3/glVertexAttribDivisor">Reference Page</a>
 */
    public void glVertexAttribDivisor(@NativeType("GLuint") int index, @NativeType("GLuint") int divisor);

}
