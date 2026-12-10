package com.yandex.metrica.impl.p356ob;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.unity3d.services.core.network.model.HttpRequest;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Wd */
/* JADX INFO: loaded from: classes4.dex */
public class C20406Wd extends AbstractC20381Vd {
    public C20406Wd(String str) {
        super(m131563a(str));
    }

    /* JADX INFO: renamed from: a */
    private static String m131563a(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        return "http".equals(uri.getScheme()) ? uri.buildUpon().scheme(HttpRequest.DEFAULT_SCHEME).build().toString() : str;
    }
}
