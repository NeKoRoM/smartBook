package com.json.adqualitysdk.sdk.p209i;

import android.os.Process;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gz */
/* JADX INFO: loaded from: classes14.dex */
public final class ViewOnClickListenerC13184gz extends C13187hb<View.OnClickListener> implements View.OnClickListener {

    /* JADX INFO: renamed from: ﱟ */
    private static short[] f98344 = null;

    /* JADX INFO: renamed from: ﺙ */
    private static int f98345 = 0;

    /* JADX INFO: renamed from: ﻏ */
    private static int f98346 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static int f98347 = -643492821;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98348 = 53;

    /* JADX INFO: renamed from: ｋ */
    private static byte[] f98349 = {67, -53, 51, -33, 67, 64, -50, 37, -14, 65, -41, 61, -43, 69, 58, 49, -27, 60, -54, -47, Ascii.f52484GS, -7, 47, -97, -47, -44, -128, -4, -42, 102, 5, -92, -34, -96, -40, -88, -95, -76, -63, -91, -50, 100, Ascii.f52481EM, -84, 96, 5, -86, -44, -89, -124, 0, 0};

    /* JADX INFO: renamed from: ﾇ */
    private static int f98350 = 972192567;

    /* JADX INFO: renamed from: ﾒ */
    private b f98351;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gz$b */
    /* JADX INFO: loaded from: classes7.dex */
    public interface b {
        /* JADX INFO: renamed from: ﾒ */
        void mo92244(ViewOnClickListenerC13184gz viewOnClickListenerC13184gz, View view);
    }

    public ViewOnClickListenerC13184gz(View.OnClickListener onClickListener, b bVar) {
        super(onClickListener);
        this.f98351 = bVar;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92650(int i3, int i4, int i5, short s2, byte b3) {
        String string;
        synchronized (C13271m.f99031) {
            try {
                StringBuilder sb = new StringBuilder();
                int i6 = f98348;
                int i7 = i5 + i6;
                int i8 = i7 == -1 ? 1 : 0;
                if (i8 != 0) {
                    byte[] bArr = f98349;
                    i7 = bArr != null ? (byte) (bArr[f98350 + i4] + i6) : (short) (f98344[f98350 + i4] + i6);
                }
                if (i7 > 0) {
                    C13271m.f99036 = ((i4 + i7) - 2) + f98350 + i8;
                    C13271m.f99032 = b3;
                    char c3 = (char) (i3 + f98347);
                    C13271m.f99033 = c3;
                    sb.append(c3);
                    C13271m.f99035 = C13271m.f99033;
                    C13271m.f99034 = 1;
                    while (C13271m.f99034 < i7) {
                        byte[] bArr2 = f98349;
                        if (bArr2 != null) {
                            int i9 = C13271m.f99036;
                            C13271m.f99036 = i9 - 1;
                            C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                        } else {
                            short[] sArr = f98344;
                            int i10 = C13271m.f99036;
                            C13271m.f99036 = i10 - 1;
                            C13271m.f99033 = (char) (C13271m.f99035 + (((short) (sArr[i10] + s2)) ^ C13271m.f99032));
                        }
                        sb.append(C13271m.f99033);
                        C13271m.f99035 = C13271m.f99033;
                        C13271m.f99034++;
                    }
                }
                string = sb.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        f98346 = (f98345 + 85) % 128;
        try {
            this.f98351.mo92244(this, view);
        } catch (Throwable th) {
            C13262jw.m93190(m92650(MotionEvent.axisFromString("") + 643492901, TextUtils.indexOf((CharSequence) "", '0', 0) - 972192566, (-29) - ExpandableListView.getPackedPositionGroup(0L), (short) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 117), (byte) ((-70) - KeyEvent.getDeadChar(0, 0))).intern(), m92650(643492890 - Gravity.getAbsoluteGravity(0, 0), TextUtils.getOffsetBefore("", 0) - 972192544, ExpandableListView.getPackedPositionType(0L) - 25, (short) (64 - MotionEvent.axisFromString("")), (byte) (KeyEvent.getDeadChar(0, 0) - 24)).intern(), th, false);
        }
        if (mo91281() != null) {
            f98346 = (f98345 + 105) % 128;
            mo91281().onClick(view);
        }
        f98346 = (f98345 + 89) % 128;
    }
}
