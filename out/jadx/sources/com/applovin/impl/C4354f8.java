package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.f8 */
/* JADX INFO: loaded from: classes7.dex */
public final class C4354f8 extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final int f54387a;

    public C4354f8(int i3) {
        super(m47791a(i3));
        this.f54387a = i3;
    }

    /* JADX INFO: renamed from: a */
    private static String m47791a(int i3) {
        if (i3 == 1) {
            return "Player release timed out.";
        }
        if (i3 != 2) {
            return i3 != 3 ? "Undefined timeout." : "Detaching surface timed out.";
        }
        return "Setting foreground mode timed out.";
    }
}
