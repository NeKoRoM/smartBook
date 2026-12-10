package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes11.dex */
public final class e42 {

    /* JADX INFO: renamed from: d */
    @NotNull
    private static final String f151831d = "yandex_tracking_events";

    /* JADX INFO: renamed from: e */
    @NotNull
    private static final List<String> f151832e = CollectionsKt.m151045q("ad_system", "social_ad_info", "AdTune", "yandex_ad_info", "bannerId");

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f151833a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final wr1 f151834b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final yc2<ez1> f151835c;

    public e42() {
        ad2 ad2Var = new ad2();
        this.f151833a = ad2Var;
        this.f151834b = new wr1(ad2Var);
        this.f151835c = m135692a();
    }

    /* JADX INFO: renamed from: a */
    private static yc2 m135692a() {
        return new yc2(new fz1(), "Extension", "Tracking", new ad2());
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final d42 m135693a(@NotNull XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f151833a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "Extensions");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        d42.C21451a c21451a = new d42.C21451a();
        while (true) {
            this.f151833a.getClass();
            if (!ad2.m133925a(parser)) {
                c21451a.m135228a(arrayList2);
                c21451a.m135230b(arrayList);
                return c21451a.m135229a();
            }
            this.f151833a.getClass();
            if (ad2.m133926b(parser)) {
                if (Intrinsics.m151739e("Extension", parser.getName())) {
                    String attributeValue = parser.getAttributeValue(null, "type");
                    if (f151832e.contains(attributeValue)) {
                        b40 b40VarMo133890a = this.f151834b.mo133890a(parser);
                        if (b40VarMo133890a != null) {
                            arrayList2.add(b40VarMo133890a);
                        }
                    } else if (Intrinsics.m151739e(f151831d, attributeValue)) {
                        arrayList.addAll(this.f151835c.mo133890a(parser));
                    } else {
                        this.f151833a.getClass();
                        ad2.m133928d(parser);
                    }
                } else {
                    this.f151833a.getClass();
                    ad2.m133928d(parser);
                }
            }
        }
    }
}
