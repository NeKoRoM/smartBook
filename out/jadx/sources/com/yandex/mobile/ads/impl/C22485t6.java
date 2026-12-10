package com.yandex.mobile.ads.impl;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.t6 */
/* JADX INFO: loaded from: classes5.dex */
public final class C22485t6 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final C22224p3 f158647a = new C22224p3(1, "Received unsupported ad type", "Received unsupported ad type. We are already working on this issue.", null);

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final C22224p3 f158648b = new C22224p3(5, "android.webkit.WebView database is inoperable", "android.webkit.WebViewDatabase is inoperable. Try using another device for testing.", null);

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final C22224p3 f158649c = new C22224p3(1, "Internal state wasn't completely configured", "Internal state wasn't completely configured. Please try again later.", null);

    /* JADX INFO: renamed from: d */
    @NotNull
    private static final C22224p3 f158650d = new C22224p3(1, "Incorrect data in server response", "Failed to parse server's response. We are already working on this issue.", null);

    /* JADX INFO: renamed from: e */
    @NotNull
    private static final C22224p3 f158651e = new C22224p3(5, "android.webkit.WebView creation failed", "android.webkit.WebView creation failed. Try using another device for testing.", null);

    /* JADX INFO: renamed from: f */
    @NotNull
    private static final C22224p3 f158652f = new C22224p3(1, "Invalid server response code", "Unexpected server response code. We are already working on this issue.", null);

    /* JADX INFO: renamed from: g */
    @NotNull
    private static final C22224p3 f158653g = new C22224p3(1, "Service temporarily unavailable", "Service temporarily unavailable. Please try again later.", null);

    /* JADX INFO: renamed from: h */
    @NotNull
    private static final C22224p3 f158654h = new C22224p3(1, "The loaded banner can't fit in the container.", "The loaded banner can't fit in the container.", null);

    /* JADX INFO: renamed from: i */
    @NotNull
    private static final C22224p3 f158655i = new C22224p3(1, "Banner rendering failed with timeout", "Banner rendering failed with timeout. Please try again.", null);

    /* JADX INFO: renamed from: j */
    @NotNull
    private static final C22224p3 f158656j = new C22224p3(1, "Invalid SDK state.", "Invalid SDK state.", null);

    /* JADX INFO: renamed from: k */
    @NotNull
    private static final C22224p3 f158657k = new C22224p3(4, "Ad request completed successfully, but there are no ads available.", "Ad request completed successfully, but there are no ads available.", null);

    /* JADX INFO: renamed from: l */
    @NotNull
    private static final C22224p3 f158658l;

    /* JADX INFO: renamed from: m */
    @NotNull
    private static final C22224p3 f158659m;

    /* JADX INFO: renamed from: n */
    @NotNull
    private static final C22224p3 f158660n;

    /* JADX INFO: renamed from: o */
    @NotNull
    private static final C22224p3 f158661o;

    /* JADX INFO: renamed from: p */
    @NotNull
    private static final C22224p3 f158662p;

    /* JADX INFO: renamed from: q */
    @NotNull
    private static final C22224p3 f158663q;

    /* JADX INFO: renamed from: r */
    @NotNull
    private static final C22224p3 f158664r;

    /* JADX INFO: renamed from: s */
    @NotNull
    private static final C22224p3 f158665s;

    /* JADX INFO: renamed from: t */
    @NotNull
    private static final C22224p3 f158666t;

    /* JADX INFO: renamed from: u */
    @NotNull
    private static final C22224p3 f158667u;

    /* JADX INFO: renamed from: v */
    @NotNull
    private static final C22224p3 f158668v;

    /* JADX INFO: renamed from: w */
    @NotNull
    private static final C22224p3 f158669w;

    /* JADX INFO: renamed from: x */
    @NotNull
    private static final C22224p3 f158670x;

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ int f158671y = 0;

    static {
        Intrinsics.m151744j("Ad request configured incorrectly", "errorType");
        Intrinsics.m151744j("Ad request configured incorrectly", "description");
        f158658l = new C22224p3(2, "Ad request configured incorrectly", "Ad request configured incorrectly", null);
        Intrinsics.m151744j("Invalid request parameters", "errorType");
        Intrinsics.m151744j("Invalid request parameters", "description");
        f158659m = new C22224p3(2, "Invalid request parameters", "Invalid request parameters", null);
        Intrinsics.m151744j("Invalid Ad Unit Id. AdUnitId should be not empty string", "errorType");
        Intrinsics.m151744j("Invalid AdUnitId. Please set the AdUnitId using the setAdUnitId method. AdUnitId is a unique identifier in R-M-XXXXXX-Y format, which is assigned in the Partner Interface.", "description");
        f158660n = new C22224p3(2, "Invalid Ad Unit Id. AdUnitId should be not empty string", "Invalid AdUnitId. Please set the AdUnitId using the setAdUnitId method. AdUnitId is a unique identifier in R-M-XXXXXX-Y format, which is assigned in the Partner Interface.", null);
        Intrinsics.m151744j("Invalid ad size. Please, specify AdSize excplicitly", "errorType");
        Intrinsics.m151744j("Invalid ad size. Set the ad size using the 'setAdSize' method.", "description");
        f158661o = new C22224p3(2, "Invalid ad size. Please, specify AdSize excplicitly", "Invalid ad size. Set the ad size using the 'setAdSize' method.", null);
        f158662p = new C22224p3(1, "Invalid sdk configuration. Please request another ad.", "Invalid sdk configuration. Please request another ad.", null);
        f158663q = new C22224p3(5, "Device hasn't enough free memory.", "Device has not enough free memory.", null);
        f158664r = new C22224p3(2, "Feed ad preloading has already started", "Feed ad preloading was already started. You should use preloadAd method only once", null);
        f158665s = new C22224p3(3, "Ad request failed with network error", "Ad request failed with network error. Please try again later.", null);
        f158666t = new C22224p3(3, "Ad request failed with no connection error", "Ad request failed with network error. Please try again later.", null);
        f158667u = new C22224p3(3, "Ad request failed with timeout error", "Ad request failed with network error. Please try again later.", null);
        f158668v = new C22224p3(3, "Ad request failed with auth failure", "Ad request failed with network error. Please try again later.", null);
        f158669w = new C22224p3(3, "Ad request failed with client error", "Ad request failed with network error. Please try again later.", null);
        f158670x = new C22224p3(3, "Ad request failed with parse error", "Ad request failed with network error. Please try again later.", null);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static C22224p3 m140989a() {
        return f158668v;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static C22224p3 m140990a(int i3, int i4, int i5, int i6, int i7, int i8) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String str = String.format(Locale.US, "Ad was loaded successfully, but there is not enough space to display it. Requested size: [%dx%d], Received size : [%dx%d], device screen size: [%dx%d].", Arrays.copyOf(new Object[]{Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)}, 6));
        Intrinsics.m151743i(str, "format(...)");
        return new C22224p3(1, "Ad was loaded successfully, but there is not enough space to display it", str, null);
    }

    /* JADX INFO: renamed from: a */
    private static C22224p3 m140991a(int i3, String str, String str2) {
        return new C22224p3(i3, str, str2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static C22224p3 m140992a(@Nullable String str) {
        String str2;
        String errorType;
        if (str == null || str.length() == 0) {
            str2 = "Invalid AdUnitId. Please set the AdUnitId using the setAdUnitId method. AdUnitId is a unique identifier in R-M-XXXXXX-Y format, which is assigned in the Partner Interface.";
            errorType = "Invalid Ad Unit Id. AdUnitId should be not empty string";
        } else {
            str2 = "Provided AdUnitId '%s' does not exist! Please set the AdUnitId using the setAdUnitId method. AdUnitId is a unique identifier in R-M-XXXXXX-Y format, which is assigned in the Partner Interface.";
            errorType = "Provided ad unit id doesn't exist";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String description = String.format(Locale.US, str2, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.m151743i(description, "format(...)");
        Intrinsics.m151744j(errorType, "errorType");
        Intrinsics.m151744j(description, "description");
        return new C22224p3(2, errorType, description, null);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static C22224p3 m140993a(@NotNull String errorType, @NotNull String description) {
        Intrinsics.m151744j(errorType, "errorType");
        Intrinsics.m151744j(description, "description");
        return m140991a(1, errorType, description);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static C22224p3 m140994b() {
        return f158654h;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static C22224p3 m140995c() {
        return f158669w;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static C22224p3 m140996d() {
        return f158661o;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static C22224p3 m140997e() {
        return f158660n;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static C22224p3 m140998f() {
        return f158662p;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static C22224p3 m140999g() {
        return f158656j;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public static C22224p3 m141000h() {
        return f158652f;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static C22224p3 m141001i() {
        return f158650d;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static C22224p3 m141002j() {
        return f158655i;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public static C22224p3 m141003k() {
        return f158649c;
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    public static C22224p3 m141004l() {
        return f158665s;
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public static C22224p3 m141005m() {
        return f158663q;
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public static C22224p3 m141006n() {
        return f158666t;
    }

    @NotNull
    /* JADX INFO: renamed from: o */
    public static C22224p3 m141007o() {
        return f158657k;
    }

    @NotNull
    /* JADX INFO: renamed from: p */
    public static C22224p3 m141008p() {
        return f158670x;
    }

    @NotNull
    /* JADX INFO: renamed from: q */
    public static C22224p3 m141009q() {
        return f158664r;
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public static C22224p3 m141010r() {
        return f158658l;
    }

    @NotNull
    /* JADX INFO: renamed from: s */
    public static C22224p3 m141011s() {
        return f158659m;
    }

    @NotNull
    /* JADX INFO: renamed from: t */
    public static C22224p3 m141012t() {
        return f158653g;
    }

    @NotNull
    /* JADX INFO: renamed from: u */
    public static C22224p3 m141013u() {
        return f158667u;
    }

    @NotNull
    /* JADX INFO: renamed from: v */
    public static C22224p3 m141014v() {
        return f158647a;
    }

    @NotNull
    /* JADX INFO: renamed from: w */
    public static C22224p3 m141015w() {
        return f158651e;
    }

    @NotNull
    /* JADX INFO: renamed from: x */
    public static C22224p3 m141016x() {
        return f158648b;
    }
}
