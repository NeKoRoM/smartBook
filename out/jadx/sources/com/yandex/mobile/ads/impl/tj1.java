package com.yandex.mobile.ads.impl;

import com.json.C13293am;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class tj1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final nw0 f158815a;

    static {
        int i3 = nw0.f156046d;
        f158815a = nw0.C22149a.m139259a();
    }

    /* JADX INFO: renamed from: a */
    public static void m141116a(long j3, @NotNull kj1 request, @Nullable d71 d71Var) {
        String strW;
        String str;
        String str2;
        byte[] bArr;
        Intrinsics.m151744j(request, "request");
        byte[] bArrMo138247b = request.mo138247b();
        String strW2 = "UNKNOWN_CONTENT";
        if (bArrMo138247b != null) {
            try {
                strW = StringsKt.m157977w(bArrMo138247b);
            } catch (Exception unused) {
                strW = "UNKNOWN_CONTENT";
            }
        } else {
            strW = null;
        }
        if (d71Var == null || (bArr = d71Var.f151317b) == null) {
            str = null;
        } else {
            if (request instanceof if0) {
                strW2 = "IMAGE_CONTENT";
            } else {
                try {
                    strW2 = StringsKt.m157977w(bArr);
                } catch (Exception unused2) {
                }
            }
            str = strW2;
        }
        nw0 nw0Var = f158815a;
        int iM138251f = request.m138251f();
        if (iM138251f == 0) {
            str2 = C13293am.f99294a;
        } else if (iM138251f == 1) {
            str2 = C13293am.f99295b;
        } else if (iM138251f == 2) {
            str2 = "PUT";
        } else if (iM138251f == 3) {
            str2 = "DELETE";
        } else if (iM138251f == 4) {
            str2 = "HEAD";
        } else if (iM138251f == 5) {
            str2 = "OPTIONS";
        } else if (iM138251f == 6) {
            str2 = "TRACE";
        } else {
            str2 = iM138251f == 7 ? "PATCH" : "UNKNOWN";
        }
        String str3 = str2;
        String strMo138256l = request.mo138256l();
        Intrinsics.m151743i(strMo138256l, "getUrl(...)");
        nw0Var.m139256a(j3, str3, strMo138256l, request.mo135231e(), strW, d71Var != null ? Integer.valueOf(d71Var.f151316a) : null, d71Var != null ? d71Var.f151318c : null, str);
    }
}
