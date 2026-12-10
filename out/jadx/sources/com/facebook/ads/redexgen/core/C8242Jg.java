package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jg */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8242Jg {
    public final AdErrorType A00;
    public final String A01;

    public C8242Jg(int i3, String str) {
        this(AdErrorType.adErrorTypeFromCode(i3), str);
    }

    public C8242Jg(AdErrorType adErrorType, String str) {
        str = TextUtils.isEmpty(str) ? adErrorType.getDefaultErrorMessage() : str;
        this.A00 = adErrorType;
        this.A01 = str;
    }

    public static C8242Jg A00(AdErrorType adErrorType) {
        return new C8242Jg(adErrorType, (String) null);
    }

    public static C8242Jg A01(AdErrorType adErrorType, String str) {
        return new C8242Jg(adErrorType, str);
    }

    public static C8242Jg A02(C8243Jh c8243Jh) {
        return new C8242Jg(c8243Jh.A00(), c8243Jh.A01());
    }

    public final AdErrorType A03() {
        return this.A00;
    }

    public final String A04() {
        return this.A01;
    }
}
