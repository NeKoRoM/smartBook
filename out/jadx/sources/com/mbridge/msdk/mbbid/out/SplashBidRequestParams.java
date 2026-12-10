package com.mbridge.msdk.mbbid.out;

import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16485ab;

/* JADX INFO: loaded from: classes3.dex */
public class SplashBidRequestParams extends BannerBidRequestParams {

    /* JADX INFO: renamed from: b */
    private static int f124016b = 1;

    /* JADX INFO: renamed from: c */
    private static int f124017c;

    /* JADX INFO: renamed from: d */
    private static int f124018d;

    /* JADX INFO: renamed from: a */
    private boolean f124019a;

    public SplashBidRequestParams(String str, String str2) {
        this(str, str2, "");
    }

    public SplashBidRequestParams(String str, String str2, String str3) {
        this(str, str2, str3, false, f124016b, f124018d, f124017c);
    }

    public SplashBidRequestParams(String str, String str2, String str3, boolean z2, int i3, int i4, int i5) {
        super(str, str2, str3, 0, 0);
        this.f124019a = false;
        f124016b = i3;
        int iM112908j = C16485ab.m112908j(C16315c.m112030m().m111984c());
        int iM112904h = C16485ab.m112904h(C16315c.m112030m().m111984c());
        int i6 = f124016b;
        if (i6 == 1) {
            if (iM112904h > i5 * 4) {
                setHeight(iM112904h - i5);
                setWidth(iM112908j);
            } else {
                setHeight(0);
                setWidth(0);
            }
        } else if (i6 == 2) {
            if (iM112908j > i4 * 4) {
                setWidth(iM112908j - i4);
                setHeight(iM112904h);
            } else {
                setHeight(0);
                setWidth(0);
            }
        }
        this.f124019a = z2;
    }

    public SplashBidRequestParams(String str, String str2, boolean z2, int i3, int i4, int i5) {
        this(str, str2, "", z2, i3, i5, i4);
    }

    /* JADX INFO: renamed from: a */
    protected final boolean m113437a() {
        return this.f124019a;
    }

    public int getOrientation() {
        return f124016b;
    }
}
