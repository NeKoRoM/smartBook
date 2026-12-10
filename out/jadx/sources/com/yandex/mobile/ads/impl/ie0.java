package com.yandex.mobile.ads.impl;

import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public final class ie0 implements zc2<he0> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f153738a;

    public /* synthetic */ ie0() {
        this(new ad2());
    }

    public ie0(@NotNull ad2 xmlHelper) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        this.f153738a = xmlHelper;
    }

    @Override // com.yandex.mobile.ads.impl.zc2
    /* JADX INFO: renamed from: a */
    public final he0 mo133890a(XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f153738a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "Icon");
        he0.C21728a c21728a = new he0.C21728a();
        C22019ls.m138648a(this.f153738a, parser, "parser", "program", "attributeName");
        String attributeValue = parser.getAttributeValue(null, "program");
        C22019ls.m138648a(this.f153738a, parser, "parser", "height", "attributeName");
        String attributeValue2 = parser.getAttributeValue(null, "height");
        C22019ls.m138648a(this.f153738a, parser, "parser", "width", "attributeName");
        String attributeValue3 = parser.getAttributeValue(null, "width");
        C22019ls.m138648a(this.f153738a, parser, "parser", "xPosition", "attributeName");
        String attributeValue4 = parser.getAttributeValue(null, "xPosition");
        C22019ls.m138648a(this.f153738a, parser, "parser", "yPosition", "attributeName");
        String attributeValue5 = parser.getAttributeValue(null, "yPosition");
        C22019ls.m138648a(this.f153738a, parser, "parser", "apiFramework", "attributeName");
        String attributeValue6 = parser.getAttributeValue(null, "apiFramework");
        C22019ls.m138648a(this.f153738a, parser, "parser", "offset", "attributeName");
        String attributeValue7 = parser.getAttributeValue(null, "offset");
        C22019ls.m138648a(this.f153738a, parser, "parser", IronSourceConstants.EVENTS_DURATION, "attributeName");
        String attributeValue8 = parser.getAttributeValue(null, IronSourceConstants.EVENTS_DURATION);
        while (true) {
            this.f153738a.getClass();
            if (!ad2.m133925a(parser)) {
                return c21728a.m136978f(attributeValue).m136975c(attributeValue2).m136982j(attributeValue3).m136976d(attributeValue4).m136981i(attributeValue5).m136972a(attributeValue6).m136977e(attributeValue7).m136974b(attributeValue8).m136973a();
            }
            this.f153738a.getClass();
            if (ad2.m133926b(parser)) {
                String name = parser.getName();
                he0.EnumC21730c.f153183c.getClass();
                he0.EnumC21730c[] enumC21730cArrValues = he0.EnumC21730c.values();
                int length = enumC21730cArrValues.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        this.f153738a.getClass();
                        ad2.m133928d(parser);
                        break;
                    }
                    if (Intrinsics.m151739e(enumC21730cArrValues[i3].m136984a(), name)) {
                        this.f153738a.getClass();
                        c21728a.m136979g(name).m136980h(ad2.m133927c(parser));
                        break;
                    }
                    i3++;
                }
            }
        }
    }
}
