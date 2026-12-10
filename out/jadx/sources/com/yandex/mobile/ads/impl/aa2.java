package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes7.dex */
public final class aa2 implements zc2<z92> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f149859a;

    public /* synthetic */ aa2() {
        this(new ad2());
    }

    public aa2(@NotNull ad2 xmlHelper) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        this.f149859a = xmlHelper;
    }

    @Override // com.yandex.mobile.ads.impl.zc2
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final z92 mo133890a(@NotNull XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f149859a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "ViewableImpression");
        ArrayList arrayList = new ArrayList();
        while (true) {
            this.f149859a.getClass();
            if (!ad2.m133925a(parser)) {
                return new z92(arrayList);
            }
            this.f149859a.getClass();
            if (ad2.m133926b(parser)) {
                if (Intrinsics.m151739e("Viewable", parser.getName())) {
                    this.f149859a.getClass();
                    arrayList.add(ad2.m133927c(parser));
                } else {
                    this.f149859a.getClass();
                    ad2.m133928d(parser);
                }
            }
        }
    }
}
