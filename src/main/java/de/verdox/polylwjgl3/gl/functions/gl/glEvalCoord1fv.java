package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.FloatBuffer;

public interface glEvalCoord1fv {

    /**
     * Unsafe version of: {@link #glEvalCoord1fv EvalCoord1fv}
     */
    void nglEvalCoord1fv(long u);

    /**
     * Pointer version of {@link #glEvalCoord1f EvalCoord1f}.
     *
     * @param u the domain coordinate buffer
     * @see <a href="https://docs.gl/gl3/glEvalCoord">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    void glEvalCoord1fv(@NativeType("GLfloat const *") FloatBuffer u);

    /**
     * Array version of: {@link #glEvalCoord1fv EvalCoord1fv}
     *
     * @see <a href="https://docs.gl/gl3/glEvalCoord">Reference Page</a> - <em>This function is deprecated and unavailable in the Core profile</em>
     */
    default void glEvalCoord1fv(@NativeType("GLfloat const *") float[] u) {
        glEvalCoord1fv(FloatBuffer.wrap(u));
    }

}
