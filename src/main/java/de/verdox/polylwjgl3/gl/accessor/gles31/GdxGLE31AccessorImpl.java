package de.verdox.polylwjgl3.gl.accessor.gles31;

import de.verdox.polylwjgl3.gl.accessor.gles30.GdxGLES30AccessorImpl;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.PointerBuffer;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public class GdxGLE31AccessorImpl extends GdxGLES30AccessorImpl implements GLES31Accessor {
    @Override
    public void glActiveShaderProgram(int pipeline, int program) {

    }

    @Override
    public void glBindImageTexture(int unit, int texture, int level, boolean layered, int layer, int access, int format) {

    }

    @Override
    public void glBindProgramPipeline(int pipeline) {

    }

    @Override
    public void glBindVertexBuffer(int bindingindex, int buffer, long offset, int stride) {

    }

    @Override
    public int nglCreateShaderProgramv(int type, int count, long strings) {
        return 0;
    }

    @Override
    public int glCreateShaderProgramv(int type, PointerBuffer strings) {
        return 0;
    }

    @Override
    public int glCreateShaderProgramv(int type, CharSequence... strings) {
        return 0;
    }

    @Override
    public int glCreateShaderProgramv(int type, CharSequence string) {
        return 0;
    }

    @Override
    public void nglDeleteProgramPipelines(int n, long pipelines) {

    }

    @Override
    public void glDeleteProgramPipelines(IntBuffer pipelines) {

    }

    @Override
    public void glDeleteProgramPipelines(int pipeline) {

    }

    @Override
    public void glDeleteProgramPipelines(int[] pipelines) {

    }

    @Override
    public void glDispatchCompute(int num_groups_x, int num_groups_y, int num_groups_z) {

    }

    @Override
    public void glDispatchComputeIndirect(long indirect) {

    }

    @Override
    public void nglDrawArraysIndirect(int mode, long indirect) {

    }

    @Override
    public void glDrawArraysIndirect(int mode, ByteBuffer indirect) {

    }

    @Override
    public void glDrawArraysIndirect(int mode, long indirect) {

    }

    @Override
    public void glDrawArraysIndirect(int mode, IntBuffer indirect) {

    }

    @Override
    public void glDrawArraysIndirect(int mode, int[] indirect) {

    }

    @Override
    public void nglDrawElementsIndirect(int mode, int type, long indirect) {

    }

    @Override
    public void glDrawElementsIndirect(int mode, int type, ByteBuffer indirect) {

    }

    @Override
    public void glDrawElementsIndirect(int mode, int type, long indirect) {

    }

    @Override
    public void glDrawElementsIndirect(int mode, int type, IntBuffer indirect) {

    }

    @Override
    public void glDrawElementsIndirect(int mode, int type, int[] indirect) {

    }

    @Override
    public void glFramebufferParameteri(int target, int pname, int param) {

    }

    @Override
    public void nglGenProgramPipelines(int n, long pipelines) {

    }

    @Override
    public void glGenProgramPipelines(IntBuffer pipelines) {

    }

    @Override
    public int glGenProgramPipelines() {
        return 0;
    }

    @Override
    public void glGenProgramPipelines(int[] pipelines) {

    }

    @Override
    public boolean glGetBooleani(int target, int index) {
        return false;
    }

    @Override
    public void nglGetBooleani_v(int target, int index, long data) {

    }

    @Override
    public void glGetBooleani_v(int target, int index, ByteBuffer data) {

    }

    @Override
    public int glGetFramebufferParameteri(int target, int pname) {
        return 0;
    }

    @Override
    public void nglGetFramebufferParameteriv(int target, int pname, long params) {

    }

    @Override
    public void glGetFramebufferParameteriv(int target, int pname, IntBuffer params) {

    }

    @Override
    public void glGetFramebufferParameteriv(int target, int pname, int[] params) {

    }

    @Override
    public float glGetMultisamplef(int pname, int index) {
        return 0;
    }

    @Override
    public void nglGetMultisamplefv(int pname, int index, long val) {

    }

    @Override
    public void glGetMultisamplefv(int pname, int index, FloatBuffer val) {

    }

    @Override
    public void glGetMultisamplefv(int pname, int index, float[] val) {

    }

    @Override
    public int glGetProgramInterfacei(int program, int programInterface, int pname) {
        return 0;
    }

    @Override
    public void nglGetProgramInterfaceiv(int program, int programInterface, int pname, long params) {

    }

    @Override
    public void glGetProgramInterfaceiv(int program, int programInterface, int pname, IntBuffer params) {

    }

    @Override
    public void glGetProgramInterfaceiv(int program, int programInterface, int pname, int[] params) {

    }

    @Override
    public void nglGetProgramPipelineInfoLog(int pipeline, int bufSize, long length, long infoLog) {

    }

    @Override
    public void glGetProgramPipelineInfoLog(int pipeline, @Nullable IntBuffer length, ByteBuffer infoLog) {

    }

    @Override
    public String glGetProgramPipelineInfoLog(int pipeline, int bufSize) {
        return "";
    }

    @Override
    public String glGetProgramPipelineInfoLog(int pipeline) {
        return "";
    }

    @Override
    public void glGetProgramPipelineInfoLog(int pipeline, @Nullable int[] length, ByteBuffer infoLog) {

    }

    @Override
    public int glGetProgramPipelinei(int pipeline, int pname) {
        return 0;
    }

    @Override
    public void nglGetProgramPipelineiv(int pipeline, int pname, long params) {

    }

    @Override
    public void glGetProgramPipelineiv(int pipeline, int pname, IntBuffer params) {

    }

    @Override
    public void glGetProgramPipelineiv(int pipeline, int pname, int[] params) {

    }

    @Override
    public int nglGetProgramResourceIndex(int program, int programInterface, long name) {
        return 0;
    }

    @Override
    public int glGetProgramResourceIndex(int program, int programInterface, ByteBuffer name) {
        return 0;
    }

    @Override
    public int glGetProgramResourceIndex(int program, int programInterface, CharSequence name) {
        return 0;
    }

    @Override
    public int nglGetProgramResourceLocation(int program, int programInterface, long name) {
        return 0;
    }

    @Override
    public int glGetProgramResourceLocation(int program, int programInterface, ByteBuffer name) {
        return 0;
    }

    @Override
    public int glGetProgramResourceLocation(int program, int programInterface, CharSequence name) {
        return 0;
    }

    @Override
    public void nglGetProgramResourceName(int program, int programInterface, int index, int bufSize, long length, long name) {

    }

    @Override
    public void glGetProgramResourceName(int program, int programInterface, int index, @Nullable IntBuffer length, ByteBuffer name) {

    }

    @Override
    public String glGetProgramResourceName(int program, int programInterface, int index, int bufSize) {
        return "";
    }

    @Override
    public String glGetProgramResourceName(int program, int programInterface, int index) {
        return "";
    }

    @Override
    public void glGetProgramResourceName(int program, int programInterface, int index, @Nullable int[] length, ByteBuffer name) {

    }

    @Override
    public void nglGetProgramResourceiv(int program, int programInterface, int index, int propCount, long props, int bufSize, long length, long params) {

    }

    @Override
    public void glGetProgramResourceiv(int program, int programInterface, int index, IntBuffer props, @Nullable IntBuffer length, IntBuffer params) {

    }

    @Override
    public void glGetProgramResourceiv(int program, int programInterface, int index, int[] props, @Nullable int[] length, int[] params) {

    }

    @Override
    public float glGetTexLevelParameterf(int target, int level, int pname) {
        return 0;
    }

    @Override
    public void nglGetTexLevelParameterfv(int target, int level, int pname, long params) {

    }

    @Override
    public void glGetTexLevelParameterfv(int target, int level, int pname, FloatBuffer params) {

    }

    @Override
    public void glGetTexLevelParameterfv(int target, int level, int pname, float[] params) {

    }

    @Override
    public int glGetTexLevelParameteri(int target, int level, int pname) {
        return 0;
    }

    @Override
    public void nglGetTexLevelParameteriv(int target, int level, int pname, long params) {

    }

    @Override
    public void glGetTexLevelParameteriv(int target, int level, int pname, IntBuffer params) {

    }

    @Override
    public void glGetTexLevelParameteriv(int target, int level, int pname, int[] params) {

    }

    @Override
    public boolean glIsProgramPipeline(int pipeline) {
        return false;
    }

    @Override
    public void glMemoryBarrier(int barriers) {

    }

    @Override
    public void glMemoryBarrierByRegion(int barriers) {

    }

    @Override
    public void glProgramUniform1f(int program, int location, float v0) {

    }

    @Override
    public void nglProgramUniform1fv(int program, int location, int count, long value) {

    }

    @Override
    public void glProgramUniform1fv(int program, int location, FloatBuffer value) {

    }

    @Override
    public void glProgramUniform1fv(int program, int location, float[] value) {

    }

    @Override
    public void glProgramUniform1i(int program, int location, int v0) {

    }

    @Override
    public void nglProgramUniform1iv(int program, int location, int count, long value) {

    }

    @Override
    public void glProgramUniform1iv(int program, int location, IntBuffer value) {

    }

    @Override
    public void glProgramUniform1iv(int program, int location, int[] value) {

    }

    @Override
    public void glProgramUniform1ui(int program, int location, int v0) {

    }

    @Override
    public void nglProgramUniform1uiv(int program, int location, int count, long value) {

    }

    @Override
    public void glProgramUniform1uiv(int program, int location, IntBuffer value) {

    }

    @Override
    public void glProgramUniform1uiv(int program, int location, int[] value) {

    }

    @Override
    public void glProgramUniform2f(int program, int location, float v0, float v1) {

    }

    @Override
    public void nglProgramUniform2fv(int program, int location, int count, long value) {

    }

    @Override
    public void glProgramUniform2fv(int program, int location, FloatBuffer value) {

    }

    @Override
    public void glProgramUniform2fv(int program, int location, float[] value) {

    }

    @Override
    public void glProgramUniform2i(int program, int location, int v0, int v1) {

    }

    @Override
    public void nglProgramUniform2iv(int program, int location, int count, long value) {

    }

    @Override
    public void glProgramUniform2iv(int program, int location, IntBuffer value) {

    }

    @Override
    public void glProgramUniform2iv(int program, int location, int[] value) {

    }

    @Override
    public void glProgramUniform2ui(int program, int location, int v0, int v1) {

    }

    @Override
    public void nglProgramUniform2uiv(int program, int location, int count, long value) {

    }

    @Override
    public void glProgramUniform2uiv(int program, int location, IntBuffer value) {

    }

    @Override
    public void glProgramUniform2uiv(int program, int location, int[] value) {

    }

    @Override
    public void glProgramUniform3f(int program, int location, float v0, float v1, float v2) {

    }

    @Override
    public void nglProgramUniform3fv(int program, int location, int count, long value) {

    }

    @Override
    public void glProgramUniform3fv(int program, int location, FloatBuffer value) {

    }

    @Override
    public void glProgramUniform3fv(int program, int location, float[] value) {

    }

    @Override
    public void glProgramUniform3i(int program, int location, int v0, int v1, int v2) {

    }

    @Override
    public void nglProgramUniform3iv(int program, int location, int count, long value) {

    }

    @Override
    public void glProgramUniform3iv(int program, int location, IntBuffer value) {

    }

    @Override
    public void glProgramUniform3iv(int program, int location, int[] value) {

    }

    @Override
    public void glProgramUniform3ui(int program, int location, int v0, int v1, int v2) {

    }

    @Override
    public void nglProgramUniform3uiv(int program, int location, int count, long value) {

    }

    @Override
    public void glProgramUniform3uiv(int program, int location, IntBuffer value) {

    }

    @Override
    public void glProgramUniform3uiv(int program, int location, int[] value) {

    }

    @Override
    public void glProgramUniform4f(int program, int location, float v0, float v1, float v2, float v3) {

    }

    @Override
    public void nglProgramUniform4fv(int program, int location, int count, long value) {

    }

    @Override
    public void glProgramUniform4fv(int program, int location, FloatBuffer value) {

    }

    @Override
    public void glProgramUniform4fv(int program, int location, float[] value) {

    }

    @Override
    public void glProgramUniform4i(int program, int location, int v0, int v1, int v2, int v3) {

    }

    @Override
    public void nglProgramUniform4iv(int program, int location, int count, long value) {

    }

    @Override
    public void glProgramUniform4iv(int program, int location, IntBuffer value) {

    }

    @Override
    public void glProgramUniform4iv(int program, int location, int[] value) {

    }

    @Override
    public void glProgramUniform4ui(int program, int location, int v0, int v1, int v2, int v3) {

    }

    @Override
    public void nglProgramUniform4uiv(int program, int location, int count, long value) {

    }

    @Override
    public void glProgramUniform4uiv(int program, int location, IntBuffer value) {

    }

    @Override
    public void glProgramUniform4uiv(int program, int location, int[] value) {

    }

    @Override
    public void nglProgramUniformMatrix2fv(int program, int location, int count, boolean transpose, long value) {

    }

    @Override
    public void glProgramUniformMatrix2fv(int program, int location, boolean transpose, FloatBuffer value) {

    }

    @Override
    public void glProgramUniformMatrix2fv(int program, int location, boolean transpose, float[] value) {

    }

    @Override
    public void nglProgramUniformMatrix2x3fv(int program, int location, int count, boolean transpose, long value) {

    }

    @Override
    public void glProgramUniformMatrix2x3fv(int program, int location, boolean transpose, FloatBuffer value) {

    }

    @Override
    public void glProgramUniformMatrix2x3fv(int program, int location, boolean transpose, float[] value) {

    }

    @Override
    public void nglProgramUniformMatrix2x4fv(int program, int location, int count, boolean transpose, long value) {

    }

    @Override
    public void glProgramUniformMatrix2x4fv(int program, int location, boolean transpose, FloatBuffer value) {

    }

    @Override
    public void glProgramUniformMatrix2x4fv(int program, int location, boolean transpose, float[] value) {

    }

    @Override
    public void nglProgramUniformMatrix3fv(int program, int location, int count, boolean transpose, long value) {

    }

    @Override
    public void glProgramUniformMatrix3fv(int program, int location, boolean transpose, FloatBuffer value) {

    }

    @Override
    public void glProgramUniformMatrix3fv(int program, int location, boolean transpose, float[] value) {

    }

    @Override
    public void nglProgramUniformMatrix3x2fv(int program, int location, int count, boolean transpose, long value) {

    }

    @Override
    public void glProgramUniformMatrix3x2fv(int program, int location, boolean transpose, FloatBuffer value) {

    }

    @Override
    public void glProgramUniformMatrix3x2fv(int program, int location, boolean transpose, float[] value) {

    }

    @Override
    public void nglProgramUniformMatrix3x4fv(int program, int location, int count, boolean transpose, long value) {

    }

    @Override
    public void glProgramUniformMatrix3x4fv(int program, int location, boolean transpose, FloatBuffer value) {

    }

    @Override
    public void glProgramUniformMatrix3x4fv(int program, int location, boolean transpose, float[] value) {

    }

    @Override
    public void nglProgramUniformMatrix4fv(int program, int location, int count, boolean transpose, long value) {

    }

    @Override
    public void glProgramUniformMatrix4fv(int program, int location, boolean transpose, FloatBuffer value) {

    }

    @Override
    public void glProgramUniformMatrix4fv(int program, int location, boolean transpose, float[] value) {

    }

    @Override
    public void nglProgramUniformMatrix4x2fv(int program, int location, int count, boolean transpose, long value) {

    }

    @Override
    public void glProgramUniformMatrix4x2fv(int program, int location, boolean transpose, FloatBuffer value) {

    }

    @Override
    public void glProgramUniformMatrix4x2fv(int program, int location, boolean transpose, float[] value) {

    }

    @Override
    public void nglProgramUniformMatrix4x3fv(int program, int location, int count, boolean transpose, long value) {

    }

    @Override
    public void glProgramUniformMatrix4x3fv(int program, int location, boolean transpose, FloatBuffer value) {

    }

    @Override
    public void glProgramUniformMatrix4x3fv(int program, int location, boolean transpose, float[] value) {

    }

    @Override
    public void glSampleMaski(int maskNumber, int mask) {

    }

    @Override
    public void glTexStorage2DMultisample(int target, int samples, int internalformat, int width, int height, boolean fixedsamplelocations) {

    }

    @Override
    public void glUseProgramStages(int pipeline, int stages, int program) {

    }

    @Override
    public void glValidateProgramPipeline(int pipeline) {

    }

    @Override
    public void glVertexAttribBinding(int attribindex, int bindingindex) {

    }

    @Override
    public void glVertexAttribFormat(int attribindex, int size, int type, boolean normalized, int relativeoffset) {

    }

    @Override
    public void glVertexAttribIFormat(int attribindex, int size, int type, int relativeoffset) {

    }

    @Override
    public void glVertexBindingDivisor(int bindingindex, int divisor) {

    }
}
