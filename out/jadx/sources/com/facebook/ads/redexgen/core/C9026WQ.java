package com.facebook.ads.redexgen.core;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.WQ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9026WQ implements InterfaceC8221JK {
    public static byte[] A01;
    public final C9237Zs A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 12);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{94, 89, 91, 76, 77, 89, 84, 103, 76, 81, 85, 93, 75, 76, 89, 85, 72, 64, 79, 74, 70, 77, 87, 124, 66, 83, 74, 124, 85, 70, 81, 80, 74, 76, 77, 101, 105, 104, 114, 99, 104, 114, 60, 41, 41, 5, 2, Ascii.f52492US, Ascii.CAN, Ascii.f52480CR, 0, 0, 51, Ascii.f52488RS, 9, 10, 9, Ascii.f52488RS, Ascii.f52488RS, 9, Ascii.f52488RS, 68, 94, 114, 78, 89, 57, 40, 42, 34, 40, 46, 44, Ascii.SYN, 39, 40, 36, 44};
    }

    public C9026WQ(C9237Zs c9237Zs) {
        this.A00 = c9237Zs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A03(String str, boolean z2, String str2, String str3, String str4, long j3) {
        this.A00.A0E().AAA(str);
        PackageManager packageManager = this.A00.getPackageManager();
        if (packageManager == null) {
            this.A00.A0E().AAF(str);
            return false;
        }
        ContentResolver contentResolver = this.A00.getContentResolver();
        if (contentResolver == null) {
            this.A00.A0E().AAC(str);
            return false;
        }
        if (packageManager.resolveContentProvider(str, 0) == null) {
            this.A00.A0E().AAB(str);
            return false;
        }
        Uri uri = Uri.parse(A00(35, 10, 10) + str + A00(0, 1, 125) + str2);
        ContentValues values = new ContentValues();
        values.put(A00(17, 18, 47), (Integer) 1);
        values.put(A00(61, 5, 33), Boolean.valueOf(z2));
        values.put(A00(45, 16, 96), str3);
        values.put(A00(66, 12, 69), str4);
        values.put(A00(1, 16, 52), Long.valueOf(j3));
        try {
            contentResolver.insert(uri, values);
            this.A00.A0E().AAH(str);
            return true;
        } catch (UnsupportedOperationException unused) {
            this.A00.A0E().AAE(str);
            return false;
        } catch (Exception unused2) {
            this.A00.A0E().AAD(str);
            return false;
        }
    }

    public final void A04(boolean z2, String str, String str2, String str3, long j3, boolean z3) {
        this.A00.A0E().AAG();
        ExecutorC8390M8.A06.execute(new C9027WR(this, z2, str, str2, str3, j3, z3));
    }
}
