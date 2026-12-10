package com.bytedance.sdk.component.adexpress.AlY;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.AlY.nc */
/* JADX INFO: loaded from: classes6.dex */
public class C5976nc {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.AlY.nc$YFl */
    /* JADX INFO: loaded from: classes12.dex */
    public enum YFl {
        HTML("text/html"),
        CSS("text/css"),
        JS("application/x-javascript"),
        IMAGE("image/*");


        /* JADX INFO: renamed from: wN */
        private String f64074wN;

        YFl(String str) {
            this.f64074wN = str;
        }

        public String YFl() {
            return this.f64074wN;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m56893Sg(String str) {
        Uri uri;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null) {
            return false;
        }
        String path = uri.getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        return path.endsWith(".gif");
    }

    public static YFl YFl(String str) {
        YFl yFl = YFl.IMAGE;
        if (!TextUtils.isEmpty(str)) {
            try {
                String path = Uri.parse(str).getPath();
                if (path != null) {
                    if (path.endsWith(".css")) {
                        yFl = YFl.CSS;
                    } else if (path.endsWith(".js")) {
                        yFl = YFl.JS;
                    } else if (!path.endsWith(".jpg") && !path.endsWith(".gif") && !path.endsWith(".png") && !path.endsWith(".jpeg") && !path.endsWith(".webp") && !path.endsWith(".bmp") && !path.endsWith(".ico") && path.endsWith(".html")) {
                        yFl = YFl.HTML;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return yFl;
    }
}
