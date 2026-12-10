package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.r8 */
/* JADX INFO: loaded from: classes12.dex */
public final class C22360r8 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f157591a;

    public C22360r8(@NotNull ad2 xmlHelper) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        this.f157591a = xmlHelper;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22301q8 m140267a(@NotNull XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f157591a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "AdTagURI");
        parser.getAttributeValue(null, "templateType");
        this.f157591a.getClass();
        String uri = ad2.m133927c(parser);
        if (uri.length() <= 0) {
            return null;
        }
        Intrinsics.m151744j(uri, "uri");
        return new C22301q8(uri);
    }
}
