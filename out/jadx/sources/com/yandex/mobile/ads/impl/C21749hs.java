package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hs */
/* JADX INFO: loaded from: classes11.dex */
public final class C21749hs<T> implements zc2<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zc2<T> f153310a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ad2 f153311b;

    public C21749hs(@NotNull v40 xmlElementParser, @NotNull ad2 xmlHelper) {
        Intrinsics.m151744j(xmlElementParser, "xmlElementParser");
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        this.f153310a = xmlElementParser;
        this.f153311b = xmlHelper;
    }

    @Override // com.yandex.mobile.ads.impl.zc2
    @Nullable
    /* JADX INFO: renamed from: a */
    public final T mo133890a(@NotNull XmlPullParser parser) throws XmlPullParserException, JSONException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f153311b.getClass();
        Intrinsics.m151744j(parser, "parser");
        T tMo133890a = null;
        parser.require(2, null, "CreativeExtension");
        while (true) {
            this.f153311b.getClass();
            if (!ad2.m133925a(parser)) {
                return tMo133890a;
            }
            this.f153311b.getClass();
            if (ad2.m133926b(parser)) {
                tMo133890a = this.f153310a.mo133890a(parser);
            }
        }
    }
}
