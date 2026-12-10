package com.yandex.mobile.ads.impl;

import android.util.Xml;
import com.monetization.ads.video.parser.vmap.configurator.AdBreakParameters;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes10.dex */
public final class ma2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ad2 f155424a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final f40 f155425b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21967l2 f155426c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22669w2 f155427d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21896k2 f155428e;

    public /* synthetic */ ma2() {
        ad2 ad2Var = new ad2();
        f40 f40Var = new f40(ad2Var);
        this(ad2Var, f40Var, new C21967l2(ad2Var, f40Var), new C22669w2(), new C21896k2());
    }

    @JvmOverloads
    public ma2(@NotNull ad2 mXmlHelper, @NotNull f40 extensionsParser, @NotNull C21967l2 adBreakParser, @NotNull C22669w2 adBreaksConfigurator, @NotNull C21896k2 adBreakParametersCreator) {
        Intrinsics.m151744j(mXmlHelper, "mXmlHelper");
        Intrinsics.m151744j(extensionsParser, "extensionsParser");
        Intrinsics.m151744j(adBreakParser, "adBreakParser");
        Intrinsics.m151744j(adBreaksConfigurator, "adBreaksConfigurator");
        Intrinsics.m151744j(adBreakParametersCreator, "adBreakParametersCreator");
        this.f155424a = mXmlHelper;
        this.f155425b = extensionsParser;
        this.f155426c = adBreakParser;
        this.f155427d = adBreaksConfigurator;
        this.f155428e = adBreakParametersCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ka2 m138825a(@NotNull String data) throws XmlPullParserException, JSONException, IOException, la2 {
        Object next;
        Object next2;
        Object next3;
        Intrinsics.m151744j(data, "data");
        XmlPullParser parser = Xml.newPullParser();
        parser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        parser.setInput(new StringReader(data));
        parser.nextTag();
        Intrinsics.m151741g(parser);
        this.f155424a.getClass();
        Intrinsics.m151744j(parser, "parser");
        parser.require(2, null, "VMAP");
        ArrayList adBreaks = new ArrayList();
        ArrayList extensions = new ArrayList();
        String version = parser.getAttributeValue(null, "version");
        while (true) {
            this.f155424a.getClass();
            if (!ad2.m133925a(parser)) {
                break;
            }
            this.f155424a.getClass();
            if (ad2.m133926b(parser)) {
                String name = parser.getName();
                if (Intrinsics.m151739e("AdBreak", name)) {
                    C21764i2 c21764i2M138367a = this.f155426c.m138367a(parser);
                    if (c21764i2M138367a != null) {
                        adBreaks.add(c21764i2M138367a);
                    }
                } else if (Intrinsics.m151739e("Extensions", name)) {
                    extensions.addAll(this.f155425b.m136083a(parser));
                } else {
                    this.f155424a.getClass();
                    ad2.m133928d(parser);
                }
            }
        }
        if (version == null || version.length() == 0) {
            throw new la2();
        }
        this.f155428e.getClass();
        Intrinsics.m151744j(extensions, "extensions");
        Iterator it = extensions.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m151739e(((b40) next).m134195a(), "PageID"));
        b40 b40Var = (b40) next;
        String strM134196b = b40Var != null ? b40Var.m134196b() : null;
        Iterator it2 = extensions.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!Intrinsics.m151739e(((b40) next2).m134195a(), "CategoryID"));
        b40 b40Var2 = (b40) next2;
        String strM134196b2 = b40Var2 != null ? b40Var2.m134196b() : null;
        Iterator it3 = extensions.iterator();
        do {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
        } while (!Intrinsics.m151739e(((b40) next3).m134195a(), "SessionID"));
        b40 b40Var3 = (b40) next3;
        AdBreakParameters adBreakParameters = new AdBreakParameters(strM134196b, strM134196b2, b40Var3 != null ? b40Var3.m134196b() : null);
        this.f155427d.getClass();
        Intrinsics.m151744j(adBreaks, "adBreaks");
        Intrinsics.m151744j(adBreakParameters, "adBreakParameters");
        Iterator it4 = adBreaks.iterator();
        while (it4.hasNext()) {
            ((C21764i2) it4.next()).m137183a(adBreakParameters);
        }
        Intrinsics.m151741g(version);
        Intrinsics.m151744j(version, "version");
        Intrinsics.m151744j(adBreaks, "adBreaks");
        Intrinsics.m151744j(extensions, "extensions");
        return new ka2(version, adBreaks, extensions);
    }
}
