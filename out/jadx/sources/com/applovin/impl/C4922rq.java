package com.applovin.impl;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: renamed from: com.applovin.impl.rq */
/* JADX INFO: loaded from: classes3.dex */
public final class C4922rq extends GLSurfaceView implements InterfaceC5141tq {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f57872b = 0;

    /* JADX INFO: renamed from: a */
    private final a f57873a;

    /* JADX INFO: renamed from: com.applovin.impl.rq$a */
    /* JADX INFO: loaded from: classes.dex */
    private static final class a implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: j */
        private static final float[] f57874j = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

        /* JADX INFO: renamed from: k */
        private static final float[] f57875k = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* JADX INFO: renamed from: l */
        private static final float[] f57876l = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

        /* JADX INFO: renamed from: m */
        private static final String[] f57877m = {"y_tex", "u_tex", "v_tex"};

        /* JADX INFO: renamed from: n */
        private static final FloatBuffer f57878n = AbstractC4129aa.m45835a(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* JADX INFO: renamed from: a */
        private final GLSurfaceView f57879a;

        /* JADX INFO: renamed from: b */
        private final int[] f57880b = new int[3];

        /* JADX INFO: renamed from: c */
        private final int[] f57881c = new int[3];

        /* JADX INFO: renamed from: d */
        private final int[] f57882d = new int[3];

        /* JADX INFO: renamed from: e */
        private final int[] f57883e = new int[3];

        /* JADX INFO: renamed from: f */
        private final AtomicReference f57884f = new AtomicReference();

        /* JADX INFO: renamed from: g */
        private final FloatBuffer[] f57885g = new FloatBuffer[3];

        /* JADX INFO: renamed from: h */
        private int f57886h;

        /* JADX INFO: renamed from: i */
        private int f57887i;

        public a(GLSurfaceView gLSurfaceView) {
            this.f57879a = gLSurfaceView;
            for (int i3 = 0; i3 < 3; i3++) {
                int[] iArr = this.f57882d;
                this.f57883e[i3] = -1;
                iArr[i3] = -1;
            }
        }

        /* JADX INFO: renamed from: a */
        private void m51314a() {
            GLES20.glGenTextures(3, this.f57880b, 0);
            for (int i3 = 0; i3 < 3; i3++) {
                GLES20.glUniform1i(GLES20.glGetUniformLocation(this.f57886h, f57877m[i3]), i3);
                GLES20.glActiveTexture(33984 + i3);
                GLES20.glBindTexture(3553, this.f57880b[i3]);
                GLES20.glTexParameterf(3553, 10241, 9729.0f);
                GLES20.glTexParameterf(3553, 10240, 9729.0f);
                GLES20.glTexParameterf(3553, 10242, 33071.0f);
                GLES20.glTexParameterf(3553, 10243, 33071.0f);
            }
            AbstractC4129aa.m45836a();
        }

        /* JADX INFO: renamed from: a */
        public void m51315a(AbstractC5104sq abstractC5104sq) {
            AbstractC4241c8.m46799a(this.f57884f.getAndSet(abstractC5104sq));
            this.f57879a.requestRender();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            AbstractC4241c8.m46799a(this.f57884f.getAndSet(null));
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i3, int i4) {
            GLES20.glViewport(0, 0, i3, i4);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            int iM45832a = AbstractC4129aa.m45832a("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
            this.f57886h = iM45832a;
            GLES20.glUseProgram(iM45832a);
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f57886h, "in_pos");
            GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
            GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 0, (Buffer) f57878n);
            this.f57881c[0] = GLES20.glGetAttribLocation(this.f57886h, "in_tc_y");
            GLES20.glEnableVertexAttribArray(this.f57881c[0]);
            this.f57881c[1] = GLES20.glGetAttribLocation(this.f57886h, "in_tc_u");
            GLES20.glEnableVertexAttribArray(this.f57881c[1]);
            this.f57881c[2] = GLES20.glGetAttribLocation(this.f57886h, "in_tc_v");
            GLES20.glEnableVertexAttribArray(this.f57881c[2]);
            AbstractC4129aa.m45836a();
            this.f57887i = GLES20.glGetUniformLocation(this.f57886h, "mColorConversion");
            AbstractC4129aa.m45836a();
            m51314a();
            AbstractC4129aa.m45836a();
        }
    }

    public C4922rq(Context context) {
        this(context, null);
    }

    public C4922rq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a(this);
        this.f57873a = aVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setRenderMode(0);
    }

    @Deprecated
    public InterfaceC5141tq getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    public void setOutputBuffer(AbstractC5104sq abstractC5104sq) {
        this.f57873a.m51315a(abstractC5104sq);
    }
}
