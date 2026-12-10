package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ms */
/* JADX INFO: loaded from: classes7.dex */
public final class C22088ms implements zc2<C21625fs> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f155685a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final cn0 f155686b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21883js f155687c;

    public /* synthetic */ C22088ms(Context context, hj1 hj1Var) {
        this(context, hj1Var, new ad2(), new cn0(), new C21883js(context, hj1Var));
    }

    public C22088ms(@NotNull Context context, @NotNull hj1 reporter, @NotNull ad2 xmlHelper, @NotNull cn0 linearCreativeParser, @NotNull C21883js creativeExtensionsParser) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        Intrinsics.m151744j(linearCreativeParser, "linearCreativeParser");
        Intrinsics.m151744j(creativeExtensionsParser, "creativeExtensionsParser");
        this.f155685a = xmlHelper;
        this.f155686b = linearCreativeParser;
        this.f155687c = creativeExtensionsParser;
    }

    @Override // com.yandex.mobile.ads.impl.zc2
    /* JADX INFO: renamed from: a */
    public final C21625fs mo133890a(XmlPullParser parser) throws XmlPullParserException, JSONException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f155685a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "Creative");
        C22019ls.m138648a(this.f155685a, parser, "parser", "id", "attributeName");
        String attributeValue = parser.getAttributeValue(null, "id");
        C21625fs.a aVar = new C21625fs.a();
        aVar.m136457b(attributeValue);
        boolean z2 = false;
        while (true) {
            this.f155685a.getClass();
            if (!ad2.m133925a(parser)) {
                break;
            }
            this.f155685a.getClass();
            if (ad2.m133926b(parser)) {
                String name = parser.getName();
                if (Intrinsics.m151739e("Linear", name)) {
                    this.f155686b.m134973a(parser, aVar);
                    z2 = true;
                } else if (Intrinsics.m151739e("CreativeExtensions", name)) {
                    aVar.m136456a(this.f155687c.m137830a(parser));
                } else {
                    this.f155685a.getClass();
                    ad2.m133928d(parser);
                }
            }
        }
        if (z2) {
            return aVar.m136454a();
        }
        return null;
    }
}
