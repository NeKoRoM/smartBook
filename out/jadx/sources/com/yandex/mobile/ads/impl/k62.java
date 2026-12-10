package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public final class k62 implements zc2<j62> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f154417a;

    public /* synthetic */ k62() {
        this(new ad2());
    }

    public k62(@NotNull ad2 xmlHelper) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        this.f154417a = xmlHelper;
    }

    @Override // com.yandex.mobile.ads.impl.zc2
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final j62 mo133890a(@NotNull XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f154417a.getClass();
        Intrinsics.m151744j(parser, "parser");
        String str = null;
        parser.require(2, null, "VideoClicks");
        ArrayList arrayList = new ArrayList();
        while (true) {
            this.f154417a.getClass();
            if (!ad2.m133925a(parser)) {
                return new j62(str, arrayList);
            }
            this.f154417a.getClass();
            if (ad2.m133926b(parser)) {
                String name = parser.getName();
                if (Intrinsics.m151739e("ClickThrough", name)) {
                    this.f154417a.getClass();
                    String strM133927c = ad2.m133927c(parser);
                    if (strM133927c.length() > 0) {
                        str = strM133927c;
                    }
                } else if (Intrinsics.m151739e("ClickTracking", name)) {
                    this.f154417a.getClass();
                    String strM133927c2 = ad2.m133927c(parser);
                    if (strM133927c2.length() > 0) {
                        arrayList.add(strM133927c2);
                    }
                } else {
                    this.f154417a.getClass();
                    ad2.m133928d(parser);
                }
            }
        }
    }
}
