package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glBindTransformFeedback {

/**
 * <a href="https://docs.gl/es3/glBindTransformFeedback">Reference Page</a>
 */
    public void glBindTransformFeedback(@NativeType("GLenum") int target, @NativeType("GLuint") int id);

}
