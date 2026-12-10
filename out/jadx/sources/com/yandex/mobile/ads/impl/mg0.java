package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes11.dex */
public final class mg0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final a42 f155515a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ad2 f155516b;

    public /* synthetic */ mg0(a42 a42Var) {
        this(a42Var, new ad2());
    }

    public mg0(@NotNull a42 videoAdElementParser, @NotNull ad2 xmlHelper) {
        Intrinsics.m151744j(videoAdElementParser, "videoAdElementParser");
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        this.f155515a = videoAdElementParser;
        this.f155516b = xmlHelper;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final v32 m138873a(@NotNull XmlPullParser parser, @NotNull v32.C22603a videoAdBuilder) throws XmlPullParserException, JSONException, IOException {
        Intrinsics.m151744j(parser, "parser");
        Intrinsics.m151744j(videoAdBuilder, "videoAdBuilder");
        this.f155516b.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "InLine");
        while (true) {
            this.f155516b.getClass();
            if (!ad2.m133925a(parser)) {
                break;
            }
            this.f155516b.getClass();
            if (ad2.m133926b(parser)) {
                this.f155515a.m133831a(parser, videoAdBuilder);
            }
        }
        v32 v32VarM141895a = videoAdBuilder.m141895a();
        if (v32VarM141895a.m141878e().isEmpty()) {
            return null;
        }
        return v32VarM141895a;
    }
}
