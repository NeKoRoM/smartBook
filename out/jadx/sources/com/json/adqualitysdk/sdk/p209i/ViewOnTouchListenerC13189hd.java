package com.json.adqualitysdk.sdk.p209i;

import android.os.Process;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hd */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewOnTouchListenerC13189hd extends C13187hb<View.OnTouchListener> implements View.OnTouchListener {

    /* JADX INFO: renamed from: ﻐ */
    private static int[] f98369 = {1442198821, -1368547279, -311354691, -1590470095, 1669477376, 619344256, 450390414, -481102859, -1126439953, -800666209, 1031767523, 41822699, -2113998845, -850364633, -601130694, -1402794594, -362409453, -1467701605};

    /* JADX INFO: renamed from: ﾇ */
    private static int f98370 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98371 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private e f98372;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hd$e */
    /* JADX INFO: loaded from: classes4.dex */
    public interface e {
        /* JADX INFO: renamed from: ｋ */
        boolean mo92245(ViewOnTouchListenerC13189hd viewOnTouchListenerC13189hd, View view, MotionEvent motionEvent);
    }

    public ViewOnTouchListenerC13189hd(View.OnTouchListener onTouchListener, e eVar) {
        super(onTouchListener);
        this.f98372 = eVar;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92653(int[] iArr, int i3) {
        String str;
        synchronized (C13104e.f98024) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f98369.clone();
                C13104e.f98023 = 0;
                while (true) {
                    int i4 = C13104e.f98023;
                    if (i4 < iArr.length) {
                        int i5 = iArr[i4];
                        char c3 = (char) (i5 >> 16);
                        cArr[0] = c3;
                        char c4 = (char) i5;
                        cArr[1] = c4;
                        char c5 = (char) (iArr[i4 + 1] >> 16);
                        cArr[2] = c5;
                        char c6 = (char) iArr[i4 + 1];
                        cArr[3] = c6;
                        C13104e.f98022 = (c3 << 16) + c4;
                        C13104e.f98025 = (c5 << 16) + c6;
                        C13104e.m92554(iArr2);
                        for (int i6 = 0; i6 < 16; i6++) {
                            int i7 = C13104e.f98022 ^ iArr2[i6];
                            C13104e.f98022 = i7;
                            C13104e.f98025 = C13104e.m92553(i7) ^ C13104e.f98025;
                            int i8 = C13104e.f98022;
                            C13104e.f98022 = C13104e.f98025;
                            C13104e.f98025 = i8;
                        }
                        int i9 = C13104e.f98022;
                        C13104e.f98022 = C13104e.f98025;
                        C13104e.f98025 = i9;
                        C13104e.f98025 = i9 ^ iArr2[16];
                        C13104e.f98022 ^= iArr2[17];
                        int i10 = C13104e.f98023;
                        int i11 = C13104e.f98022;
                        cArr[0] = (char) (i11 >>> 16);
                        cArr[1] = (char) i11;
                        int i12 = C13104e.f98025;
                        cArr[2] = (char) (i12 >>> 16);
                        cArr[3] = (char) i12;
                        C13104e.m92554(iArr2);
                        int i13 = C13104e.f98023;
                        cArr2[i13 << 1] = cArr[0];
                        cArr2[(i13 << 1) + 1] = cArr[1];
                        cArr2[(i13 << 1) + 2] = cArr[2];
                        cArr2[(i13 << 1) + 3] = cArr[3];
                        C13104e.f98023 = i13 + 2;
                    } else {
                        str = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        f98371 = (f98370 + 107) % 128;
        try {
            this.f98372.mo92245(this, view, motionEvent);
        } catch (Throwable th) {
            C13262jw.m93190(m92653(new int[]{1809185872, 424607232, -380248050, -149190028, -984734441, -745512671, 118258016, 412767777, -963215614, -630156513, 408327109, -2068343051}, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 24).intern(), m92653(new int[]{515666012, -667008517, 1821817609, -799760709, 1847850249, -594223115, -1162895891, 189501920, 1441921150, 199656346, 733404123, -1078490544, 968641260, -1615761424}, 28 - (Process.myTid() >> 22)).intern(), th, false);
        }
        if (mo91281() == null) {
            return false;
        }
        boolean zOnTouch = mo91281().onTouch(view, motionEvent);
        f98370 = (f98371 + 13) % 128;
        return zOnTouch;
    }
}
