package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ColorParser;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.XmlPullParserUtil;
import com.google.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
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

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class TtmlDecoder extends SimpleSubtitleDecoder {

    /* JADX INFO: renamed from: p */
    private static final Pattern f79078p = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: q */
    private static final Pattern f79079q = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: r */
    private static final Pattern f79080r = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: s */
    static final Pattern f79081s = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: t */
    static final Pattern f79082t = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: u */
    private static final Pattern f79083u = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: v */
    private static final Pattern f79084v = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: w */
    private static final FrameAndTickRate f79085w = new FrameAndTickRate(30.0f, 1, 1);

    /* JADX INFO: renamed from: x */
    private static final CellResolution f79086x = new CellResolution(32, 15);

    /* JADX INFO: renamed from: o */
    private final XmlPullParserFactory f79087o;

    private static final class CellResolution {

        /* JADX INFO: renamed from: a */
        final int f79088a;

        /* JADX INFO: renamed from: b */
        final int f79089b;

        CellResolution(int i3, int i4) {
            this.f79088a = i3;
            this.f79089b = i4;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class FrameAndTickRate {

        /* JADX INFO: renamed from: a */
        final float f79090a;

        /* JADX INFO: renamed from: b */
        final int f79091b;

        /* JADX INFO: renamed from: c */
        final int f79092c;

        FrameAndTickRate(float f3, int i3, int i4) {
            this.f79090a = f3;
            this.f79091b = i3;
            this.f79092c = i4;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class TtsExtent {

        /* JADX INFO: renamed from: a */
        final int f79093a;

        /* JADX INFO: renamed from: b */
        final int f79094b;

        TtsExtent(int i3, int i4) {
            this.f79093a = i3;
            this.f79094b = i4;
        }
    }

    public TtmlDecoder() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f79087o = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e3) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e3);
        }
    }

    /* JADX INFO: renamed from: A */
    private static CellResolution m72423A(XmlPullParser xmlPullParser, CellResolution cellResolution) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return cellResolution;
        }
        Matcher matcher = f79084v.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.m73742i("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return cellResolution;
        }
        try {
            int i3 = Integer.parseInt((String) Assertions.m73586e(matcher.group(1)));
            int i4 = Integer.parseInt((String) Assertions.m73586e(matcher.group(2)));
            if (i3 != 0 && i4 != 0) {
                return new CellResolution(i3, i4);
            }
            throw new SubtitleDecoderException("Invalid cell resolution " + i3 + " " + i4);
        } catch (NumberFormatException unused) {
            Log.m73742i("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return cellResolution;
        }
    }

    /* JADX INFO: renamed from: B */
    private static void m72424B(String str, TtmlStyle ttmlStyle) throws SubtitleDecoderException {
        Matcher matcher;
        String[] strArrM73998U0 = Util.m73998U0(str, "\\s+");
        if (strArrM73998U0.length == 1) {
            matcher = f79080r.matcher(str);
        } else {
            if (strArrM73998U0.length != 2) {
                throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + strArrM73998U0.length + ".");
            }
            matcher = f79080r.matcher(strArrM73998U0[1]);
            Log.m73742i("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
        }
        String str2 = (String) Assertions.m73586e(matcher.group(3));
        str2.hashCode();
        switch (str2) {
            case "%":
                ttmlStyle.m72496z(3);
                break;
            case "em":
                ttmlStyle.m72496z(2);
                break;
            case "px":
                ttmlStyle.m72496z(1);
                break;
            default:
                throw new SubtitleDecoderException("Invalid unit for fontSize: '" + str2 + "'.");
        }
        ttmlStyle.m72495y(Float.parseFloat((String) Assertions.m73586e(matcher.group(1))));
    }

    /* JADX INFO: renamed from: C */
    private static FrameAndTickRate m72425C(XmlPullParser xmlPullParser) throws SubtitleDecoderException {
        float f3;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i3 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrM73998U0 = Util.m73998U0(attributeValue2, " ");
            if (strArrM73998U0.length != 2) {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
            f3 = Integer.parseInt(strArrM73998U0[0]) / Integer.parseInt(strArrM73998U0[1]);
        } else {
            f3 = 1.0f;
        }
        FrameAndTickRate frameAndTickRate = f79085w;
        int i4 = frameAndTickRate.f79091b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i4 = Integer.parseInt(attributeValue3);
        }
        int i5 = frameAndTickRate.f79092c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i5 = Integer.parseInt(attributeValue4);
        }
        return new FrameAndTickRate(i3 * f3, i4, i5);
    }

    /* JADX INFO: renamed from: D */
    private static Map m72426D(XmlPullParser xmlPullParser, Map map, CellResolution cellResolution, TtsExtent ttsExtent, Map map2, Map map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m74084f(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE)) {
                String strM74079a = XmlPullParserUtil.m74079a(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE);
                TtmlStyle ttmlStyleM72431I = m72431I(xmlPullParser, new TtmlStyle());
                if (strM74079a != null) {
                    for (String str : m72432J(strM74079a)) {
                        ttmlStyleM72431I.m72472a((TtmlStyle) map.get(str));
                    }
                }
                String strM72478g = ttmlStyleM72431I.m72478g();
                if (strM72478g != null) {
                    map.put(strM72478g, ttmlStyleM72431I);
                }
            } else if (XmlPullParserUtil.m74084f(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_REGION)) {
                TtmlRegion ttmlRegionM72429G = m72429G(xmlPullParser, cellResolution, ttsExtent);
                if (ttmlRegionM72429G != null) {
                    map2.put(ttmlRegionM72429G.f79108a, ttmlRegionM72429G);
                }
            } else if (XmlPullParserUtil.m74084f(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA)) {
                m72427E(xmlPullParser, map3);
            }
        } while (!XmlPullParserUtil.m74082d(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD));
        return map;
    }

    /* JADX INFO: renamed from: E */
    private static void m72427E(XmlPullParser xmlPullParser, Map map) throws XmlPullParserException, IOException {
        String strM74079a;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m74084f(xmlPullParser, "image") && (strM74079a = XmlPullParserUtil.m74079a(xmlPullParser, "id")) != null) {
                map.put(strM74079a, xmlPullParser.nextText());
            }
        } while (!XmlPullParserUtil.m74082d(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:6:0x0039  */
    /* JADX INFO: renamed from: F */
    private static TtmlNode m72428F(XmlPullParser xmlPullParser, TtmlNode ttmlNode, Map map, FrameAndTickRate frameAndTickRate) throws SubtitleDecoderException {
        long j3;
        long j4;
        int attributeCount = xmlPullParser.getAttributeCount();
        TtmlStyle ttmlStyleM72431I = m72431I(xmlPullParser, null);
        String strSubstring = null;
        String str = "";
        long jM72433K = C16907C.TIME_UNSET;
        long jM72433K2 = C16907C.TIME_UNSET;
        long jM72433K3 = C16907C.TIME_UNSET;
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
                    jM72433K3 = m72433K(attributeValue, frameAndTickRate);
                    break;
                case "end":
                    jM72433K2 = m72433K(attributeValue, frameAndTickRate);
                    break;
                case "begin":
                    jM72433K = m72433K(attributeValue, frameAndTickRate);
                    break;
                case "style":
                    String[] strArrM72432J = m72432J(attributeValue);
                    if (strArrM72432J.length > 0) {
                        strArr = strArrM72432J;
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
        if (ttmlNode != null) {
            long j5 = ttmlNode.f79098d;
            j3 = C16907C.TIME_UNSET;
            if (j5 != C16907C.TIME_UNSET) {
                if (jM72433K != C16907C.TIME_UNSET) {
                    jM72433K += j5;
                }
                if (jM72433K2 != C16907C.TIME_UNSET) {
                    jM72433K2 += j5;
                }
            }
        } else {
            j3 = C16907C.TIME_UNSET;
        }
        long j6 = jM72433K;
        if (jM72433K2 != j3) {
            j4 = jM72433K2;
        } else if (jM72433K3 != j3) {
            j4 = j6 + jM72433K3;
        } else if (ttmlNode != null) {
            long j7 = ttmlNode.f79099e;
            if (j7 != j3) {
                j4 = j7;
            } else {
                j4 = jM72433K2;
            }
        } else {
            j4 = jM72433K2;
        }
        return TtmlNode.m72439c(xmlPullParser.getName(), j6, j4, ttmlStyleM72431I, strArr, str, strSubstring, ttmlNode);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:44:0x016d  */
    /* JADX WARN: Code duplicated, block: B:49:0x018f  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ba  */
    /* JADX INFO: renamed from: G */
    private static TtmlRegion m72429G(XmlPullParser xmlPullParser, CellResolution cellResolution, TtsExtent ttsExtent) {
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        int i3;
        int i4;
        byte b3 = 0;
        String strM74079a = XmlPullParserUtil.m74079a(xmlPullParser, "id");
        if (strM74079a == null) {
            return null;
        }
        String strM74079a2 = XmlPullParserUtil.m74079a(xmlPullParser, "origin");
        if (strM74079a2 == null) {
            Log.m73742i("TtmlDecoder", "Ignoring region without an origin");
            return null;
        }
        Pattern pattern = f79082t;
        Matcher matcher = pattern.matcher(strM74079a2);
        Pattern pattern2 = f79083u;
        Matcher matcher2 = pattern2.matcher(strM74079a2);
        if (matcher.matches()) {
            try {
                float f8 = Float.parseFloat((String) Assertions.m73586e(matcher.group(1))) / 100.0f;
                f3 = Float.parseFloat((String) Assertions.m73586e(matcher.group(2))) / 100.0f;
                f4 = f8;
            } catch (NumberFormatException unused) {
                Log.m73742i("TtmlDecoder", "Ignoring region with malformed origin: " + strM74079a2);
                return null;
            }
        } else {
            if (!matcher2.matches()) {
                Log.m73742i("TtmlDecoder", "Ignoring region with unsupported origin: " + strM74079a2);
                return null;
            }
            if (ttsExtent == null) {
                Log.m73742i("TtmlDecoder", "Ignoring region with missing tts:extent: " + strM74079a2);
                return null;
            }
            try {
                int i5 = Integer.parseInt((String) Assertions.m73586e(matcher2.group(1)));
                int i6 = Integer.parseInt((String) Assertions.m73586e(matcher2.group(2)));
                f4 = i5 / ttsExtent.f79093a;
                f3 = i6 / ttsExtent.f79094b;
            } catch (NumberFormatException unused2) {
                Log.m73742i("TtmlDecoder", "Ignoring region with malformed origin: " + strM74079a2);
                return null;
            }
        }
        String strM74079a3 = XmlPullParserUtil.m74079a(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_EXTENT);
        if (strM74079a3 == null) {
            Log.m73742i("TtmlDecoder", "Ignoring region without an extent");
            return null;
        }
        Matcher matcher3 = pattern.matcher(strM74079a3);
        Matcher matcher4 = pattern2.matcher(strM74079a3);
        if (matcher3.matches()) {
            try {
                f5 = Float.parseFloat((String) Assertions.m73586e(matcher3.group(1))) / 100.0f;
                f6 = Float.parseFloat((String) Assertions.m73586e(matcher3.group(2))) / 100.0f;
            } catch (NumberFormatException unused3) {
                Log.m73742i("TtmlDecoder", "Ignoring region with malformed extent: " + strM74079a2);
                return null;
            }
        } else {
            if (!matcher4.matches()) {
                Log.m73742i("TtmlDecoder", "Ignoring region with unsupported extent: " + strM74079a2);
                return null;
            }
            if (ttsExtent == null) {
                Log.m73742i("TtmlDecoder", "Ignoring region with missing tts:extent: " + strM74079a2);
                return null;
            }
            try {
                int i7 = Integer.parseInt((String) Assertions.m73586e(matcher4.group(1)));
                int i8 = Integer.parseInt((String) Assertions.m73586e(matcher4.group(2)));
                f5 = i7 / ttsExtent.f79093a;
                f6 = i8 / ttsExtent.f79094b;
            } catch (NumberFormatException unused4) {
                Log.m73742i("TtmlDecoder", "Ignoring region with malformed extent: " + strM74079a2);
                return null;
            }
        }
        String strM74079a4 = XmlPullParserUtil.m74079a(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
        if (strM74079a4 != null) {
            String strM79169e = Ascii.m79169e(strM74079a4);
            strM79169e.hashCode();
            if (strM79169e.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.CENTER)) {
                f7 = f3 + (f6 / 2.0f);
                i3 = 1;
            } else if (strM79169e.equals("after")) {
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
        float f9 = 1.0f / cellResolution.f79089b;
        String strM74079a5 = XmlPullParserUtil.m74079a(xmlPullParser, "writingMode");
        if (strM74079a5 != null) {
            String strM79169e2 = Ascii.m79169e(strM74079a5);
            strM79169e2.hashCode();
            switch (strM79169e2.hashCode()) {
                case 3694:
                    if (!strM79169e2.equals("tb")) {
                        b3 = -1;
                    }
                    break;
                case 3553396:
                    if (!strM79169e2.equals("tblr")) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                case 3553576:
                    if (!strM79169e2.equals("tbrl")) {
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
        return new TtmlRegion(strM74079a, f4, f7, 0, i3, f5, f6, 1, f9, i4);
    }

    /* JADX INFO: renamed from: H */
    private static float m72430H(String str) {
        Matcher matcher = f79081s.matcher(str);
        if (!matcher.matches()) {
            Log.m73742i("TtmlDecoder", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) Assertions.m73586e(matcher.group(1)))));
        } catch (NumberFormatException e3) {
            Log.m73743j("TtmlDecoder", "Failed to parse shear: " + str, e3);
            return Float.MAX_VALUE;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:136:0x027c  */
    /* JADX WARN: Code duplicated, block: B:6:0x0022  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d8  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: I */
    private static TtmlStyle m72431I(XmlPullParser xmlPullParser, TtmlStyle ttmlStyle) {
        byte b3;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            String attributeValue = xmlPullParser.getAttributeValue(i3);
            String attributeName = xmlPullParser.getAttributeName(i3);
            attributeName.hashCode();
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_STYLE)) {
                        b3 = 0;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -1224696685:
                    if (attributeName.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_FAMILY)) {
                        b3 = 1;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -1065511464:
                    if (attributeName.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
                        b3 = 2;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -879295043:
                    if (attributeName.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_TEXT_DECORATION)) {
                        b3 = 3;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -734428249:
                    if (attributeName.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_WEIGHT)) {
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
                    if (attributeName.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE)) {
                        b3 = 10;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 921125321:
                    if (attributeName.equals("textEmphasis")) {
                        b3 = com.applovin.exoplayer2.common.base.Ascii.f52493VT;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 1115953443:
                    if (attributeName.equals("rubyPosition")) {
                        b3 = com.applovin.exoplayer2.common.base.Ascii.f52482FF;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 1287124693:
                    if (attributeName.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                        b3 = com.applovin.exoplayer2.common.base.Ascii.f52480CR;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 1754920356:
                    if (attributeName.equals("multiRowAlign")) {
                        b3 = com.applovin.exoplayer2.common.base.Ascii.f52490SO;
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
                    ttmlStyle = m72435x(ttmlStyle).m72462B(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ITALIC.equalsIgnoreCase(attributeValue));
                    break;
                case 1:
                    ttmlStyle = m72435x(ttmlStyle).m72494x(attributeValue);
                    break;
                case 2:
                    ttmlStyle = m72435x(ttmlStyle).m72468H(m72437z(attributeValue));
                    break;
                case 3:
                    String strM79169e = Ascii.m79169e(attributeValue);
                    strM79169e.hashCode();
                    switch (strM79169e) {
                        case "nounderline":
                            ttmlStyle = m72435x(ttmlStyle).m72471K(false);
                            break;
                        case "underline":
                            ttmlStyle = m72435x(ttmlStyle).m72471K(true);
                            break;
                        case "nolinethrough":
                            ttmlStyle = m72435x(ttmlStyle).m72463C(false);
                            break;
                        case "linethrough":
                            ttmlStyle = m72435x(ttmlStyle).m72463C(true);
                            break;
                    }
                    break;
                case 4:
                    ttmlStyle = m72435x(ttmlStyle).m72492v(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.BOLD.equalsIgnoreCase(attributeValue));
                    break;
                case 5:
                    if (com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE.equals(xmlPullParser.getName())) {
                        ttmlStyle = m72435x(ttmlStyle).m72461A(attributeValue);
                    }
                    break;
                case 6:
                    String strM79169e2 = Ascii.m79169e(attributeValue);
                    strM79169e2.hashCode();
                    switch (strM79169e2) {
                        case "baseContainer":
                        case "base":
                            ttmlStyle = m72435x(ttmlStyle).m72466F(2);
                            break;
                        case "container":
                            ttmlStyle = m72435x(ttmlStyle).m72466F(1);
                            break;
                        case "delimiter":
                            ttmlStyle = m72435x(ttmlStyle).m72466F(4);
                            break;
                        case "textContainer":
                        case "text":
                            ttmlStyle = m72435x(ttmlStyle).m72466F(3);
                            break;
                    }
                    break;
                case 7:
                    ttmlStyle = m72435x(ttmlStyle);
                    try {
                        ttmlStyle.m72493w(ColorParser.m73625c(attributeValue));
                    } catch (IllegalArgumentException unused) {
                        Log.m73742i("TtmlDecoder", "Failed parsing color value: " + attributeValue);
                    }
                    break;
                case 8:
                    ttmlStyle = m72435x(ttmlStyle).m72467G(m72430H(attributeValue));
                    break;
                case 9:
                    String strM79169e3 = Ascii.m79169e(attributeValue);
                    strM79169e3.hashCode();
                    if (strM79169e3.equals("all")) {
                        ttmlStyle = m72435x(ttmlStyle).m72469I(true);
                    } else if (strM79169e3.equals("none")) {
                        ttmlStyle = m72435x(ttmlStyle).m72469I(false);
                    }
                    break;
                case 10:
                    try {
                        ttmlStyle = m72435x(ttmlStyle);
                        m72424B(attributeValue, ttmlStyle);
                    } catch (SubtitleDecoderException unused2) {
                        Log.m73742i("TtmlDecoder", "Failed parsing fontSize value: " + attributeValue);
                    }
                    break;
                case 11:
                    ttmlStyle = m72435x(ttmlStyle).m72470J(TextEmphasis.m72421a(attributeValue));
                    break;
                case 12:
                    String strM79169e4 = Ascii.m79169e(attributeValue);
                    strM79169e4.hashCode();
                    if (strM79169e4.equals("before")) {
                        ttmlStyle = m72435x(ttmlStyle).m72465E(1);
                    } else if (strM79169e4.equals("after")) {
                        ttmlStyle = m72435x(ttmlStyle).m72465E(2);
                    }
                    break;
                case 13:
                    ttmlStyle = m72435x(ttmlStyle);
                    try {
                        ttmlStyle.m72491u(ColorParser.m73625c(attributeValue));
                    } catch (IllegalArgumentException unused3) {
                        Log.m73742i("TtmlDecoder", "Failed parsing background value: " + attributeValue);
                    }
                    break;
                case 14:
                    ttmlStyle = m72435x(ttmlStyle).m72464D(m72437z(attributeValue));
                    break;
            }
        }
        return ttmlStyle;
    }

    /* JADX INFO: renamed from: J */
    private static String[] m72432J(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : Util.m73998U0(strTrim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x00b6  */
    /* JADX INFO: renamed from: K */
    private static long m72433K(String str, FrameAndTickRate frameAndTickRate) throws SubtitleDecoderException {
        double d3;
        double d4;
        byte b3 = 4;
        Matcher matcher = f79078p.matcher(str);
        if (matcher.matches()) {
            double d5 = (Long.parseLong((String) Assertions.m73586e(matcher.group(1))) * 3600) + (Long.parseLong((String) Assertions.m73586e(matcher.group(2))) * 60) + Long.parseLong((String) Assertions.m73586e(matcher.group(3)));
            String strGroup = matcher.group(4);
            double d6 = d5 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d7 = d6 + (strGroup2 != null ? Long.parseLong(strGroup2) / frameAndTickRate.f79090a : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) ((d7 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) frameAndTickRate.f79091b)) / ((double) frameAndTickRate.f79090a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f79079q.matcher(str);
        if (!matcher2.matches()) {
            throw new SubtitleDecoderException("Malformed time expression: " + str);
        }
        double d8 = Double.parseDouble((String) Assertions.m73586e(matcher2.group(1)));
        String str2 = (String) Assertions.m73586e(matcher2.group(2));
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
                d3 = frameAndTickRate.f79090a;
                d8 /= d3;
                return (long) (d8 * 1000000.0d);
            case 1:
                d4 = 3600.0d;
                break;
            case 2:
                d4 = 60.0d;
                break;
            case 3:
                d3 = frameAndTickRate.f79092c;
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

    /* JADX INFO: renamed from: L */
    private static TtsExtent m72434L(XmlPullParser xmlPullParser) {
        String strM74079a = XmlPullParserUtil.m74079a(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_EXTENT);
        if (strM74079a == null) {
            return null;
        }
        Matcher matcher = f79083u.matcher(strM74079a);
        if (!matcher.matches()) {
            Log.m73742i("TtmlDecoder", "Ignoring non-pixel tts extent: " + strM74079a);
            return null;
        }
        try {
            return new TtsExtent(Integer.parseInt((String) Assertions.m73586e(matcher.group(1))), Integer.parseInt((String) Assertions.m73586e(matcher.group(2))));
        } catch (NumberFormatException unused) {
            Log.m73742i("TtmlDecoder", "Ignoring malformed tts extent: " + strM74079a);
            return null;
        }
    }

    /* JADX INFO: renamed from: x */
    private static TtmlStyle m72435x(TtmlStyle ttmlStyle) {
        return ttmlStyle == null ? new TtmlStyle() : ttmlStyle;
    }

    /* JADX INFO: renamed from: y */
    private static boolean m72436y(String str) {
        return str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_TT) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD) || str.equals("body") || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_P) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_SPAN) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_BR) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLING) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_LAYOUT) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_REGION) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA) || str.equals("image") || str.equals("data") || str.equals("information");
    }

    /* JADX INFO: renamed from: z */
    private static Layout.Alignment m72437z(String str) {
        String strM79169e = Ascii.m79169e(str);
        strM79169e.hashCode();
        switch (strM79169e) {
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

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* JADX INFO: renamed from: v */
    protected Subtitle mo72242v(byte[] bArr, int i3, boolean z2) throws SubtitleDecoderException {
        FrameAndTickRate frameAndTickRate;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f79087o.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new TtmlRegion(""));
            TtsExtent ttsExtentM72434L = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i3), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            FrameAndTickRate frameAndTickRateM72425C = f79085w;
            CellResolution cellResolutionM72423A = f79086x;
            TtmlSubtitle ttmlSubtitle = null;
            int i4 = 0;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                TtmlNode ttmlNode = (TtmlNode) arrayDeque.peek();
                if (i4 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if (com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_TT.equals(name)) {
                            frameAndTickRateM72425C = m72425C(xmlPullParserNewPullParser);
                            cellResolutionM72423A = m72423A(xmlPullParserNewPullParser, f79086x);
                            ttsExtentM72434L = m72434L(xmlPullParserNewPullParser);
                        }
                        TtsExtent ttsExtent = ttsExtentM72434L;
                        FrameAndTickRate frameAndTickRate2 = frameAndTickRateM72425C;
                        CellResolution cellResolution = cellResolutionM72423A;
                        if (m72436y(name)) {
                            if (com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD.equals(name)) {
                                frameAndTickRate = frameAndTickRate2;
                                m72426D(xmlPullParserNewPullParser, map, cellResolution, ttsExtent, map2, map3);
                            } else {
                                frameAndTickRate = frameAndTickRate2;
                                try {
                                    TtmlNode ttmlNodeM72428F = m72428F(xmlPullParserNewPullParser, ttmlNode, map2, frameAndTickRate);
                                    arrayDeque.push(ttmlNodeM72428F);
                                    if (ttmlNode != null) {
                                        ttmlNode.m72447a(ttmlNodeM72428F);
                                    }
                                } catch (SubtitleDecoderException e3) {
                                    Log.m73743j("TtmlDecoder", "Suppressing parser error", e3);
                                    i4++;
                                }
                            }
                            frameAndTickRateM72425C = frameAndTickRate;
                        } else {
                            Log.m73739f("TtmlDecoder", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            i4++;
                            frameAndTickRateM72425C = frameAndTickRate2;
                        }
                        ttsExtentM72434L = ttsExtent;
                        cellResolutionM72423A = cellResolution;
                    } else if (eventType == 4) {
                        ((TtmlNode) Assertions.m73586e(ttmlNode)).m72447a(TtmlNode.m72440d(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_TT)) {
                            ttmlSubtitle = new TtmlSubtitle((TtmlNode) Assertions.m73586e((TtmlNode) arrayDeque.peek()), map, map2, map3);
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
            if (ttmlSubtitle != null) {
                return ttmlSubtitle;
            }
            throw new SubtitleDecoderException("No TTML subtitles found");
        } catch (IOException e4) {
            throw new IllegalStateException("Unexpected error when reading input.", e4);
        } catch (XmlPullParserException e5) {
            throw new SubtitleDecoderException("Unable to decode source", e5);
        }
    }
}
