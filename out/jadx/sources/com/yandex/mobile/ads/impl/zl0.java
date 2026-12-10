package com.yandex.mobile.ads.impl;

import com.monetization.ads.video.models.p345ad.JavaScriptResource;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes10.dex */
public final class zl0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f161955a;

    public /* synthetic */ zl0() {
        this(new ad2());
    }

    public zl0(@NotNull ad2 xmlHelper) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        this.f161955a = xmlHelper;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final JavaScriptResource m143593a(@NotNull XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f161955a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "JavaScriptResource");
        C22019ls.m138648a(this.f161955a, parser, "parser", "apiFramework", "attributeName");
        String attributeValue = parser.getAttributeValue(null, "apiFramework");
        C22019ls.m138648a(this.f161955a, parser, "parser", "browserOptional", "attributeName");
        String attributeValue2 = parser.getAttributeValue(null, "browserOptional");
        Boolean boolValueOf = attributeValue2 != null ? Boolean.valueOf(Boolean.parseBoolean(attributeValue2)) : null;
        this.f161955a.getClass();
        String strM133927c = ad2.m133927c(parser);
        if (attributeValue == null || attributeValue.length() == 0 || boolValueOf == null || strM133927c.length() <= 0) {
            return null;
        }
        return new JavaScriptResource(attributeValue, strM133927c, boolValueOf.booleanValue());
    }
}
