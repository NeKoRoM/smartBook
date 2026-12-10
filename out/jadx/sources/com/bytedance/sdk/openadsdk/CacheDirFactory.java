package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC5498Sg;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.YFl.YFl;
import com.bytedance.sdk.component.utils.C6135vc;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class CacheDirFactory {
    public static volatile InterfaceC5498Sg MEDIA_CACHE_DIR = null;
    public static String ROOT_DIR = null;
    public static final int SPLASH_USE_INTERNAL_STORAGE = 1;
    private static String YFl;

    private static InterfaceC5498Sg YFl() {
        if (MEDIA_CACHE_DIR == null) {
            synchronized (CacheDirFactory.class) {
                try {
                    if (MEDIA_CACHE_DIR == null) {
                        YFl yFl = new YFl();
                        MEDIA_CACHE_DIR = yFl;
                        yFl.YFl(getRootDir());
                        MEDIA_CACHE_DIR.AlY();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return MEDIA_CACHE_DIR;
    }

    public static int getCacheType() {
        return 1;
    }

    public static String getDiskCacheDirPath(String str) {
        return getRootDir() + File.separator + str;
    }

    public static InterfaceC5498Sg getICacheDir(int i3) {
        return YFl();
    }

    public static String getImageCacheDir() {
        if (YFl == null) {
            YFl = getDiskCacheDirPath("image");
        }
        return YFl;
    }

    public static String getRootDir() {
        if (!TextUtils.isEmpty(ROOT_DIR)) {
            return ROOT_DIR;
        }
        File fileYFl = C6135vc.YFl(C6707lG.YFl(), C6863Sg.m59812tN(), "tt_ad");
        if (fileYFl.isFile()) {
            fileYFl.delete();
        }
        if (!fileYFl.exists()) {
            fileYFl.mkdirs();
        }
        String absolutePath = fileYFl.getAbsolutePath();
        ROOT_DIR = absolutePath;
        return absolutePath;
    }
}
