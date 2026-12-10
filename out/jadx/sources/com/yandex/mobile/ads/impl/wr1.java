package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes11.dex */
public final class wr1 implements zc2<b40> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f160625a;

    public wr1(@NotNull ad2 xmlHelper) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        this.f160625a = xmlHelper;
    }

    @Override // com.yandex.mobile.ads.impl.zc2
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final b40 mo133890a(@NotNull XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f160625a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "Extension");
        String type = parser.getAttributeValue(null, "type");
        this.f160625a.getClass();
        String value = ad2.m133927c(parser);
        if (value == null) {
            value = "";
        }
        if (type == null || type.length() == 0 || value.length() <= 0) {
            return null;
        }
        Intrinsics.m151741g(type);
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(value, "value");
        return new b40(type, value);
    }
}
