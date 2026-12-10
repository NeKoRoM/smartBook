package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public final class r42 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f157560a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final mg0 f157561b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final uc2 f157562c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final sq1 f157563d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ew1 f157564e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final Context f157565f;

    public /* synthetic */ r42(Context context, hj1 hj1Var) {
        this(context, hj1Var, new ad2(), new mg0(new a42(context, hj1Var)), new uc2(context, hj1Var), new sq1(), new ew1());
    }

    public r42(@NotNull Context context, @NotNull hj1 reporter, @NotNull ad2 xmlHelper, @NotNull mg0 inlineParser, @NotNull uc2 wrapperParser, @NotNull sq1 sequenceParser, @NotNull ew1 idXmlAttributeParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        Intrinsics.m151744j(inlineParser, "inlineParser");
        Intrinsics.m151744j(wrapperParser, "wrapperParser");
        Intrinsics.m151744j(sequenceParser, "sequenceParser");
        Intrinsics.m151744j(idXmlAttributeParser, "idXmlAttributeParser");
        this.f157560a = xmlHelper;
        this.f157561b = inlineParser;
        this.f157562c = wrapperParser;
        this.f157563d = sequenceParser;
        this.f157564e = idXmlAttributeParser;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f157565f = applicationContext;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final v32 m140245a(@NotNull XmlPullParser parser) throws XmlPullParserException, JSONException, IOException {
        Intrinsics.m151744j(parser, "parser");
        String strM135999a = this.f157564e.m135999a(parser);
        Integer numM140814a = this.f157563d.m140814a(parser);
        this.f157560a.getClass();
        Intrinsics.m151744j(parser, "parser");
        v32 v32VarM138873a = null;
        parser.require(2, null, "Ad");
        while (true) {
            this.f157560a.getClass();
            if (!ad2.m133925a(parser)) {
                return v32VarM138873a;
            }
            this.f157560a.getClass();
            if (ad2.m133926b(parser)) {
                String name = parser.getName();
                if (Intrinsics.m151739e("InLine", name)) {
                    v32.C22603a c22603a = new v32.C22603a(this.f157565f, false);
                    c22603a.m141902f(strM135999a);
                    c22603a.m141896a(numM140814a);
                    v32VarM138873a = this.f157561b.m138873a(parser, c22603a);
                } else if (Intrinsics.m151739e("Wrapper", name)) {
                    v32.C22603a c22603a2 = new v32.C22603a(this.f157565f, true);
                    c22603a2.m141902f(strM135999a);
                    c22603a2.m141896a(numM140814a);
                    v32VarM138873a = this.f157562c.m141392a(parser, c22603a2);
                } else {
                    this.f157560a.getClass();
                    ad2.m133928d(parser);
                }
            }
        }
    }
}
