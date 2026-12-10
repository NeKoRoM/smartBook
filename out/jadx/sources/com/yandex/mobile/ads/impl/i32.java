package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class i32 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f153454a;

    public /* synthetic */ i32() {
        this(new ad2());
    }

    public i32(@NotNull ad2 xmlHelper) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        this.f153454a = xmlHelper;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m137214a(@NotNull XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f153454a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "VerificationParameters");
        this.f153454a.getClass();
        String strM133927c = ad2.m133927c(parser);
        if (strM133927c.length() == 0) {
            return null;
        }
        return strM133927c;
    }
}
