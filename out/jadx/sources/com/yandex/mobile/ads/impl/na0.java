package com.yandex.mobile.ads.impl;

import android.opengl.GLES20;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class na0 {

    /* JADX INFO: renamed from: a */
    private final int f155847a;

    /* JADX INFO: renamed from: b */
    private final C22117a[] f155848b;

    /* JADX INFO: renamed from: c */
    private final C22118b[] f155849c;

    /* JADX INFO: renamed from: d */
    private final HashMap f155850d;

    /* JADX INFO: renamed from: e */
    private final HashMap f155851e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.na0$a */
    /* JADX INFO: loaded from: classes14.dex */
    private static final class C22117a {

        /* JADX INFO: renamed from: a */
        public final String f155852a;

        private C22117a(String str) {
            this.f155852a = str;
        }

        /* JADX INFO: renamed from: a */
        public static C22117a m139092a(int i3, int i4) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i3, 35722, iArr, 0);
            int i5 = iArr[0];
            byte[] bArr = new byte[i5];
            GLES20.glGetActiveAttrib(i3, i4, i5, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            for (int i6 = 0; i6 < i5; i6++) {
                if (bArr[i6] == 0) {
                    i5 = i6;
                    break;
                }
            }
            String str = new String(bArr, 0, i5);
            GLES20.glGetAttribLocation(i3, str);
            return new C22117a(str);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.na0$b */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class C22118b {

        /* JADX INFO: renamed from: a */
        public final String f155853a;

        private C22118b(String str) {
            this.f155853a = str;
        }

        /* JADX INFO: renamed from: a */
        public static C22118b m139093a(int i3, int i4) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i3, 35719, iArr, 0);
            int i5 = iArr[0];
            byte[] bArr = new byte[i5];
            GLES20.glGetActiveUniform(i3, i4, i5, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            for (int i6 = 0; i6 < i5; i6++) {
                if (bArr[i6] == 0) {
                    i5 = i6;
                    break;
                }
            }
            String str = new String(bArr, 0, i5);
            GLES20.glGetUniformLocation(i3, str);
            return new C22118b(str);
        }
    }

    public na0() {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f155847a = iGlCreateProgram;
        oa0.m139391a();
        m139089a(iGlCreateProgram, 35633, "uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n");
        m139089a(iGlCreateProgram, 35632, "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 1) {
            oa0.m139392a("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        }
        GLES20.glUseProgram(iGlCreateProgram);
        this.f155850d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f155848b = new C22117a[iArr2[0]];
        for (int i3 = 0; i3 < iArr2[0]; i3++) {
            C22117a c22117aM139092a = C22117a.m139092a(this.f155847a, i3);
            this.f155848b[i3] = c22117aM139092a;
            this.f155850d.put(c22117aM139092a.f155852a, c22117aM139092a);
        }
        this.f155851e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f155847a, 35718, iArr3, 0);
        this.f155849c = new C22118b[iArr3[0]];
        for (int i4 = 0; i4 < iArr3[0]; i4++) {
            C22118b c22118bM139093a = C22118b.m139093a(this.f155847a, i4);
            this.f155849c[i4] = c22118bM139093a;
            this.f155851e.put(c22118bM139093a.f155853a, c22118bM139093a);
        }
        oa0.m139391a();
    }

    /* JADX INFO: renamed from: a */
    private static void m139089a(int i3, int i4, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i4);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            String str2 = GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: " + str;
            int i5 = oa0.f156221b;
            oo0.m139503b("GlUtil", str2);
        }
        GLES20.glAttachShader(i3, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        oa0.m139391a();
    }

    /* JADX INFO: renamed from: a */
    public final int m139090a(String str) {
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f155847a, str);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        oa0.m139391a();
        return iGlGetAttribLocation;
    }

    /* JADX INFO: renamed from: b */
    public final int m139091b(String str) {
        return GLES20.glGetUniformLocation(this.f155847a, str);
    }
}
