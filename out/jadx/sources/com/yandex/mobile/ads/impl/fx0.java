package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class fx0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final aa1 f152560a;

    public fx0(@NotNull aa1 parentHtmlWebView) {
        Intrinsics.m151744j(parentHtmlWebView, "parentHtmlWebView");
        this.f152560a = parentHtmlWebView;
    }

    /* JADX INFO: renamed from: a */
    private final void m136476a(String str) {
        this.f152560a.loadUrl("javascript: " + str);
        dl0.m135500e(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m136477a() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        m136476a(C22666w0.m142272a(new Object[]{"notifyReadyEvent();"}, 1, "window.mraidbridge.%s", "format(...)"));
    }

    /* JADX INFO: renamed from: a */
    public final void m136478a(@NotNull rx0 command) {
        Intrinsics.m151744j(command, "command");
        String str = "nativeCallComplete(" + JSONObject.quote(command.m140574a()) + ")";
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        m136476a(C22666w0.m142272a(new Object[]{str}, 1, "window.mraidbridge.%s", "format(...)"));
    }

    /* JADX INFO: renamed from: a */
    public final void m136479a(@NotNull rx0 command, @NotNull String message) {
        Intrinsics.m151744j(command, "command");
        Intrinsics.m151744j(message, "message");
        String str = "notifyErrorEvent(" + JSONObject.quote(command.m140574a()) + ", " + JSONObject.quote(message) + ")";
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        m136476a(C22666w0.m142272a(new Object[]{str}, 1, "window.mraidbridge.%s", "format(...)"));
    }

    /* JADX INFO: renamed from: a */
    public final void m136480a(@NotNull dm0... events) {
        Intrinsics.m151744j(events, "events");
        if (events.length == 0) {
            return;
        }
        StringBuilder sb = new StringBuilder("fireChangeEvent({");
        int length = events.length;
        String str = "";
        int i3 = 0;
        while (i3 < length) {
            dm0 dm0Var = events[i3];
            sb.append(str);
            sb.append(dm0Var.mo134789a());
            i3++;
            str = ", ";
        }
        sb.append("})");
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        m136476a(C22666w0.m142272a(new Object[]{string}, 1, "window.mraidbridge.%s", "format(...)"));
    }

    /* JADX INFO: renamed from: b */
    public final void m136481b(@NotNull String htmlResponse) {
        Intrinsics.m151744j(htmlResponse, "htmlResponse");
        this.f152560a.m141083b(htmlResponse);
    }
}
