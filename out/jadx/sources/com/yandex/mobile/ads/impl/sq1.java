package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes11.dex */
public final class sq1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f158431a;

    public /* synthetic */ sq1() {
        this(new ad2());
    }

    public sq1(@NotNull ad2 xmlHelper) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        this.f158431a = xmlHelper;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Integer m140814a(@NotNull XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f158431a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "Ad");
        Integer numM135707b = e62.m135707b(parser.getAttributeValue(null, "sequence"));
        if (numM135707b == null || numM135707b.intValue() >= 0) {
            return numM135707b;
        }
        return null;
    }
}
