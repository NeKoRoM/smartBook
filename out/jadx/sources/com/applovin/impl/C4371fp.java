package com.applovin.impl;

import android.text.Layout;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: renamed from: com.applovin.impl.fp */
/* JADX INFO: loaded from: classes10.dex */
public final class C4371fp extends AbstractC4329ek {

    /* JADX INFO: renamed from: p */
    private static final Pattern f54516p = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: q */
    private static final Pattern f54517q = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: r */
    private static final Pattern f54518r = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: s */
    static final Pattern f54519s = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: t */
    static final Pattern f54520t = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: u */
    private static final Pattern f54521u = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: v */
    private static final Pattern f54522v = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: w */
    private static final b f54523w = new b(30.0f, 1, 1);

    /* JADX INFO: renamed from: x */
    private static final a f54524x = new a(32, 15);

    /* JADX INFO: renamed from: o */
    private final XmlPullParserFactory f54525o;

    /* JADX INFO: renamed from: com.applovin.impl.fp$a */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        final int f54526a;

        /* JADX INFO: renamed from: b */
        final int f54527b;

        a(int i3, int i4) {
            this.f54526a = i3;
            this.f54527b = i4;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.fp$b */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class b {

        /* JADX INFO: renamed from: a */
        final float f54528a;

        /* JADX INFO: renamed from: b */
        final int f54529b;

        /* JADX INFO: renamed from: c */
        final int f54530c;

        b(float f3, int i3, int i4) {
            this.f54528a = f3;
            this.f54529b = i3;
            this.f54530c = i4;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.fp$c */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class c {

        /* JADX INFO: renamed from: a */
        final int f54531a;

        /* JADX INFO: renamed from: b */
        final int f54532b;

        c(int i3, int i4) {
            this.f54531a = i3;
            this.f54532b = i4;
        }
    }

    public C4371fp() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f54525o = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e3) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e3);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x00b6  */
    /* JADX INFO: renamed from: a */
    private static long m48106a(String str, b bVar) throws C4837pl {
        double d3;
        double d4;
        byte b3 = 4;
        Matcher matcher = f54516p.matcher(str);
        if (matcher.matches()) {
            double d5 = (Long.parseLong((String) AbstractC4198b1.m46363a((Object) matcher.group(1))) * 3600) + (Long.parseLong((String) AbstractC4198b1.m46363a((Object) matcher.group(2))) * 60) + Long.parseLong((String) AbstractC4198b1.m46363a((Object) matcher.group(3)));
            String strGroup = matcher.group(4);
            double d6 = d5 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d7 = d6 + (strGroup2 != null ? Long.parseLong(strGroup2) / bVar.f54528a : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) ((d7 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) bVar.f54529b)) / ((double) bVar.f54528a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f54517q.matcher(str);
        if (!matcher2.matches()) {
            throw new C4837pl("Malformed time expression: " + str);
        }
        double d8 = Double.parseDouble((String) AbstractC4198b1.m46363a((Object) matcher2.group(1)));
        String str2 = (String) AbstractC4198b1.m46363a((Object) matcher2.group(2));
        str2.hashCode();
        switch (str2.hashCode()) {
            case 102:
                if (!str2.equals("f")) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case 104:
                if (!str2.equals("h")) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR /* 109 */:
                if (!str2.equals("m")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 116:
                if (!str2.equals("t")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 3494:
                if (!str2.equals("ms")) {
                    b3 = -1;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                d3 = bVar.f54528a;
                d8 /= d3;
                return (long) (d8 * 1000000.0d);
            case 1:
                d4 = 3600.0d;
                break;
            case 2:
                d4 = 60.0d;
                break;
            case 3:
                d3 = bVar.f54530c;
                d8 /= d3;
                return (long) (d8 * 1000000.0d);
            case 4:
                d3 = 1000.0d;
                d8 /= d3;
                return (long) (d8 * 1000000.0d);
            default:
                return (long) (d8 * 1000000.0d);
        }
        d8 *= d4;
        return (long) (d8 * 1000000.0d);
    }

    /* JADX INFO: renamed from: a */
    private static a m48107a(XmlPullParser xmlPullParser, a aVar) throws C4837pl {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = f54522v.matcher(attributeValue);
        if (!matcher.matches()) {
            AbstractC4791oc.m50452d("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
        try {
            int i3 = Integer.parseInt((String) AbstractC4198b1.m46363a((Object) matcher.group(1)));
            int i4 = Integer.parseInt((String) AbstractC4198b1.m46363a((Object) matcher.group(2)));
            if (i3 != 0 && i4 != 0) {
                return new a(i3, i4);
            }
            throw new C4837pl("Invalid cell resolution " + i3 + " " + i4);
        } catch (NumberFormatException unused) {
            AbstractC4791oc.m50452d("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return aVar;
        }
    }

    /* JADX INFO: renamed from: a */
    private static b m48108a(XmlPullParser xmlPullParser) throws C4837pl {
        float f3;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i3 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrM53956a = AbstractC5288xp.m53956a(attributeValue2, " ");
            if (strArrM53956a.length != 2) {
                throw new C4837pl("frameRateMultiplier doesn't have 2 parts");
            }
            f3 = Integer.parseInt(strArrM53956a[0]) / Integer.parseInt(strArrM53956a[1]);
        } else {
            f3 = 1.0f;
        }
        b bVar = f54523w;
        int i4 = bVar.f54529b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i4 = Integer.parseInt(attributeValue3);
        }
        int i5 = bVar.f54530c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i5 = Integer.parseInt(attributeValue4);
        }
        return new b(i3 * f3, i4, i5);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:6:0x0039  */
    /* JADX INFO: renamed from: a */
    private static C4408gp m48109a(XmlPullParser xmlPullParser, C4408gp c4408gp, Map map, b bVar) throws C4837pl {
        long j3;
        long j4;
        int attributeCount = xmlPullParser.getAttributeCount();
        C4518jp c4518jpM48112a = m48112a(xmlPullParser, (C4518jp) null);
        String strSubstring = null;
        String str = "";
        long jM48106a = C16907C.TIME_UNSET;
        long jM48106a2 = C16907C.TIME_UNSET;
        long jM48106a3 = C16907C.TIME_UNSET;
        String[] strArr = null;
        for (int i3 = 0; i3 < attributeCount; i3++) {
            String attributeName = xmlPullParser.getAttributeName(i3);
            String attributeValue = xmlPullParser.getAttributeValue(i3);
            attributeName.hashCode();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    break;
                case "dur":
                    jM48106a3 = m48106a(attributeValue, bVar);
                    break;
                case "end":
                    jM48106a2 = m48106a(attributeValue, bVar);
                    break;
                case "begin":
                    jM48106a = m48106a(attributeValue, bVar);
                    break;
                case "style":
                    String[] strArrM48120d = m48120d(attributeValue);
                    if (strArrM48120d.length > 0) {
                        strArr = strArrM48120d;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
        }
        if (c4408gp != null) {
            long j5 = c4408gp.f54782d;
            j3 = C16907C.TIME_UNSET;
            if (j5 != C16907C.TIME_UNSET) {
                if (jM48106a != C16907C.TIME_UNSET) {
                    jM48106a += j5;
                }
                if (jM48106a2 != C16907C.TIME_UNSET) {
                    jM48106a2 += j5;
                }
            }
        } else {
            j3 = C16907C.TIME_UNSET;
        }
        long j6 = jM48106a;
        if (jM48106a2 != j3) {
            j4 = jM48106a2;
        } else if (jM48106a3 != j3) {
            j4 = j6 + jM48106a3;
        } else if (c4408gp != null) {
            long j7 = c4408gp.f54783e;
            if (j7 != j3) {
                j4 = j7;
            } else {
                j4 = jM48106a2;
            }
        } else {
            j4 = jM48106a2;
        }
        return C4408gp.m48331a(xmlPullParser.getName(), j6, j4, c4518jpM48112a, strArr, str, strSubstring, c4408gp);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:44:0x016d  */
    /* JADX WARN: Code duplicated, block: B:49:0x018f  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ba  */
    /* JADX INFO: renamed from: a */
    private static C4445hp m48110a(XmlPullParser xmlPullParser, a aVar, c cVar) {
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        int i3;
        int i4;
        byte b3 = 0;
        String strM48357a = AbstractC4411gs.m48357a(xmlPullParser, "id");
        if (strM48357a == null) {
            return null;
        }
        String strM48357a2 = AbstractC4411gs.m48357a(xmlPullParser, "origin");
        if (strM48357a2 == null) {
            AbstractC4791oc.m50452d("TtmlDecoder", "Ignoring region without an origin");
            return null;
        }
        Pattern pattern = f54520t;
        Matcher matcher = pattern.matcher(strM48357a2);
        Pattern pattern2 = f54521u;
        Matcher matcher2 = pattern2.matcher(strM48357a2);
        if (matcher.matches()) {
            try {
                float f8 = Float.parseFloat((String) AbstractC4198b1.m46363a((Object) matcher.group(1))) / 100.0f;
                f3 = Float.parseFloat((String) AbstractC4198b1.m46363a((Object) matcher.group(2))) / 100.0f;
                f4 = f8;
            } catch (NumberFormatException unused) {
                AbstractC4791oc.m50452d("TtmlDecoder", "Ignoring region with malformed origin: " + strM48357a2);
                return null;
            }
        } else {
            if (!matcher2.matches()) {
                AbstractC4791oc.m50452d("TtmlDecoder", "Ignoring region with unsupported origin: " + strM48357a2);
                return null;
            }
            if (cVar == null) {
                AbstractC4791oc.m50452d("TtmlDecoder", "Ignoring region with missing tts:extent: " + strM48357a2);
                return null;
            }
            try {
                int i5 = Integer.parseInt((String) AbstractC4198b1.m46363a((Object) matcher2.group(1)));
                int i6 = Integer.parseInt((String) AbstractC4198b1.m46363a((Object) matcher2.group(2)));
                f4 = i5 / cVar.f54531a;
                f3 = i6 / cVar.f54532b;
            } catch (NumberFormatException unused2) {
                AbstractC4791oc.m50452d("TtmlDecoder", "Ignoring region with malformed origin: " + strM48357a2);
                return null;
            }
        }
        String strM48357a3 = AbstractC4411gs.m48357a(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
        if (strM48357a3 == null) {
            AbstractC4791oc.m50452d("TtmlDecoder", "Ignoring region without an extent");
            return null;
        }
        Matcher matcher3 = pattern.matcher(strM48357a3);
        Matcher matcher4 = pattern2.matcher(strM48357a3);
        if (matcher3.matches()) {
            try {
                f5 = Float.parseFloat((String) AbstractC4198b1.m46363a((Object) matcher3.group(1))) / 100.0f;
                f6 = Float.parseFloat((String) AbstractC4198b1.m46363a((Object) matcher3.group(2))) / 100.0f;
            } catch (NumberFormatException unused3) {
                AbstractC4791oc.m50452d("TtmlDecoder", "Ignoring region with malformed extent: " + strM48357a2);
                return null;
            }
        } else {
            if (!matcher4.matches()) {
                AbstractC4791oc.m50452d("TtmlDecoder", "Ignoring region with unsupported extent: " + strM48357a2);
                return null;
            }
            if (cVar == null) {
                AbstractC4791oc.m50452d("TtmlDecoder", "Ignoring region with missing tts:extent: " + strM48357a2);
                return null;
            }
            try {
                int i7 = Integer.parseInt((String) AbstractC4198b1.m46363a((Object) matcher4.group(1)));
                int i8 = Integer.parseInt((String) AbstractC4198b1.m46363a((Object) matcher4.group(2)));
                f5 = i7 / cVar.f54531a;
                f6 = i8 / cVar.f54532b;
            } catch (NumberFormatException unused4) {
                AbstractC4791oc.m50452d("TtmlDecoder", "Ignoring region with malformed extent: " + strM48357a2);
                return null;
            }
        }
        String strM48357a4 = AbstractC4411gs.m48357a(xmlPullParser, TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
        if (strM48357a4 != null) {
            String lowerCase = Ascii.toLowerCase(strM48357a4);
            lowerCase.hashCode();
            if (lowerCase.equals(TtmlNode.CENTER)) {
                f7 = f3 + (f6 / 2.0f);
                i3 = 1;
            } else if (lowerCase.equals("after")) {
                f7 = f3 + f6;
                i3 = 2;
            } else {
                f7 = f3;
                i3 = 0;
            }
        } else {
            f7 = f3;
            i3 = 0;
        }
        float f9 = 1.0f / aVar.f54527b;
        String strM48357a5 = AbstractC4411gs.m48357a(xmlPullParser, "writingMode");
        if (strM48357a5 != null) {
            String lowerCase2 = Ascii.toLowerCase(strM48357a5);
            lowerCase2.hashCode();
            switch (lowerCase2.hashCode()) {
                case 3694:
                    if (!lowerCase2.equals("tb")) {
                        b3 = -1;
                    }
                    break;
                case 3553396:
                    if (!lowerCase2.equals("tblr")) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                case 3553576:
                    if (!lowerCase2.equals("tbrl")) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            switch (b3) {
                case 0:
                case 1:
                    i4 = 2;
                    break;
                case 2:
                    i4 = 1;
                    break;
                default:
                    i4 = Integer.MIN_VALUE;
                    break;
            }
        } else {
            i4 = Integer.MIN_VALUE;
        }
        return new C4445hp(strM48357a, f4, f7, 0, i3, f5, f6, 1, f9, i4);
    }

    /* JADX INFO: renamed from: a */
    private static C4518jp m48111a(C4518jp c4518jp) {
        return c4518jp == null ? new C4518jp() : c4518jp;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:136:0x027c  */
    /* JADX WARN: Code duplicated, block: B:6:0x0022  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d8  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    private static C4518jp m48112a(XmlPullParser xmlPullParser, C4518jp c4518jp) {
        byte b3;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            String attributeValue = xmlPullParser.getAttributeValue(i3);
            String attributeName = xmlPullParser.getAttributeName(i3);
            attributeName.hashCode();
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_FONT_STYLE)) {
                        b3 = 0;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -1224696685:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_FONT_FAMILY)) {
                        b3 = 1;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -1065511464:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
                        b3 = 2;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -879295043:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_TEXT_DECORATION)) {
                        b3 = 3;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -734428249:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_FONT_WEIGHT)) {
                        b3 = 4;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3355:
                    if (attributeName.equals("id")) {
                        b3 = 5;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 3511770:
                    if (attributeName.equals("ruby")) {
                        b3 = 6;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 94842723:
                    if (attributeName.equals("color")) {
                        b3 = 7;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 109403361:
                    if (attributeName.equals("shear")) {
                        b3 = 8;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 110138194:
                    if (attributeName.equals("textCombine")) {
                        b3 = 9;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 365601008:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_FONT_SIZE)) {
                        b3 = 10;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 921125321:
                    if (attributeName.equals("textEmphasis")) {
                        b3 = Ascii.f52493VT;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 1115953443:
                    if (attributeName.equals("rubyPosition")) {
                        b3 = Ascii.f52482FF;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 1287124693:
                    if (attributeName.equals(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                        b3 = Ascii.f52480CR;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 1754920356:
                    if (attributeName.equals("multiRowAlign")) {
                        b3 = Ascii.f52490SO;
                    } else {
                        b3 = -1;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            switch (b3) {
                case 0:
                    c4518jp = m48111a(c4518jp).m49118b(TtmlNode.ITALIC.equalsIgnoreCase(attributeValue));
                    break;
                case 1:
                    c4518jp = m48111a(c4518jp).m49111a(attributeValue);
                    break;
                case 2:
                    c4518jp = m48111a(c4518jp).m49116b(m48117b(attributeValue));
                    break;
                case 3:
                    String lowerCase = Ascii.toLowerCase(attributeValue);
                    lowerCase.hashCode();
                    switch (lowerCase) {
                        case "nounderline":
                            c4518jp = m48111a(c4518jp).m49127e(false);
                            break;
                        case "underline":
                            c4518jp = m48111a(c4518jp).m49127e(true);
                            break;
                        case "nolinethrough":
                            c4518jp = m48111a(c4518jp).m49120c(false);
                            break;
                        case "linethrough":
                            c4518jp = m48111a(c4518jp).m49120c(true);
                            break;
                    }
                    break;
                case 4:
                    c4518jp = m48111a(c4518jp).m49112a(TtmlNode.BOLD.equalsIgnoreCase(attributeValue));
                    break;
                case 5:
                    if (TtmlNode.TAG_STYLE.equals(xmlPullParser.getName())) {
                        c4518jp = m48111a(c4518jp).m49117b(attributeValue);
                    }
                    break;
                case 6:
                    String lowerCase2 = Ascii.toLowerCase(attributeValue);
                    lowerCase2.hashCode();
                    switch (lowerCase2) {
                        case "baseContainer":
                        case "base":
                            c4518jp = m48111a(c4518jp).m49126e(2);
                            break;
                        case "container":
                            c4518jp = m48111a(c4518jp).m49126e(1);
                            break;
                        case "delimiter":
                            c4518jp = m48111a(c4518jp).m49126e(4);
                            break;
                        case "textContainer":
                        case "text":
                            c4518jp = m48111a(c4518jp).m49126e(3);
                            break;
                    }
                    break;
                case 7:
                    c4518jp = m48111a(c4518jp);
                    try {
                        c4518jp.m49115b(AbstractC4936s3.m51402b(attributeValue));
                    } catch (IllegalArgumentException unused) {
                        AbstractC4791oc.m50452d("TtmlDecoder", "Failed parsing color value: " + attributeValue);
                    }
                    break;
                case 8:
                    c4518jp = m48111a(c4518jp).m49114b(m48119c(attributeValue));
                    break;
                case 9:
                    String lowerCase3 = Ascii.toLowerCase(attributeValue);
                    lowerCase3.hashCode();
                    if (lowerCase3.equals("all")) {
                        c4518jp = m48111a(c4518jp).m49124d(true);
                    } else if (lowerCase3.equals("none")) {
                        c4518jp = m48111a(c4518jp).m49124d(false);
                    }
                    break;
                case 10:
                    try {
                        c4518jp = m48111a(c4518jp);
                        m48114a(attributeValue, c4518jp);
                    } catch (C4837pl unused2) {
                        AbstractC4791oc.m50452d("TtmlDecoder", "Failed parsing fontSize value: " + attributeValue);
                    }
                    break;
                case 11:
                    c4518jp = m48111a(c4518jp).m49110a(C5286xn.m53909a(attributeValue));
                    break;
                case 12:
                    String lowerCase4 = Ascii.toLowerCase(attributeValue);
                    lowerCase4.hashCode();
                    if (lowerCase4.equals("before")) {
                        c4518jp = m48111a(c4518jp).m49123d(1);
                    } else if (lowerCase4.equals("after")) {
                        c4518jp = m48111a(c4518jp).m49123d(2);
                    }
                    break;
                case 13:
                    c4518jp = m48111a(c4518jp);
                    try {
                        c4518jp.m49107a(AbstractC4936s3.m51402b(attributeValue));
                    } catch (IllegalArgumentException unused3) {
                        AbstractC4791oc.m50452d("TtmlDecoder", "Failed parsing background value: " + attributeValue);
                    }
                    break;
                case 14:
                    c4518jp = m48111a(c4518jp).m49108a(m48117b(attributeValue));
                    break;
            }
        }
        return c4518jp;
    }

    /* JADX INFO: renamed from: a */
    private static Map m48113a(XmlPullParser xmlPullParser, Map map, a aVar, c cVar, Map map2, Map map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (AbstractC4411gs.m48361c(xmlPullParser, TtmlNode.TAG_STYLE)) {
                String strM48357a = AbstractC4411gs.m48357a(xmlPullParser, TtmlNode.TAG_STYLE);
                C4518jp c4518jpM48112a = m48112a(xmlPullParser, new C4518jp());
                if (strM48357a != null) {
                    for (String str : m48120d(strM48357a)) {
                        c4518jpM48112a.m49109a((C4518jp) map.get(str));
                    }
                }
                String strM49128f = c4518jpM48112a.m49128f();
                if (strM49128f != null) {
                    map.put(strM49128f, c4518jpM48112a);
                }
            } else if (AbstractC4411gs.m48361c(xmlPullParser, TtmlNode.TAG_REGION)) {
                C4445hp c4445hpM48110a = m48110a(xmlPullParser, aVar, cVar);
                if (c4445hpM48110a != null) {
                    map2.put(c4445hpM48110a.f54989a, c4445hpM48110a);
                }
            } else if (AbstractC4411gs.m48361c(xmlPullParser, TtmlNode.TAG_METADATA)) {
                m48115a(xmlPullParser, map3);
            }
        } while (!AbstractC4411gs.m48360b(xmlPullParser, TtmlNode.TAG_HEAD));
        return map;
    }

    /* JADX INFO: renamed from: a */
    private static void m48114a(String str, C4518jp c4518jp) throws C4837pl {
        Matcher matcher;
        String[] strArrM53956a = AbstractC5288xp.m53956a(str, "\\s+");
        if (strArrM53956a.length == 1) {
            matcher = f54518r.matcher(str);
        } else {
            if (strArrM53956a.length != 2) {
                throw new C4837pl("Invalid number of entries for fontSize: " + strArrM53956a.length + ".");
            }
            matcher = f54518r.matcher(strArrM53956a[1]);
            AbstractC4791oc.m50452d("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new C4837pl("Invalid expression for fontSize: '" + str + "'.");
        }
        String str2 = (String) AbstractC4198b1.m46363a((Object) matcher.group(3));
        str2.hashCode();
        switch (str2) {
            case "%":
                c4518jp.m49119c(3);
                break;
            case "em":
                c4518jp.m49119c(2);
                break;
            case "px":
                c4518jp.m49119c(1);
                break;
            default:
                throw new C4837pl("Invalid unit for fontSize: '" + str2 + "'.");
        }
        c4518jp.m49106a(Float.parseFloat((String) AbstractC4198b1.m46363a((Object) matcher.group(1))));
    }

    /* JADX INFO: renamed from: a */
    private static void m48115a(XmlPullParser xmlPullParser, Map map) throws XmlPullParserException, IOException {
        String strM48357a;
        do {
            xmlPullParser.next();
            if (AbstractC4411gs.m48361c(xmlPullParser, "image") && (strM48357a = AbstractC4411gs.m48357a(xmlPullParser, "id")) != null) {
                map.put(strM48357a, xmlPullParser.nextText());
            }
        } while (!AbstractC4411gs.m48360b(xmlPullParser, TtmlNode.TAG_METADATA));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m48116a(String str) {
        return str.equals(TtmlNode.TAG_TT) || str.equals(TtmlNode.TAG_HEAD) || str.equals("body") || str.equals(TtmlNode.TAG_DIV) || str.equals(TtmlNode.TAG_P) || str.equals(TtmlNode.TAG_SPAN) || str.equals(TtmlNode.TAG_BR) || str.equals(TtmlNode.TAG_STYLE) || str.equals(TtmlNode.TAG_STYLING) || str.equals(TtmlNode.TAG_LAYOUT) || str.equals(TtmlNode.TAG_REGION) || str.equals(TtmlNode.TAG_METADATA) || str.equals("image") || str.equals("data") || str.equals("information");
    }

    /* JADX INFO: renamed from: b */
    private static Layout.Alignment m48117b(String str) {
        String lowerCase = Ascii.toLowerCase(str);
        lowerCase.hashCode();
        switch (lowerCase) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static c m48118b(XmlPullParser xmlPullParser) {
        String strM48357a = AbstractC4411gs.m48357a(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
        if (strM48357a == null) {
            return null;
        }
        Matcher matcher = f54521u.matcher(strM48357a);
        if (!matcher.matches()) {
            AbstractC4791oc.m50452d("TtmlDecoder", "Ignoring non-pixel tts extent: " + strM48357a);
            return null;
        }
        try {
            return new c(Integer.parseInt((String) AbstractC4198b1.m46363a((Object) matcher.group(1))), Integer.parseInt((String) AbstractC4198b1.m46363a((Object) matcher.group(2))));
        } catch (NumberFormatException unused) {
            AbstractC4791oc.m50452d("TtmlDecoder", "Ignoring malformed tts extent: " + strM48357a);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static float m48119c(String str) {
        Matcher matcher = f54519s.matcher(str);
        if (!matcher.matches()) {
            AbstractC4791oc.m50452d("TtmlDecoder", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) AbstractC4198b1.m46363a((Object) matcher.group(1)))));
        } catch (NumberFormatException e3) {
            AbstractC4791oc.m50451c("TtmlDecoder", "Failed to parse shear: " + str, e3);
            return Float.MAX_VALUE;
        }
    }

    /* JADX INFO: renamed from: d */
    private static String[] m48120d(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : AbstractC5288xp.m53956a(strTrim, "\\s+");
    }

    @Override // com.applovin.impl.AbstractC4329ek
    /* JADX INFO: renamed from: a */
    protected InterfaceC4763nl mo47658a(byte[] bArr, int i3, boolean z2) throws C4837pl {
        b bVar;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f54525o.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new C4445hp(""));
            c cVarM48118b = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i3), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            b bVarM48108a = f54523w;
            a aVarM48107a = f54524x;
            C4555kp c4555kp = null;
            int i4 = 0;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                C4408gp c4408gp = (C4408gp) arrayDeque.peek();
                if (i4 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if (TtmlNode.TAG_TT.equals(name)) {
                            bVarM48108a = m48108a(xmlPullParserNewPullParser);
                            aVarM48107a = m48107a(xmlPullParserNewPullParser, f54524x);
                            cVarM48118b = m48118b(xmlPullParserNewPullParser);
                        }
                        c cVar = cVarM48118b;
                        b bVar2 = bVarM48108a;
                        a aVar = aVarM48107a;
                        if (m48116a(name)) {
                            if (TtmlNode.TAG_HEAD.equals(name)) {
                                bVar = bVar2;
                                m48113a(xmlPullParserNewPullParser, map, aVar, cVar, map2, map3);
                            } else {
                                bVar = bVar2;
                                try {
                                    C4408gp c4408gpM48109a = m48109a(xmlPullParserNewPullParser, c4408gp, map2, bVar);
                                    arrayDeque.push(c4408gpM48109a);
                                    if (c4408gp != null) {
                                        c4408gp.m48341a(c4408gpM48109a);
                                    }
                                } catch (C4837pl e3) {
                                    AbstractC4791oc.m50451c("TtmlDecoder", "Suppressing parser error", e3);
                                    bVarM48108a = bVar;
                                    cVarM48118b = cVar;
                                    aVarM48107a = aVar;
                                    i4++;
                                }
                            }
                            bVarM48108a = bVar;
                            cVarM48118b = cVar;
                            aVarM48107a = aVar;
                        } else {
                            AbstractC4791oc.m50450c("TtmlDecoder", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            bVar = bVar2;
                        }
                        bVarM48108a = bVar;
                        cVarM48118b = cVar;
                        aVarM48107a = aVar;
                        i4++;
                    } else if (eventType == 4) {
                        ((C4408gp) AbstractC4198b1.m46363a(c4408gp)).m48341a(C4408gp.m48330a(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals(TtmlNode.TAG_TT)) {
                            c4555kp = new C4555kp((C4408gp) AbstractC4198b1.m46363a((C4408gp) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i4++;
                } else if (eventType == 3) {
                    i4--;
                }
                xmlPullParserNewPullParser.next();
            }
            if (c4555kp != null) {
                return c4555kp;
            }
            throw new C4837pl("No TTML subtitles found");
        } catch (IOException e4) {
            throw new IllegalStateException("Unexpected error when reading input.", e4);
        } catch (XmlPullParserException e5) {
            throw new C4837pl("Unable to decode source", e5);
        }
    }
}
