package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
final class Android {

    /* JADX INFO: renamed from: a */
    private static boolean f93643a;

    /* JADX INFO: renamed from: b */
    private static final Class f93644b = m87993a("libcore.io.Memory");

    /* JADX INFO: renamed from: c */
    private static final boolean f93645c;

    static {
        f93645c = (f93643a || m87993a("org.robolectric.Robolectric") == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private static Class m87993a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    static Class m87994b() {
        return f93644b;
    }

    /* JADX INFO: renamed from: c */
    static boolean m87995c() {
        return f93643a || !(f93644b == null || f93645c);
    }
}
