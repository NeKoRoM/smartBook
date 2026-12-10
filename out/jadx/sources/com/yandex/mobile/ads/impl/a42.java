package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes7.dex */
public final class a42 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f149792a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final yc2<C21625fs> f149793b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final yc2<f32> f149794c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final aa2 f149795d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final e42 f149796e;

    public /* synthetic */ a42(Context context, hj1 hj1Var) {
        this(context, hj1Var, new ad2(), new yc2(new C22088ms(context, hj1Var), "Creatives", "Creative"), new yc2(new j32(), "AdVerifications", "Verification"), new aa2(), new e42());
    }

    public a42(@NotNull Context context, @NotNull hj1 reporter, @NotNull ad2 xmlHelper, @NotNull yc2<C21625fs> creativeArrayParser, @NotNull yc2<f32> verificationArrayParser, @NotNull aa2 viewableImpressionParser, @NotNull e42 videoAdExtensionsParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        Intrinsics.m151744j(creativeArrayParser, "creativeArrayParser");
        Intrinsics.m151744j(verificationArrayParser, "verificationArrayParser");
        Intrinsics.m151744j(viewableImpressionParser, "viewableImpressionParser");
        Intrinsics.m151744j(videoAdExtensionsParser, "videoAdExtensionsParser");
        this.f149792a = xmlHelper;
        this.f149793b = creativeArrayParser;
        this.f149794c = verificationArrayParser;
        this.f149795d = viewableImpressionParser;
        this.f149796e = videoAdExtensionsParser;
    }

    /* JADX INFO: renamed from: a */
    public final void m133831a(@NotNull XmlPullParser parser, @NotNull v32.C22603a videoAdBuilder) throws XmlPullParserException, JSONException, IOException {
        Intrinsics.m151744j(parser, "parser");
        Intrinsics.m151744j(videoAdBuilder, "videoAdBuilder");
        String name = parser.getName();
        if (Intrinsics.m151739e("Impression", name)) {
            this.f149792a.getClass();
            videoAdBuilder.m141898b(ad2.m133927c(parser));
            return;
        }
        if (Intrinsics.m151739e("ViewableImpression", name)) {
            videoAdBuilder.m141891a(this.f149795d.mo133890a(parser));
            return;
        }
        if (Intrinsics.m151739e("Error", name)) {
            this.f149792a.getClass();
            videoAdBuilder.m141897a(ad2.m133927c(parser));
            return;
        }
        if (Intrinsics.m151739e("Survey", name)) {
            this.f149792a.getClass();
            videoAdBuilder.m141903g(ad2.m133927c(parser));
            return;
        }
        if (Intrinsics.m151739e("Description", name)) {
            this.f149792a.getClass();
            videoAdBuilder.m141901e(ad2.m133927c(parser));
            return;
        }
        if (Intrinsics.m151739e("AdTitle", name)) {
            this.f149792a.getClass();
            videoAdBuilder.m141900d(ad2.m133927c(parser));
            return;
        }
        if (Intrinsics.m151739e("AdSystem", name)) {
            this.f149792a.getClass();
            videoAdBuilder.m141899c(ad2.m133927c(parser));
            return;
        }
        if (Intrinsics.m151739e("Creatives", name)) {
            videoAdBuilder.m141892a(this.f149793b.mo133890a(parser));
            return;
        }
        if (Intrinsics.m151739e("AdVerifications", name)) {
            videoAdBuilder.m141893a((List) this.f149794c.mo133890a(parser));
        } else if (Intrinsics.m151739e("Extensions", name)) {
            videoAdBuilder.m141889a(this.f149796e.m135693a(parser));
        } else {
            this.f149792a.getClass();
            ad2.m133928d(parser);
        }
    }
}
