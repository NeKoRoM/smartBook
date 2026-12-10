package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ad2 {
    /* JADX INFO: renamed from: a */
    public static boolean m133925a(@NotNull XmlPullParser p2) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(p2, "p");
        return p2.next() != 3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m133926b(@NotNull XmlPullParser p2) throws XmlPullParserException {
        Intrinsics.m151744j(p2, "p");
        return p2.getEventType() == 2;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static String m133927c(@NotNull XmlPullParser p2) throws XmlPullParserException, IOException {
        String text;
        Intrinsics.m151744j(p2, "p");
        if (p2.next() == 4) {
            text = p2.getText();
            Intrinsics.m151743i(text, "getText(...)");
            p2.nextTag();
        } else {
            text = "";
        }
        int length = text.length() - 1;
        int i3 = 0;
        boolean z2 = false;
        while (i3 <= length) {
            boolean z3 = Intrinsics.m151746l(text.charAt(!z2 ? i3 : length), 32) <= 0;
            if (z2) {
                if (!z3) {
                    break;
                }
                length--;
            } else if (z3) {
                i3++;
            } else {
                z2 = true;
            }
        }
        return text.subSequence(i3, length + 1).toString();
    }

    /* JADX INFO: renamed from: d */
    public static void m133928d(@NotNull XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        if (parser.getEventType() != 2) {
            throw new IllegalStateException("Check failed.");
        }
        int i3 = 1;
        while (i3 != 0) {
            int next = parser.next();
            if (next == 2) {
                i3++;
            } else if (next == 3) {
                i3--;
            }
        }
    }
}
