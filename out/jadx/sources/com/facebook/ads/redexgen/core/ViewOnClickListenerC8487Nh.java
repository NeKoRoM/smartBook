package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.DriveFile;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nh */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8487Nh implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ C8489Nj A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 124);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-23, -22, -9, -3, -4, -62, -22, -12, -23, -10, -13, -32, -19, -34, -32, -30, -13, -24, -11, -24, -13, -8, Ascii.DLE, Ascii.f52484GS, 19, 33, Ascii.f52488RS, Ascii.CAN, 19, -35, Ascii.CAN, Ascii.f52484GS, 35, Ascii.DC4, Ascii.f52484GS, 35, -35, Ascii.DLE, Ascii.DC2, 35, Ascii.CAN, Ascii.f52488RS, Ascii.f52484GS, -35, 5, -8, -12, 6};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(this.A00.A07) && !A00(0, 11, 12).equals(this.A00.A07)) {
                Intent intent = new Intent(A00(22, 26, 51), AbstractC8325L5.A00(this.A00.A07));
                intent.addFlags(DriveFile.MODE_READ_ONLY);
                this.A00.A0B.A0E().A95();
                try {
                    C8312Kq.A0C(this.A00.A0B, intent);
                    this.A00.A05.ACs();
                } catch (C8310Ko e3) {
                    Throwable cause = e3.getCause();
                    C8310Ko cause2 = e3;
                    if (cause != null) {
                        cause2 = e3.getCause();
                    }
                    this.A00.A0B.A07().AA0(A00(11, 11, 3), AbstractC75628E.A00, new C75638F(cause2));
                }
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }

    public ViewOnClickListenerC8487Nh(C8489Nj c8489Nj) {
        this.A00 = c8489Nj;
    }
}
