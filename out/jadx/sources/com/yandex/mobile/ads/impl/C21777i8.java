package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i8 */
/* JADX INFO: loaded from: classes10.dex */
public final class C21777i8 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f153656a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22360r8 f153657b;

    public /* synthetic */ C21777i8(ad2 ad2Var) {
        this(ad2Var, new C22360r8(ad2Var));
    }

    public C21777i8(@NotNull ad2 xmlHelper, @NotNull C22360r8 adTagUriParser) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        Intrinsics.m151744j(adTagUriParser, "adTagUriParser");
        this.f153656a = xmlHelper;
        this.f153657b = adTagUriParser;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C21719h8 m137377a(@NotNull XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f153656a.getClass();
        Intrinsics.m151744j(parser, "parser");
        C21719h8 c21719h8 = null;
        parser.require(2, null, "AdSource");
        C22019ls.m138648a(this.f153656a, parser, "parser", "allowMultipleAds", "attributeName");
        String attributeValue = parser.getAttributeValue(null, "allowMultipleAds");
        if (attributeValue != null) {
            Boolean.parseBoolean(attributeValue);
        }
        C22019ls.m138648a(this.f153656a, parser, "parser", "followRedirects", "attributeName");
        String attributeValue2 = parser.getAttributeValue(null, "followRedirects");
        if (attributeValue2 != null) {
            Boolean.parseBoolean(attributeValue2);
        }
        String attributeValue3 = parser.getAttributeValue(null, "id");
        while (true) {
            this.f153656a.getClass();
            if (!ad2.m133925a(parser)) {
                return c21719h8;
            }
            this.f153656a.getClass();
            if (ad2.m133926b(parser)) {
                if (Intrinsics.m151739e("AdTagURI", parser.getName())) {
                    C22301q8 adTagUri = this.f153657b.m140267a(parser);
                    if (adTagUri != null) {
                        Intrinsics.m151744j(adTagUri, "adTagUri");
                        c21719h8 = new C21719h8(adTagUri, attributeValue3);
                    }
                } else {
                    this.f153656a.getClass();
                    ad2.m133928d(parser);
                }
            }
        }
    }
}
