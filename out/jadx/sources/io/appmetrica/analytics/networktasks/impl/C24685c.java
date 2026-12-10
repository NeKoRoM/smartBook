package io.appmetrica.analytics.networktasks.impl;

import android.net.Uri;
import com.unity3d.services.core.network.model.HttpRequest;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.networktasks.impl.c */
/* JADX INFO: loaded from: classes7.dex */
public final class C24685c {

    /* JADX INFO: renamed from: a */
    public final String f166232a;

    public C24685c(String str) {
        this.f166232a = m146047a(str);
    }

    /* JADX INFO: renamed from: a */
    public static String m146047a(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        Uri uri = Uri.parse(str);
        return Intrinsics.m151739e("http", uri.getScheme()) ? uri.buildUpon().scheme(HttpRequest.DEFAULT_SCHEME).build().toString() : str;
    }
}
