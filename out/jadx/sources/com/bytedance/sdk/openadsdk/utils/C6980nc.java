package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.C5499tN;
import java.io.Closeable;
import java.io.File;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.nc */
/* JADX INFO: loaded from: classes9.dex */
public class C6980nc {
    private static String YFl;

    public static String YFl() {
        if (TextUtils.isEmpty(YFl)) {
            YFl = C5499tN.m55698c().getCacheDir() + File.separator + "proxy_cache";
        }
        return YFl;
    }

    public static void YFl(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }
}
