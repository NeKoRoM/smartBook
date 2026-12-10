package com.bytedance.sdk.openadsdk.core.act;

import android.content.Context;
import android.net.Uri;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.act.tN */
/* JADX INFO: loaded from: classes13.dex */
public class C6678tN implements InterfaceC6676Sg {
    public static void YFl(Context context, String str, CustomTabsIntent customTabsIntent, Uri uri) {
        customTabsIntent.f3736a.setPackage(str);
        customTabsIntent.m2003a(context, uri);
    }

    @Override // com.bytedance.sdk.openadsdk.core.act.InterfaceC6676Sg
    public void YFl() {
        throw null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.act.InterfaceC6676Sg
    public void YFl(CustomTabsClient customTabsClient) {
        throw null;
    }
}
