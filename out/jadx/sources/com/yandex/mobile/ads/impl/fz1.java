package com.yandex.mobile.ads.impl;

import androidx.core.app.NotificationCompat;
import com.monetization.ads.video.parser.offset.C17690a;
import com.monetization.ads.video.parser.offset.VastTimeOffset;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes7.dex */
public final class fz1 implements zc2<ez1> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f152580a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C17690a f152581b;

    public /* synthetic */ fz1() {
        ad2 ad2Var = new ad2();
        xx1[] xx1VarArrValues = xx1.values();
        this(ad2Var, new C17690a(new HashSet(CollectionsKt.m151045q(Arrays.copyOf(xx1VarArrValues, xx1VarArrValues.length)))));
    }

    public fz1(@NotNull ad2 xmlHelper, @NotNull C17690a timeOffsetParser) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        Intrinsics.m151744j(timeOffsetParser, "timeOffsetParser");
        this.f152580a = xmlHelper;
        this.f152581b = timeOffsetParser;
    }

    @Override // com.yandex.mobile.ads.impl.zc2
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ez1 mo133890a(@NotNull XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f152580a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "Tracking");
        String attributeValue = parser.getAttributeValue(null, NotificationCompat.CATEGORY_EVENT);
        String attributeValue2 = parser.getAttributeValue(null, "offset");
        this.f152580a.getClass();
        String strM133927c = ad2.m133927c(parser);
        if (strM133927c == null) {
            strM133927c = "";
        }
        if (attributeValue == null || attributeValue.length() == 0 || strM133927c.length() <= 0) {
            return null;
        }
        VastTimeOffset vastTimeOffsetM116389a = attributeValue2 != null ? this.f152581b.m116389a(attributeValue2) : null;
        Intrinsics.m151741g(attributeValue);
        return new ez1(attributeValue, strM133927c, vastTimeOffsetM116389a);
    }
}
