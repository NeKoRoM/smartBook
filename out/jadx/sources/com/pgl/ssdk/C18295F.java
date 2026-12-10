package com.pgl.ssdk;

/* JADX INFO: renamed from: com.pgl.ssdk.F */
/* JADX INFO: loaded from: classes5.dex */
public class C18295F {

    /* JADX INFO: renamed from: a */
    public static int f130438a = -1;

    /* JADX INFO: renamed from: a */
    public static String m119209a() {
        int i3 = f130438a;
        if (i3 != 0) {
            return i3 != 1 ? "" : "https://ssdk-va.pangle.io/ssdk/v2/r";
        }
        return "https://ssdk-sg.pangle.io/ssdk/v2/r";
    }

    /* JADX INFO: renamed from: b */
    public static String m119210b() {
        int i3 = f130438a;
        if (i3 != 0) {
            return i3 != 1 ? "" : "https://ssdk-va.pangle.io/ssdk/sd/token";
        }
        return "https://ssdk-sg.pangle.io/ssdk/sd/token";
    }
}
