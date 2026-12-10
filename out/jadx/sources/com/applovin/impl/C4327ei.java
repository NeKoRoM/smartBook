package com.applovin.impl;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: renamed from: com.applovin.impl.ei */
/* JADX INFO: loaded from: classes.dex */
final class C4327ei {

    /* JADX INFO: renamed from: j */
    private static final String[] f54252j = {"uniform mat4 uMvpMatrix;", "uniform mat3 uTexMatrix;", "attribute vec4 aPosition;", "attribute vec2 aTexCoords;", "varying vec2 vTexCoords;", "void main() {", "  gl_Position = uMvpMatrix * aPosition;", "  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;", "}"};

    /* JADX INFO: renamed from: k */
    private static final String[] f54253k = {"#extension GL_OES_EGL_image_external : require", "precision mediump float;", "uniform samplerExternalOES uTexture;", "varying vec2 vTexCoords;", "void main() {", "  gl_FragColor = texture2D(uTexture, vTexCoords);", "}"};

    /* JADX INFO: renamed from: l */
    private static final float[] f54254l = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: m */
    private static final float[] f54255m = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: n */
    private static final float[] f54256n = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: o */
    private static final float[] f54257o = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: p */
    private static final float[] f54258p = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a */
    private int f54259a;

    /* JADX INFO: renamed from: b */
    private a f54260b;

    /* JADX INFO: renamed from: c */
    private a f54261c;

    /* JADX INFO: renamed from: d */
    private int f54262d;

    /* JADX INFO: renamed from: e */
    private int f54263e;

    /* JADX INFO: renamed from: f */
    private int f54264f;

    /* JADX INFO: renamed from: g */
    private int f54265g;

    /* JADX INFO: renamed from: h */
    private int f54266h;

    /* JADX INFO: renamed from: i */
    private int f54267i;

    /* JADX INFO: renamed from: com.applovin.impl.ei$a */
    /* JADX INFO: loaded from: classes2.dex */
    private static class a {

        /* JADX INFO: renamed from: a */
        private final int f54268a;

        /* JADX INFO: renamed from: b */
        private final FloatBuffer f54269b;

        /* JADX INFO: renamed from: c */
        private final FloatBuffer f54270c;

        /* JADX INFO: renamed from: d */
        private final int f54271d;

        public a(C4251ci.b bVar) {
            this.f54268a = bVar.m46855a();
            this.f54269b = AbstractC4129aa.m45835a(bVar.f53628c);
            this.f54270c = AbstractC4129aa.m45835a(bVar.f53629d);
            int i3 = bVar.f53627b;
            if (i3 == 1) {
                this.f54271d = 5;
            } else if (i3 != 2) {
                this.f54271d = 4;
            } else {
                this.f54271d = 6;
            }
        }
    }

    C4327ei() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m47634a(C4251ci c4251ci) {
        C4251ci.a aVar = c4251ci.f53621a;
        C4251ci.a aVar2 = c4251ci.f53622b;
        return aVar.m46853a() == 1 && aVar.m46854a(0).f53626a == 0 && aVar2.m46853a() == 1 && aVar2.m46854a(0).f53626a == 0;
    }

    /* JADX INFO: renamed from: a */
    void m47635a() {
        int iM45833a = AbstractC4129aa.m45833a(f54252j, f54253k);
        this.f54262d = iM45833a;
        this.f54263e = GLES20.glGetUniformLocation(iM45833a, "uMvpMatrix");
        this.f54264f = GLES20.glGetUniformLocation(this.f54262d, "uTexMatrix");
        this.f54265g = GLES20.glGetAttribLocation(this.f54262d, "aPosition");
        this.f54266h = GLES20.glGetAttribLocation(this.f54262d, "aTexCoords");
        this.f54267i = GLES20.glGetUniformLocation(this.f54262d, "uTexture");
    }

    /* JADX INFO: renamed from: a */
    void m47636a(int i3, float[] fArr, boolean z2) {
        float[] fArr2;
        a aVar = z2 ? this.f54261c : this.f54260b;
        if (aVar == null) {
            return;
        }
        GLES20.glUseProgram(this.f54262d);
        AbstractC4129aa.m45836a();
        GLES20.glEnableVertexAttribArray(this.f54265g);
        GLES20.glEnableVertexAttribArray(this.f54266h);
        AbstractC4129aa.m45836a();
        int i4 = this.f54259a;
        if (i4 == 1) {
            fArr2 = z2 ? f54256n : f54255m;
        } else if (i4 == 2) {
            fArr2 = z2 ? f54258p : f54257o;
        } else {
            fArr2 = f54254l;
        }
        GLES20.glUniformMatrix3fv(this.f54264f, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(this.f54263e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i3);
        GLES20.glUniform1i(this.f54267i, 0);
        AbstractC4129aa.m45836a();
        GLES20.glVertexAttribPointer(this.f54265g, 3, 5126, false, 12, (Buffer) aVar.f54269b);
        AbstractC4129aa.m45836a();
        GLES20.glVertexAttribPointer(this.f54266h, 2, 5126, false, 8, (Buffer) aVar.f54270c);
        AbstractC4129aa.m45836a();
        GLES20.glDrawArrays(aVar.f54271d, 0, aVar.f54268a);
        AbstractC4129aa.m45836a();
        GLES20.glDisableVertexAttribArray(this.f54265g);
        GLES20.glDisableVertexAttribArray(this.f54266h);
    }

    /* JADX INFO: renamed from: b */
    public void m47637b(C4251ci c4251ci) {
        if (m47634a(c4251ci)) {
            this.f54259a = c4251ci.f53623c;
            a aVar = new a(c4251ci.f53621a.m46854a(0));
            this.f54260b = aVar;
            if (!c4251ci.f53624d) {
                aVar = new a(c4251ci.f53622b.m46854a(0));
            }
            this.f54261c = aVar;
        }
    }
}
