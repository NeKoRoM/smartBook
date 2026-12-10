package com.yandex.mobile.ads.impl;

import com.monetization.ads.video.models.p345ad.JavaScriptResource;
import java.io.IOException;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes10.dex */
public final class j32 implements zc2<f32> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f154062a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final zl0 f154063b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final i32 f154064c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final gz1 f154065d;

    public /* synthetic */ j32() {
        this(new ad2(), new zl0(), new i32(), new gz1());
    }

    public j32(@NotNull ad2 xmlHelper, @NotNull zl0 javaScriptResourceParser, @NotNull i32 verificationParametersParser, @NotNull gz1 trackingEventsParser) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        Intrinsics.m151744j(javaScriptResourceParser, "javaScriptResourceParser");
        Intrinsics.m151744j(verificationParametersParser, "verificationParametersParser");
        Intrinsics.m151744j(trackingEventsParser, "trackingEventsParser");
        this.f154062a = xmlHelper;
        this.f154063b = javaScriptResourceParser;
        this.f154064c = verificationParametersParser;
        this.f154065d = trackingEventsParser;
    }

    @Override // com.yandex.mobile.ads.impl.zc2
    /* JADX INFO: renamed from: a */
    public final f32 mo133890a(XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f154062a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "Verification");
        C22019ls.m138648a(this.f154062a, parser, "parser", "vendor", "attributeName");
        String attributeValue = parser.getAttributeValue(null, "vendor");
        HashMap map = new HashMap();
        JavaScriptResource javaScriptResourceM143593a = null;
        String strM137214a = null;
        while (true) {
            this.f154062a.getClass();
            if (!ad2.m133925a(parser)) {
                break;
            }
            this.f154062a.getClass();
            if (ad2.m133926b(parser)) {
                String name = parser.getName();
                if (Intrinsics.m151739e("JavaScriptResource", name)) {
                    javaScriptResourceM143593a = this.f154063b.m143593a(parser);
                } else if (Intrinsics.m151739e("VerificationParameters", name)) {
                    strM137214a = this.f154064c.m137214a(parser);
                } else if (Intrinsics.m151739e("TrackingEvents", name)) {
                    map = this.f154065d.m136859a(parser);
                } else {
                    this.f154062a.getClass();
                    ad2.m133928d(parser);
                }
            }
        }
        if (attributeValue == null || attributeValue.length() == 0) {
            return null;
        }
        return new f32(attributeValue, javaScriptResourceM143593a, strM137214a, map);
    }
}
