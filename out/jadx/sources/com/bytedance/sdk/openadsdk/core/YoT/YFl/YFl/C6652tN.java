package com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.openadsdk.core.YoT.C6647Sg;
import com.bytedance.sdk.openadsdk.core.YoT.p166Sg.C6649tN;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl.tN */
/* JADX INFO: loaded from: classes4.dex */
public class C6652tN {
    /* JADX INFO: renamed from: Sg */
    public static double m59022Sg(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String[] strArrSplit = C6653wN.m59026Sg(xmlPullParser, "Duration").split(StringUtils.PROCESS_POSTFIX_DELIMITER);
        if (strArrSplit.length != 3) {
            return 0.0d;
        }
        try {
            return (Integer.parseInt(strArrSplit[0].trim()) * 3600) + (Integer.parseInt(strArrSplit[1].trim()) * 60) + Float.parseFloat(strArrSplit[2].trim());
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ff A[PHI: r3 r4 r7 r8 r18
      0x00ff: PHI (r3v14 java.lang.String) = 
      (r3v7 java.lang.String)
      (r3v8 java.lang.String)
      (r3v9 java.lang.String)
      (r3v10 java.lang.String)
      (r3v15 java.lang.String)
     binds: [B:57:0x0168, B:54:0x014d, B:49:0x013b, B:45:0x0127, B:38:0x00f5] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r4v17 java.lang.String) = 
      (r4v11 java.lang.String)
      (r4v12 java.lang.String)
      (r4v13 java.lang.String)
      (r4v14 java.lang.String)
      (r4v18 java.lang.String)
     binds: [B:57:0x0168, B:54:0x014d, B:49:0x013b, B:45:0x0127, B:38:0x00f5] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r7v17 java.lang.String) = 
      (r7v11 java.lang.String)
      (r7v12 java.lang.String)
      (r7v13 java.lang.String)
      (r7v14 java.lang.String)
      (r7v18 java.lang.String)
     binds: [B:57:0x0168, B:54:0x014d, B:49:0x013b, B:45:0x0127, B:38:0x00f5] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r8v17 java.lang.String) = 
      (r8v10 java.lang.String)
      (r8v12 java.lang.String)
      (r8v13 java.lang.String)
      (r8v14 java.lang.String)
      (r8v18 java.lang.String)
     binds: [B:57:0x0168, B:54:0x014d, B:49:0x013b, B:45:0x0127, B:38:0x00f5] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r18v9 int) = (r18v2 int), (r18v4 int), (r18v5 int), (r18v6 int), (r18v10 int) binds: [B:57:0x0168, B:54:0x014d, B:49:0x013b, B:45:0x0127, B:38:0x00f5] A[DONT_GENERATE, DONT_INLINE]] */
    public static C6647Sg YFl(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str;
        int i3;
        C6647Sg c6647Sg;
        String str2;
        String str3;
        String str4;
        byte b3;
        String str5 = "HTMLResource";
        String str6 = "IconClicks";
        String str7 = "StaticResource";
        String str8 = "IFrameResource";
        String str9 = "IconViewTracking";
        int i4 = 2;
        int i5 = 3;
        C6647Sg c6647Sg2 = null;
        while (true) {
            if (xmlPullParser.getEventType() == i5 && xmlPullParser.getName().equals("Icons")) {
                return c6647Sg2;
            }
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == i4 && xmlPullParser.getName().equals("Icon")) {
                String str10 = C6653wN.DSW;
                int iM59024Sg = C6653wN.m59024Sg(xmlPullParser.getAttributeValue(str10, "width"));
                int iM59024Sg2 = C6653wN.m59024Sg(xmlPullParser.getAttributeValue(str10, "height"));
                if (iM59024Sg <= 0 || iM59024Sg > 300 || iM59024Sg2 <= 0 || iM59024Sg2 > 300) {
                    C6653wN.YFl(xmlPullParser);
                    str6 = str6;
                    str8 = str8;
                    str9 = str9;
                    c6647Sg2 = c6647Sg2;
                    str5 = str5;
                    i4 = 2;
                    i5 = 3;
                } else {
                    int iYFl = com.bytedance.sdk.openadsdk.core.YoT.p166Sg.YFl.YFl(xmlPullParser.getAttributeValue(str10, "offset"));
                    int iYFl2 = com.bytedance.sdk.openadsdk.core.YoT.p166Sg.YFl.YFl(xmlPullParser.getAttributeValue(str10, IronSourceConstants.EVENTS_DURATION));
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    String str11 = str8;
                    String str12 = str9;
                    C6653wN.YFl yFl = null;
                    String strM59026Sg = null;
                    while (true) {
                        if (xmlPullParser.next() == i5 && xmlPullParser.getName().equals("Icon")) {
                            if (yFl != null && (c6647Sg2 == null || TextUtils.isEmpty(c6647Sg2.m59035vc()))) {
                                C6647Sg c6647Sg3 = new C6647Sg(iM59024Sg, iM59024Sg2, iYFl, iYFl2, yFl.f66391Sg, yFl.f66392tN, yFl.YFl, arrayList, arrayList2, strM59026Sg);
                                C6653wN.YFl(xmlPullParser, "Icons", i5);
                                c6647Sg2 = c6647Sg3;
                            }
                            str9 = str12;
                            str8 = str11;
                            str6 = str6;
                            str7 = str7;
                            i4 = 2;
                        } else {
                            String str13 = str6;
                            String str14 = str7;
                            if (xmlPullParser.getEventType() == 2) {
                                String name = xmlPullParser.getName();
                                name.hashCode();
                                switch (name.hashCode()) {
                                    case -1044238411:
                                        i3 = iYFl2;
                                        str2 = str12;
                                        str3 = str11;
                                        str4 = str13;
                                        str7 = str14;
                                        if (!name.equals(str2)) {
                                            b3 = -1;
                                        } else {
                                            b3 = 0;
                                        }
                                        break;
                                    case -375340334:
                                        str3 = str11;
                                        str4 = str13;
                                        str7 = str14;
                                        if (!name.equals(str3)) {
                                            i3 = iYFl2;
                                            str2 = str12;
                                            b3 = -1;
                                        } else {
                                            i3 = iYFl2;
                                            str2 = str12;
                                            b3 = 1;
                                        }
                                        break;
                                    case 676623548:
                                        str4 = str13;
                                        str7 = str14;
                                        i3 = iYFl2;
                                        str2 = str12;
                                        str3 = str11;
                                        if (!name.equals(str7)) {
                                            b3 = -1;
                                        } else {
                                            b3 = 2;
                                        }
                                        break;
                                    case 1030746596:
                                        str4 = str13;
                                        i3 = iYFl2;
                                        str2 = str12;
                                        str3 = str11;
                                        str7 = str14;
                                        if (!name.equals(str4)) {
                                            b3 = -1;
                                        } else {
                                            b3 = 3;
                                        }
                                        break;
                                    case 1928285401:
                                        if (name.equals(str5)) {
                                            i3 = iYFl2;
                                            str2 = str12;
                                            str3 = str11;
                                            str4 = str13;
                                            str7 = str14;
                                            b3 = 4;
                                            break;
                                        }
                                    default:
                                        i3 = iYFl2;
                                        str2 = str12;
                                        str3 = str11;
                                        str4 = str13;
                                        str7 = str14;
                                        b3 = -1;
                                        break;
                                }
                                switch (b3) {
                                    case 0:
                                        str = str5;
                                        c6647Sg = c6647Sg2;
                                        arrayList2.add(new C6649tN.YFl(C6653wN.m59026Sg(xmlPullParser, str2)).YFl());
                                        break;
                                    case 1:
                                        str = str5;
                                        c6647Sg = c6647Sg2;
                                        if (yFl != null) {
                                            C6653wN.YFl(xmlPullParser);
                                        } else {
                                            yFl = new C6653wN.YFl(C6653wN.m59026Sg(xmlPullParser, str3), com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.NONE, com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg.IFRAME_RESOURCE);
                                        }
                                        break;
                                    case 2:
                                        str = str5;
                                        c6647Sg = c6647Sg2;
                                        com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl enumC28302YFl = com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.NONE;
                                        String lowerCase = xmlPullParser.getAttributeValue(C6653wN.DSW, "creativeType").toLowerCase();
                                        Set<String> set = com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.YFl;
                                        yFl = new C6653wN.YFl((set.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.f66406Sg.contains(lowerCase)) ? C6653wN.m59026Sg(xmlPullParser, str7) : null, set.contains(lowerCase) ? com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.IMAGE : com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.JAVASCRIPT, com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg.STATIC_RESOURCE);
                                        break;
                                    case 3:
                                        str = str5;
                                        c6647Sg = c6647Sg2;
                                        while (true) {
                                            if (xmlPullParser.next() != 3 || !xmlPullParser.getName().equals(str4)) {
                                                if (xmlPullParser.getEventType() == 2) {
                                                    if (xmlPullParser.getName().equals("IconClickThrough")) {
                                                        strM59026Sg = C6653wN.m59026Sg(xmlPullParser, "IconClickThrough");
                                                    } else if (xmlPullParser.getName().equals("IconClickTracking")) {
                                                        arrayList.add(new C6649tN.YFl(C6653wN.m59026Sg(xmlPullParser, "IconClickTracking")).YFl());
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    case 4:
                                        if (yFl != null) {
                                            c6647Sg = c6647Sg2;
                                            if (yFl.f66392tN != com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg.IFRAME_RESOURCE) {
                                                str = str5;
                                                C6653wN.YFl(xmlPullParser);
                                                break;
                                            }
                                        } else {
                                            c6647Sg = c6647Sg2;
                                        }
                                        str = str5;
                                        yFl = new C6653wN.YFl(C6653wN.m59026Sg(xmlPullParser, str5), com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.NONE, com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg.HTML_RESOURCE);
                                        break;
                                    default:
                                        str = str5;
                                        c6647Sg = c6647Sg2;
                                        C6653wN.YFl(xmlPullParser);
                                        break;
                                }
                            } else {
                                str = str5;
                                i3 = iYFl2;
                                c6647Sg = c6647Sg2;
                                str2 = str12;
                                str3 = str11;
                                str4 = str13;
                                str7 = str14;
                            }
                            str6 = str4;
                            str11 = str3;
                            str12 = str2;
                            c6647Sg2 = c6647Sg;
                            iYFl2 = i3;
                            str5 = str;
                            i5 = 3;
                        }
                    }
                }
            } else {
                str6 = str6;
                str8 = str8;
                str9 = str9;
                c6647Sg2 = c6647Sg2;
                str5 = str5;
                i4 = 2;
                i5 = 3;
            }
        }
    }

    private static String YFl(XmlPullParser xmlPullParser, int i3, double d3, com.bytedance.sdk.openadsdk.core.YoT.YFl yFl) throws XmlPullParserException, IOException {
        double d4 = Double.NEGATIVE_INFINITY;
        String str = null;
        int i4 = Integer.MIN_VALUE;
        int i5 = Integer.MIN_VALUE;
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("MediaFiles")) {
                break;
            }
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("MediaFile")) {
                String str2 = C6653wN.DSW;
                String attributeValue = xmlPullParser.getAttributeValue(str2, "type");
                int iM59024Sg = C6653wN.m59024Sg(xmlPullParser.getAttributeValue(str2, "width"));
                int iM59024Sg2 = C6653wN.m59024Sg(xmlPullParser.getAttributeValue(str2, "height"));
                int iM59024Sg3 = C6653wN.m59024Sg(xmlPullParser.getAttributeValue(str2, "bitrate"));
                String strM59026Sg = C6653wN.m59026Sg(xmlPullParser, "MediaFile");
                if (iM59024Sg > 0 && iM59024Sg2 > 0 && com.bytedance.sdk.openadsdk.core.YoT.p167tN.AlY.YFl.contains(attributeValue) && !TextUtils.isEmpty(strM59026Sg)) {
                    double dYFl = com.bytedance.sdk.openadsdk.core.YoT.p167tN.AlY.YFl(i3, d3, iM59024Sg, iM59024Sg2, iM59024Sg3, attributeValue);
                    if (dYFl > d4) {
                        str = strM59026Sg;
                        d4 = dYFl;
                        i4 = iM59024Sg;
                        i5 = iM59024Sg2;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            yFl.AlY(str);
            yFl.YFl(i4);
            yFl.m59011Sg(i5);
        }
        return str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void YFl(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.YoT.AlY alY) throws XmlPullParserException, IOException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                if ("Tracking".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(C6653wN.DSW, NotificationCompat.CATEGORY_EVENT);
                    if (!TextUtils.isEmpty(attributeValue)) {
                        attributeValue.hashCode();
                        byte b3 = -1;
                        switch (attributeValue.hashCode()) {
                            case -1638835128:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT)) {
                                    b3 = 0;
                                }
                                break;
                            case -1337830390:
                                if (attributeValue.equals("thirdQuartile")) {
                                    b3 = 1;
                                }
                                break;
                            case -934426579:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_RESUME)) {
                                    b3 = 2;
                                }
                                break;
                            case -840405966:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_UNMUTE)) {
                                    b3 = 3;
                                }
                                break;
                            case -599445191:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE)) {
                                    b3 = 4;
                                }
                                break;
                            case 3363353:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_MUTE)) {
                                    b3 = 5;
                                }
                                break;
                            case 3532159:
                                if (attributeValue.equals("skip")) {
                                    b3 = 6;
                                }
                                break;
                            case 94756344:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_CLOSE)) {
                                    b3 = 7;
                                }
                                break;
                            case 106440182:
                                if (attributeValue.equals(CampaignEx.JSON_NATIVE_VIDEO_PAUSE)) {
                                    b3 = 8;
                                }
                                break;
                            case 109757538:
                                if (attributeValue.equals("start")) {
                                    b3 = 9;
                                }
                                break;
                            case 560220243:
                                if (attributeValue.equals("firstQuartile")) {
                                    b3 = 10;
                                }
                                break;
                            case 1778167540:
                                if (attributeValue.equals("creativeView")) {
                                    b3 = Ascii.f52493VT;
                                }
                                break;
                        }
                        switch (b3) {
                            case 0:
                                alY.YFl(C6653wN.m59026Sg(xmlPullParser, "Tracking"), 0.5f);
                                break;
                            case 1:
                                alY.YFl(C6653wN.m59026Sg(xmlPullParser, "Tracking"), 0.75f);
                                break;
                            case 2:
                                alY.m58990tN(m59023tN(xmlPullParser));
                                break;
                            case 3:
                                alY.YoT(m59023tN(xmlPullParser));
                                break;
                            case 4:
                                alY.AlY(m59023tN(xmlPullParser));
                                break;
                            case 5:
                                alY.m58987eT(m59023tN(xmlPullParser));
                                break;
                            case 6:
                                alY.m58992vc(m59023tN(xmlPullParser));
                                break;
                            case 7:
                                alY.m58994wN(m59023tN(xmlPullParser));
                                break;
                            case 8:
                                alY.m58986Sg(m59023tN(xmlPullParser));
                                break;
                            case 9:
                            case 11:
                                alY.YFl(C6653wN.m59026Sg(xmlPullParser, "Tracking"), 0L);
                                break;
                            case 10:
                                alY.YFl(C6653wN.m59026Sg(xmlPullParser, "Tracking"), 0.25f);
                                break;
                        }
                    } else {
                        C6653wN.YFl(xmlPullParser, "Tracking", 3);
                    }
                } else if (xmlPullParser.getEventType() == 4) {
                    xmlPullParser.nextTag();
                } else {
                    C6653wN.YFl(xmlPullParser);
                }
            }
        }
    }

    private static void YFl(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.YoT.YFl yFl) throws XmlPullParserException, IOException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("VideoClicks")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                if (name.equals("ClickThrough")) {
                    yFl.m59016tN(C6653wN.m59026Sg(xmlPullParser, "ClickThrough"));
                } else if (name.equals("ClickTracking")) {
                    yFl.YFl().DSW(C6653wN.YFl(xmlPullParser, "ClickTracking"));
                } else {
                    C6653wN.YFl(xmlPullParser);
                }
            }
        }
    }

    public static void YFl(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.YoT.YFl yFl, int i3, double d3) throws XmlPullParserException, IOException {
        boolean z2 = false;
        while (true) {
            if (xmlPullParser.next() != 3 || !xmlPullParser.getName().equals("Linear")) {
                if (xmlPullParser.getEventType() == 2) {
                    if (z2 && TextUtils.isEmpty(yFl.DSW())) {
                        C6653wN.YFl(xmlPullParser);
                    }
                    String name = xmlPullParser.getName();
                    name.hashCode();
                    switch (name) {
                        case "VideoClicks":
                            YFl(xmlPullParser, yFl);
                            break;
                        case "Duration":
                            yFl.YFl(m59022Sg(xmlPullParser));
                            break;
                        case "MediaFiles":
                            YFl(xmlPullParser, i3, d3, yFl);
                            z2 = true;
                            break;
                        case "Icons":
                            C6647Sg c6647SgYFl = YFl(xmlPullParser);
                            if (c6647SgYFl != null && yFl.m59010Sg() == null) {
                                yFl.YFl(c6647SgYFl);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "TrackingEvents":
                            YFl(xmlPullParser, yFl.YFl());
                            break;
                        default:
                            C6653wN.YFl(xmlPullParser);
                            break;
                    }
                }
            } else {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    private static List<C6649tN> m59023tN(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return C6653wN.YFl(xmlPullParser, "Tracking");
    }
}
