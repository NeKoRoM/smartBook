package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes12.dex */
public final class ew1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f152161a;

    public ew1() {
        Intrinsics.m151744j("id", "attribute");
        Intrinsics.m151744j("Ad", "parentTag");
        this.f152161a = new ad2();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m135999a(@NotNull XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f152161a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "Ad");
        String attributeValue = parser.getAttributeValue(null, "id");
        if (attributeValue == null || attributeValue.length() == 0) {
            return null;
        }
        return attributeValue;
    }
}
