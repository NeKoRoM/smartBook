package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.tracker.interaction.model.FalseClick;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.js */
/* JADX INFO: loaded from: classes11.dex */
public final class C21883js {

    /* JADX INFO: renamed from: e */
    @NotNull
    private static final String f154272e = "yandex_tracking_events";

    /* JADX INFO: renamed from: f */
    @NotNull
    private static final String f154273f = "yandex_linear_creative_info";

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f154274a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final bn0 f154275b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21749hs<FalseClick> f154276c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final yc2<ez1> f154277d;

    public /* synthetic */ C21883js(Context context, hj1 hj1Var) {
        this(context, hj1Var, new ad2(), new bn0(hj1Var, new C21670gf(context, hj1Var, (gn0) null, 12)));
    }

    public C21883js(@NotNull Context context, @NotNull hj1 reporter, @NotNull ad2 xmlHelper, @NotNull bn0 linearCreativeInfoParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        Intrinsics.m151744j(linearCreativeInfoParser, "linearCreativeInfoParser");
        this.f154274a = xmlHelper;
        this.f154275b = linearCreativeInfoParser;
        this.f154276c = m137828a();
        this.f154277d = m137829b();
    }

    /* JADX INFO: renamed from: a */
    private static C21749hs m137828a() {
        return new C21749hs(new v40(new ad2()), new ad2());
    }

    /* JADX INFO: renamed from: b */
    private static yc2 m137829b() {
        return new yc2(new fz1(), "CreativeExtension", "Tracking", new ad2());
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21813is m137830a(@NotNull XmlPullParser parser) throws XmlPullParserException, JSONException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f154274a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "CreativeExtensions");
        C21813is.a aVar = new C21813is.a();
        while (true) {
            this.f154274a.getClass();
            if (!ad2.m133925a(parser)) {
                return aVar.m137587a();
            }
            this.f154274a.getClass();
            if (ad2.m133926b(parser)) {
                if (Intrinsics.m151739e("CreativeExtension", parser.getName())) {
                    String attributeValue = parser.getAttributeValue(null, "type");
                    if (Intrinsics.m151739e("false_click", attributeValue)) {
                        aVar.m137588a(this.f154276c.mo133890a(parser));
                    } else if (Intrinsics.m151739e(f154272e, attributeValue)) {
                        aVar.m137590a(this.f154277d.mo133890a(parser));
                    } else if (Intrinsics.m151739e(f154273f, attributeValue)) {
                        aVar.m137589a(this.f154275b.m134538a(parser));
                    } else {
                        this.f154274a.getClass();
                        ad2.m133928d(parser);
                    }
                } else {
                    this.f154274a.getClass();
                    ad2.m133928d(parser);
                }
            }
        }
    }
}
