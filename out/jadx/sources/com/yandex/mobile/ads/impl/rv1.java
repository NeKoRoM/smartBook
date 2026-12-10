package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class rv1 {

    /* JADX INFO: renamed from: a */
    @JvmField
    @NotNull
    public final fg1 f158015a;

    /* JADX INFO: renamed from: b */
    @JvmField
    public final int f158016b;

    /* JADX INFO: renamed from: c */
    @JvmField
    @NotNull
    public final String f158017c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rv1$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C22409a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public static rv1 m140511a(@NotNull String statusLine) throws IOException {
            fg1 fg1Var;
            int i3;
            String strSubstring;
            Intrinsics.m151744j(statusLine, "statusLine");
            if (StringsKt.m157971R(statusLine, "HTTP/1.", false, 2, null)) {
                i3 = 9;
                if (statusLine.length() < 9 || statusLine.charAt(8) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + statusLine);
                }
                int iCharAt = statusLine.charAt(7) - '0';
                if (iCharAt == 0) {
                    fg1Var = fg1.f152391d;
                } else {
                    if (iCharAt != 1) {
                        throw new ProtocolException("Unexpected status line: " + statusLine);
                    }
                    fg1Var = fg1.f152392e;
                }
            } else {
                if (!StringsKt.m157971R(statusLine, "ICY ", false, 2, null)) {
                    throw new ProtocolException("Unexpected status line: " + statusLine);
                }
                fg1Var = fg1.f152391d;
                i3 = 4;
            }
            int i4 = i3 + 3;
            if (statusLine.length() < i4) {
                throw new ProtocolException("Unexpected status line: " + statusLine);
            }
            try {
                String strSubstring2 = statusLine.substring(i3, i4);
                Intrinsics.m151743i(strSubstring2, "substring(...)");
                int i5 = Integer.parseInt(strSubstring2);
                if (statusLine.length() <= i4) {
                    strSubstring = "";
                } else {
                    if (statusLine.charAt(i4) != ' ') {
                        throw new ProtocolException("Unexpected status line: " + statusLine);
                    }
                    strSubstring = statusLine.substring(i3 + 4);
                    Intrinsics.m151743i(strSubstring, "substring(...)");
                }
                return new rv1(fg1Var, i5, strSubstring);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + statusLine);
            }
        }
    }

    public rv1(@NotNull fg1 protocol, int i3, @NotNull String message) {
        Intrinsics.m151744j(protocol, "protocol");
        Intrinsics.m151744j(message, "message");
        this.f158015a = protocol;
        this.f158016b = i3;
        this.f158017c = message;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f158015a == fg1.f152391d) {
            sb.append("HTTP/1.0");
        } else {
            sb.append("HTTP/1.1");
        }
        sb.append(' ');
        sb.append(this.f158016b);
        sb.append(' ');
        sb.append(this.f158017c);
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }
}
