package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glBeginTransformFeedback {

/**
 * <a href="https://docs.gl/es3/glBeginTransformFeedback">Reference Page</a>
 */
    public void glBeginTransformFeedback(@NativeType("GLenum") int primitiveMode);

}
