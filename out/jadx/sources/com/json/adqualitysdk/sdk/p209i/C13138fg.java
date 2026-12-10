package com.json.adqualitysdk.sdk.p209i;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fg */
/* JADX INFO: loaded from: classes8.dex */
public final class C13138fg extends C13132fa<String> {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98133 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98135;

    /* JADX INFO: renamed from: ﾒ */
    private static char[] f98136 = {28129};

    /* JADX INFO: renamed from: ﻛ */
    private static long f98134 = 3668948614919327700L;

    public C13138fg(String str, C13090dm c13090dm) {
        super(C13096ds.m92512(str), c13090dm);
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m92594(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f98136[i4 + i5]) ^ (((long) i5) * f98134)) ^ ((long) c3));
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

    @Override // com.json.adqualitysdk.sdk.p209i.C13132fa
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m92594((char) (ExpandableListView.getPackedPositionGroup(0L) + 28099), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), ViewConfiguration.getMinimumFlingVelocity() >> 16).intern());
        sb.append(super.toString());
        sb.append(m92594((char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 28099), (ViewConfiguration.getLongPressTimeout() >> 16) + 1, TextUtils.getCapsMode("", 0, 0)).intern());
        String string = sb.toString();
        int i3 = f98135 + 37;
        f98133 = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        throw null;
    }
}
