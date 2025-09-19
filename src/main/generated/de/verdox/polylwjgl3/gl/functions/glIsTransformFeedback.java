package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.system.*;

public interface glIsTransformFeedback {

/**
 * <a href="https://docs.gl/es3/glIsTransformFeedback">Reference Page</a>
 */
@NativeType("GLboolean")
    public boolean glIsTransformFeedback(@NativeType("GLuint") int id);

}
