package com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl;

import android.content.Context;
import android.text.TextUtils;
import android.util.Xml;
import com.bytedance.sdk.openadsdk.core.YoT.C6655tN;
import com.bytedance.sdk.openadsdk.core.YoT.YFl.AbstractC6650Sg;
import com.bytedance.sdk.openadsdk.core.YoT.p166Sg.C6649tN;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl.wN */
/* JADX INFO: loaded from: classes10.dex */
public class C6653wN extends AbstractC6650Sg {
    public static final String DSW = null;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl.wN$YFl */
    /* JADX INFO: loaded from: classes9.dex */
    static class YFl {
        String AlY;

        /* JADX INFO: renamed from: Sg */
        com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl f66391Sg;
        String YFl;

        /* JADX INFO: renamed from: tN */
        com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg f66392tN;

        /* JADX INFO: renamed from: wN */
        final List<C6649tN> f66394wN = new ArrayList();

        /* JADX INFO: renamed from: vc */
        final List<C6649tN> f66393vc = new ArrayList();
        float DSW = Float.MIN_VALUE;

        public YFl() {
        }

        public YFl(String str, com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl enumC28302YFl, com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg enumC6659Sg) {
            YFl(str, enumC28302YFl, enumC6659Sg);
        }

        /* JADX INFO: renamed from: Sg */
        public void m59028Sg(String str) {
            this.f66393vc.add(new C6649tN.YFl(str).YFl());
        }

        public void YFl(String str) {
            this.f66394wN.add(new C6649tN.YFl(str).YFl());
        }

        public void YFl(String str, com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC28302YFl enumC28302YFl, com.bytedance.sdk.openadsdk.core.YoT.p167tN.YFl.EnumC6659Sg enumC6659Sg) {
            this.YFl = str;
            this.f66391Sg = enumC28302YFl;
            this.f66392tN = enumC6659Sg;
        }
    }

    public C6653wN(Context context, int i3, int i4) {
        super(context, i3, i4);
    }

    private static List<C6649tN> AlY(String str) {
        return YFl(str, false);
    }

    /* JADX INFO: renamed from: Sg */
    public static int m59024Sg(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: Sg */
    private com.bytedance.sdk.openadsdk.core.YoT.YFl m59025Sg(XmlPullParser xmlPullParser, List<C6649tN> list) throws Throwable {
        int i3 = 2;
        if (this.YFl >= 5) {
            YFl(xmlPullParser);
            return null;
        }
        com.bytedance.sdk.openadsdk.core.YoT.AlY alY = new com.bytedance.sdk.openadsdk.core.YoT.AlY(null);
        String str = null;
        C6655tN c6655tNYFl = null;
        while (true) {
            if (xmlPullParser.getEventType() == 3 && "Wrapper".equals(xmlPullParser.getName())) {
                com.bytedance.sdk.openadsdk.core.YoT.YFl YFl2 = YFl(str, list);
                if (YFl2 != null) {
                    if (YFl2.m59015tN() == null) {
                        YFl2.YFl(c6655tNYFl);
                    }
                    YFl2.YFl().YFl(alY);
                }
                return YFl2;
            }
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == i3) {
                String name = xmlPullParser.getName();
                name.hashCode();
                switch (name) {
                    case "VASTAdTagURI":
                        String strM59021Sg = m59021Sg(m59026Sg(xmlPullParser, "VASTAdTagURI"), list);
                        if (!TextUtils.isEmpty(strM59021Sg)) {
                            str = strM59021Sg;
                            break;
                        } else {
                            YFl(xmlPullParser, "Wrapper", 3);
                            this.f66384wN = -2;
                            return null;
                        }
                        break;
                    case "Error":
                        list.add(new C6649tN.YFl(m59026Sg(xmlPullParser, "Error")).YFl());
                        break;
                    case "TrackingEvents":
                        C6652tN.YFl(xmlPullParser, alY);
                        break;
                    case "CompanionAds":
                        c6655tNYFl = com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl.YFl.YFl(this.f66381Sg, xmlPullParser);
                        break;
                    case "ClickTracking":
                        alY.DSW(YFl(xmlPullParser, "ClickTracking"));
                        break;
                    case "Impression":
                        alY.YFl(YFl(xmlPullParser, name));
                        break;
                }
            }
            i3 = 2;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static String m59026Sg(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strTrim;
        String str2 = DSW;
        xmlPullParser.require(2, str2, str);
        if (xmlPullParser.next() == 4) {
            strTrim = xmlPullParser.getText().trim();
            xmlPullParser.nextTag();
        } else {
            strTrim = "";
        }
        xmlPullParser.require(3, str2, str);
        return strTrim;
    }

    private com.bytedance.sdk.openadsdk.core.YoT.YFl YFl(XmlPullParser xmlPullParser, List<C6649tN> list) throws Throwable {
        xmlPullParser.require(2, DSW, "VAST");
        boolean z2 = false;
        String strM59026Sg = null;
        while (xmlPullParser.next() != 1) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if ("Error".equals(name)) {
                    strM59026Sg = m59026Sg(xmlPullParser, name);
                } else if ("Ad".equals(name)) {
                    if (YFl(xmlPullParser.getAttributeValue(DSW, "sequence"))) {
                        while (true) {
                            if (xmlPullParser.next() == 3 && "Ad".equals(xmlPullParser.getName())) {
                                break;
                            }
                            if (xmlPullParser.getEventType() == 2) {
                                String name2 = xmlPullParser.getName();
                                if ("InLine".equals(name2)) {
                                    com.bytedance.sdk.openadsdk.core.YoT.YFl YFl2 = C6651Sg.YFl(this.f66381Sg, xmlPullParser, list, this.f66382tN, this.AlY);
                                    if (YFl2 != null) {
                                        if (!TextUtils.isEmpty(YFl2.DSW())) {
                                            return YFl2;
                                        }
                                        this.f66384wN = -6;
                                        return null;
                                    }
                                } else if ("Wrapper".equals(name2)) {
                                    com.bytedance.sdk.openadsdk.core.YoT.YFl yFlM59025Sg = m59025Sg(xmlPullParser, list);
                                    if (yFlM59025Sg != null) {
                                        return yFlM59025Sg;
                                    }
                                } else {
                                    YFl(xmlPullParser);
                                }
                            }
                        }
                    } else {
                        YFl(xmlPullParser);
                    }
                    z2 = true;
                } else {
                    YFl(xmlPullParser);
                }
            }
        }
        if (!z2) {
            this.f66384wN = -4;
            m59027tN(strM59026Sg);
        }
        if (this.f66384wN == 0) {
            this.f66384wN = -5;
        }
        return null;
    }

    private static List<C6649tN> YFl(String str, boolean z2) {
        return TextUtils.isEmpty(str) ? new ArrayList() : Collections.singletonList(new C6649tN.YFl(str).YFl(z2).YFl());
    }

    public static List<C6649tN> YFl(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        return AlY(m59026Sg(xmlPullParser, str));
    }

    private void YFl(com.bytedance.sdk.openadsdk.core.YoT.YFl yFl) {
        if (this.f66383vc == null) {
            this.f66383vc = new AbstractC6650Sg.YFl();
        }
        AbstractC6650Sg.YFl yFl2 = this.f66383vc;
        yFl2.YFl = this.f66384wN;
        yFl2.f66385Sg = this.YFl;
        if (yFl != null) {
            yFl2.f66386tN = yFl.YFl().f66335Sg.size() <= 0;
        }
    }

    public static void YFl(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() != 2) {
            throw new IllegalStateException();
        }
        int i3 = 1;
        while (i3 != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i3++;
            } else if (next == 3) {
                i3--;
            }
        }
    }

    public static void YFl(XmlPullParser xmlPullParser, String str, int i3) throws XmlPullParserException, IOException {
        while (xmlPullParser.getEventType() != 1) {
            if (str.equals(xmlPullParser.getName()) && xmlPullParser.getEventType() == i3) {
                return;
            } else {
                xmlPullParser.next();
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m59027tN(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C6649tN.YFl(C6649tN.YFl(Collections.singletonList(new C6649tN.YFl(str).YFl()), this.YFl > 0 ? com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl.NO_ADS_VAST_RESPONSE : com.bytedance.sdk.openadsdk.core.YoT.YFl.YFl.UNDEFINED_ERROR, -1L, null), (C6649tN.Sg) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.InputStream] */
    @Override // com.bytedance.sdk.openadsdk.core.YoT.YFl.AbstractC6650Sg
    public com.bytedance.sdk.openadsdk.core.YoT.YFl YFl(String str, List<C6649tN> list) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        this.f66384wN = 0;
        ?? r3 = 0;
        if (this.f66381Sg == null) {
            this.f66384wN = -1;
            return null;
        }
        ?? IsEmpty = TextUtils.isEmpty(str);
        try {
            if (IsEmpty != 0) {
                this.f66384wN = -2;
                return null;
            }
            try {
                byteArrayInputStream = new ByteArrayInputStream(str.getBytes(C16907C.UTF8_NAME));
                try {
                    XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                    xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
                    xmlPullParserNewPullParser.setInput(byteArrayInputStream, C16907C.UTF8_NAME);
                    xmlPullParserNewPullParser.nextTag();
                    com.bytedance.sdk.openadsdk.core.YoT.YFl YFl2 = YFl(xmlPullParserNewPullParser, list);
                    YFl(YFl2);
                    try {
                        byteArrayInputStream.close();
                    } catch (IOException unused) {
                    }
                    return YFl2;
                } catch (Exception unused2) {
                    this.f66384wN = -3;
                    YFl((com.bytedance.sdk.openadsdk.core.YoT.YFl) null);
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return null;
                }
            } catch (Exception unused4) {
                byteArrayInputStream = null;
            } catch (Throwable th) {
                th = th;
                if (r3 != 0) {
                    try {
                        r3.close();
                    } catch (IOException unused5) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            r3 = IsEmpty;
        }
    }
}
