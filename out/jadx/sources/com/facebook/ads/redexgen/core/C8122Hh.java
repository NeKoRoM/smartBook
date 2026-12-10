package com.facebook.ads.redexgen.core;

import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hh */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8122Hh {
    public static byte[] A02;
    public static String[] A03 = {"r4Of0wVoQ7x8vSdw5k4cOwUy", "SKM8SxuU8FI4OrGYUrre", "mSRfdBodC53RqXobbh2wTfLqfyBx", "deMfggDHGm9MWnDWhK", "k8iQf9qcWVOKHK95vPBLm6lU2nxwg5zN", "JiFWpaVbUyZcE8LwR0m1MvC54Jb3gIYp", "GKunEG5yOJqaNbH3mPI7oznBCVpw", "jMnSVgsr3FTrj9LbEAIKMfI03N6v"};
    public final File A00;
    public final File A01;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 6);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{62, 106, 113, 62, 124, Ascii.DEL, 125, 117, 107, 110, 62, 120, 119, 114, 123, 62, 87, Ascii.ESC, Ascii.CAN, Ascii.DC2, 118, 67, 88, 90, 94, 84, 113, 94, 91, 82, 108, 64, 90, 67, 75, 65, 8, 91, Ascii.f52489SI, 76, 93, 74, 78, 91, 74, Ascii.f52489SI, Ascii.SUB, 54, 44, 53, 61, 55, 126, 45, 121, 58, 43, 60, 56, 45, 60, 121, 61, 48, 43, 60, 58, 45, 54, 43, 32, 121, 49, Ascii.f52484GS, 7, Ascii.f52488RS, Ascii.SYN, Ascii.f52483FS, 85, 6, 82, 0, Ascii.ETB, Ascii.f52483FS, 19, Ascii.f52492US, Ascii.ETB, 82, Ascii.DC4, Ascii.ESC, Ascii.f52488RS, Ascii.ETB, 82};
    }

    static {
        A02();
    }

    public C8122Hh(File file) {
        this.A01 = file;
        this.A00 = new File(file.getPath() + A00(16, 4, 127));
    }

    private void A01() {
        if (this.A00.exists()) {
            this.A01.delete();
            this.A00.renameTo(this.A01);
        }
    }

    public final C8121Hg A03() throws IOException {
        if (this.A01.exists()) {
            if (!this.A00.exists()) {
                File file = this.A01;
                File file2 = this.A00;
                if (A03[5].charAt(1) != 'i') {
                    throw new RuntimeException();
                }
                A03[3] = "B6VpPQi7h5EoWnvRD6";
                if (!file.renameTo(file2)) {
                    Log.w(A00(20, 10, 49), A00(72, 21, 116) + this.A01 + A00(0, 16, 24) + this.A00);
                }
            } else {
                this.A01.delete();
            }
        }
        try {
            return new C8121Hg(this.A01);
        } catch (FileNotFoundException e3) {
            if (this.A01.getParentFile().mkdirs()) {
                try {
                    File parent = this.A01;
                    return new C8121Hg(parent);
                } catch (FileNotFoundException e4) {
                    throw new IOException(A00(30, 16, 41) + this.A01, e4);
                }
            }
            throw new IOException(A00(46, 26, 95) + this.A01, e3);
        }
    }

    public final InputStream A04() throws FileNotFoundException {
        A01();
        return new FileInputStream(this.A01);
    }

    public final void A05() {
        this.A01.delete();
        this.A00.delete();
    }

    public final void A06(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.A00.delete();
    }
}
