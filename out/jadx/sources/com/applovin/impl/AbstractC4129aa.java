package com.applovin.impl;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* JADX INFO: renamed from: com.applovin.impl.aa */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC4129aa {

    /* JADX INFO: renamed from: a */
    public static boolean f52879a;

    /* JADX INFO: renamed from: com.applovin.impl.aa$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m45832a(String str, String str2) {
        int iGlCreateProgram = GLES20.glCreateProgram();
        m45836a();
        m45837a(35633, str, iGlCreateProgram);
        m45837a(35632, str2, iGlCreateProgram);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 1) {
            m45838a("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        }
        m45836a();
        return iGlCreateProgram;
    }

    /* JADX INFO: renamed from: a */
    public static int m45833a(String[] strArr, String[] strArr2) {
        return m45832a(TextUtils.join("\n", strArr), TextUtils.join("\n", strArr2));
    }

    /* JADX INFO: renamed from: a */
    public static FloatBuffer m45834a(int i3) {
        return ByteBuffer.allocateDirect(i3 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    /* JADX INFO: renamed from: a */
    public static FloatBuffer m45835a(float[] fArr) {
        return (FloatBuffer) m45834a(fArr.length).put(fArr).flip();
    }

    /* JADX INFO: renamed from: a */
    public static void m45836a() {
        int i3 = 0;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            AbstractC4791oc.m50447b("GlUtil", "glError " + GLU.gluErrorString(iGlGetError));
            i3 = iGlGetError;
        }
        if (i3 != 0) {
            m45838a("glError " + GLU.gluErrorString(i3));
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m45837a(int i3, String str, int i4) {
        int iGlCreateShader = GLES20.glCreateShader(i3);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            m45838a(GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: " + str);
        }
        GLES20.glAttachShader(i4, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        m45836a();
    }

    /* JADX INFO: renamed from: a */
    private static void m45838a(String str) {
        AbstractC4791oc.m50447b("GlUtil", str);
        if (f52879a) {
            throw new a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m45839a(Context context) {
        String strEglQueryString;
        int i3 = AbstractC5288xp.f60487a;
        if (i3 < 24) {
            return false;
        }
        if (i3 >= 26 || !("samsung".equals(AbstractC5288xp.f60489c) || "XT1650".equals(AbstractC5288xp.f60490d))) {
            return (i3 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content");
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static int m45840b() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, IntBuffer.wrap(iArr));
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        m45836a();
        return iArr[0];
    }

    /* JADX INFO: renamed from: c */
    public static boolean m45841c() {
        String strEglQueryString;
        return AbstractC5288xp.f60487a >= 17 && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_KHR_surfaceless_context");
    }
}
