package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes5.dex */
public final class f40 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f152278a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final wr1 f152279b;

    public /* synthetic */ f40(ad2 ad2Var) {
        this(ad2Var, new wr1(ad2Var));
    }

    @JvmOverloads
    public f40(@NotNull ad2 xmlHelper, @NotNull wr1 simpleExtensionParser) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        Intrinsics.m151744j(simpleExtensionParser, "simpleExtensionParser");
        this.f152278a = xmlHelper;
        this.f152279b = simpleExtensionParser;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m136083a(@NotNull XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f152278a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "Extensions");
        ArrayList arrayList = new ArrayList();
        while (true) {
            this.f152278a.getClass();
            if (!ad2.m133925a(parser)) {
                return arrayList;
            }
            this.f152278a.getClass();
            if (ad2.m133926b(parser)) {
                if (Intrinsics.m151739e("Extension", parser.getName())) {
                    b40 b40VarMo133890a = this.f152279b.mo133890a(parser);
                    if (b40VarMo133890a != null) {
                        arrayList.add(b40VarMo133890a);
                    }
                } else {
                    this.f152278a.getClass();
                    ad2.m133928d(parser);
                }
            }
        }
    }
}
