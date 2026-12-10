package ru.yoomoney.sdk.kassa.payments.utils;

import android.webkit.URLUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.utils.e */
/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class C27870e {
    /* JADX INFO: renamed from: a */
    public static final void m167197a(String url) {
        Intrinsics.m151744j(url, "url");
        int i3 = WebViewActivity.f194131j;
        Intrinsics.m151744j(url, "url");
        if (URLUtil.isHttpsUrl(url)) {
            return;
        }
        throw new IllegalArgumentException(("Url " + url + " is not allowed. It should be a valid https url.").toString());
    }
}
