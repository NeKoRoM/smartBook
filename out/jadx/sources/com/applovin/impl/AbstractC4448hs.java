package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: renamed from: com.applovin.impl.hs */
/* JADX INFO: loaded from: classes6.dex */
abstract class AbstractC4448hs {

    /* JADX INFO: renamed from: a */
    private static final String[] f55009a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b */
    private static final String[] f55010b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c */
    private static final String[] f55011c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX INFO: renamed from: a */
    private static AbstractC4283db m48611a(XmlPullParser xmlPullParser) {
        for (String str : f55011c) {
            String strM48357a = AbstractC4411gs.m48357a(xmlPullParser, str);
            if (strM48357a != null) {
                return AbstractC4283db.m47261a(new C4582lf.a("image/jpeg", "Primary", 0L, 0L), new C4582lf.a(MimeTypes.VIDEO_MP4, "MotionPhoto", Long.parseLong(strM48357a), 0L));
            }
        }
        return AbstractC4283db.m47271h();
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC4283db m48612a(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        AbstractC4283db.a aVarM47270f = AbstractC4283db.m47270f();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (AbstractC4411gs.m48361c(xmlPullParser, str3)) {
                String strM48357a = AbstractC4411gs.m48357a(xmlPullParser, str2 + ":Mime");
                String strM48357a2 = AbstractC4411gs.m48357a(xmlPullParser, str2 + ":Semantic");
                String strM48357a3 = AbstractC4411gs.m48357a(xmlPullParser, str2 + ":Length");
                String strM48357a4 = AbstractC4411gs.m48357a(xmlPullParser, str2 + ":Padding");
                if (strM48357a == null || strM48357a2 == null) {
                    return AbstractC4283db.m47271h();
                }
                aVarM47270f.m47277b(new C4582lf.a(strM48357a, strM48357a2, strM48357a3 != null ? Long.parseLong(strM48357a3) : 0L, strM48357a4 != null ? Long.parseLong(strM48357a4) : 0L));
            }
        } while (!AbstractC4411gs.m48360b(xmlPullParser, str4));
        return aVarM47270f.m47276a();
    }

    /* JADX INFO: renamed from: a */
    public static C4582lf m48613a(String str) {
        try {
            return m48614b(str);
        } catch (C4250ch | NumberFormatException | XmlPullParserException unused) {
            AbstractC4791oc.m50452d("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static C4582lf m48614b(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!AbstractC4411gs.m48361c(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw C4250ch.m46849a("Couldn't find xmp metadata", null);
        }
        AbstractC4283db abstractC4283dbM47271h = AbstractC4283db.m47271h();
        long jM48616c = C16907C.TIME_UNSET;
        do {
            xmlPullParserNewPullParser.next();
            if (AbstractC4411gs.m48361c(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!m48615b(xmlPullParserNewPullParser)) {
                    return null;
                }
                jM48616c = m48616c(xmlPullParserNewPullParser);
                abstractC4283dbM47271h = m48611a(xmlPullParserNewPullParser);
            } else if (AbstractC4411gs.m48361c(xmlPullParserNewPullParser, "Container:Directory")) {
                abstractC4283dbM47271h = m48612a(xmlPullParserNewPullParser, "Container", "Item");
            } else if (AbstractC4411gs.m48361c(xmlPullParserNewPullParser, "GContainer:Directory")) {
                abstractC4283dbM47271h = m48612a(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!AbstractC4411gs.m48360b(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (abstractC4283dbM47271h.isEmpty()) {
            return null;
        }
        return new C4582lf(jM48616c, abstractC4283dbM47271h);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m48615b(XmlPullParser xmlPullParser) {
        for (String str : f55009a) {
            String strM48357a = AbstractC4411gs.m48357a(xmlPullParser, str);
            if (strM48357a != null) {
                return Integer.parseInt(strM48357a) == 1;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private static long m48616c(XmlPullParser xmlPullParser) {
        for (String str : f55010b) {
            String strM48357a = AbstractC4411gs.m48357a(xmlPullParser, str);
            if (strM48357a != null) {
                long j3 = Long.parseLong(strM48357a);
                return j3 == -1 ? C16907C.TIME_UNSET : j3;
            }
        }
        return C16907C.TIME_UNSET;
    }
}
