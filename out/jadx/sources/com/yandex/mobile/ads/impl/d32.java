package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.util.Xml;
import java.io.IOException;
import java.io.StringReader;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public final class d32 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f151285a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final l22 f151286b;

    public /* synthetic */ d32(Context context, hj1 hj1Var) {
        this(context, hj1Var, new ad2(), new l22(context, hj1Var));
    }

    @JvmOverloads
    public d32(@NotNull Context context, @NotNull hj1 reporter, @NotNull ad2 xmlHelper, @NotNull l22 vastAdsParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        Intrinsics.m151744j(vastAdsParser, "vastAdsParser");
        this.f151285a = xmlHelper;
        this.f151286b = vastAdsParser;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final h22 m135220a(@NotNull String data) throws XmlPullParserException, JSONException, IOException {
        Intrinsics.m151744j(data, "data");
        XmlPullParser parser = Xml.newPullParser();
        parser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
        parser.setInput(new StringReader(data));
        Intrinsics.m151741g(parser);
        parser.nextTag();
        this.f151285a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "VAST");
        return this.f151286b.m138370a(parser);
    }
}
