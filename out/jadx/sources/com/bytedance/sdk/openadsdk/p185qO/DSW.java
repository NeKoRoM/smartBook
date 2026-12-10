package com.bytedance.sdk.openadsdk.p185qO;

/* JADX INFO: loaded from: classes2.dex */
public class DSW {
    private static YFl YFl;

    /* JADX INFO: loaded from: classes12.dex */
    public interface YFl {
        void YFl(String str, String str2, Throwable th);
    }

    public static void YFl(YFl yFl) {
        YFl = yFl;
    }

    public static void YFl(String str, String str2, Throwable th) {
        if (YFl == null) {
            return;
        }
        if (th == null) {
            th = new Throwable();
        }
        YFl.YFl(str, str2, th);
    }

    public static boolean YFl() {
        return YFl != null;
    }
}
