package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes10.dex */
public final class gz1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f153032a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final fz1 f153033b;

    public /* synthetic */ gz1() {
        this(new ad2(), new fz1());
    }

    public gz1(@NotNull ad2 xmlHelper, @NotNull fz1 trackingEventParser) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        Intrinsics.m151744j(trackingEventParser, "trackingEventParser");
        this.f153032a = xmlHelper;
        this.f153033b = trackingEventParser;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final HashMap m136859a(@NotNull XmlPullParser parser) throws XmlPullParserException, IOException {
        Intrinsics.m151744j(parser, "parser");
        this.f153032a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "TrackingEvents");
        HashMap map = new HashMap();
        while (true) {
            this.f153032a.getClass();
            if (!ad2.m133925a(parser)) {
                return map;
            }
            this.f153032a.getClass();
            if (ad2.m133926b(parser)) {
                if (Intrinsics.m151739e("Tracking", parser.getName())) {
                    ez1 ez1VarMo133890a = this.f153033b.mo133890a(parser);
                    if (ez1VarMo133890a != null) {
                        String strM136033a = ez1VarMo133890a.m136033a();
                        String strM136035c = ez1VarMo133890a.m136035c();
                        if (!map.containsKey(strM136033a)) {
                            map.put(strM136033a, new ArrayList());
                        }
                        List list = (List) map.get(strM136033a);
                        if (list != null) {
                            list.add(strM136035c);
                        }
                    }
                } else {
                    this.f153032a.getClass();
                    ad2.m133928d(parser);
                }
            }
        }
    }
}
