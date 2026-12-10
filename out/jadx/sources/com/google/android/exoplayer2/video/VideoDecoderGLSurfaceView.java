package com.google.android.exoplayer2.video;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import com.google.android.exoplayer2.decoder.VideoDecoderOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.GlProgram;
import com.google.android.exoplayer2.util.GlUtil;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements VideoDecoderOutputBufferRenderer {

    /* JADX INFO: renamed from: b */
    private final Renderer f80812b;

    /* JADX INFO: loaded from: classes14.dex */
    private static final class Renderer implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: m */
        private static final float[] f80813m = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

        /* JADX INFO: renamed from: n */
        private static final float[] f80814n = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* JADX INFO: renamed from: o */
        private static final float[] f80815o = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

        /* JADX INFO: renamed from: p */
        private static final String[] f80816p = {"y_tex", "u_tex", "v_tex"};

        /* JADX INFO: renamed from: q */
        private static final FloatBuffer f80817q = GlUtil.m73704g(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* JADX INFO: renamed from: b */
        private final GLSurfaceView f80818b;

        /* JADX INFO: renamed from: c */
        private final int[] f80819c = new int[3];

        /* JADX INFO: renamed from: d */
        private final int[] f80820d = new int[3];

        /* JADX INFO: renamed from: f */
        private final int[] f80821f = new int[3];

        /* JADX INFO: renamed from: g */
        private final int[] f80822g = new int[3];

        /* JADX INFO: renamed from: h */
        private final AtomicReference f80823h = new AtomicReference();

        /* JADX INFO: renamed from: i */
        private final FloatBuffer[] f80824i = new FloatBuffer[3];

        /* JADX INFO: renamed from: j */
        private GlProgram f80825j;

        /* JADX INFO: renamed from: k */
        private int f80826k;

        /* JADX INFO: renamed from: l */
        private VideoDecoderOutputBuffer f80827l;

        public Renderer(GLSurfaceView gLSurfaceView) {
            this.f80818b = gLSurfaceView;
            for (int i3 = 0; i3 < 3; i3++) {
                int[] iArr = this.f80821f;
                this.f80822g[i3] = -1;
                iArr[i3] = -1;
            }
        }

        /* JADX INFO: renamed from: b */
        private void m74246b() {
            try {
                GLES20.glGenTextures(3, this.f80819c, 0);
                for (int i3 = 0; i3 < 3; i3++) {
                    GLES20.glUniform1i(this.f80825j.m73695j(f80816p[i3]), i3);
                    GLES20.glActiveTexture(33984 + i3);
                    GlUtil.m73699b(3553, this.f80819c[i3]);
                }
                GlUtil.m73701d();
            } catch (GlUtil.GlException e3) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures", e3);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m74247a(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
            VideoDecoderOutputBuffer videoDecoderOutputBuffer2 = (VideoDecoderOutputBuffer) this.f80823h.getAndSet(videoDecoderOutputBuffer);
            if (videoDecoderOutputBuffer2 != null) {
                videoDecoderOutputBuffer2.mo69066m();
            }
            this.f80818b.requestRender();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            VideoDecoderOutputBuffer videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) this.f80823h.getAndSet(null);
            if (videoDecoderOutputBuffer == null && this.f80827l == null) {
                return;
            }
            if (videoDecoderOutputBuffer != null) {
                VideoDecoderOutputBuffer videoDecoderOutputBuffer2 = this.f80827l;
                if (videoDecoderOutputBuffer2 != null) {
                    videoDecoderOutputBuffer2.mo69066m();
                }
                this.f80827l = videoDecoderOutputBuffer;
            }
            VideoDecoderOutputBuffer videoDecoderOutputBuffer3 = (VideoDecoderOutputBuffer) Assertions.m73586e(this.f80827l);
            float[] fArr = f80814n;
            int i3 = videoDecoderOutputBuffer3.f75068k;
            if (i3 == 1) {
                fArr = f80813m;
            } else if (i3 == 3) {
                fArr = f80815o;
            }
            GLES20.glUniformMatrix3fv(this.f80826k, 1, false, fArr, 0);
            int[] iArr = (int[]) Assertions.m73586e(videoDecoderOutputBuffer3.f75067j);
            ByteBuffer[] byteBufferArr = (ByteBuffer[]) Assertions.m73586e(videoDecoderOutputBuffer3.f75066i);
            for (int i4 = 0; i4 < 3; i4++) {
                int i5 = videoDecoderOutputBuffer3.f75065h;
                if (i4 != 0) {
                    i5 = (i5 + 1) / 2;
                }
                int i6 = i5;
                GLES20.glActiveTexture(33984 + i4);
                GLES20.glBindTexture(3553, this.f80819c[i4]);
                GLES20.glPixelStorei(3317, 1);
                GLES20.glTexImage2D(3553, 0, 6409, iArr[i4], i6, 0, 6409, 5121, byteBufferArr[i4]);
            }
            int i7 = videoDecoderOutputBuffer3.f75064g;
            int i8 = (i7 + 1) / 2;
            int[] iArr2 = {i7, i8, i8};
            for (int i9 = 0; i9 < 3; i9++) {
                if (this.f80821f[i9] != iArr2[i9] || this.f80822g[i9] != iArr[i9]) {
                    Assertions.m73588g(iArr[i9] != 0);
                    float f3 = iArr2[i9] / iArr[i9];
                    this.f80824i[i9] = GlUtil.m73704g(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f3, 0.0f, f3, 1.0f});
                    GLES20.glVertexAttribPointer(this.f80820d[i9], 2, 5126, false, 0, (Buffer) this.f80824i[i9]);
                    this.f80821f[i9] = iArr2[i9];
                    this.f80822g[i9] = iArr[i9];
                }
            }
            GLES20.glClear(Http2.INITIAL_MAX_FRAME_SIZE);
            GLES20.glDrawArrays(5, 0, 4);
            try {
                GlUtil.m73701d();
            } catch (GlUtil.GlException e3) {
                Log.e("VideoDecoderGLSV", "Failed to draw a frame", e3);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i3, int i4) {
            GLES20.glViewport(0, 0, i3, i4);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            try {
                GlProgram glProgram = new GlProgram("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
                this.f80825j = glProgram;
                GLES20.glVertexAttribPointer(glProgram.m73694e("in_pos"), 2, 5126, false, 0, (Buffer) f80817q);
                this.f80820d[0] = this.f80825j.m73694e("in_tc_y");
                this.f80820d[1] = this.f80825j.m73694e("in_tc_u");
                this.f80820d[2] = this.f80825j.m73694e("in_tc_v");
                this.f80826k = this.f80825j.m73695j("mColorConversion");
                GlUtil.m73701d();
                m74246b();
                GlUtil.m73701d();
            } catch (GlUtil.GlException e3) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures and program", e3);
            }
        }
    }

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    public VideoDecoderGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Renderer renderer = new Renderer(this);
        this.f80812b = renderer;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(renderer);
        setRenderMode(0);
    }

    @Deprecated
    public VideoDecoderOutputBufferRenderer getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    @Override // com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer
    public void setOutputBuffer(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        this.f80812b.m74247a(videoDecoderOutputBuffer);
    }
}
