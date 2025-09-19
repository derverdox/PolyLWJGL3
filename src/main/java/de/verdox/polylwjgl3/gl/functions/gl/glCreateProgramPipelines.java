package de.verdox.polylwjgl3.gl.functions.gl;

import org.lwjgl.system.NativeType;

import java.nio.IntBuffer;

public interface glCreateProgramPipelines {

    /**
     * Unsafe version of: {@link #glCreateProgramPipelines CreateProgramPipelines}
     *
     * @param n the number of program pipeline names to create
     */
    void nglCreateProgramPipelines(int n, long pipelines);

    /**
     * Returns {@code n} previously unused program pipeline names in {@code pipelines}, each representing a new program pipeline object.
     *
     * @param pipelines the buffer in which to return the created program pipeline names
     * @see <a href="https://docs.gl/gl4/glCreateProgramPipelines">Reference Page</a>
     */
    void glCreateProgramPipelines(@NativeType("GLuint *") IntBuffer pipelines);

    /**
     * Returns {@code n} previously unused program pipeline names in {@code pipelines}, each representing a new program pipeline object.
     *
     * @see <a href="https://docs.gl/gl4/glCreateProgramPipelines">Reference Page</a>
     */
    @NativeType("void")
    int glCreateProgramPipelines();

    /**
     * Array version of: {@link #glCreateProgramPipelines CreateProgramPipelines}
     *
     * @see <a href="https://docs.gl/gl4/glCreateProgramPipelines">Reference Page</a>
     */
    default void glCreateProgramPipelines(@NativeType("GLuint *") int[] pipelines) {
        glCreateProgramPipelines(IntBuffer.wrap(pipelines));
    }

}
