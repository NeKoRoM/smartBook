package com.json.adqualitysdk.sdk.p209i;

import android.os.Process;
import android.view.View;
import android.widget.ExpandableListView;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ff */
/* JADX INFO: loaded from: classes5.dex */
public final class C13137ff extends AbstractC13103dz {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98128 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98129 = 1;

    /* JADX INFO: renamed from: ｋ */
    private static long f98130;

    /* JADX INFO: renamed from: ﾇ */
    private static C13137ff f98131;

    /* JADX INFO: renamed from: ﾒ */
    private static char[] f98132;

    static {
        m92591();
        f98131 = new C13137ff();
        int i3 = f98128 + 99;
        f98129 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public C13137ff() {
        super(C13090dm.m92485("", -1));
    }

    /* JADX INFO: renamed from: ﻐ */
    static void m92591() {
        f98132 = new char[]{'n', 56484, 47566, 38431};
        f98130 = -289095854076011311L;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92592(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f98132[i4 + i5]) ^ (((long) i5) * f98130)) ^ ((long) c3));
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
    public static synchronized C13137ff m92593() {
        C13137ff c13137ff;
        int i3 = f98129;
        c13137ff = f98131;
        f98128 = (i3 + 17) % 128;
        return c13137ff;
    }

    public final String toString() {
        char c3;
        int threadPriority;
        int i3 = f98129 + 73;
        f98128 = i3 % 128;
        if (i3 % 2 != 0) {
            c3 = (char) (1 / (ExpandableListView.getPackedPositionForChild(0, 1) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 1) == 0L ? 0 : -1)));
            threadPriority = (Process.getThreadPriority(1) >>> 68) * 8;
        } else {
            c3 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1);
            threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 4;
        }
        return m92592(c3, threadPriority, View.MeasureSpec.getSize(0)).intern();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        C13098du c13098du = new C13098du(null);
        int i3 = f98129 + 85;
        f98128 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 72 / 0;
        }
        return c13098du;
    }
}
