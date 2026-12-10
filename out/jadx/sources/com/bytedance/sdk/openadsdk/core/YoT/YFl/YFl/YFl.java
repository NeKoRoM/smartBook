package com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bytedance.sdk.openadsdk.core.YoT.C6655tN;
import java.io.IOException;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class YFl {
    /* JADX WARN: Code duplicated, block: B:125:0x02df  */
    public static C6655tN YFl(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str;
        String str2;
        Context context2;
        String str3;
        C6653wN.YFl yFl;
        Context context3 = context;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        String str4 = "HTMLResource";
        String str5 = "IFrameResource";
        int i3 = 2;
        int i4 = 3;
        if (context3 == null) {
            C6653wN.YFl(xmlPullParser);
            return null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i5 = displayMetrics.widthPixels;
        int i6 = displayMetrics.heightPixels;
        float f3 = displayMetrics.density;
        int i7 = (int) (i5 / f3);
        int i8 = (int) (i6 / f3);
        float f4 = Float.MIN_VALUE;
        C6655tN c6655tN = null;
        while (true) {
            if (xmlPullParser.getEventType() == i4 && xmlPullParser.getName().equals("CompanionAds")) {
                return c6655tN;
            }
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == i3) {
                String str6 = "Companion";
                if (xmlPullParser.getName().equals("Companion")) {
                    String str7 = C6653wN.DSW;
                    int iM59024Sg = C6653wN.m59024Sg(xmlPullParser2.getAttributeValue(str7, "width"));
                    int iM59024Sg2 = C6653wN.m59024Sg(xmlPullParser2.getAttributeValue(str7, "height"));
                    if (iM59024Sg < 300 || iM59024Sg2 < 250) {
                        C6653wN.YFl(xmlPullParser);
                    } else {
                        C6653wN.YFl yFl2 = new C6653wN.YFl();
                        while (true) {
                            if (xmlPullParser.getEventType() == i4 && xmlPullParser.getName().equals(str6)) {
                                if (!TextUtils.isEmpty(yFl2.YFl) && yFl2.DSW >= f4) {
                                    C6655tN c6655tN2 = new C6655tN(iM59024Sg, iM59024Sg2, yFl2.f66391Sg, yFl2.f66392tN, yFl2.YFl, yFl2.f66394wN, yFl2.f66393vc, yFl2.AlY);
                                    f4 = yFl2.DSW;
                                    c6655tN = c6655tN2;
                                }
                                context3 = context;
                                xmlPullParser2 = xmlPullParser;
                            } else {
                                int i9 = i8;
                                int i10 = i7;
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == 2) {
                                    String name = xmlPullParser.getName();
                                    name.hashCode();
                                    byte b3 = -1;
                                    switch (name.hashCode()) {
                                        case -375340334:
                                            if (name.equals(str5)) {
                                                b3 = 0;
                                            }
                                            break;
                                        case -348198615:
                                            if (name.equals("CompanionClickThrough")) {
                                                b3 = 1;
                                            }
                                            break;
                                        case 611554000:
                                            if (name.equals("TrackingEvents")) {
                                                b3 = 2;
                                            }
                                            break;
                                        case 676623548:
                                            if (name.equals("StaticResource")) {
                                                b3 = 3;
                                            }
                                            break;
                                        case 1877773523:
                                            if (name.equals("CompanionClickTracking")) {
                                                b3 = 4;
                                            }
                                            break;
                                        case 1928285401:
                                            if (name.equals(str4)) {
                                                b3 = 5;
                                            }
                                            break;
                                    }
                                    switch (b3) {
                                        case 0:
                                            str = str4;
                                            String str8 = str5;
                                            C6653wN.YFl yFl3 = yFl2;
                                            str2 = str6;
                                            Point pointYFl = com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.YFl(context, iM59024Sg, iM59024Sg2, com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg.HTML_RESOURCE);
                                            int i11 = pointYFl.x;
                                            int i12 = pointYFl.y;
                                            com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg enumC6659Sg = com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg.IFRAME_RESOURCE;
                                            com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl enumC28302YFl = com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.NONE;
                                            float fYFl = C6655tN.YFl(i10, i9, i11, i12, enumC6659Sg, enumC28302YFl);
                                            String strM59026Sg = C6653wN.m59026Sg(xmlPullParser, str8);
                                            if (TextUtils.isEmpty(strM59026Sg) || fYFl <= yFl3.DSW || fYFl <= f4) {
                                                C6653wN.YFl(xmlPullParser, str8, 3);
                                            } else {
                                                yFl3.DSW = fYFl;
                                                yFl3.YFl(strM59026Sg, enumC28302YFl, enumC6659Sg);
                                            }
                                            yFl2 = yFl3;
                                            str5 = str8;
                                            str6 = str2;
                                            str4 = str;
                                            break;
                                        case 1:
                                            str = str4;
                                            yFl2.AlY = C6653wN.m59026Sg(xmlPullParser, "CompanionClickThrough");
                                            str5 = str5;
                                            str4 = str;
                                            break;
                                        case 2:
                                            context2 = context;
                                            str = str4;
                                            str3 = str5;
                                            yFl = yFl2;
                                            str2 = str6;
                                            while (true) {
                                                if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                                                    yFl2 = yFl;
                                                    str5 = str3;
                                                    str6 = str2;
                                                    str4 = str;
                                                    break;
                                                } else if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Tracking")) {
                                                    yFl.m59028Sg(C6653wN.m59026Sg(xmlPullParser, "Tracking"));
                                                }
                                            }
                                            break;
                                        case 3:
                                            context2 = context;
                                            str3 = str5;
                                            yFl = yFl2;
                                            str2 = str6;
                                            com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl enumC28302YFl2 = com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.NONE;
                                            String lowerCase = xmlPullParser.getAttributeValue(C6653wN.DSW, "creativeType").toLowerCase();
                                            Set<String> set = com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.YFl;
                                            com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl enumC28302YFl3 = set.contains(lowerCase) ? com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.IMAGE : com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.JAVASCRIPT;
                                            com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg enumC6659Sg2 = com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg.STATIC_RESOURCE;
                                            Point pointYFl2 = com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.YFl(context2, iM59024Sg, iM59024Sg2, enumC6659Sg2);
                                            str = str4;
                                            float fYFl2 = C6655tN.YFl(i10, i9, pointYFl2.x, pointYFl2.y, enumC6659Sg2, enumC28302YFl3);
                                            String strM59026Sg2 = (set.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.f66406Sg.contains(lowerCase)) ? C6653wN.m59026Sg(xmlPullParser, "StaticResource") : null;
                                            if (fYFl2 < yFl.DSW || fYFl2 <= f4 || TextUtils.isEmpty(strM59026Sg2)) {
                                                C6653wN.YFl(xmlPullParser, "StaticResource", 3);
                                            } else {
                                                yFl.DSW = fYFl2;
                                                yFl.YFl(strM59026Sg2, enumC28302YFl3, enumC6659Sg2);
                                            }
                                            yFl2 = yFl;
                                            str5 = str3;
                                            str6 = str2;
                                            str4 = str;
                                            break;
                                        case 4:
                                            yFl2.YFl(C6653wN.m59026Sg(xmlPullParser, "CompanionClickTracking"));
                                            str5 = str5;
                                            break;
                                        case 5:
                                            com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg enumC6659Sg3 = com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg.HTML_RESOURCE;
                                            Point pointYFl3 = com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.YFl(context, iM59024Sg, iM59024Sg2, enumC6659Sg3);
                                            int i13 = pointYFl3.x;
                                            int i14 = pointYFl3.y;
                                            com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl enumC28302YFl4 = com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl.NONE;
                                            String str9 = str5;
                                            C6653wN.YFl yFl4 = yFl2;
                                            String str10 = str6;
                                            float fYFl3 = C6655tN.YFl(i10, i9, i13, i14, enumC6659Sg3, enumC28302YFl4);
                                            String strM59026Sg3 = C6653wN.m59026Sg(xmlPullParser, str4);
                                            if (TextUtils.isEmpty(strM59026Sg3) || fYFl3 <= yFl4.DSW || fYFl3 <= f4) {
                                                C6653wN.YFl(xmlPullParser, str4, 3);
                                            } else {
                                                yFl4.DSW = fYFl3;
                                                yFl4.YFl(strM59026Sg3, enumC28302YFl4, enumC6659Sg3);
                                            }
                                            yFl2 = yFl4;
                                            str5 = str9;
                                            str6 = str10;
                                            break;
                                        default:
                                            C6653wN.YFl(xmlPullParser);
                                            context2 = context;
                                            str = str4;
                                            str3 = str5;
                                            yFl = yFl2;
                                            str2 = str6;
                                            yFl2 = yFl;
                                            str5 = str3;
                                            str6 = str2;
                                            str4 = str;
                                            break;
                                    }
                                }
                                i8 = i9;
                                i7 = i10;
                                i4 = 3;
                            }
                        }
                    }
                }
                context3 = context3;
                str5 = str5;
                xmlPullParser2 = xmlPullParser2;
                str4 = str4;
            } else {
                context3 = context3;
                str5 = str5;
                xmlPullParser2 = xmlPullParser2;
                str4 = str4;
            }
            i8 = i8;
            i7 = i7;
            i3 = 2;
            i4 = 3;
        }
    }
}
