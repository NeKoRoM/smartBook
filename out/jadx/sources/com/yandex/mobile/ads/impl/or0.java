package com.yandex.mobile.ads.impl;

import com.json.C13517gi;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes11.dex */
public final class or0 implements zc2<mr0> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f156444a;

    public /* synthetic */ or0() {
        this(new ad2());
    }

    public or0(@NotNull ad2 xmlHelper) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        this.f156444a = xmlHelper;
    }

    @Override // com.yandex.mobile.ads.impl.zc2
    /* JADX INFO: renamed from: a */
    public final mr0 mo133890a(XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f156444a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "MediaFile");
        C22019ls.m138648a(this.f156444a, parser, "parser", C13517gi.f100375h, "attributeName");
        String attributeValue = parser.getAttributeValue(null, C13517gi.f100375h);
        C22019ls.m138648a(this.f156444a, parser, "parser", "type", "attributeName");
        String attributeValue2 = parser.getAttributeValue(null, "type");
        C22019ls.m138648a(this.f156444a, parser, "parser", "height", "attributeName");
        String attributeValue3 = parser.getAttributeValue(null, "height");
        C22019ls.m138648a(this.f156444a, parser, "parser", "width", "attributeName");
        String attributeValue4 = parser.getAttributeValue(null, "width");
        C22019ls.m138648a(this.f156444a, parser, "parser", "bitrate", "attributeName");
        String attributeValue5 = parser.getAttributeValue(null, "bitrate");
        C22019ls.m138648a(this.f156444a, parser, "parser", "apiFramework", "attributeName");
        String attributeValue6 = parser.getAttributeValue(null, "apiFramework");
        C22019ls.m138648a(this.f156444a, parser, "parser", "id", "attributeName");
        String attributeValue7 = parser.getAttributeValue(null, "id");
        C22019ls.m138648a(this.f156444a, parser, "parser", "codec", "attributeName");
        String attributeValue8 = parser.getAttributeValue(null, "codec");
        C22019ls.m138648a(this.f156444a, parser, "parser", "vmaf", "attributeName");
        String attributeValue9 = parser.getAttributeValue(null, "vmaf");
        this.f156444a.getClass();
        return new mr0.C22086a(ad2.m133927c(parser)).m138956f(attributeValue7).m138954d(attributeValue).m138955e(attributeValue3).m138959i(attributeValue4).m138952b(attributeValue5).m138950a(attributeValue6).m138957g(attributeValue2).m138953c(attributeValue8).m138958h(attributeValue9).m138951a();
    }
}
