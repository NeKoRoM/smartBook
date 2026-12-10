package com.yandex.mobile.ads.impl;

import android.text.Layout;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes8.dex */
public final class i02 extends as1 {

    /* JADX INFO: renamed from: n */
    private static final Pattern f153408n = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: o */
    private static final Pattern f153409o = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: p */
    private static final Pattern f153410p = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: q */
    static final Pattern f153411q = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: r */
    static final Pattern f153412r = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: s */
    private static final Pattern f153413s = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: t */
    private static final Pattern f153414t = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: u */
    private static final C21761b f153415u = new C21761b(30.0f, 1, 1);

    /* JADX INFO: renamed from: v */
    private static final C21760a f153416v = new C21760a(15);

    /* JADX INFO: renamed from: m */
    private final XmlPullParserFactory f153417m;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i02$a */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class C21760a {

        /* JADX INFO: renamed from: a */
        final int f153418a;

        C21760a(int i3) {
            this.f153418a = i3;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i02$b */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class C21761b {

        /* JADX INFO: renamed from: a */
        final float f153419a;

        /* JADX INFO: renamed from: b */
        final int f153420b;

        /* JADX INFO: renamed from: c */
        final int f153421c;

        C21761b(float f3, int i3, int i4) {
            this.f153419a = f3;
            this.f153420b = i3;
            this.f153421c = i4;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i02$c */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class C21762c {

        /* JADX INFO: renamed from: a */
        final int f153422a;

        /* JADX INFO: renamed from: b */
        final int f153423b;

        C21762c(int i3, int i4) {
            this.f153422a = i3;
            this.f153423b = i4;
        }
    }

    public i02() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f153417m = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e3) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e3);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x00a4  */
    /* JADX INFO: renamed from: a */
    private static long m137168a(String str, C21761b c21761b) throws mw1 {
        double d3;
        double d4;
        byte b3 = 4;
        Matcher matcher = f153408n.matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            double d5 = Long.parseLong(strGroup) * 3600;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            double d6 = d5 + (Long.parseLong(strGroup2) * 60);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            double d7 = d6 + Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d8 = d7 + (strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d);
            String strGroup5 = matcher.group(5);
            double d9 = d8 + (strGroup5 != null ? Long.parseLong(strGroup5) / c21761b.f153419a : 0.0d);
            String strGroup6 = matcher.group(6);
            return (long) ((d9 + (strGroup6 != null ? (Long.parseLong(strGroup6) / ((double) c21761b.f153420b)) / ((double) c21761b.f153419a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f153409o.matcher(str);
        if (!matcher2.matches()) {
            throw new mw1("Malformed time expression: " + str);
        }
        String strGroup7 = matcher2.group(1);
        strGroup7.getClass();
        double d10 = Double.parseDouble(strGroup7);
        String strGroup8 = matcher2.group(2);
        strGroup8.getClass();
        switch (strGroup8.hashCode()) {
            case 102:
                if (!strGroup8.equals("f")) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case 104:
                if (!strGroup8.equals("h")) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR /* 109 */:
                if (!strGroup8.equals("m")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 116:
                if (!strGroup8.equals("t")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 3494:
                if (!strGroup8.equals("ms")) {
                    b3 = -1;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                d3 = c21761b.f153419a;
                d10 /= d3;
                return (long) (d10 * 1000000.0d);
            case 1:
                d4 = 3600.0d;
                break;
            case 2:
                d4 = 60.0d;
                break;
            case 3:
                d3 = c21761b.f153421c;
                d10 /= d3;
                return (long) (d10 * 1000000.0d);
            case 4:
                d3 = 1000.0d;
                d10 /= d3;
                return (long) (d10 * 1000000.0d);
            default:
                return (long) (d10 * 1000000.0d);
        }
        d10 *= d4;
        return (long) (d10 * 1000000.0d);
    }

    /* JADX INFO: renamed from: a */
    private static C21760a m137169a(XmlPullParser xmlPullParser, C21760a c21760a) throws mw1 {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return c21760a;
        }
        Matcher matcher = f153414t.matcher(attributeValue);
        if (!matcher.matches()) {
            oo0.m139506d("TtmlDecoder", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return c21760a;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i3 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            int i4 = Integer.parseInt(strGroup2);
            if (i3 != 0 && i4 != 0) {
                return new C21760a(i4);
            }
            throw new mw1("Invalid cell resolution " + i3 + " " + i4);
        } catch (NumberFormatException unused) {
            oo0.m139506d("TtmlDecoder", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return c21760a;
        }
    }

    /* JADX INFO: renamed from: a */
    private static C21761b m137170a(XmlPullParser xmlPullParser) throws mw1 {
        float f3;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i3 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i4 = u12.f159069a;
            String[] strArrSplit = attributeValue2.split(" ", -1);
            if (strArrSplit.length != 2) {
                throw new mw1("frameRateMultiplier doesn't have 2 parts");
            }
            f3 = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
        } else {
            f3 = 1.0f;
        }
        C21761b c21761b = f153415u;
        int i5 = c21761b.f153420b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i5 = Integer.parseInt(attributeValue3);
        }
        int i6 = c21761b.f153421c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i6 = Integer.parseInt(attributeValue4);
        }
        return new C21761b(i3 * f3, i5, i6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x008d A[PHI: r13
      0x008d: PHI (r13v2 java.lang.String) = (r13v1 java.lang.String), (r13v1 java.lang.String), (r13v1 java.lang.String), (r13v5 java.lang.String) binds: [B:31:0x007d, B:43:0x00a9, B:34:0x0087, B:35:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:6:0x003a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0107  */
    /* JADX INFO: renamed from: a */
    private static j02 m137171a(XmlPullParser xmlPullParser, @Nullable j02 j02Var, HashMap map, C21761b c21761b) throws mw1 {
        long j3;
        long j4;
        String[] strArrSplit;
        int attributeCount = xmlPullParser.getAttributeCount();
        m02 m02VarM137173a = m137173a(xmlPullParser, (m02) null);
        String strSubstring = null;
        String str = "";
        long jM137168a = C16907C.TIME_UNSET;
        long jM137168a2 = C16907C.TIME_UNSET;
        long jM137168a3 = C16907C.TIME_UNSET;
        String[] strArr = null;
        for (int i3 = 0; i3 < attributeCount; i3++) {
            String attributeName = xmlPullParser.getAttributeName(i3);
            String attributeValue = xmlPullParser.getAttributeValue(i3);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        break;
                    } else {
                        break;
                    }
                    break;
                case "dur":
                    jM137168a3 = m137168a(attributeValue, c21761b);
                    break;
                case "end":
                    jM137168a2 = m137168a(attributeValue, c21761b);
                    break;
                case "begin":
                    jM137168a = m137168a(attributeValue, c21761b);
                    break;
                case "style":
                    String strTrim = attributeValue.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        int i4 = u12.f159069a;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    if (strArrSplit.length > 0) {
                        strArr = strArrSplit;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                    }
                    break;
                default:
                    break;
            }
        }
        if (j02Var != null) {
            long j5 = j02Var.f153992d;
            j3 = C16907C.TIME_UNSET;
            if (j5 != C16907C.TIME_UNSET) {
                if (jM137168a != C16907C.TIME_UNSET) {
                    jM137168a += j5;
                }
                if (jM137168a2 != C16907C.TIME_UNSET) {
                    jM137168a2 += j5;
                }
            }
        } else {
            j3 = C16907C.TIME_UNSET;
        }
        long j6 = jM137168a;
        if (jM137168a2 != j3) {
            j4 = jM137168a2;
        } else if (jM137168a3 != j3) {
            j4 = j6 + jM137168a3;
        } else if (j02Var != null) {
            long j7 = j02Var.f153993e;
            if (j7 != j3) {
                j4 = j7;
            } else {
                j4 = jM137168a2;
            }
        } else {
            j4 = jM137168a2;
        }
        return j02.m137635a(xmlPullParser.getName(), j6, j4, m02VarM137173a, strArr, str, strSubstring, j02Var);
    }

    /* JADX INFO: renamed from: a */
    private static m02 m137172a(@Nullable m02 m02Var) {
        return m02Var == null ? new m02() : m02Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:143:0x028d  */
    /* JADX WARN: Code duplicated, block: B:6:0x0025  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    private static m02 m137173a(XmlPullParser xmlPullParser, m02 m02Var) {
        byte b3;
        int attributeCount = xmlPullParser.getAttributeCount();
        m02 m02VarM137172a = m02Var;
        for (int i3 = 0; i3 < attributeCount; i3++) {
            String attributeValue = xmlPullParser.getAttributeValue(i3);
            String attributeName = xmlPullParser.getAttributeName(i3);
            attributeName.getClass();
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
                    m02VarM137172a = m137172a(m02VarM137172a).m138718b(TtmlNode.ITALIC.equalsIgnoreCase(attributeValue));
                    break;
                case 1:
                    m02VarM137172a = m137172a(m02VarM137172a).m138710a(attributeValue);
                    break;
                case 2:
                    m02VarM137172a = m137172a(m02VarM137172a).m138716b(m137177b(attributeValue));
                    break;
                case 3:
                    String strM137755b = C21863je.m137755b(attributeValue);
                    strM137755b.getClass();
                    switch (strM137755b) {
                        case "nounderline":
                            m02VarM137172a = m137172a(m02VarM137172a).m138728e(false);
                            break;
                        case "underline":
                            m02VarM137172a = m137172a(m02VarM137172a).m138728e(true);
                            break;
                        case "nolinethrough":
                            m02VarM137172a = m137172a(m02VarM137172a).m138720c(false);
                            break;
                        case "linethrough":
                            m02VarM137172a = m137172a(m02VarM137172a).m138720c(true);
                            break;
                    }
                    break;
                case 4:
                    m02VarM137172a = m137172a(m02VarM137172a).m138711a(TtmlNode.BOLD.equalsIgnoreCase(attributeValue));
                    break;
                case 5:
                    if (TtmlNode.TAG_STYLE.equals(xmlPullParser.getName())) {
                        m02VarM137172a = m137172a(m02VarM137172a).m138717b(attributeValue);
                    }
                    break;
                case 6:
                    String strM137755b2 = C21863je.m137755b(attributeValue);
                    strM137755b2.getClass();
                    switch (strM137755b2) {
                        case "baseContainer":
                        case "base":
                            m02VarM137172a = m137172a(m02VarM137172a).m138727e(2);
                            break;
                        case "container":
                            m02VarM137172a = m137172a(m02VarM137172a).m138727e(1);
                            break;
                        case "delimiter":
                            m02VarM137172a = m137172a(m02VarM137172a).m138727e(4);
                            break;
                        case "textContainer":
                        case "text":
                            m02VarM137172a = m137172a(m02VarM137172a).m138727e(3);
                            break;
                    }
                    break;
                case 7:
                    m02VarM137172a = m137172a(m02VarM137172a);
                    try {
                        m02VarM137172a.m138719b(C21806io.m137557b(attributeValue));
                    } catch (IllegalArgumentException unused) {
                        ar0.m134080a("Failed parsing color value: ", attributeValue, "TtmlDecoder");
                    }
                    break;
                case 8:
                    m02 m02VarM137172a2 = m137172a(m02VarM137172a);
                    Matcher matcher = f153411q.matcher(attributeValue);
                    float fMin = Float.MAX_VALUE;
                    if (matcher.matches()) {
                        try {
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup)));
                        } catch (NumberFormatException e3) {
                            oo0.m139504b("TtmlDecoder", "Failed to parse shear: " + attributeValue, e3);
                        }
                    } else {
                        ar0.m134080a("Invalid value for shear: ", attributeValue, "TtmlDecoder");
                    }
                    m02VarM137172a = m02VarM137172a2.m138715b(fMin);
                    break;
                case 9:
                    String strM137755b3 = C21863je.m137755b(attributeValue);
                    strM137755b3.getClass();
                    if (strM137755b3.equals("all")) {
                        m02VarM137172a = m137172a(m02VarM137172a).m138725d(true);
                    } else if (strM137755b3.equals("none")) {
                        m02VarM137172a = m137172a(m02VarM137172a).m138725d(false);
                    }
                    break;
                case 10:
                    try {
                        m02VarM137172a = m137172a(m02VarM137172a);
                        m137174a(attributeValue, m02VarM137172a);
                    } catch (mw1 unused2) {
                        ar0.m134080a("Failed parsing fontSize value: ", attributeValue, "TtmlDecoder");
                    }
                    break;
                case 11:
                    m02VarM137172a = m137172a(m02VarM137172a).m138709a(ox1.m139717a(attributeValue));
                    break;
                case 12:
                    String strM137755b4 = C21863je.m137755b(attributeValue);
                    strM137755b4.getClass();
                    if (strM137755b4.equals("before")) {
                        m02VarM137172a = m137172a(m02VarM137172a).m138724d(1);
                    } else if (strM137755b4.equals("after")) {
                        m02VarM137172a = m137172a(m02VarM137172a).m138724d(2);
                    }
                    break;
                case 13:
                    m02VarM137172a = m137172a(m02VarM137172a);
                    try {
                        m02VarM137172a.m138713a(C21806io.m137557b(attributeValue));
                    } catch (IllegalArgumentException unused3) {
                        ar0.m134080a("Failed parsing background value: ", attributeValue, "TtmlDecoder");
                    }
                    break;
                case 14:
                    m02VarM137172a = m137172a(m02VarM137172a).m138707a(m137177b(attributeValue));
                    break;
            }
        }
        return m02VarM137172a;
    }

    /* JADX INFO: renamed from: a */
    private static void m137174a(String str, m02 m02Var) throws mw1 {
        Matcher matcher;
        int i3 = u12.f159069a;
        String[] strArrSplit = str.split("\\s+", -1);
        if (strArrSplit.length == 1) {
            matcher = f153410p.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                throw new mw1("Invalid number of entries for fontSize: " + strArrSplit.length + ".");
            }
            matcher = f153410p.matcher(strArrSplit[1]);
            oo0.m139506d("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new mw1("Invalid expression for fontSize: '" + str + "'.");
        }
        String strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                m02Var.m138722c(3);
                break;
            case "em":
                m02Var.m138722c(2);
                break;
            case "px":
                m02Var.m138722c(1);
                break;
            default:
                throw new mw1("Invalid unit for fontSize: '" + strGroup + "'.");
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        m02Var.m138712a(Float.parseFloat(strGroup2));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:105:0x0264 A[LOOP:0: B:3:0x000a->B:105:0x0264, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x0137 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:45:0x0126  */
    /* JADX WARN: Code duplicated, block: B:47:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x012e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0162  */
    /* JADX WARN: Code duplicated, block: B:55:0x0171  */
    /* JADX WARN: Code duplicated, block: B:58:0x017a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0180  */
    /* JADX WARN: Code duplicated, block: B:60:0x018a  */
    /* JADX WARN: Code duplicated, block: B:63:0x019c  */
    /* JADX WARN: Code duplicated, block: B:65:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fc  */
    /* JADX INFO: renamed from: a */
    private static void m137175a(XmlPullParser xmlPullParser, HashMap map, C21760a c21760a, @Nullable C21762c c21762c, HashMap map2, HashMap map3) throws XmlPullParserException, IOException {
        String strM134354a;
        float f3;
        float f4;
        String strM134354a2;
        Matcher matcher;
        Matcher matcher2;
        float f5;
        float f6;
        String strM134354a3;
        int i3;
        String strM134354a4;
        int i4;
        String strM137755b;
        String strM137755b2;
        String[] strArrSplit;
        int i5 = -1;
        int i6 = 0;
        while (true) {
            xmlPullParser.next();
            if (bd2.m134356c(xmlPullParser, TtmlNode.TAG_STYLE)) {
                String strM134354a5 = bd2.m134354a(xmlPullParser, TtmlNode.TAG_STYLE);
                m02 m02VarM137173a = m137173a(xmlPullParser, new m02());
                if (strM134354a5 != null) {
                    String strTrim = strM134354a5.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[i6];
                    } else {
                        int i7 = u12.f159069a;
                        strArrSplit = strTrim.split("\\s+", i5);
                    }
                    for (String str : strArrSplit) {
                        m02VarM137173a.m138708a((m02) map.get(str));
                    }
                }
                String strM138729f = m02VarM137173a.m138729f();
                if (strM138729f != null) {
                    map.put(strM138729f, m02VarM137173a);
                }
            } else {
                if (bd2.m134356c(xmlPullParser, TtmlNode.TAG_REGION)) {
                    String strM134354a6 = bd2.m134354a(xmlPullParser, "id");
                    k02 k02Var = null;
                    if (strM134354a6 != null) {
                        String strM134354a7 = bd2.m134354a(xmlPullParser, "origin");
                        if (strM134354a7 != null) {
                            Pattern pattern = f153412r;
                            Matcher matcher3 = pattern.matcher(strM134354a7);
                            Pattern pattern2 = f153413s;
                            Matcher matcher4 = pattern2.matcher(strM134354a7);
                            if (matcher3.matches()) {
                                try {
                                    String strGroup = matcher3.group(1);
                                    strGroup.getClass();
                                    float f7 = Float.parseFloat(strGroup) / 100.0f;
                                    String strGroup2 = matcher3.group(2);
                                    strGroup2.getClass();
                                    f3 = Float.parseFloat(strGroup2) / 100.0f;
                                    f4 = f7;
                                    strM134354a2 = bd2.m134354a(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
                                    if (strM134354a2 != null) {
                                        matcher = pattern.matcher(strM134354a2);
                                        matcher2 = pattern2.matcher(strM134354a2);
                                        if (matcher.matches()) {
                                            try {
                                                String strGroup3 = matcher.group(1);
                                                strGroup3.getClass();
                                                float f8 = Float.parseFloat(strGroup3) / 100.0f;
                                                String strGroup4 = matcher.group(2);
                                                strGroup4.getClass();
                                                f5 = f8;
                                                f6 = Float.parseFloat(strGroup4) / 100.0f;
                                                strM134354a3 = bd2.m134354a(xmlPullParser, TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
                                                if (strM134354a3 != null) {
                                                    strM137755b2 = C21863je.m137755b(strM134354a3);
                                                    strM137755b2.getClass();
                                                    if (!strM137755b2.equals(TtmlNode.CENTER)) {
                                                        f3 = (f6 / 2.0f) + f3;
                                                        i3 = 1;
                                                    } else if (strM137755b2.equals("after")) {
                                                        f3 += f6;
                                                        i3 = 2;
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                } else {
                                                    i3 = 0;
                                                }
                                                float f9 = 1.0f / c21760a.f153418a;
                                                strM134354a4 = bd2.m134354a(xmlPullParser, "writingMode");
                                                if (strM134354a4 != null) {
                                                    strM137755b = C21863je.m137755b(strM134354a4);
                                                    strM137755b.getClass();
                                                    switch (strM137755b) {
                                                        case "tb":
                                                        case "tblr":
                                                            i4 = 2;
                                                            break;
                                                        case "tbrl":
                                                            i4 = 1;
                                                            break;
                                                        default:
                                                            i4 = Integer.MIN_VALUE;
                                                            break;
                                                    }
                                                } else {
                                                    i4 = Integer.MIN_VALUE;
                                                }
                                                k02Var = new k02(strM134354a6, f4, f3, 0, i3, f5, f6, 1, f9, i4);
                                            } catch (NumberFormatException unused) {
                                                oo0.m139506d("TtmlDecoder", "Ignoring region with malformed extent: ".concat(strM134354a7));
                                            }
                                        } else if (matcher2.matches()) {
                                            oo0.m139506d("TtmlDecoder", "Ignoring region with unsupported extent: ".concat(strM134354a7));
                                        } else if (c21762c == null) {
                                            oo0.m139506d("TtmlDecoder", "Ignoring region with missing tts:extent: ".concat(strM134354a7));
                                        } else {
                                            try {
                                                String strGroup5 = matcher2.group(1);
                                                strGroup5.getClass();
                                                int i8 = Integer.parseInt(strGroup5);
                                                String strGroup6 = matcher2.group(2);
                                                strGroup6.getClass();
                                                float f10 = Integer.parseInt(strGroup6);
                                                f5 = i8 / c21762c.f153422a;
                                                f6 = f10 / c21762c.f153423b;
                                                strM134354a3 = bd2.m134354a(xmlPullParser, TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
                                                if (strM134354a3 != null) {
                                                    strM137755b2 = C21863je.m137755b(strM134354a3);
                                                    strM137755b2.getClass();
                                                    if (!strM137755b2.equals(TtmlNode.CENTER)) {
                                                        f3 = (f6 / 2.0f) + f3;
                                                        i3 = 1;
                                                    } else if (strM137755b2.equals("after")) {
                                                        i3 = 0;
                                                    } else {
                                                        f3 += f6;
                                                        i3 = 2;
                                                    }
                                                } else {
                                                    i3 = 0;
                                                }
                                                float f11 = 1.0f / c21760a.f153418a;
                                                strM134354a4 = bd2.m134354a(xmlPullParser, "writingMode");
                                                if (strM134354a4 != null) {
                                                    strM137755b = C21863je.m137755b(strM134354a4);
                                                    strM137755b.getClass();
                                                    switch (strM137755b) {
                                                        case 3694:
                                                            if (!strM137755b.equals("tb")) {
                                                            }
                                                            break;
                                                        case 3553396:
                                                            if (!strM137755b.equals("tblr")) {
                                                            }
                                                            break;
                                                        case 3553576:
                                                            if (!strM137755b.equals("tbrl")) {
                                                            }
                                                            break;
                                                        default:
                                                            break;
                                                    }
                                                    /*  JADX ERROR: Method code generation error
                                                        java.lang.NullPointerException: Switch insn not found in header
                                                        	at java.base/java.util.Objects.requireNonNull(Objects.java:246)
                                                        	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                                                        	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                                        	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                                        	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                                        	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                                        	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:175)
                                                        	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                                        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                                        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                                        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                                        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                                        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                                        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                                        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                                                        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                                                        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                                                        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                                        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                                        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                                        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                                                        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                                                        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                                                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                                                        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                                                        */
                                                    /*
                                                        Method dump skipped, instruction units count: 640
                                                        To view this dump add '--comments-level debug' option
                                                    */
                                                    throw new UnsupportedOperationException("Method not decompiled: com.yandex.mobile.ads.impl.i02.m137175a(org.xmlpull.v1.XmlPullParser, java.util.HashMap, com.yandex.mobile.ads.impl.i02$a, com.yandex.mobile.ads.impl.i02$c, java.util.HashMap, java.util.HashMap):void");
                                                }

                                                /* JADX INFO: renamed from: a */
                                                private static boolean m137176a(String str) {
                                                    return str.equals(TtmlNode.TAG_TT) || str.equals(TtmlNode.TAG_HEAD) || str.equals("body") || str.equals(TtmlNode.TAG_DIV) || str.equals(TtmlNode.TAG_P) || str.equals(TtmlNode.TAG_SPAN) || str.equals(TtmlNode.TAG_BR) || str.equals(TtmlNode.TAG_STYLE) || str.equals(TtmlNode.TAG_STYLING) || str.equals(TtmlNode.TAG_LAYOUT) || str.equals(TtmlNode.TAG_REGION) || str.equals(TtmlNode.TAG_METADATA) || str.equals("image") || str.equals("data") || str.equals("information");
                                                }

                                                @Nullable
                                                /* JADX INFO: renamed from: b */
                                                private static Layout.Alignment m137177b(String str) {
                                                    String strM137755b = C21863je.m137755b(str);
                                                    strM137755b.getClass();
                                                    switch (strM137755b) {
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

                                                @Nullable
                                                /* JADX INFO: renamed from: b */
                                                private static C21762c m137178b(XmlPullParser xmlPullParser) {
                                                    String strM134354a = bd2.m134354a(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
                                                    if (strM134354a == null) {
                                                        return null;
                                                    }
                                                    Matcher matcher = f153413s.matcher(strM134354a);
                                                    if (!matcher.matches()) {
                                                        oo0.m139506d("TtmlDecoder", "Ignoring non-pixel tts extent: ".concat(strM134354a));
                                                        return null;
                                                    }
                                                    try {
                                                        String strGroup = matcher.group(1);
                                                        strGroup.getClass();
                                                        int i3 = Integer.parseInt(strGroup);
                                                        String strGroup2 = matcher.group(2);
                                                        strGroup2.getClass();
                                                        return new C21762c(i3, Integer.parseInt(strGroup2));
                                                    } catch (NumberFormatException unused) {
                                                        oo0.m139506d("TtmlDecoder", "Ignoring malformed tts extent: ".concat(strM134354a));
                                                        return null;
                                                    }
                                                }

                                                @Override // com.yandex.mobile.ads.impl.as1
                                                /* JADX INFO: renamed from: a */
                                                protected final kw1 mo134083a(byte[] bArr, int i3, boolean z2) throws mw1 {
                                                    C21761b c21761b;
                                                    try {
                                                        XmlPullParser xmlPullParserNewPullParser = this.f153417m.newPullParser();
                                                        HashMap map = new HashMap();
                                                        HashMap map2 = new HashMap();
                                                        HashMap map3 = new HashMap();
                                                        map2.put("", new k02("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
                                                        C21762c c21762cM137178b = null;
                                                        xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i3), null);
                                                        ArrayDeque arrayDeque = new ArrayDeque();
                                                        C21761b c21761bM137170a = f153415u;
                                                        C21760a c21760aM137169a = f153416v;
                                                        n02 n02Var = null;
                                                        int i4 = 0;
                                                        for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                                                            j02 j02Var = (j02) arrayDeque.peek();
                                                            if (i4 == 0) {
                                                                String name = xmlPullParserNewPullParser.getName();
                                                                if (eventType == 2) {
                                                                    if (TtmlNode.TAG_TT.equals(name)) {
                                                                        c21761bM137170a = m137170a(xmlPullParserNewPullParser);
                                                                        c21760aM137169a = m137169a(xmlPullParserNewPullParser, f153416v);
                                                                        c21762cM137178b = m137178b(xmlPullParserNewPullParser);
                                                                    }
                                                                    C21762c c21762c = c21762cM137178b;
                                                                    C21761b c21761b2 = c21761bM137170a;
                                                                    C21760a c21760a = c21760aM137169a;
                                                                    if (m137176a(name)) {
                                                                        if (TtmlNode.TAG_HEAD.equals(name)) {
                                                                            c21761b = c21761b2;
                                                                            m137175a(xmlPullParserNewPullParser, map, c21760a, c21762c, map2, map3);
                                                                        } else {
                                                                            c21761b = c21761b2;
                                                                            try {
                                                                                j02 j02VarM137171a = m137171a(xmlPullParserNewPullParser, j02Var, map2, c21761b);
                                                                                arrayDeque.push(j02VarM137171a);
                                                                                if (j02Var != null) {
                                                                                    j02Var.m137643a(j02VarM137171a);
                                                                                }
                                                                            } catch (mw1 e3) {
                                                                                oo0.m139504b("TtmlDecoder", "Suppressing parser error", e3);
                                                                                c21761bM137170a = c21761b;
                                                                                c21762cM137178b = c21762c;
                                                                                c21760aM137169a = c21760a;
                                                                                i4++;
                                                                            }
                                                                        }
                                                                        c21761bM137170a = c21761b;
                                                                        c21762cM137178b = c21762c;
                                                                        c21760aM137169a = c21760a;
                                                                    } else {
                                                                        oo0.m139505c("TtmlDecoder", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                                                                        c21761b = c21761b2;
                                                                    }
                                                                    c21761bM137170a = c21761b;
                                                                    c21762cM137178b = c21762c;
                                                                    c21760aM137169a = c21760a;
                                                                    i4++;
                                                                } else if (eventType == 4) {
                                                                    j02Var.getClass();
                                                                    j02Var.m137643a(j02.m137634a(xmlPullParserNewPullParser.getText()));
                                                                } else if (eventType == 3) {
                                                                    if (xmlPullParserNewPullParser.getName().equals(TtmlNode.TAG_TT)) {
                                                                        j02 j02Var2 = (j02) arrayDeque.peek();
                                                                        j02Var2.getClass();
                                                                        n02Var = new n02(j02Var2, map, map2, map3);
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
                                                        if (n02Var != null) {
                                                            return n02Var;
                                                        }
                                                        throw new mw1("No TTML subtitles found");
                                                    } catch (IOException e4) {
                                                        throw new IllegalStateException("Unexpected error when reading input.", e4);
                                                    } catch (XmlPullParserException e5) {
                                                        throw new mw1("Unable to decode source", e5);
                                                    }
                                                }
                                            }
