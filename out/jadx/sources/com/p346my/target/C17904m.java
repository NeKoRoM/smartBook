package com.p346my.target;

import com.p346my.target.common.models.IAdLoadingError;

/* JADX INFO: renamed from: com.my.target.m */
/* JADX INFO: loaded from: classes7.dex */
public final class C17904m implements IAdLoadingError {

    /* JADX INFO: renamed from: c */
    public static final C17904m f128492c = new C17904m(1000);

    /* JADX INFO: renamed from: d */
    public static final C17904m f128493d = new C17904m(1002);

    /* JADX INFO: renamed from: e */
    public static final C17904m f128494e = new C17904m(1003);

    /* JADX INFO: renamed from: f */
    public static final C17904m f128495f = new C17904m(IAdLoadingError.LoadErrorType.FORBIDDEN);

    /* JADX INFO: renamed from: g */
    public static final C17904m f128496g = new C17904m(IAdLoadingError.LoadErrorType.NOT_FOUND);

    /* JADX INFO: renamed from: h */
    public static final C17904m f128497h = new C17904m(1500);

    /* JADX INFO: renamed from: i */
    public static final C17904m f128498i = new C17904m(2000);

    /* JADX INFO: renamed from: j */
    public static final C17904m f128499j = new C17904m(2001);

    /* JADX INFO: renamed from: k */
    public static final C17904m f128500k = new C17904m(2002);

    /* JADX INFO: renamed from: l */
    public static final C17904m f128501l = new C17904m(2003);

    /* JADX INFO: renamed from: m */
    public static final C17904m f128502m = new C17904m(2004);

    /* JADX INFO: renamed from: n */
    public static final C17904m f128503n = new C17904m(2005);

    /* JADX INFO: renamed from: o */
    public static final C17904m f128504o = new C17904m(3000);

    /* JADX INFO: renamed from: p */
    public static final C17904m f128505p = new C17904m(3001);

    /* JADX INFO: renamed from: q */
    public static final C17904m f128506q = new C17904m(3002);

    /* JADX INFO: renamed from: r */
    public static final C17904m f128507r = new C17904m(3003);

    /* JADX INFO: renamed from: s */
    public static final C17904m f128508s = new C17904m(3004);

    /* JADX INFO: renamed from: t */
    public static final C17904m f128509t = new C17904m(4001);

    /* JADX INFO: renamed from: u */
    public static final C17904m f128510u = new C17904m(5000);

    /* JADX INFO: renamed from: a */
    public final int f128511a;

    /* JADX INFO: renamed from: b */
    public final String f128512b;

    public C17904m(int i3) {
        this.f128511a = i3;
        this.f128512b = m117285a(i3);
    }

    public C17904m(int i3, String str) {
        this.f128511a = i3;
        this.f128512b = str;
    }

    /* JADX INFO: renamed from: a */
    public static C17904m m117284a(int i3, String str) {
        return new C17904m(i3, str);
    }

    /* JADX INFO: renamed from: a */
    public static String m117285a(int i3) {
        if (i3 == 1403) {
            return "request forbidden error";
        }
        if (i3 == 1404) {
            return "request not found error";
        }
        if (i3 == 1500) {
            return "internal error";
        }
        if (i3 == 4001) {
            return "reloading not allowed error";
        }
        if (i3 == 5000) {
            return "undefined mediation error";
        }
        if (i3 == 5001) {
            return "ad not loaded from mediation network";
        }
        switch (i3) {
            case 1000:
                return "undefined network error";
            case 1001:
                return "invalid url error";
            case 1002:
                return "hasn't network connection error";
            case 1003:
                return "request timeout error";
            default:
                switch (i3) {
                    case 2000:
                        return "undefined parse error";
                    case 2001:
                        return "empty response error";
                    case 2002:
                        return "invalid json error";
                    case 2003:
                        return "invalid xml error";
                    case 2004:
                        return "invalid ad type error";
                    case 2005:
                        return "required field missed";
                    default:
                        switch (i3) {
                            case 3000:
                                return "undefined data error";
                            case 3001:
                                return "hasn't images error";
                            case 3002:
                                return "hasn't html source error";
                            case 3003:
                                return "hasn't banners error";
                            case 3004:
                                return "invalid banner type error";
                            default:
                                return "undefined error";
                        }
                }
        }
    }

    @Override // com.p346my.target.common.models.IAdLoadingError
    public int getCode() {
        return this.f128511a;
    }

    @Override // com.p346my.target.common.models.IAdLoadingError
    public String getMessage() {
        return this.f128512b;
    }

    public String toString() {
        return "AdLoadingError{code=" + this.f128511a + ", message='" + this.f128512b + "'}";
    }
}
