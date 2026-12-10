package com.bytedance.sdk.component.embedapplog;

import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
class PangleEncryptUtils {
    static {
        try {
            System.loadLibrary("tobEmbedPagEncrypt");
        } catch (UnsatisfiedLinkError e3) {
            Log.e("pangle-encrypt", e3.getMessage());
        }
    }

    PangleEncryptUtils() {
    }

    static byte[] decrypt(byte[] bArr, int i3) {
        try {
            return ttDecrypt(bArr, i3);
        } catch (Throwable th) {
            Log.e("pangle-encrypt", "decrypt exception " + th.getMessage());
            return null;
        }
    }

    static byte[] encrypt(byte[] bArr, int i3) {
        try {
            return ttEncrypt(bArr, i3);
        } catch (Throwable th) {
            Log.e("pangle-encrypt", "encrypt exception " + th.getMessage());
            return null;
        }
    }

    private static native byte[] ttDecrypt(byte[] bArr, int i3);

    private static native byte[] ttEncrypt(byte[] bArr, int i3);
}
