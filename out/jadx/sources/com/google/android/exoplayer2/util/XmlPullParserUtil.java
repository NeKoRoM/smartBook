package com.google.android.exoplayer2.util;

import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class XmlPullParserUtil {
    /* JADX INFO: renamed from: a */
    public static String m74079a(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            if (xmlPullParser.getAttributeName(i3).equals(str)) {
                return xmlPullParser.getAttributeValue(i3);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m74080b(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            if (m74086h(xmlPullParser.getAttributeName(i3)).equals(str)) {
                return xmlPullParser.getAttributeValue(i3);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m74081c(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 3;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m74082d(XmlPullParser xmlPullParser, String str) {
        return m74081c(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m74083e(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 2;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m74084f(XmlPullParser xmlPullParser, String str) {
        return m74083e(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m74085g(XmlPullParser xmlPullParser, String str) {
        return m74083e(xmlPullParser) && m74086h(xmlPullParser.getName()).equals(str);
    }

    /* JADX INFO: renamed from: h */
    private static String m74086h(String str) {
        int iIndexOf = str.indexOf(58);
        return iIndexOf == -1 ? str : str.substring(iIndexOf + 1);
    }
}
