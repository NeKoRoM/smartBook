package com.bytedance.sdk.component.adexpress.AlY;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.AlY.Sg */
/* JADX INFO: loaded from: classes12.dex */
public class C5975Sg {
    public static boolean YFl(Context context) {
        return context != null && TextUtils.getLayoutDirectionFromLocale(context.getResources().getConfiguration().locale) == 1 && (context.getApplicationInfo().flags & 4194304) == 4194304;
    }
}
