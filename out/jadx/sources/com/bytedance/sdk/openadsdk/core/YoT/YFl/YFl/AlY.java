package com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.YoT.C6654nc;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class AlY {
    public static Set<C6654nc> YFl(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        C6654nc c6654ncYFl;
        if (xmlPullParser == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Verification".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(C6653wN.DSW, "vendor");
                    String strM59026Sg = null;
                    String strM59026Sg2 = null;
                    String strM59026Sg3 = null;
                    while (true) {
                        if (xmlPullParser.getEventType() != 3 || !"Verification".equals(xmlPullParser.getName())) {
                            xmlPullParser.next();
                            if (xmlPullParser.getEventType() == 2) {
                                String name = xmlPullParser.getName();
                                name.hashCode();
                                switch (name) {
                                    case "Tracking":
                                        if (!"verificationNotExecuted".equals(xmlPullParser.getAttributeValue(C6653wN.DSW, NotificationCompat.CATEGORY_EVENT))) {
                                            break;
                                        } else {
                                            strM59026Sg3 = C6653wN.m59026Sg(xmlPullParser, "Tracking");
                                            break;
                                        }
                                        break;
                                    case "JavaScriptResource":
                                        if (!CampaignEx.KEY_OMID.equals(xmlPullParser.getAttributeValue(C6653wN.DSW, "apiFramework"))) {
                                            break;
                                        } else {
                                            strM59026Sg = C6653wN.m59026Sg(xmlPullParser, "JavaScriptResource");
                                            break;
                                        }
                                        break;
                                    case "VerificationParameters":
                                        strM59026Sg2 = C6653wN.m59026Sg(xmlPullParser, "VerificationParameters");
                                        break;
                                }
                            }
                        } else if (!TextUtils.isEmpty(strM59026Sg) && (c6654ncYFl = C6654nc.YFl(CampaignEx.KEY_OMID, strM59026Sg, attributeValue, strM59026Sg2, strM59026Sg3)) != null) {
                            hashSet.add(c6654ncYFl);
                        }
                    }
                } else {
                    C6653wN.YFl(xmlPullParser);
                }
            }
        }
        return hashSet;
    }
}
