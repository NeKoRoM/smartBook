package com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.YoT.p166Sg.C6649tN;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl.Sg */
/* JADX INFO: loaded from: classes10.dex */
public class C6651Sg {
    public static com.bytedance.sdk.openadsdk.core.YoT.YFl YFl(Context context, XmlPullParser xmlPullParser, List<C6649tN> list, int i3, double d3) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, C6653wN.DSW, "InLine");
        com.bytedance.sdk.openadsdk.core.YoT.YFl yFl = new com.bytedance.sdk.openadsdk.core.YoT.YFl();
        while (true) {
            if (xmlPullParser.next() == 3 && "InLine".equals(xmlPullParser.getName())) {
                yFl.YFl().m58988nc(list);
                return yFl;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                switch (name) {
                    case "AdVerifications":
                        yFl.YFl(AlY.YFl(xmlPullParser));
                        continue;
                        break;
                    case "Creatives":
                        if (!TextUtils.isEmpty(yFl.DSW()) && yFl.m59015tN() != null) {
                            break;
                        } else {
                            while (xmlPullParser.next() != 3) {
                                if (xmlPullParser.getEventType() == 2) {
                                    if ("Creative".equals(xmlPullParser.getName())) {
                                        YFl(context, xmlPullParser, yFl, i3, d3);
                                    } else {
                                        C6653wN.YFl(xmlPullParser);
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    case "Description":
                        yFl.m59012Sg(C6653wN.m59026Sg(xmlPullParser, name));
                        continue;
                        break;
                    case "Error":
                        list.addAll(C6653wN.YFl(xmlPullParser, name));
                        continue;
                        break;
                    case "Extensions":
                        while (true) {
                            if (xmlPullParser.getEventType() == 3 && "Extensions".equals(xmlPullParser.getName())) {
                                continue;
                                break;
                            } else {
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == 2 && "AdVerifications".equals(xmlPullParser.getName())) {
                                    yFl.YFl(AlY.YFl(xmlPullParser));
                                }
                            }
                        }
                        break;
                    case "AdTitle":
                        yFl.YFl(C6653wN.m59026Sg(xmlPullParser, name));
                        continue;
                        break;
                    case "Impression":
                        yFl.YFl().YFl(C6653wN.YFl(xmlPullParser, name));
                        continue;
                        break;
                }
                C6653wN.YFl(xmlPullParser);
            }
        }
    }

    public static void YFl(Context context, XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.YoT.YFl yFl, int i3, double d3) throws XmlPullParserException, IOException {
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Linear".equals(xmlPullParser.getName()) && TextUtils.isEmpty(yFl.DSW())) {
                    C6652tN.YFl(xmlPullParser, yFl, i3, d3);
                } else if ("CompanionAds".equals(xmlPullParser.getName()) && yFl.m59015tN() == null) {
                    yFl.YFl(YFl.YFl(context, xmlPullParser));
                } else {
                    C6653wN.YFl(xmlPullParser);
                }
            }
        }
    }
}
