package com.yandex.mobile.ads.impl;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class pb2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final String f156663a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final String f156664b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f156665c = 0;

    static {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        Locale locale = Locale.US;
        String str = String.format(locale, "<script type='text/javascript'> \nfunction wrapJsFunction_%1$s() { \n  window['%1$s'] = function(%3$s) { \n      return %4$s.%1$s(%2$s, %3$s); \n  } \n} \n \nwrapJsFunction_%1$s('%1$s'); \n</script> \n", Arrays.copyOf(new Object[]{"onAdRender", "document.querySelector('#rtb').offsetHeight", "testTag", "AdPerformActionsJSI"}, 4));
        Intrinsics.m151743i(str, "format(...)");
        f156663a = str;
        String str2 = String.format(locale, "<script type='text/javascript'> \nfunction wrapJsFunction_%1$s() { \n  window['%1$s'] = function() { \n      return %2$s.%1$s(); \n  } \n} \n \nwrapJsFunction_%1$s('%1$s'); \n</script> \n", Arrays.copyOf(new Object[]{"getBannerInfo", "AdPerformActionsJSI"}, 2));
        Intrinsics.m151743i(str2, "format(...)");
        f156664b = str2;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m139766a() {
        return f156664b;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m139767a(int i3) {
        return "<body style='width:" + i3 + "px;'>";
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m139768a(int i3, int i4) {
        return StringsKt.m157939f("\n\n        <style>ytag.container { width:" + i3 + "px; height:" + i4 + "px; }</style>\n\n        ");
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static String m139769b() {
        return f156663a;
    }
}
