package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.FloatBuffer;

public interface glEvalCoord2fv {

    /**
     * Unsafe version of: {@link #glEvalCoord2fv EvalCoord2fv}
     */
    void nglEvalCoord2fv(long u);

    /**
     * Pointer version of {@link #glEvalCoord2f EvalCoord2f}.
     *
     * @param u the domain coordinate buffer
     * @see <a href="https://docs.gl/gl3/glEvalCoord">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    void glEvalCoord2fv(@NativeType("GLfloat const *") FloatBuffer u);

    /**
     * Array version of: {@link #glEvalCoord2fv EvalCoord2fv}
     *
     * @see <a href="https://docs.gl/gl3/glEvalCoord">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    default void glEvalCoord2fv(@NativeType("GLfloat const *") float[] u) {
        glEvalCoord2fv(FloatBuffer.wrap(u));
    }

}
