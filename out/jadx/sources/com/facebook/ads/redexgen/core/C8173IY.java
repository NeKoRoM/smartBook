package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.WindowManager;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.IY */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8173IY {
    public static byte[] A0C;
    public static String[] A0D = {"BFYupl041rgrpPHBAL17e4amakVaJs19", "t7ZHn98FTQSdKZmdkDCbFfAfZFL04WJz", "OOn72A8bgSgJAII4XRKdcP1mTJZZMITd", "Y00rtDOLKtpzZ90qcvDeA6", "XDFvLW3bL06xBDOz9498I4batM91pn61", "4tWrkQXDix4at5XMVf", "CR24dGTUbsuTHAJzfoRGWGiXpvXt0s6u", "ycylc2SD1kh1eh0udCCSekr9NBfH0WvW"};
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public boolean A08;
    public final WindowManager A09;
    public final C8171IW A0A;
    public final ChoreographerFrameCallbackC8172IX A0B;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 84);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0C = new byte[]{Ascii.DC4, Ascii.f52481EM, 3, 0, Ascii.f52483FS, 17, 9, 33, Utf8.REPLACEMENT_BYTE, 56, 50, 57, 33};
    }

    static {
        A04();
    }

    public C8173IY() {
        this(null);
    }

    public C8173IY(Context context) {
        if (context != null) {
            context = context.getApplicationContext();
            this.A09 = (WindowManager) context.getSystemService(A02(7, 6, 2));
        } else {
            this.A09 = null;
        }
        if (this.A09 != null) {
            this.A0A = AbstractC8161IK.A02 >= 17 ? A01(context) : null;
            this.A0B = ChoreographerFrameCallbackC8172IX.A00();
        } else {
            this.A0A = null;
            this.A0B = null;
        }
        this.A06 = C16907C.TIME_UNSET;
        this.A07 = C16907C.TIME_UNSET;
    }

    public static long A00(long snappedAfterNs, long j3, long snappedBeforeDiff) {
        long snappedBeforeNs;
        long vsyncCount = snappedBeforeDiff * ((snappedAfterNs - j3) / snappedBeforeDiff);
        long snappedAfterDiff = j3 + vsyncCount;
        if (snappedAfterNs <= snappedAfterDiff) {
            snappedBeforeNs = snappedAfterDiff - snappedBeforeDiff;
        } else {
            snappedBeforeNs = snappedAfterDiff;
            String[] strArr = A0D;
            if (strArr[2].charAt(6) != strArr[1].charAt(6)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0D;
            strArr2[6] = "RSgGKx7E1LvNImGU4MlSenI1iZojkx1y";
            strArr2[4] = "mOkLH1GNKUdbhHvlcQZOnMGTeWYD6PJS";
            snappedAfterDiff += snappedBeforeDiff;
        }
        long vsyncCount2 = snappedAfterDiff - snappedAfterNs;
        long snappedAfterNs2 = snappedAfterNs - snappedBeforeNs;
        String[] strArr3 = A0D;
        if (strArr3[6].charAt(3) == strArr3[4].charAt(3)) {
            throw new RuntimeException();
        }
        String[] strArr4 = A0D;
        strArr4[2] = "8eASqq8qOvmTayVh8jwUHm0gJrEDzEVn";
        strArr4[1] = "LD0Nmv8oLla5crNdFxvJscCRMlmoHgH7";
        return vsyncCount2 < snappedAfterNs2 ? snappedAfterDiff : snappedBeforeNs;
    }

    private C8171IW A01(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService(A02(0, 7, 36));
        if (displayManager == null) {
            return null;
        }
        return new C8171IW(this, displayManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A03() {
        Display defaultDisplay = this.A09.getDefaultDisplay();
        if (defaultDisplay != null) {
            this.A06 = (long) (1.0E9d / ((double) defaultDisplay.getRefreshRate()));
            this.A07 = (this.A06 * 80) / 100;
        }
    }

    private boolean A06(long j3, long j4) {
        long j5 = j3 - this.A04;
        long elapsedFrameTimeNs = this.A05;
        return Math.abs((j4 - elapsedFrameTimeNs) - j5) > 20000000;
    }

    public final long A07(long j3, long j4) {
        long j5 = 1000 * j3;
        long j6 = j5;
        long j7 = j4;
        if (this.A08) {
            if (j3 != this.A02) {
                this.A01++;
                this.A00 = this.A03;
            }
            long j8 = this.A01;
            String[] strArr = A0D;
            if (strArr[6].charAt(3) == strArr[4].charAt(3)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0D;
            strArr2[7] = "2gygkWnthuPbjuT2hIIVeqIrs3stcVRy";
            strArr2[0] = "UsqizDZgOivAIisGc2cDeINmhgX4WJcO";
            if (j8 >= 6) {
                long j9 = this.A00 + ((j5 - this.A04) / this.A01);
                if (!A06(j9, j4)) {
                    j7 = (this.A05 + j9) - this.A04;
                    j6 = j9;
                } else {
                    this.A08 = false;
                }
            } else if (A06(j5, j4)) {
                this.A08 = false;
            }
        }
        if (!this.A08) {
            this.A04 = j5;
            this.A05 = j4;
            this.A01 = 0L;
            this.A08 = true;
        }
        this.A02 = j3;
        this.A03 = j6;
        if (this.A0B == null || this.A06 == C16907C.TIME_UNSET) {
            return j7;
        }
        long j10 = this.A0B.A04;
        if (j10 == C16907C.TIME_UNSET) {
            return j7;
        }
        return A00(j7, j10, this.A06) - this.A07;
    }

    public final void A08() {
        if (this.A09 != null) {
            if (this.A0A != null) {
                this.A0A.A01();
            }
            this.A0B.A07();
        }
    }

    public final void A09() {
        this.A08 = false;
        if (this.A09 != null) {
            this.A0B.A06();
            if (this.A0A != null) {
                this.A0A.A00();
            }
            A03();
        }
    }
}
