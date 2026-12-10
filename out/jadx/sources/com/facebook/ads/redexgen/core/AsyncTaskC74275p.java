package com.facebook.ads.redexgen.core;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5p */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class AsyncTaskC74275p extends AsyncTask<C74295r, Void, Drawable> {
    public static byte[] A03;
    public static String[] A04 = {"Er5x4Nf8UA9tVLePD2EX", "DtYF9X90t5u", "I941X6fzqWLmgCmjxes", "iBgQ7OI2DFUGAw4NUel9vSUdaaiAzSqO", "QcmiodlDN7oY3kgnmckrDpvdiERsjn9V", "z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "KLyCCmbDECCjA8c7XM6gY8wQDdZdMwfW"};
    public final InterfaceC74285q A00;
    public final C9237Zs A01;
    public final boolean A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final Drawable A00(C74295r... c74295rArr) throws Throwable {
        if (!AbstractC8286KQ.A02(this) && c74295rArr != null) {
            try {
                if (c74295rArr.length >= 1) {
                    String str = c74295rArr[0].A01;
                    String str2 = c74295rArr[0].A00;
                    Bitmap bitmapA0N = null;
                    try {
                        bitmapA0N = new C74786f(this.A01).A0N(str, -1, -1);
                    } catch (Throwable th) {
                        this.A01.A07().AA0(A01(0, 7, 4), AbstractC75628E.A1V, new C75638F(th));
                    }
                    if (bitmapA0N != null) {
                        return C9007W7.A05(this.A01, bitmapA0N, this.A02, str2);
                    }
                    return null;
                }
            } catch (Throwable th2) {
                AbstractC8286KQ.A00(th2, this);
                return null;
            }
        }
        return null;
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            int i7 = (bArrCopyOfRange[i6] ^ i5) ^ 36;
            String[] strArr = A04;
            if (strArr[6].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            A04[2] = "XzO4PGfz9rpTObXE3Krp6";
            bArrCopyOfRange[i6] = (byte) i7;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{71, 69, 78, 69, 82, 73, 67};
    }

    static {
        A02();
    }

    public AsyncTaskC74275p(C9237Zs c9237Zs, InterfaceC74285q interfaceC74285q, boolean z2) {
        this.A01 = c9237Zs;
        this.A00 = interfaceC74285q;
        this.A02 = z2;
    }

    public /* synthetic */ AsyncTaskC74275p(C9237Zs c9237Zs, InterfaceC74285q interfaceC74285q, boolean z2, C9259aE c9259aE) {
        this(c9237Zs, interfaceC74285q, z2);
    }

    private final void A03(Drawable drawable) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.AC9(drawable);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Drawable doInBackground(C74295r[] c74295rArr) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return null;
        }
        try {
            return A00(c74295rArr);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Drawable drawable) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            A03(drawable);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
