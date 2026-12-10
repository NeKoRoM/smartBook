package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes7.dex */
public final class uc2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f159178a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final a42 f159179b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final sc2 f159180c;

    public /* synthetic */ uc2(Context context, hj1 hj1Var) {
        this(context, hj1Var, new ad2(), new a42(context, hj1Var), new sc2());
    }

    public uc2(@NotNull Context context, @NotNull hj1 reporter, @NotNull ad2 xmlHelper, @NotNull a42 videoAdElementParser, @NotNull sc2 wrapperConfigurationParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        Intrinsics.m151744j(videoAdElementParser, "videoAdElementParser");
        Intrinsics.m151744j(wrapperConfigurationParser, "wrapperConfigurationParser");
        this.f159178a = xmlHelper;
        this.f159179b = videoAdElementParser;
        this.f159180c = wrapperConfigurationParser;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final v32 m141392a(@NotNull XmlPullParser parser, @NotNull v32.C22603a videoAdBuilder) throws XmlPullParserException, JSONException, IOException {
        Intrinsics.m151744j(parser, "parser");
        Intrinsics.m151744j(videoAdBuilder, "videoAdBuilder");
        this.f159178a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "Wrapper");
        this.f159180c.getClass();
        Intrinsics.m151744j(parser, "parser");
        videoAdBuilder.m141890a(new rc2(Boolean.parseBoolean(parser.getAttributeValue(null, "allowMultipleAds")), Boolean.parseBoolean(parser.getAttributeValue(null, "followAdditionalWrappers"))));
        while (true) {
            this.f159178a.getClass();
            if (!ad2.m133925a(parser)) {
                return videoAdBuilder.m141895a();
            }
            this.f159178a.getClass();
            if (ad2.m133926b(parser)) {
                if (Intrinsics.m151739e("VASTAdTagURI", parser.getName())) {
                    this.f159178a.getClass();
                    videoAdBuilder.m141904h(ad2.m133927c(parser));
                } else {
                    this.f159179b.m133831a(parser, videoAdBuilder);
                }
            }
        }
    }
}
