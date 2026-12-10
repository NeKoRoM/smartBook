package androidx.media3.extractor.text.ttml;

import android.text.Layout;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ColorParser;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.XmlPullParserUtil;
import androidx.media3.extractor.text.AbstractC3139d;
import androidx.media3.extractor.text.LegacySubtitleUtil;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.SubtitleParser;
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

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class TtmlParser implements SubtitleParser {

    /* JADX INFO: renamed from: b */
    private static final Pattern f45105b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: c */
    private static final Pattern f45106c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: d */
    private static final Pattern f45107d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: e */
    static final Pattern f45108e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: f */
    static final Pattern f45109f = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: g */
    private static final Pattern f45110g = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: h */
    private static final Pattern f45111h = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: i */
    private static final FrameAndTickRate f45112i = new FrameAndTickRate(30.0f, 1, 1);

    /* JADX INFO: renamed from: a */
    private final XmlPullParserFactory f45113a;

    private static final class FrameAndTickRate {

        /* JADX INFO: renamed from: a */
        final float f45114a;

        /* JADX INFO: renamed from: b */
        final int f45115b;

        /* JADX INFO: renamed from: c */
        final int f45116c;

        FrameAndTickRate(float f3, int i3, int i4) {
            this.f45114a = f3;
            this.f45115b = i3;
            this.f45116c = i4;
        }
    }

    private static final class TtsExtent {

        /* JADX INFO: renamed from: a */
        final int f45117a;

        /* JADX INFO: renamed from: b */
        final int f45118b;

        TtsExtent(int i3, int i4) {
            this.f45117a = i3;
            this.f45118b = i4;
        }
    }

    public TtmlParser() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f45113a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e3) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e3);
        }
    }

    /* JADX INFO: renamed from: d */
    private static TtmlStyle m38105d(TtmlStyle ttmlStyle) {
        return ttmlStyle == null ? new TtmlStyle() : ttmlStyle;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m38106e(String str) {
        return str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_TT) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD) || str.equals("body") || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_P) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_SPAN) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_BR) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLING) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_LAYOUT) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_REGION) || str.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA) || str.equals("image") || str.equals("data") || str.equals("information");
    }

    /* JADX INFO: renamed from: f */
    private static Layout.Alignment m38107f(String str) {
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

    /* JADX INFO: renamed from: g */
    private static int m38108g(XmlPullParser xmlPullParser, int i3) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return i3;
        }
        Matcher matcher = f45111h.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.m32767i("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i3;
        }
        boolean z2 = true;
        try {
            int i4 = Integer.parseInt((String) Assertions.m32644e(matcher.group(1)));
            int i5 = Integer.parseInt((String) Assertions.m32644e(matcher.group(2)));
            if (i4 == 0 || i5 == 0) {
                z2 = false;
            }
            Assertions.m32641b(z2, "Invalid cell resolution " + i4 + " " + i5);
            return i5;
        } catch (NumberFormatException unused) {
            Log.m32767i("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i3;
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m38109h(String str, TtmlStyle ttmlStyle) throws SubtitleDecoderException {
        Matcher matcher;
        String[] strArrM32977a1 = Util.m32977a1(str, "\\s+");
        if (strArrM32977a1.length == 1) {
            matcher = f45107d.matcher(str);
        } else {
            if (strArrM32977a1.length != 2) {
                throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + strArrM32977a1.length + ".");
            }
            matcher = f45107d.matcher(strArrM32977a1[1]);
            Log.m32767i("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
        }
        String str2 = (String) Assertions.m32644e(matcher.group(3));
        str2.hashCode();
        switch (str2) {
            case "%":
                ttmlStyle.m38162z(3);
                break;
            case "em":
                ttmlStyle.m38162z(2);
                break;
            case "px":
                ttmlStyle.m38162z(1);
                break;
            default:
                throw new SubtitleDecoderException("Invalid unit for fontSize: '" + str2 + "'.");
        }
        ttmlStyle.m38161y(Float.parseFloat((String) Assertions.m32644e(matcher.group(1))));
    }

    /* JADX INFO: renamed from: i */
    private static FrameAndTickRate m38110i(XmlPullParser xmlPullParser) {
        float f3;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i3 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrM32977a1 = Util.m32977a1(attributeValue2, " ");
            Assertions.m32641b(strArrM32977a1.length == 2, "frameRateMultiplier doesn't have 2 parts");
            f3 = Integer.parseInt(strArrM32977a1[0]) / Integer.parseInt(strArrM32977a1[1]);
        } else {
            f3 = 1.0f;
        }
        FrameAndTickRate frameAndTickRate = f45112i;
        int i4 = frameAndTickRate.f45115b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i4 = Integer.parseInt(attributeValue3);
        }
        int i5 = frameAndTickRate.f45116c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i5 = Integer.parseInt(attributeValue4);
        }
        return new FrameAndTickRate(i3 * f3, i4, i5);
    }

    /* JADX INFO: renamed from: j */
    private static Map m38111j(XmlPullParser xmlPullParser, Map map, int i3, TtsExtent ttsExtent, Map map2, Map map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m33048e(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE)) {
                String strM33044a = XmlPullParserUtil.m33044a(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE);
                TtmlStyle ttmlStyleM38116o = m38116o(xmlPullParser, new TtmlStyle());
                if (strM33044a != null) {
                    for (String str : m38117p(strM33044a)) {
                        ttmlStyleM38116o.m38138a((TtmlStyle) map.get(str));
                    }
                }
                String strM38144g = ttmlStyleM38116o.m38144g();
                if (strM38144g != null) {
                    map.put(strM38144g, ttmlStyleM38116o);
                }
            } else if (XmlPullParserUtil.m33048e(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_REGION)) {
                TtmlRegion ttmlRegionM38114m = m38114m(xmlPullParser, i3, ttsExtent);
                if (ttmlRegionM38114m != null) {
                    map2.put(ttmlRegionM38114m.f45119a, ttmlRegionM38114m);
                }
            } else if (XmlPullParserUtil.m33048e(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA)) {
                m38112k(xmlPullParser, map3);
            }
        } while (!XmlPullParserUtil.m33046c(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD));
        return map;
    }

    /* JADX INFO: renamed from: k */
    private static void m38112k(XmlPullParser xmlPullParser, Map map) throws XmlPullParserException, IOException {
        String strM33044a;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m33048e(xmlPullParser, "image") && (strM33044a = XmlPullParserUtil.m33044a(xmlPullParser, "id")) != null) {
                map.put(strM33044a, xmlPullParser.nextText());
            }
        } while (!XmlPullParserUtil.m33046c(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:6:0x0039  */
    /* JADX INFO: renamed from: l */
    private static TtmlNode m38113l(XmlPullParser xmlPullParser, TtmlNode ttmlNode, Map map, FrameAndTickRate frameAndTickRate) throws SubtitleDecoderException {
        long j3;
        long j4;
        int attributeCount = xmlPullParser.getAttributeCount();
        TtmlStyle ttmlStyleM38116o = m38116o(xmlPullParser, null);
        String strSubstring = null;
        String str = "";
        long jM38118q = C16907C.TIME_UNSET;
        long jM38118q2 = C16907C.TIME_UNSET;
        long jM38118q3 = C16907C.TIME_UNSET;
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
                    jM38118q3 = m38118q(attributeValue, frameAndTickRate);
                    break;
                case "end":
                    jM38118q2 = m38118q(attributeValue, frameAndTickRate);
                    break;
                case "begin":
                    jM38118q = m38118q(attributeValue, frameAndTickRate);
                    break;
                case "style":
                    String[] strArrM38117p = m38117p(attributeValue);
                    if (strArrM38117p.length > 0) {
                        strArr = strArrM38117p;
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
            long j5 = ttmlNode.f45095d;
            j3 = C16907C.TIME_UNSET;
            if (j5 != C16907C.TIME_UNSET) {
                if (jM38118q != C16907C.TIME_UNSET) {
                    jM38118q += j5;
                }
                if (jM38118q2 != C16907C.TIME_UNSET) {
                    jM38118q2 += j5;
                }
            }
        } else {
            j3 = C16907C.TIME_UNSET;
        }
        long j6 = jM38118q;
        if (jM38118q2 != j3) {
            j4 = jM38118q2;
        } else if (jM38118q3 != j3) {
            j4 = j6 + jM38118q3;
        } else if (ttmlNode != null) {
            long j7 = ttmlNode.f45096e;
            if (j7 != j3) {
                j4 = j7;
            } else {
                j4 = jM38118q2;
            }
        } else {
            j4 = jM38118q2;
        }
        return TtmlNode.m38090c(xmlPullParser.getName(), j6, j4, ttmlStyleM38116o, strArr, str, strSubstring, ttmlNode);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:44:0x0169  */
    /* JADX WARN: Code duplicated, block: B:49:0x0189  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b4  */
    /* JADX INFO: renamed from: m */
    private static TtmlRegion m38114m(XmlPullParser xmlPullParser, int i3, TtsExtent ttsExtent) {
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        int i4;
        int i5;
        byte b3 = 0;
        String strM33044a = XmlPullParserUtil.m33044a(xmlPullParser, "id");
        if (strM33044a == null) {
            return null;
        }
        String strM33044a2 = XmlPullParserUtil.m33044a(xmlPullParser, "origin");
        if (strM33044a2 == null) {
            Log.m32767i("TtmlParser", "Ignoring region without an origin");
            return null;
        }
        Pattern pattern = f45109f;
        Matcher matcher = pattern.matcher(strM33044a2);
        Pattern pattern2 = f45110g;
        Matcher matcher2 = pattern2.matcher(strM33044a2);
        if (matcher.matches()) {
            try {
                float f8 = Float.parseFloat((String) Assertions.m32644e(matcher.group(1))) / 100.0f;
                f3 = Float.parseFloat((String) Assertions.m32644e(matcher.group(2))) / 100.0f;
                f4 = f8;
            } catch (NumberFormatException unused) {
                Log.m32767i("TtmlParser", "Ignoring region with malformed origin: " + strM33044a2);
                return null;
            }
        } else {
            if (!matcher2.matches()) {
                Log.m32767i("TtmlParser", "Ignoring region with unsupported origin: " + strM33044a2);
                return null;
            }
            if (ttsExtent == null) {
                Log.m32767i("TtmlParser", "Ignoring region with missing tts:extent: " + strM33044a2);
                return null;
            }
            try {
                int i6 = Integer.parseInt((String) Assertions.m32644e(matcher2.group(1)));
                int i7 = Integer.parseInt((String) Assertions.m32644e(matcher2.group(2)));
                f4 = i6 / ttsExtent.f45117a;
                f3 = i7 / ttsExtent.f45118b;
            } catch (NumberFormatException unused2) {
                Log.m32767i("TtmlParser", "Ignoring region with malformed origin: " + strM33044a2);
                return null;
            }
        }
        String strM33044a3 = XmlPullParserUtil.m33044a(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_EXTENT);
        if (strM33044a3 == null) {
            Log.m32767i("TtmlParser", "Ignoring region without an extent");
            return null;
        }
        Matcher matcher3 = pattern.matcher(strM33044a3);
        Matcher matcher4 = pattern2.matcher(strM33044a3);
        if (matcher3.matches()) {
            try {
                f5 = Float.parseFloat((String) Assertions.m32644e(matcher3.group(1))) / 100.0f;
                f6 = Float.parseFloat((String) Assertions.m32644e(matcher3.group(2))) / 100.0f;
            } catch (NumberFormatException unused3) {
                Log.m32767i("TtmlParser", "Ignoring region with malformed extent: " + strM33044a2);
                return null;
            }
        } else {
            if (!matcher4.matches()) {
                Log.m32767i("TtmlParser", "Ignoring region with unsupported extent: " + strM33044a2);
                return null;
            }
            if (ttsExtent == null) {
                Log.m32767i("TtmlParser", "Ignoring region with missing tts:extent: " + strM33044a2);
                return null;
            }
            try {
                int i8 = Integer.parseInt((String) Assertions.m32644e(matcher4.group(1)));
                int i9 = Integer.parseInt((String) Assertions.m32644e(matcher4.group(2)));
                f5 = i8 / ttsExtent.f45117a;
                f6 = i9 / ttsExtent.f45118b;
            } catch (NumberFormatException unused4) {
                Log.m32767i("TtmlParser", "Ignoring region with malformed extent: " + strM33044a2);
                return null;
            }
        }
        String strM33044a4 = XmlPullParserUtil.m33044a(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
        if (strM33044a4 != null) {
            String strM79169e = Ascii.m79169e(strM33044a4);
            strM79169e.hashCode();
            if (strM79169e.equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.CENTER)) {
                f7 = f3 + (f6 / 2.0f);
                i4 = 1;
            } else if (strM79169e.equals("after")) {
                f7 = f3 + f6;
                i4 = 2;
            } else {
                f7 = f3;
                i4 = 0;
            }
        } else {
            f7 = f3;
            i4 = 0;
        }
        float f9 = 1.0f / i3;
        String strM33044a5 = XmlPullParserUtil.m33044a(xmlPullParser, "writingMode");
        if (strM33044a5 != null) {
            String strM79169e2 = Ascii.m79169e(strM33044a5);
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
                    i5 = 2;
                    break;
                case 2:
                    i5 = 1;
                    break;
                default:
                    i5 = Integer.MIN_VALUE;
                    break;
            }
        } else {
            i5 = Integer.MIN_VALUE;
        }
        return new TtmlRegion(strM33044a, f4, f7, 0, i4, f5, f6, 1, f9, i5);
    }

    /* JADX INFO: renamed from: n */
    private static float m38115n(String str) {
        Matcher matcher = f45108e.matcher(str);
        if (!matcher.matches()) {
            Log.m32767i("TtmlParser", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) Assertions.m32644e(matcher.group(1)))));
        } catch (NumberFormatException e3) {
            Log.m32768j("TtmlParser", "Failed to parse shear: " + str, e3);
            return Float.MAX_VALUE;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:136:0x027c  */
    /* JADX WARN: Code duplicated, block: B:6:0x0022  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d8  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: o */
    private static TtmlStyle m38116o(XmlPullParser xmlPullParser, TtmlStyle ttmlStyle) {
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
                    ttmlStyle = m38105d(ttmlStyle).m38128B(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ITALIC.equalsIgnoreCase(attributeValue));
                    break;
                case 1:
                    ttmlStyle = m38105d(ttmlStyle).m38160x(attributeValue);
                    break;
                case 2:
                    ttmlStyle = m38105d(ttmlStyle).m38134H(m38107f(attributeValue));
                    break;
                case 3:
                    String strM79169e = Ascii.m79169e(attributeValue);
                    strM79169e.hashCode();
                    switch (strM79169e) {
                        case "nounderline":
                            ttmlStyle = m38105d(ttmlStyle).m38137K(false);
                            break;
                        case "underline":
                            ttmlStyle = m38105d(ttmlStyle).m38137K(true);
                            break;
                        case "nolinethrough":
                            ttmlStyle = m38105d(ttmlStyle).m38129C(false);
                            break;
                        case "linethrough":
                            ttmlStyle = m38105d(ttmlStyle).m38129C(true);
                            break;
                    }
                    break;
                case 4:
                    ttmlStyle = m38105d(ttmlStyle).m38158v(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.BOLD.equalsIgnoreCase(attributeValue));
                    break;
                case 5:
                    if (com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE.equals(xmlPullParser.getName())) {
                        ttmlStyle = m38105d(ttmlStyle).m38127A(attributeValue);
                    }
                    break;
                case 6:
                    String strM79169e2 = Ascii.m79169e(attributeValue);
                    strM79169e2.hashCode();
                    switch (strM79169e2) {
                        case "baseContainer":
                        case "base":
                            ttmlStyle = m38105d(ttmlStyle).m38132F(2);
                            break;
                        case "container":
                            ttmlStyle = m38105d(ttmlStyle).m38132F(1);
                            break;
                        case "delimiter":
                            ttmlStyle = m38105d(ttmlStyle).m38132F(4);
                            break;
                        case "textContainer":
                        case "text":
                            ttmlStyle = m38105d(ttmlStyle).m38132F(3);
                            break;
                    }
                    break;
                case 7:
                    ttmlStyle = m38105d(ttmlStyle);
                    try {
                        ttmlStyle.m38159w(ColorParser.m32679c(attributeValue));
                    } catch (IllegalArgumentException unused) {
                        Log.m32767i("TtmlParser", "Failed parsing color value: " + attributeValue);
                    }
                    break;
                case 8:
                    ttmlStyle = m38105d(ttmlStyle).m38133G(m38115n(attributeValue));
                    break;
                case 9:
                    String strM79169e3 = Ascii.m79169e(attributeValue);
                    strM79169e3.hashCode();
                    if (strM79169e3.equals("all")) {
                        ttmlStyle = m38105d(ttmlStyle).m38135I(true);
                    } else if (strM79169e3.equals("none")) {
                        ttmlStyle = m38105d(ttmlStyle).m38135I(false);
                    }
                    break;
                case 10:
                    try {
                        ttmlStyle = m38105d(ttmlStyle);
                        m38109h(attributeValue, ttmlStyle);
                    } catch (SubtitleDecoderException unused2) {
                        Log.m32767i("TtmlParser", "Failed parsing fontSize value: " + attributeValue);
                    }
                    break;
                case 11:
                    ttmlStyle = m38105d(ttmlStyle).m38136J(TextEmphasis.m38087a(attributeValue));
                    break;
                case 12:
                    String strM79169e4 = Ascii.m79169e(attributeValue);
                    strM79169e4.hashCode();
                    if (strM79169e4.equals("before")) {
                        ttmlStyle = m38105d(ttmlStyle).m38131E(1);
                    } else if (strM79169e4.equals("after")) {
                        ttmlStyle = m38105d(ttmlStyle).m38131E(2);
                    }
                    break;
                case 13:
                    ttmlStyle = m38105d(ttmlStyle);
                    try {
                        ttmlStyle.m38157u(ColorParser.m32679c(attributeValue));
                    } catch (IllegalArgumentException unused3) {
                        Log.m32767i("TtmlParser", "Failed parsing background value: " + attributeValue);
                    }
                    break;
                case 14:
                    ttmlStyle = m38105d(ttmlStyle).m38130D(m38107f(attributeValue));
                    break;
            }
        }
        return ttmlStyle;
    }

    /* JADX INFO: renamed from: p */
    private static String[] m38117p(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : Util.m32977a1(strTrim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x00b6  */
    /* JADX INFO: renamed from: q */
    private static long m38118q(String str, FrameAndTickRate frameAndTickRate) throws SubtitleDecoderException {
        double d3;
        double d4;
        byte b3 = 4;
        Matcher matcher = f45105b.matcher(str);
        if (matcher.matches()) {
            double d5 = (Long.parseLong((String) Assertions.m32644e(matcher.group(1))) * 3600) + (Long.parseLong((String) Assertions.m32644e(matcher.group(2))) * 60) + Long.parseLong((String) Assertions.m32644e(matcher.group(3)));
            String strGroup = matcher.group(4);
            double d6 = d5 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d7 = d6 + (strGroup2 != null ? Long.parseLong(strGroup2) / frameAndTickRate.f45114a : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) ((d7 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) frameAndTickRate.f45115b)) / ((double) frameAndTickRate.f45114a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f45106c.matcher(str);
        if (!matcher2.matches()) {
            throw new SubtitleDecoderException("Malformed time expression: " + str);
        }
        double d8 = Double.parseDouble((String) Assertions.m32644e(matcher2.group(1)));
        String str2 = (String) Assertions.m32644e(matcher2.group(2));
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
                d3 = frameAndTickRate.f45114a;
                d8 /= d3;
                return (long) (d8 * 1000000.0d);
            case 1:
                d4 = 3600.0d;
                break;
            case 2:
                d4 = 60.0d;
                break;
            case 3:
                d3 = frameAndTickRate.f45116c;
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

    /* JADX INFO: renamed from: r */
    private static TtsExtent m38119r(XmlPullParser xmlPullParser) {
        String strM33044a = XmlPullParserUtil.m33044a(xmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_EXTENT);
        if (strM33044a == null) {
            return null;
        }
        Matcher matcher = f45110g.matcher(strM33044a);
        if (!matcher.matches()) {
            Log.m32767i("TtmlParser", "Ignoring non-pixel tts extent: " + strM33044a);
            return null;
        }
        try {
            return new TtsExtent(Integer.parseInt((String) Assertions.m32644e(matcher.group(1))), Integer.parseInt((String) Assertions.m32644e(matcher.group(2))));
        } catch (NumberFormatException unused) {
            Log.m32767i("TtmlParser", "Ignoring malformed tts extent: " + strM33044a);
            return null;
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: a */
    public void mo37916a(byte[] bArr, int i3, int i4, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        LegacySubtitleUtil.m37899c(mo37918c(bArr, i3, i4), outputOptions, consumer);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo37917b(byte[] bArr, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        AbstractC3139d.m38022a(this, bArr, outputOptions, consumer);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: c */
    public Subtitle mo37918c(byte[] bArr, int i3, int i4) {
        FrameAndTickRate frameAndTickRate;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f45113a.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new TtmlRegion(""));
            TtsExtent ttsExtentM38119r = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i3, i4), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            FrameAndTickRate frameAndTickRateM38110i = f45112i;
            TtmlSubtitle ttmlSubtitle = null;
            int iM38108g = 15;
            int i5 = 0;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                TtmlNode ttmlNode = (TtmlNode) arrayDeque.peek();
                if (i5 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if (com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_TT.equals(name)) {
                            frameAndTickRateM38110i = m38110i(xmlPullParserNewPullParser);
                            iM38108g = m38108g(xmlPullParserNewPullParser, 15);
                            ttsExtentM38119r = m38119r(xmlPullParserNewPullParser);
                        }
                        TtsExtent ttsExtent = ttsExtentM38119r;
                        FrameAndTickRate frameAndTickRate2 = frameAndTickRateM38110i;
                        int i6 = iM38108g;
                        if (m38106e(name)) {
                            if (com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD.equals(name)) {
                                frameAndTickRate = frameAndTickRate2;
                                m38111j(xmlPullParserNewPullParser, map, i6, ttsExtent, map2, map3);
                            } else {
                                frameAndTickRate = frameAndTickRate2;
                                try {
                                    TtmlNode ttmlNodeM38113l = m38113l(xmlPullParserNewPullParser, ttmlNode, map2, frameAndTickRate);
                                    arrayDeque.push(ttmlNodeM38113l);
                                    if (ttmlNode != null) {
                                        ttmlNode.m38098a(ttmlNodeM38113l);
                                    }
                                } catch (SubtitleDecoderException e3) {
                                    Log.m32768j("TtmlParser", "Suppressing parser error", e3);
                                    i5++;
                                }
                            }
                            frameAndTickRateM38110i = frameAndTickRate;
                        } else {
                            Log.m32764f("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            i5++;
                            frameAndTickRateM38110i = frameAndTickRate2;
                        }
                        ttsExtentM38119r = ttsExtent;
                        iM38108g = i6;
                    } else if (eventType == 4) {
                        ((TtmlNode) Assertions.m32644e(ttmlNode)).m38098a(TtmlNode.m38091d(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals(com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_TT)) {
                            ttmlSubtitle = new TtmlSubtitle((TtmlNode) Assertions.m32644e((TtmlNode) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i5++;
                } else if (eventType == 3) {
                    i5--;
                }
                xmlPullParserNewPullParser.next();
            }
            return (Subtitle) Assertions.m32644e(ttmlSubtitle);
        } catch (IOException e4) {
            throw new IllegalStateException("Unexpected error when reading input.", e4);
        } catch (XmlPullParserException e5) {
            throw new IllegalStateException("Unable to decode source", e5);
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public /* synthetic */ void reset() {
        AbstractC3139d.m38024c(this);
    }
}
