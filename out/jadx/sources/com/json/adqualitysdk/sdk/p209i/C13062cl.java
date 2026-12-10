package com.json.adqualitysdk.sdk.p209i;

import android.content.Context;
import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.cl */
/* JADX INFO: loaded from: classes.dex */
public final class C13062cl {

    /* JADX INFO: renamed from: ﭸ */
    private static int f97588 = 1;

    /* JADX INFO: renamed from: ﮐ */
    private static int f97589;

    /* JADX INFO: renamed from: ﱡ */
    private C13091dn f97592;

    /* JADX INFO: renamed from: ﻏ */
    private List<C13059ci> f97593 = new ArrayList();

    /* JADX INFO: renamed from: ﻐ */
    private C13021ay f97594;

    /* JADX INFO: renamed from: ﻛ */
    private C13075cy f97595;

    /* JADX INFO: renamed from: ｋ */
    private AbstractC13025bb f97596;

    /* JADX INFO: renamed from: ﾇ */
    private C13087dj f97597;

    /* JADX INFO: renamed from: ﾒ */
    private Context f97598;

    /* JADX INFO: renamed from: ﺙ */
    private static char[] f97591 = {2459, 33505, 8043, 43971, 9303, 45273, 19721, 55732, 21044, 61068, 31488, 63383, ':', 35652, 5844, 41570, 11751, 47475, 17541, 'D', 35644, 5817, 41502, 11670, 47365, 17659, 53367};

    /* JADX INFO: renamed from: ﱟ */
    private static long f97590 = 421926792638794613L;

    public C13062cl(Context context, C13087dj c13087dj, C13021ay c13021ay, C13075cy c13075cy, AbstractC13025bb abstractC13025bb) {
        this.f97597 = c13087dj;
        this.f97594 = c13021ay;
        this.f97595 = c13075cy;
        this.f97596 = abstractC13025bb;
        this.f97598 = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: ﭸ */
    private synchronized List<C13059ci> m92122() {
        f97588 = (f97589 + 15) % 128;
        if (this.f97593 == null) {
            ArrayList arrayList = new ArrayList();
            int i3 = f97589 + 77;
            f97588 = i3 % 128;
            if (i3 % 2 != 0) {
                return arrayList;
            }
            throw null;
        }
        ArrayList arrayList2 = new ArrayList(this.f97593);
        int i4 = f97588 + 117;
        f97589 = i4 % 128;
        if (i4 % 2 == 0) {
            return arrayList2;
        }
        int i5 = 9 / 0;
        return arrayList2;
        throw th;
    }

    /* JADX INFO: renamed from: ﻛ */
    private synchronized void m92123(C13087dj c13087dj, AbstractC13025bb abstractC13025bb) {
        try {
            int i3 = f97589 + 19;
            f97588 = i3 % 128;
            if (i3 % 2 == 0) {
                abstractC13025bb.mo91185();
                throw null;
            }
            if (abstractC13025bb.mo91185()) {
                for (C13059ci c13059ci : m92122()) {
                    c13087dj.m92421().m92508().m92509(c13059ci.m92060().m92708(), c13059ci);
                }
            }
            int i4 = f97588 + 93;
            f97589 = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        throw th;
    }

    /* JADX INFO: renamed from: ｋ */
    private void m92124(C13091dn c13091dn) {
        int i3 = f97589 + 101;
        f97588 = i3 % 128;
        int i4 = i3 % 2;
        m92126(c13091dn);
        if (i4 == 0) {
            int i5 = 56 / 0;
        }
        int i6 = f97589 + 31;
        f97588 = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ List m92125(C13062cl c13062cl) {
        int i3 = (f97588 + 117) % 128;
        f97589 = i3;
        List<C13059ci> list = c13062cl.f97593;
        int i4 = i3 + 87;
        f97588 = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private synchronized void m92126(C13091dn c13091dn) {
        try {
            int i3 = f97588 + 119;
            int i4 = i3 % 128;
            f97589 = i4;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (c13091dn != null) {
                int i5 = i4 + 65;
                f97588 = i5 % 128;
                if (i5 % 2 == 0) {
                    this.f97592 = c13091dn;
                    int i6 = 21 / 0;
                } else {
                    this.f97592 = c13091dn;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        throw th;
    }

    /* JADX INFO: renamed from: ﾒ */
    private C13198hm m92127(C13085dh c13085dh) {
        int i3 = f97588 + 83;
        f97589 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (c13085dh == null) {
            return null;
        }
        C13198hm c13198hm = new C13198hm(c13085dh, m92127(this.f97597.m92422().get(c13085dh.m92398())));
        int i4 = f97589 + 101;
        f97588 = i4 % 128;
        if (i4 % 2 != 0) {
            return c13198hm;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92128(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f97591[i4 + i5]) ^ (((long) i5) * f97590)) ^ ((long) c3));
                        C13077d.f97764 = i5 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾒ */
    private void m92129(C13059ci c13059ci) {
        f97589 = (f97588 + 3) % 128;
        this.f97593.add(c13059ci);
        f97588 = (f97589 + 93) % 128;
    }

    /* JADX INFO: renamed from: ﭖ */
    public final Context m92130() {
        int i3 = (f97589 + 97) % 128;
        f97588 = i3;
        Context context = this.f97598;
        f97589 = (i3 + 3) % 128;
        return context;
    }

    /* JADX INFO: renamed from: ﭴ */
    public final synchronized boolean m92131() {
        boolean zMo91185;
        int i3 = f97588 + 29;
        f97589 = i3 % 128;
        if (i3 % 2 != 0) {
            this.f97596.mo91185();
            throw null;
        }
        zMo91185 = this.f97596.mo91185();
        f97589 = (f97588 + 95) % 128;
        return zMo91185;
    }

    /* JADX INFO: renamed from: ﮉ */
    public final C13021ay m92132() {
        int i3 = f97588 + 17;
        int i4 = i3 % 128;
        f97589 = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        C13021ay c13021ay = this.f97594;
        int i5 = i4 + 21;
        f97588 = i5 % 128;
        if (i5 % 2 != 0) {
            return c13021ay;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮌ */
    protected final synchronized C13091dn m92133() {
        C13091dn c13091dn;
        int i3 = (f97589 + 11) % 128;
        f97588 = i3;
        c13091dn = this.f97592;
        int i4 = i3 + 93;
        f97589 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        return c13091dn;
    }

    /* JADX INFO: renamed from: ﮐ */
    public final String m92134() {
        int i3 = f97588 + InterfaceC13347c3.d.b.f99518i;
        f97589 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f97596.mo91213();
        }
        this.f97596.mo91213();
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004c  */
    /* JADX WARN: Code duplicated, block: B:14:0x007b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024 A[PHI: r0
      0x0024: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v11 java.lang.String) binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ﱟ */
    public final String m92135() {
        String strM92137;
        int i3 = f97589 + 37;
        f97588 = i3 % 128;
        if (i3 % 2 == 0) {
            strM92137 = m92137();
            int i4 = 2 / 0;
            if (!TextUtils.isEmpty(strM92137)) {
                if (!m92128((char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 127), 7 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 12 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern().equals(strM92137)) {
                    f97588 = (f97589 + 11) % 128;
                    if (!m92128((char) (Color.rgb(0, 0, 0) + 16777216), 8 - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getLongPressTimeout() >> 16) + 19).intern().equals(strM92137)) {
                        return this.f97597.m92429(m92137());
                    }
                }
            }
        } else {
            strM92137 = m92137();
            if (!TextUtils.isEmpty(strM92137)) {
                if (!m92128((char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 127), 7 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 12 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern().equals(strM92137)) {
                    f97588 = (f97589 + 11) % 128;
                    if (!m92128((char) (Color.rgb(0, 0, 0) + 16777216), 8 - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getLongPressTimeout() >> 16) + 19).intern().equals(strM92137)) {
                        return this.f97597.m92429(m92137());
                    }
                }
            }
        }
        int i5 = f97589 + 93;
        f97588 = i5 % 128;
        if (i5 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ */
    public final String m92136() {
        int i3 = f97589 + 13;
        f97588 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f97597.m92424();
        }
        this.f97597.m92424();
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ */
    public final String m92137() {
        f97588 = (f97589 + 93) % 128;
        String strM91211 = this.f97596.m91211();
        int i3 = f97589 + 9;
        f97588 = i3 % 128;
        if (i3 % 2 != 0) {
            return strM91211;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ */
    public final String m92138() {
        f97589 = (f97588 + 45) % 128;
        String strM92427 = this.f97597.m92427();
        f97589 = (f97588 + 39) % 128;
        return strM92427;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final String m92139() {
        int i3 = f97589 + 119;
        f97588 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f97597.m92426();
        }
        int i4 = 88 / 0;
        return this.f97597.m92426();
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m92140(String str, List<Object> list) {
        f97588 = (f97589 + 117) % 128;
        Iterator<C13059ci> it = m92122().iterator();
        while (it.hasNext()) {
            it.next().m92063(str, list);
        }
        f97589 = (f97588 + 55) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final String m92141() {
        f97588 = (f97589 + BuildConfig.API_LEVEL) % 128;
        String strM92425 = this.f97597.m92425();
        int i3 = f97589 + 99;
        f97588 = i3 % 128;
        if (i3 % 2 != 0) {
            return strM92425;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    public final void m92142() {
        C13091dn c13091dnM92423 = this.f97597.m92423();
        if (c13091dnM92423 != null) {
            f97589 = (f97588 + 25) % 128;
            m92124(c13091dnM92423);
            if (this.f97596.mo91208()) {
                int i3 = f97588 + 119;
                f97589 = i3 % 128;
                if (i3 % 2 != 0) {
                    C13251jl.m93116(c13091dnM92423);
                    int i4 = 50 / 0;
                } else {
                    C13251jl.m93116(c13091dnM92423);
                }
            }
        }
        this.f97597.m92421().m92509(m92128((char) (2549 - Color.green(0)), ((Process.getThreadPriority(0) + 20) >> 6) + 12, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1).intern(), this.f97596);
        Iterator<String> it = this.f97597.m92422().keySet().iterator();
        while (it.hasNext()) {
            C13085dh c13085dh = this.f97597.m92422().get(it.next());
            if (!c13085dh.m92399()) {
                m92129(new C13059ci(this, this.f97595, this.f97596, m92127(c13085dh), this.f97597.m92421()));
                f97588 = (f97589 + 73) % 128;
            }
        }
        m92123(this.f97597, this.f97596);
    }

    /* JADX INFO: renamed from: ﾇ */
    public final String m92143() {
        int i3 = f97589 + 123;
        f97588 = i3 % 128;
        if (i3 % 2 == 0) {
            this.f97597.m92428();
            throw null;
        }
        String strM92428 = this.f97597.m92428();
        f97589 = (f97588 + 125) % 128;
        return strM92428;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m92144() {
        Iterator<C13059ci> it = this.f97593.iterator();
        f97589 = (f97588 + 65) % 128;
        while (it.hasNext()) {
            it.next().m92048();
        }
        C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.cl.2
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                C13062cl.m92125(C13062cl.this).clear();
            }
        });
        int i3 = f97589 + 77;
        f97588 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }
}
