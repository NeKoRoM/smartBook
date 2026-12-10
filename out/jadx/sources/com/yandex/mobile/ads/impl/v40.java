package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.tracker.interaction.model.FalseClick;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes11.dex */
public final class v40 implements zc2<FalseClick> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f159745a;

    public v40(@NotNull ad2 xmlHelper) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        this.f159745a = xmlHelper;
    }

    @Override // com.yandex.mobile.ads.impl.zc2
    /* JADX INFO: renamed from: a */
    public final FalseClick mo133890a(XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f159745a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "FalseClick");
        C22019ls.m138648a(this.f159745a, parser, "parser", "interval", "attributeName");
        String attributeValue = parser.getAttributeValue(null, "interval");
        Long lP = attributeValue != null ? StringsKt.m157952p(attributeValue) : null;
        this.f159745a.getClass();
        String strM133927c = ad2.m133927c(parser);
        if (strM133927c.length() <= 0 || lP == null) {
            return null;
        }
        return new FalseClick(strM133927c, lP.longValue());
    }
}
