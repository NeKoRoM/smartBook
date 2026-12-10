package com.google.android.exoplayer2.extractor.jpeg;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.XmlPullParserUtil;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class XmpMotionPhotoDescriptionParser {

    /* JADX INFO: renamed from: a */
    private static final String[] f75492a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b */
    private static final String[] f75493b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c */
    private static final String[] f75494c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX INFO: renamed from: a */
    public static MotionPhotoDescription m69509a(String str) {
        try {
            return m69510b(str);
        } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
            Log.m73742i("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static MotionPhotoDescription m69510b(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!XmlPullParserUtil.m74084f(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ParserException.m67974a("Couldn't find xmp metadata", null);
        }
        ImmutableList immutableListM80208z = ImmutableList.m80208z();
        long jM69513e = C16907C.TIME_UNSET;
        do {
            xmlPullParserNewPullParser.next();
            if (XmlPullParserUtil.m74084f(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!m69512d(xmlPullParserNewPullParser)) {
                    return null;
                }
                jM69513e = m69513e(xmlPullParserNewPullParser);
                immutableListM80208z = m69511c(xmlPullParserNewPullParser);
            } else if (XmlPullParserUtil.m74084f(xmlPullParserNewPullParser, "Container:Directory")) {
                immutableListM80208z = m69514f(xmlPullParserNewPullParser, "Container", "Item");
            } else if (XmlPullParserUtil.m74084f(xmlPullParserNewPullParser, "GContainer:Directory")) {
                immutableListM80208z = m69514f(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!XmlPullParserUtil.m74082d(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (immutableListM80208z.isEmpty()) {
            return null;
        }
        return new MotionPhotoDescription(jM69513e, immutableListM80208z);
    }

    /* JADX INFO: renamed from: c */
    private static ImmutableList m69511c(XmlPullParser xmlPullParser) {
        for (String str : f75494c) {
            String strM74079a = XmlPullParserUtil.m74079a(xmlPullParser, str);
            if (strM74079a != null) {
                return ImmutableList.m80195B(new MotionPhotoDescription.ContainerItem("image/jpeg", "Primary", 0L, 0L), new MotionPhotoDescription.ContainerItem(MimeTypes.VIDEO_MP4, "MotionPhoto", Long.parseLong(strM74079a), 0L));
            }
        }
        return ImmutableList.m80208z();
    }

    /* JADX INFO: renamed from: d */
    private static boolean m69512d(XmlPullParser xmlPullParser) {
        for (String str : f75492a) {
            String strM74079a = XmlPullParserUtil.m74079a(xmlPullParser, str);
            if (strM74079a != null) {
                return Integer.parseInt(strM74079a) == 1;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private static long m69513e(XmlPullParser xmlPullParser) {
        for (String str : f75493b) {
            String strM74079a = XmlPullParserUtil.m74079a(xmlPullParser, str);
            if (strM74079a != null) {
                long j3 = Long.parseLong(strM74079a);
                return j3 == -1 ? C16907C.TIME_UNSET : j3;
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: f */
    private static ImmutableList m69514f(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m74084f(xmlPullParser, str3)) {
                String strM74079a = XmlPullParserUtil.m74079a(xmlPullParser, str2 + ":Mime");
                String strM74079a2 = XmlPullParserUtil.m74079a(xmlPullParser, str2 + ":Semantic");
                String strM74079a3 = XmlPullParserUtil.m74079a(xmlPullParser, str2 + ":Length");
                String strM74079a4 = XmlPullParserUtil.m74079a(xmlPullParser, str2 + ":Padding");
                if (strM74079a == null || strM74079a2 == null) {
                    return ImmutableList.m80208z();
                }
                builderM80202o.mo80186a(new MotionPhotoDescription.ContainerItem(strM74079a, strM74079a2, strM74079a3 != null ? Long.parseLong(strM74079a3) : 0L, strM74079a4 != null ? Long.parseLong(strM74079a4) : 0L));
            }
        } while (!XmlPullParserUtil.m74082d(xmlPullParser, str4));
        return builderM80202o.m80218m();
    }
}
