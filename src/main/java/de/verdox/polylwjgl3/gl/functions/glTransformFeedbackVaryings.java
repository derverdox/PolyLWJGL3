package de.verdox.polylwjgl3.gl.functions;

import org.lwjgl.*;
import org.lwjgl.system.*;

public interface glTransformFeedbackVaryings {

    public void nglTransformFeedbackVaryings(int program, int count, long varyings, int bufferMode);

/**
 * <a href="https://docs.gl/es3/glTransformFeedbackVaryings">Reference Page</a>
 */
    public void glTransformFeedbackVaryings(@NativeType("GLuint") int program, @NativeType("GLchar const * const *") PointerBuffer varyings, @NativeType("GLenum") int bufferMode);

/**
 * <a href="https://docs.gl/es3/glTransformFeedbackVaryings">Reference Page</a>
 */
    public void glTransformFeedbackVaryings(@NativeType("GLuint") int program, @NativeType("GLchar const * const *") CharSequence[] varyings, @NativeType("GLenum") int bufferMode);

/**
 * <a href="https://docs.gl/es3/glTransformFeedbackVaryings">Reference Page</a>
 */
    public void glTransformFeedbackVaryings(@NativeType("GLuint") int program, @NativeType("GLchar const * const *") CharSequence varying, @NativeType("GLenum") int bufferMode);

}
