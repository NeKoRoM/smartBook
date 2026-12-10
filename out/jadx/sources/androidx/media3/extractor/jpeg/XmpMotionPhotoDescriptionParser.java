package androidx.media3.extractor.jpeg;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.XmlPullParserUtil;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes13.dex */
final class XmpMotionPhotoDescriptionParser {

    /* JADX INFO: renamed from: a */
    private static final String[] f44274a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b */
    private static final String[] f44275b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c */
    private static final String[] f44276c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX INFO: renamed from: a */
    public static MotionPhotoDescription m37460a(String str) {
        try {
            return m37461b(str);
        } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
            Log.m32767i("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static MotionPhotoDescription m37461b(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!XmlPullParserUtil.m33048e(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ParserException.m32133a("Couldn't find xmp metadata", null);
        }
        ImmutableList immutableListM80208z = ImmutableList.m80208z();
        long jM37464e = C16907C.TIME_UNSET;
        do {
            xmlPullParserNewPullParser.next();
            if (XmlPullParserUtil.m33048e(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!m37463d(xmlPullParserNewPullParser)) {
                    return null;
                }
                jM37464e = m37464e(xmlPullParserNewPullParser);
                immutableListM80208z = m37462c(xmlPullParserNewPullParser);
            } else if (XmlPullParserUtil.m33048e(xmlPullParserNewPullParser, "Container:Directory")) {
                immutableListM80208z = m37465f(xmlPullParserNewPullParser, "Container", "Item");
            } else if (XmlPullParserUtil.m33048e(xmlPullParserNewPullParser, "GContainer:Directory")) {
                immutableListM80208z = m37465f(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!XmlPullParserUtil.m33046c(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (immutableListM80208z.isEmpty()) {
            return null;
        }
        return new MotionPhotoDescription(jM37464e, immutableListM80208z);
    }

    /* JADX INFO: renamed from: c */
    private static ImmutableList m37462c(XmlPullParser xmlPullParser) {
        for (String str : f44276c) {
            String strM33044a = XmlPullParserUtil.m33044a(xmlPullParser, str);
            if (strM33044a != null) {
                return ImmutableList.m80195B(new MotionPhotoDescription.ContainerItem("image/jpeg", "Primary", 0L, 0L), new MotionPhotoDescription.ContainerItem(MimeTypes.VIDEO_MP4, "MotionPhoto", Long.parseLong(strM33044a), 0L));
            }
        }
        return ImmutableList.m80208z();
    }

    /* JADX INFO: renamed from: d */
    private static boolean m37463d(XmlPullParser xmlPullParser) {
        for (String str : f44274a) {
            String strM33044a = XmlPullParserUtil.m33044a(xmlPullParser, str);
            if (strM33044a != null) {
                return Integer.parseInt(strM33044a) == 1;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private static long m37464e(XmlPullParser xmlPullParser) {
        for (String str : f44275b) {
            String strM33044a = XmlPullParserUtil.m33044a(xmlPullParser, str);
            if (strM33044a != null) {
                long j3 = Long.parseLong(strM33044a);
                return j3 == -1 ? C16907C.TIME_UNSET : j3;
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: f */
    private static ImmutableList m37465f(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m33048e(xmlPullParser, str3)) {
                String strM33044a = XmlPullParserUtil.m33044a(xmlPullParser, str2 + ":Mime");
                String strM33044a2 = XmlPullParserUtil.m33044a(xmlPullParser, str2 + ":Semantic");
                String strM33044a3 = XmlPullParserUtil.m33044a(xmlPullParser, str2 + ":Length");
                String strM33044a4 = XmlPullParserUtil.m33044a(xmlPullParser, str2 + ":Padding");
                if (strM33044a == null || strM33044a2 == null) {
                    return ImmutableList.m80208z();
                }
                builderM80202o.mo80186a(new MotionPhotoDescription.ContainerItem(strM33044a, strM33044a2, strM33044a3 != null ? Long.parseLong(strM33044a3) : 0L, strM33044a4 != null ? Long.parseLong(strM33044a4) : 0L));
            }
        } while (!XmlPullParserUtil.m33046c(xmlPullParser, str4));
        return builderM80202o.m80218m();
    }
}
