package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.json.InterfaceC13347c3;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.t */
/* JADX INFO: loaded from: classes6.dex */
public class C13278t {

    /* JADX INFO: renamed from: ﮐ */
    private static int f99123 = 0;

    /* JADX INFO: renamed from: ﺙ */
    private static char f99124 = 0;

    /* JADX INFO: renamed from: ﻏ */
    private static int f99125 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static Handler f99126;

    /* JADX INFO: renamed from: ﻛ */
    private static char f99127;

    /* JADX INFO: renamed from: ｋ */
    private static char f99128;

    /* JADX INFO: renamed from: ﾇ */
    private static final Handler f99129;

    /* JADX INFO: renamed from: ﾒ */
    private static char f99130;

    static {
        m93385();
        f99129 = new Handler(Looper.getMainLooper());
        int i3 = f99125 + 31;
        f99123 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    public static Handler m93380() {
        int i3 = (f99123 + 45) % 128;
        f99125 = i3;
        Handler handler = f99129;
        int i4 = i3 + 3;
        f99123 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
        }
        return handler;
    }

    /* JADX INFO: renamed from: ﻛ */
    public static void m93381(AbstractRunnableC13227io abstractRunnableC13227io) {
        f99123 = (f99125 + 117) % 128;
        try {
            m93388().post(abstractRunnableC13227io);
            f99125 = (f99123 + 85) % 128;
        } catch (Error unused) {
            C13270l.m93304(m93384("ᐊ\uefa2䧠䈝耚릃鉣퍭럲ᣧ켂ᴊ", TextUtils.getCapsMode("", 0, 0) + 12).intern(), m93384("侂⯍䳠㨱㝅\ud851\ue1e6ꕜ럒⡻꽡鏔㸢ﾠ꽷ﻍ\ud9b8横㲺쭫目愅章\u1cbbᕰ賗啻‖擊窑푪\uf3a3瞪\udb72\uf265\uaa37", 36 - Color.alpha(0)).intern(), false);
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public static void m93382(AbstractRunnableC13227io abstractRunnableC13227io, long j3) {
        int i3 = f99123 + 117;
        f99125 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                m93380().postDelayed(abstractRunnableC13227io, j3);
                throw null;
            }
            m93380().postDelayed(abstractRunnableC13227io, j3);
            f99123 = (f99125 + 57) % 128;
        } catch (Error unused) {
            C13270l.m93304(m93384("ᐊ\uefa2䧠䈝耚릃鉣퍭럲ᣧ켂ᴊ", TextUtils.indexOf((CharSequence) "", '0') + 13).intern(), m93384("侂⯍䳠㨱㝅\ud851\ue1e6ꕜ럒⡻總\uf0c9䀘㍜\uf151\ufdd8ᗖ\ua4cdꍅ涸㝅\ud851攼倱衃솯닭煌꽷ﻍ\ue1e6ꕜ๙깼됭兊肰阌", (Process.myPid() >> 22) + 37).intern(), false);
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private static boolean m93383() {
        int i3 = f99123 + 101;
        f99125 = i3 % 128;
        if (i3 % 2 == 0) {
            Looper.myLooper();
            Looper.getMainLooper();
            throw null;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return false;
        }
        f99125 = (f99123 + InterfaceC13347c3.d.b.f99513d) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m93384(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13265k.f98996) {
            try {
                char[] cArr2 = new char[cArr.length];
                C13265k.f98995 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i4 = C13265k.f98995;
                    if (i4 < cArr.length) {
                        cArr3[0] = cArr[i4];
                        cArr3[1] = cArr[i4 + 1];
                        int i5 = 58224;
                        for (int i6 = 0; i6 < 16; i6++) {
                            char c3 = cArr3[1];
                            char c4 = cArr3[0];
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f99130)) ^ ((c4 >>> 5) + f99124)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f99128) ^ ((c5 + i5) ^ ((c5 << 4) + f99127))));
                            i5 -= 40503;
                        }
                        int i7 = C13265k.f98995;
                        cArr2[i7] = cArr3[0];
                        cArr2[i7 + 1] = cArr3[1];
                        C13265k.f98995 = i7 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ */
    static void m93385() {
        f99130 = (char) 62181;
        f99128 = (char) 61632;
        f99124 = (char) 62736;
        f99127 = (char) 2014;
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m93386(AbstractRunnableC13227io abstractRunnableC13227io) {
        f99123 = (f99125 + 77) % 128;
        try {
            m93380().post(abstractRunnableC13227io);
            f99123 = (f99125 + 81) % 128;
        } catch (Error unused) {
            C13270l.m93304(m93384("ᐊ\uefa2䧠䈝耚릃鉣퍭럲ᣧ켂ᴊ", 11 - TextUtils.lastIndexOf("", '0')).intern(), m93384("侂⯍䳠㨱㝅\ud851\ue1e6ꕜ럒⡻總\uf0c9䀘㍜攼倱衃솯닭煌꽷ﻍ\ue1e6ꕜ๙깼됭兊肰阌", TextUtils.lastIndexOf("", '0', 0, 0) + 30).intern(), false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        m93388().post(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        com.json.adqualitysdk.sdk.p209i.C13270l.m93304(m93384("ᐊ\uefa2䧠䈝耚릃鉣퍭럲ᣧ켂ᴊ", 12 - (android.view.ViewConfiguration.getScrollBarSize() >> 8)).intern(), m93384("侂⯍䳠㨱㝅\ud851\ue1e6ꕜ럒⡻꽡鏔㸢ﾠ꽷ﻍ\ud9b8横㲺쭫目愅章\u1cbbᕰ賗啻‖擊窑푪\uf3a3瞪\udb72\uf265\uaa37", 36 - android.graphics.Color.green(0)).intern(), false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0052, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0053, code lost:
    
        r3.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (m93383() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (m93383() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        com.json.adqualitysdk.sdk.p209i.C13278t.f99123 = (com.json.adqualitysdk.sdk.p209i.C13278t.f99125 + 7) % 128;
     */
    /* JADX INFO: renamed from: ﾇ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m93387(AbstractRunnableC13227io abstractRunnableC13227io) {
        int i3 = f99123 + InterfaceC13347c3.d.b.f99516g;
        f99125 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 43 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public static Handler m93388() {
        synchronized (C13278t.class) {
            if (f99126 == null) {
                try {
                    HandlerThread handlerThread = new HandlerThread(m93384("\uf6adᎯ緮\uf2da抿⑾\uf332ꢑི\ueb44", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 9).intern());
                    for (int i3 = 0; i3 < 3; i3++) {
                        try {
                            handlerThread.start();
                            Handler handler = new Handler(handlerThread.getLooper());
                            f99126 = handler;
                            return handler;
                        } catch (Error unused) {
                            C13270l.m93304(m93384("ᐊ\uefa2䧠䈝耚릃鉣퍭럲ᣧ켂ᴊ", 12 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), m93384("侂⯍䳠㨱㝅\ud851\ue1e6ꕜ럒⡻䢈酶됭兊璭\ue14f棯㑦⨹厓韧芋껷촑系貪팠ꪶꪚ邊啻‖鞰攻\ue0a2콭\ufe1aถ炘썹戀錐꽷ﻍڣ㼮죔헂", 48 - View.resolveSize(0, 0)).intern(), true);
                        }
                    }
                } catch (Error unused2) {
                    C13270l.m93304(m93384("ᐊ\uefa2䧠䈝耚릃鉣퍭럲ᣧ켂ᴊ", View.MeasureSpec.makeMeasureSpec(0, 0) + 12).intern(), m93384("侂⯍䳠㨱㝅\ud851\ue1e6ꕜ럒⡻䢈酶됭兊璭\ue14f棯㑦⨹厓韧芋껷촑系貪팠ꪶꪚ邊啻‖鞰攻爆Ы", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 34).intern(), true);
                }
            }
            return f99126;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public static void m93389(AbstractRunnableC13227io abstractRunnableC13227io) {
        f99125 = (f99123 + 69) % 128;
        if (m93383()) {
            f99123 = (f99125 + 95) % 128;
            abstractRunnableC13227io.run();
        } else {
            m93386(abstractRunnableC13227io);
            f99123 = (f99125 + 117) % 128;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public static void m93390(AbstractRunnableC13227io abstractRunnableC13227io, long j3) {
        int i3 = f99123 + 87;
        f99125 = i3 % 128;
        try {
            if (i3 % 2 == 0) {
                m93388().postDelayed(abstractRunnableC13227io, j3);
                throw null;
            }
            m93388().postDelayed(abstractRunnableC13227io, j3);
            int i4 = f99125 + InterfaceC13347c3.d.b.f99516g;
            f99123 = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Error unused) {
            C13270l.m93304(m93384("ᐊ\uefa2䧠䈝耚릃鉣퍭럲ᣧ켂ᴊ", 12 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), m93384("侂⯍䳠㨱㝅\ud851\ue1e6ꕜ럒⡻꽡鏔㸢ﾠ꽷ﻍ\ud9b8横㲺쭫目愅章\u1cbbᕰ賗啻‖擊窑푪\uf3a3瞪\udb72\uf265\uaa37", View.combineMeasuredStates(0, 0) + 36).intern(), false);
        }
    }
}
