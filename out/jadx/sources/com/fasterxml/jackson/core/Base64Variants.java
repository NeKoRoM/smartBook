package com.fasterxml.jackson.core;

import com.json.C13832nb;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes10.dex */
public final class Base64Variants {

    /* JADX INFO: renamed from: a */
    public static final Base64Variant f69368a;

    /* JADX INFO: renamed from: b */
    public static final Base64Variant f69369b;

    /* JADX INFO: renamed from: c */
    public static final Base64Variant f69370c;

    /* JADX INFO: renamed from: d */
    public static final Base64Variant f69371d;

    static {
        Base64Variant base64Variant = new Base64Variant("MIME", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", true, C13832nb.f102278T, 76);
        f69368a = base64Variant;
        f69369b = new Base64Variant(base64Variant, "MIME-NO-LINEFEEDS", Integer.MAX_VALUE);
        f69370c = new Base64Variant(base64Variant, "PEM", true, C13832nb.f102278T, 64);
        StringBuilder sb = new StringBuilder("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        sb.setCharAt(sb.indexOf("+"), '-');
        sb.setCharAt(sb.indexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH), '_');
        f69371d = new Base64Variant("MODIFIED-FOR-URL", sb.toString(), false, (char) 0, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: a */
    public static Base64Variant m61865a() {
        return f69369b;
    }
}
