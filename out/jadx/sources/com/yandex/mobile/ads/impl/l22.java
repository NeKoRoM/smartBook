package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes7.dex */
public final class l22 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f154871a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final r42 f154872b;

    public /* synthetic */ l22(Context context, hj1 hj1Var) {
        this(context, hj1Var, new ad2(), new r42(context, hj1Var));
    }

    public l22(@NotNull Context context, @NotNull hj1 reporter, @NotNull ad2 xmlHelper, @NotNull r42 videoAdParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        Intrinsics.m151744j(videoAdParser, "videoAdParser");
        this.f154871a = xmlHelper;
        this.f154872b = videoAdParser;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final h22 m138370a(@NotNull XmlPullParser parser) throws XmlPullParserException, JSONException, IOException {
        Intrinsics.m151744j(parser, "parser");
        C22019ls.m138648a(this.f154871a, parser, "parser", "version", "attributeName");
        String attributeValue = parser.getAttributeValue(null, "version");
        ArrayList arrayList = new ArrayList();
        while (true) {
            this.f154871a.getClass();
            if (!ad2.m133925a(parser)) {
                break;
            }
            this.f154871a.getClass();
            if (ad2.m133926b(parser)) {
                if (Intrinsics.m151739e("Ad", parser.getName())) {
                    v32 v32VarM140245a = this.f154872b.m140245a(parser);
                    if (v32VarM140245a != null) {
                        arrayList.add(v32VarM140245a);
                    }
                } else {
                    this.f154871a.getClass();
                    ad2.m133928d(parser);
                }
            }
        }
        if (attributeValue == null || attributeValue.length() == 0) {
            return null;
        }
        return new h22(attributeValue, arrayList);
    }
}
