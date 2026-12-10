package androidx.media3.common.util;

import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class XmlPullParserUtil {
    /* JADX INFO: renamed from: a */
    public static String m33044a(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            if (xmlPullParser.getAttributeName(i3).equals(str)) {
                return xmlPullParser.getAttributeValue(i3);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m33045b(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 3;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m33046c(XmlPullParser xmlPullParser, String str) {
        return m33045b(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m33047d(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 2;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m33048e(XmlPullParser xmlPullParser, String str) {
        return m33047d(xmlPullParser) && xmlPullParser.getName().equals(str);
    }
}
