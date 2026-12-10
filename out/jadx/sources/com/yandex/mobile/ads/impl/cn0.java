package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes5.dex */
public final class cn0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f151082a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final k62 f151083b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final h10 f151084c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final zs1 f151085d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final yc2<mr0> f151086e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final yc2<he0> f151087f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final yc2<ez1> f151088g;

    public /* synthetic */ cn0() {
        this(new ad2(), new k62(), new h10(), new zs1(), new yc2(new or0(), "MediaFiles", "MediaFile"), new yc2(new ie0(), "Icons", "Icon"), new yc2(new fz1(), "TrackingEvents", "Tracking"));
    }

    public cn0(@NotNull ad2 xmlHelper, @NotNull k62 videoClicksParser, @NotNull h10 durationParser, @NotNull zs1 skipOffsetParser, @NotNull yc2<mr0> mediaFileArrayParser, @NotNull yc2<he0> iconArrayParser, @NotNull yc2<ez1> trackingEventsArrayParser) {
        Intrinsics.m151744j(xmlHelper, "xmlHelper");
        Intrinsics.m151744j(videoClicksParser, "videoClicksParser");
        Intrinsics.m151744j(durationParser, "durationParser");
        Intrinsics.m151744j(skipOffsetParser, "skipOffsetParser");
        Intrinsics.m151744j(mediaFileArrayParser, "mediaFileArrayParser");
        Intrinsics.m151744j(iconArrayParser, "iconArrayParser");
        Intrinsics.m151744j(trackingEventsArrayParser, "trackingEventsArrayParser");
        this.f151082a = xmlHelper;
        this.f151083b = videoClicksParser;
        this.f151084c = durationParser;
        this.f151085d = skipOffsetParser;
        this.f151086e = mediaFileArrayParser;
        this.f151087f = iconArrayParser;
        this.f151088g = trackingEventsArrayParser;
    }

    /* JADX INFO: renamed from: a */
    public final void m134973a(@NotNull XmlPullParser parser, @NotNull C21625fs.a creativeBuilder) throws XmlPullParserException, JSONException, IOException {
        Intrinsics.m151744j(parser, "parser");
        Intrinsics.m151744j(creativeBuilder, "creativeBuilder");
        this.f151082a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "Linear");
        this.f151085d.getClass();
        Intrinsics.m151744j(parser, "parser");
        String attributeValue = parser.getAttributeValue(null, "skipoffset");
        if (attributeValue == null) {
            attributeValue = "";
        }
        creativeBuilder.m136451a(attributeValue.length() > 0 ? new ys1(attributeValue) : null);
        while (true) {
            this.f151082a.getClass();
            if (!ad2.m133925a(parser)) {
                return;
            }
            this.f151082a.getClass();
            if (ad2.m133926b(parser)) {
                String name = parser.getName();
                if (Intrinsics.m151739e("Duration", name)) {
                    creativeBuilder.m136450a(this.f151084c.m136872a(parser));
                } else if (Intrinsics.m151739e("TrackingEvents", name)) {
                    Iterator it = this.f151088g.mo133890a(parser).iterator();
                    while (it.hasNext()) {
                        creativeBuilder.m136455a((ez1) it.next());
                    }
                } else if (Intrinsics.m151739e("MediaFiles", name)) {
                    creativeBuilder.m136458b(this.f151086e.mo133890a(parser));
                } else if (Intrinsics.m151739e("VideoClicks", name)) {
                    j62 j62VarMo133890a = this.f151083b.mo133890a(parser);
                    creativeBuilder.m136452a(j62VarMo133890a.m137689a());
                    Iterator<String> it2 = j62VarMo133890a.m137690b().iterator();
                    while (it2.hasNext()) {
                        creativeBuilder.m136455a(new ez1("clickTracking", it2.next(), null));
                    }
                } else if (Intrinsics.m151739e("Icons", name)) {
                    creativeBuilder.m136453a(this.f151087f.mo133890a(parser));
                } else {
                    this.f151082a.getClass();
                    ad2.m133928d(parser);
                }
            }
        }
    }
}
