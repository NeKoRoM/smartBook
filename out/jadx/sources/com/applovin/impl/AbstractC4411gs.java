package com.applovin.impl;

import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.applovin.impl.gs */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC4411gs {
    /* JADX INFO: renamed from: a */
    public static String m48357a(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            if (xmlPullParser.getAttributeName(i3).equals(str)) {
                return xmlPullParser.getAttributeValue(i3);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m48358a(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 3;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m48359b(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m48360b(XmlPullParser xmlPullParser, String str) {
        return m48358a(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m48361c(XmlPullParser xmlPullParser, String str) {
        return m48359b(xmlPullParser) && xmlPullParser.getName().equals(str);
    }
}
