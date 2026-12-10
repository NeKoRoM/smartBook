package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public final class h10 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f153057a;

    public /* synthetic */ h10() {
        this(new ad2());
    }

    public h10(@NotNull ad2 xmlHelper) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        this.f153057a = xmlHelper;
    }

    /* JADX INFO: renamed from: a */
    public final int m136872a(@NotNull XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f153057a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "Duration");
        this.f153057a.getClass();
        Long lM135704a = e62.m135704a(ad2.m133927c(parser));
        if (lM135704a != null) {
            return (int) lM135704a.longValue();
        }
        return 0;
    }
}
