package androidx.media3.exoplayer.video;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.Log;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.GlProgram;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.VideoDecoderOutputBuffer;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements VideoDecoderOutputBufferRenderer {

    /* JADX INFO: renamed from: b */
    private final Renderer f43749b;

    /* JADX INFO: loaded from: classes6.dex */
    private static final class Renderer implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: m */
        private static final float[] f43750m = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

        /* JADX INFO: renamed from: n */
        private static final float[] f43751n = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* JADX INFO: renamed from: o */
        private static final float[] f43752o = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

        /* JADX INFO: renamed from: p */
        private static final String[] f43753p = {"y_tex", "u_tex", "v_tex"};

        /* JADX INFO: renamed from: q */
        private static final FloatBuffer f43754q = GlUtil.m32716e(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* JADX INFO: renamed from: b */
        private final GLSurfaceView f43755b;

        /* JADX INFO: renamed from: c */
        private final int[] f43756c;

        /* JADX INFO: renamed from: d */
        private final int[] f43757d;

        /* JADX INFO: renamed from: f */
        private final int[] f43758f;

        /* JADX INFO: renamed from: g */
        private final int[] f43759g;

        /* JADX INFO: renamed from: h */
        private final AtomicReference f43760h;

        /* JADX INFO: renamed from: i */
        private final FloatBuffer[] f43761i;

        /* JADX INFO: renamed from: j */
        private GlProgram f43762j;

        /* JADX INFO: renamed from: k */
        private int f43763k;

        /* JADX INFO: renamed from: l */
        private VideoDecoderOutputBuffer f43764l;

        /* JADX INFO: renamed from: b */
        private void m37028b() {
            try {
                GLES20.glGenTextures(3, this.f43756c, 0);
                for (int i3 = 0; i3 < 3; i3++) {
                    GLES20.glUniform1i(this.f43762j.m32709j(f43753p[i3]), i3);
                    GLES20.glActiveTexture(33984 + i3);
                    GlUtil.m32712a(3553, this.f43756c[i3]);
                }
                GlUtil.m32713b();
            } catch (GlUtil.GlException e3) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures", e3);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m37029a(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
            VideoDecoderOutputBuffer videoDecoderOutputBuffer2 = (VideoDecoderOutputBuffer) this.f43760h.getAndSet(videoDecoderOutputBuffer);
            if (videoDecoderOutputBuffer2 != null) {
                videoDecoderOutputBuffer2.mo33372m();
            }
            this.f43755b.requestRender();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            VideoDecoderOutputBuffer videoDecoderOutputBuffer = (VideoDecoderOutputBuffer) this.f43760h.getAndSet(null);
            if (videoDecoderOutputBuffer == null && this.f43764l == null) {
                return;
            }
            if (videoDecoderOutputBuffer != null) {
                VideoDecoderOutputBuffer videoDecoderOutputBuffer2 = this.f43764l;
                if (videoDecoderOutputBuffer2 != null) {
                    videoDecoderOutputBuffer2.mo33372m();
                }
                this.f43764l = videoDecoderOutputBuffer;
            }
            VideoDecoderOutputBuffer videoDecoderOutputBuffer3 = (VideoDecoderOutputBuffer) Assertions.m32644e(this.f43764l);
            float[] fArr = f43751n;
            int i3 = videoDecoderOutputBuffer3.f40358l;
            if (i3 == 1) {
                fArr = f43750m;
            } else if (i3 == 3) {
                fArr = f43752o;
            }
            GLES20.glUniformMatrix3fv(this.f43763k, 1, false, fArr, 0);
            int[] iArr = (int[]) Assertions.m32644e(videoDecoderOutputBuffer3.f40357k);
            ByteBuffer[] byteBufferArr = (ByteBuffer[]) Assertions.m32644e(videoDecoderOutputBuffer3.f40356j);
            for (int i4 = 0; i4 < 3; i4++) {
                int i5 = videoDecoderOutputBuffer3.f40355i;
                if (i4 != 0) {
                    i5 = (i5 + 1) / 2;
                }
                int i6 = i5;
                GLES20.glActiveTexture(33984 + i4);
                GLES20.glBindTexture(3553, this.f43756c[i4]);
                GLES20.glPixelStorei(3317, 1);
                GLES20.glTexImage2D(3553, 0, 6409, iArr[i4], i6, 0, 6409, 5121, byteBufferArr[i4]);
            }
            int i7 = videoDecoderOutputBuffer3.f40354h;
            int i8 = (i7 + 1) / 2;
            int[] iArr2 = {i7, i8, i8};
            for (int i9 = 0; i9 < 3; i9++) {
                if (this.f43758f[i9] != iArr2[i9] || this.f43759g[i9] != iArr[i9]) {
                    Assertions.m32646g(iArr[i9] != 0);
                    float f3 = iArr2[i9] / iArr[i9];
                    this.f43761i[i9] = GlUtil.m32716e(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f3, 0.0f, f3, 1.0f});
                    GLES20.glVertexAttribPointer(this.f43757d[i9], 2, 5126, false, 0, (Buffer) this.f43761i[i9]);
                    this.f43758f[i9] = iArr2[i9];
                    this.f43759g[i9] = iArr[i9];
                }
            }
            GLES20.glClear(Http2.INITIAL_MAX_FRAME_SIZE);
            GLES20.glDrawArrays(5, 0, 4);
            try {
                GlUtil.m32713b();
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
                this.f43762j = glProgram;
                GLES20.glVertexAttribPointer(glProgram.m32708e("in_pos"), 2, 5126, false, 0, (Buffer) f43754q);
                this.f43757d[0] = this.f43762j.m32708e("in_tc_y");
                this.f43757d[1] = this.f43762j.m32708e("in_tc_u");
                this.f43757d[2] = this.f43762j.m32708e("in_tc_v");
                this.f43763k = this.f43762j.m32709j("mColorConversion");
                GlUtil.m32713b();
                m37028b();
                GlUtil.m32713b();
            } catch (GlUtil.GlException e3) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures and program", e3);
            }
        }
    }

    @Deprecated
    public VideoDecoderOutputBufferRenderer getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    @Override // androidx.media3.exoplayer.video.VideoDecoderOutputBufferRenderer
    public void setOutputBuffer(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        this.f43749b.m37029a(videoDecoderOutputBuffer);
    }
}
