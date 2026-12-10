package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes5.dex */
public final class yc2<T> implements zc2<List<? extends T>> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zc2<T> f161393a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f161394b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final String f161395c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ad2 f161396d;

    public /* synthetic */ yc2(zc2 zc2Var, String str, String str2) {
        this(zc2Var, str, str2, new ad2());
    }

    @JvmOverloads
    public yc2(@NotNull zc2<T> xmlElementParser, @NotNull String elementsArrayTag, @NotNull String elementTag, @NotNull ad2 xmlHelper) {
        Intrinsics.m151744j(xmlElementParser, "xmlElementParser");
        Intrinsics.m151744j(elementsArrayTag, "elementsArrayTag");
        Intrinsics.m151744j(elementTag, "elementTag");
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        this.f161393a = xmlElementParser;
        this.f161394b = elementsArrayTag;
        this.f161395c = elementTag;
        this.f161396d = xmlHelper;
    }

    @Override // com.yandex.mobile.ads.impl.zc2
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ArrayList mo133890a(@NotNull XmlPullParser parser) throws XmlPullParserException, JSONException, IOException {
        Intrinsics.m151744j(parser, "parser");
        ArrayList arrayList = new ArrayList();
        ad2 ad2Var = this.f161396d;
        String str = this.f161394b;
        ad2Var.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, str);
        while (true) {
            this.f161396d.getClass();
            if (!ad2.m133925a(parser)) {
                return arrayList;
            }
            this.f161396d.getClass();
            if (ad2.m133926b(parser)) {
                if (Intrinsics.m151739e(this.f161395c, parser.getName())) {
                    T tMo133890a = this.f161393a.mo133890a(parser);
                    if (tMo133890a != null) {
                        arrayList.add(tMo133890a);
                    }
                } else {
                    this.f161396d.getClass();
                    ad2.m133928d(parser);
                }
            }
        }
    }
}
