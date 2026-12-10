package com.group_ib.sdk;

/* JADX INFO: renamed from: com.group_ib.sdk.l1 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C12564l1 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m89065a(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("NO")) {
            return 1;
        }
        if (str.equals("ERROR")) {
            return 2;
        }
        if (str.equals("WARN")) {
            return 3;
        }
        if (str.equals("INFO")) {
            return 4;
        }
        if (str.equals("VERBOSE")) {
            return 5;
        }
        if (str.equals("VERBOSE_ERROR")) {
            return 6;
        }
        if (str.equals("DEBUG")) {
            return 7;
        }
        throw new IllegalArgumentException("No enum constant com.group_ib.sdk.w.a.".concat(str));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m89066b(int i3) {
        if (i3 == 1) {
            return "NO";
        }
        if (i3 == 2) {
            return "ERROR";
        }
        if (i3 == 3) {
            return "WARN";
        }
        if (i3 == 4) {
            return "INFO";
        }
        if (i3 == 5) {
            return "VERBOSE";
        }
        if (i3 == 6) {
            return "VERBOSE_ERROR";
        }
        if (i3 == 7) {
            return "DEBUG";
        }
        throw null;
    }
}
