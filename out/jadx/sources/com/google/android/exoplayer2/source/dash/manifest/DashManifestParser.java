package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.exoplayer2.C9702C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.XmlPullParserUtil;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.json.C12918ad;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.http2.Http2;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public class DashManifestParser extends DefaultHandler implements ParsingLoadable.Parser<DashManifest> {

    /* JADX INFO: renamed from: b */
    private static final Pattern f77690b = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* JADX INFO: renamed from: c */
    private static final Pattern f77691c = Pattern.compile("CC([1-4])=.*");

    /* JADX INFO: renamed from: d */
    private static final Pattern f77692d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* JADX INFO: renamed from: e */
    private static final int[] f77693e = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* JADX INFO: renamed from: a */
    private final XmlPullParserFactory f77694a;

    protected static final class RepresentationInfo {

        /* JADX INFO: renamed from: a */
        public final Format f77695a;

        /* JADX INFO: renamed from: b */
        public final ImmutableList f77696b;

        /* JADX INFO: renamed from: c */
        public final SegmentBase f77697c;

        /* JADX INFO: renamed from: d */
        public final String f77698d;

        /* JADX INFO: renamed from: e */
        public final ArrayList f77699e;

        /* JADX INFO: renamed from: f */
        public final ArrayList f77700f;

        /* JADX INFO: renamed from: g */
        public final long f77701g;

        /* JADX INFO: renamed from: h */
        public final List f77702h;

        /* JADX INFO: renamed from: i */
        public final List f77703i;

        public RepresentationInfo(Format format, List list, SegmentBase segmentBase, String str, ArrayList arrayList, ArrayList arrayList2, List list2, List list3, long j3) {
            this.f77695a = format;
            this.f77696b = ImmutableList.m80205u(list);
            this.f77697c = segmentBase;
            this.f77698d = str;
            this.f77699e = arrayList;
            this.f77700f = arrayList2;
            this.f77702h = list2;
            this.f77703i = list3;
            this.f77701g = j3;
        }
    }

    public DashManifestParser() {
        try {
            this.f77694a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e3) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e3);
        }
    }

    /* JADX INFO: renamed from: C */
    protected static int m71394C(List list) {
        String str;
        for (int i3 = 0; i3 < list.size(); i3++) {
            Descriptor descriptor = (Descriptor) list.get(i3);
            if ("urn:scte:dash:cc:cea-608:2015".equals(descriptor.f77704a) && (str = descriptor.f77705b) != null) {
                Matcher matcher = f77691c.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                Log.m73742i("MpdParser", "Unable to parse CEA-608 channel number from: " + descriptor.f77705b);
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: D */
    protected static int m71395D(List list) {
        String str;
        for (int i3 = 0; i3 < list.size(); i3++) {
            Descriptor descriptor = (Descriptor) list.get(i3);
            if ("urn:scte:dash:cc:cea-708:2015".equals(descriptor.f77704a) && (str = descriptor.f77705b) != null) {
                Matcher matcher = f77692d.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                Log.m73742i("MpdParser", "Unable to parse CEA-708 service block number from: " + descriptor.f77705b);
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: G */
    protected static long m71396G(XmlPullParser xmlPullParser, String str, long j3) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j3 : Util.m73974I0(attributeValue);
    }

    /* JADX INFO: renamed from: H */
    protected static Descriptor m71397H(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strM71413q0 = m71413q0(xmlPullParser, "schemeIdUri", "");
        String strM71413q1 = m71413q0(xmlPullParser, "value", null);
        String strM71413q2 = m71413q0(xmlPullParser, "id", null);
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.m74082d(xmlPullParser, str));
        return new Descriptor(strM71413q0, strM71413q1, strM71413q2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: I */
    protected static int m71398I(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null) {
            return -1;
        }
        String strM79169e = Ascii.m79169e(attributeValue);
        strM79169e.hashCode();
        switch (strM79169e) {
            case "4000":
                return 1;
            case "a000":
                return 2;
            case "f801":
                return 6;
            case "fa01":
                return 8;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: J */
    protected static int m71399J(XmlPullParser xmlPullParser) {
        int iM71405T = m71405T(xmlPullParser, "value", -1);
        if (iM71405T <= 0 || iM71405T >= 33) {
            return -1;
        }
        return iM71405T;
    }

    /* JADX INFO: renamed from: K */
    protected static int m71400K(XmlPullParser xmlPullParser) {
        int iBitCount;
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null || (iBitCount = Integer.bitCount(Integer.parseInt(attributeValue, 16))) == 0) {
            return -1;
        }
        return iBitCount;
    }

    /* JADX INFO: renamed from: L */
    protected static long m71401L(XmlPullParser xmlPullParser, String str, long j3) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j3 : Util.m73976J0(attributeValue);
    }

    /* JADX INFO: renamed from: M */
    protected static String m71402M(List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            Descriptor descriptor = (Descriptor) list.get(i3);
            String str = descriptor.f77704a;
            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str) && "JOC".equals(descriptor.f77705b)) {
                return MimeTypes.AUDIO_E_AC3_JOC;
            }
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str) && "ec+3".equals(descriptor.f77705b)) {
                return MimeTypes.AUDIO_E_AC3_JOC;
            }
        }
        return MimeTypes.AUDIO_E_AC3;
    }

    /* JADX INFO: renamed from: Q */
    protected static float m71403Q(XmlPullParser xmlPullParser, String str, float f3) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? f3 : Float.parseFloat(attributeValue);
    }

    /* JADX INFO: renamed from: R */
    protected static float m71404R(XmlPullParser xmlPullParser, float f3) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f3;
        }
        Matcher matcher = f77690b.matcher(attributeValue);
        if (!matcher.matches()) {
            return f3;
        }
        int i3 = Integer.parseInt(matcher.group(1));
        String strGroup = matcher.group(2);
        return !TextUtils.isEmpty(strGroup) ? i3 / Integer.parseInt(strGroup) : i3;
    }

    /* JADX INFO: renamed from: T */
    protected static int m71405T(XmlPullParser xmlPullParser, String str, int i3) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i3 : Integer.parseInt(attributeValue);
    }

    /* JADX INFO: renamed from: V */
    protected static long m71406V(List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            Descriptor descriptor = (Descriptor) list.get(i3);
            if (Ascii.m79165a("http://dashif.org/guidelines/last-segment-number", descriptor.f77704a)) {
                return Long.parseLong(descriptor.f77705b);
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: W */
    protected static long m71407W(XmlPullParser xmlPullParser, String str, long j3) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j3 : Long.parseLong(attributeValue);
    }

    /* JADX INFO: renamed from: Y */
    protected static int m71408Y(XmlPullParser xmlPullParser) {
        int iM71405T = m71405T(xmlPullParser, "value", -1);
        if (iM71405T < 0) {
            return -1;
        }
        int[] iArr = f77693e;
        if (iM71405T < iArr.length) {
            return iArr[iM71405T];
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    private long m71409a(List list, long j3, long j4, int i3, long j5) {
        int iM74042m = i3 >= 0 ? i3 + 1 : (int) Util.m74042m(j5 - j3, j4);
        for (int i4 = 0; i4 < iM74042m; i4++) {
            list.add(m71452l(j3, j4));
            j3 += j4;
        }
        return j3;
    }

    /* JADX INFO: renamed from: o */
    private static int m71410o(int i3, int i4) {
        if (i3 == -1) {
            return i4;
        }
        if (i4 == -1) {
            return i3;
        }
        Assertions.m73588g(i3 == i4);
        return i3;
    }

    /* JADX INFO: renamed from: p */
    private static String m71411p(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        Assertions.m73588g(str.equals(str2));
        return str;
    }

    /* JADX INFO: renamed from: q */
    private static void m71412q(ArrayList arrayList) {
        String str;
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList.size()) {
                str = null;
                break;
            }
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) arrayList.get(i3);
            if (C9702C.f73344c.equals(schemeData.f75155c) && (str = schemeData.f75156d) != null) {
                arrayList.remove(i3);
                break;
            }
            i3++;
        }
        if (str == null) {
            return;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            DrmInitData.SchemeData schemeData2 = (DrmInitData.SchemeData) arrayList.get(i4);
            if (C9702C.f73343b.equals(schemeData2.f75155c) && schemeData2.f75156d == null) {
                arrayList.set(i4, new DrmInitData.SchemeData(C9702C.f73344c, str, schemeData2.f75157f, schemeData2.f75158g));
            }
        }
    }

    /* JADX INFO: renamed from: q0 */
    protected static String m71413q0(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    /* JADX INFO: renamed from: r */
    private static void m71414r(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) arrayList.get(size);
            if (!schemeData.m69185c()) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((DrmInitData.SchemeData) arrayList.get(i3)).m69183a(schemeData)) {
                        arrayList.remove(size);
                        break;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: r0 */
    protected static String m71415r0(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                m71419v(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m74082d(xmlPullParser, str));
        return text;
    }

    /* JADX INFO: renamed from: s */
    private static long m71416s(long j3, long j4) {
        if (j4 != C16907C.TIME_UNSET) {
            j3 = j4;
        }
        return j3 == Long.MAX_VALUE ? C16907C.TIME_UNSET : j3;
    }

    /* JADX INFO: renamed from: t */
    private static String m71417t(String str, String str2) {
        if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str)) {
            return com.google.android.exoplayer2.util.MimeTypes.m73766c(str2);
        }
        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(str)) {
            return com.google.android.exoplayer2.util.MimeTypes.m73777n(str2);
        }
        if (com.google.android.exoplayer2.util.MimeTypes.m73781r(str) || com.google.android.exoplayer2.util.MimeTypes.m73779p(str)) {
            return str;
        }
        if (!MimeTypes.APPLICATION_MP4.equals(str)) {
            return null;
        }
        String strM73770g = com.google.android.exoplayer2.util.MimeTypes.m73770g(str2);
        return MimeTypes.TEXT_VTT.equals(strM73770g) ? MimeTypes.APPLICATION_MP4VTT : strM73770g;
    }

    /* JADX INFO: renamed from: u */
    private boolean m71418u(String[] strArr) {
        for (String str : strArr) {
            if (str.startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public static void m71419v(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (XmlPullParserUtil.m74083e(xmlPullParser)) {
            int i3 = 1;
            while (i3 != 0) {
                xmlPullParser.next();
                if (XmlPullParserUtil.m74083e(xmlPullParser)) {
                    i3++;
                } else if (XmlPullParserUtil.m74081c(xmlPullParser)) {
                    i3--;
                }
            }
        }
    }

    /* JADX INFO: renamed from: A */
    protected long m71420A(XmlPullParser xmlPullParser, long j3) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j3;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    /* JADX INFO: renamed from: B */
    protected List m71421B(XmlPullParser xmlPullParser, List list, boolean z2) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int i3 = attributeValue != null ? Integer.parseInt(attributeValue) : z2 ? 1 : Integer.MIN_VALUE;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i4 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String strM71415r0 = m71415r0(xmlPullParser, "BaseURL");
        if (UriUtil.m73953b(strM71415r0)) {
            if (attributeValue3 == null) {
                attributeValue3 = strM71415r0;
            }
            return Lists.m80515l(new BaseUrl(strM71415r0, attributeValue3, i3, i4));
        }
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < list.size(); i5++) {
            BaseUrl baseUrl = (BaseUrl) list.get(i5);
            String strM73955d = UriUtil.m73955d(baseUrl.f77673a, strM71415r0);
            String str = attributeValue3 == null ? strM73955d : attributeValue3;
            if (z2) {
                i3 = baseUrl.f77675c;
                i4 = baseUrl.f77676d;
                str = baseUrl.f77674b;
            }
            arrayList.add(new BaseUrl(strM73955d, str, i3, i4));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:67:0x010d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX INFO: renamed from: E */
    protected Pair m71422E(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        UUID uuid;
        String attributeValue;
        String str;
        String attributeValue2;
        ?? M69744a;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue3 != null) {
            String strM79169e = Ascii.m79169e(attributeValue3);
            strM79169e.hashCode();
            switch (strM79169e) {
                case "urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e":
                    uuid = C9702C.f73344c;
                    attributeValue = null;
                    str = attributeValue;
                    attributeValue2 = str;
                    M69744a = str;
                    break;
                case "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95":
                    uuid = C9702C.f73346e;
                    attributeValue = null;
                    str = attributeValue;
                    attributeValue2 = str;
                    M69744a = str;
                    break;
                case "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed":
                    uuid = C9702C.f73345d;
                    attributeValue = null;
                    str = attributeValue;
                    attributeValue2 = str;
                    M69744a = str;
                    break;
                case "urn:mpeg:dash:mp4protection:2011":
                    attributeValue = xmlPullParser.getAttributeValue(null, "value");
                    String strM74080b = XmlPullParserUtil.m74080b(xmlPullParser, "default_KID");
                    if (!TextUtils.isEmpty(strM74080b) && !"00000000-0000-0000-0000-000000000000".equals(strM74080b)) {
                        String[] strArrSplit = strM74080b.split("\\s+");
                        UUID[] uuidArr = new UUID[strArrSplit.length];
                        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                            uuidArr[i3] = UUID.fromString(strArrSplit[i3]);
                        }
                        uuid = C9702C.f73343b;
                        byte[] bArrM69745b = PsshAtomUtil.m69745b(uuid, uuidArr, null);
                        attributeValue2 = null;
                        M69744a = bArrM69745b;
                        break;
                    } else {
                        uuid = null;
                        str = null;
                        attributeValue2 = str;
                        M69744a = str;
                        break;
                    }
                    break;
                default:
                    uuid = null;
                    attributeValue = null;
                    str = attributeValue;
                    attributeValue2 = str;
                    M69744a = str;
                    break;
            }
        } else {
            uuid = null;
            attributeValue = null;
            str = attributeValue;
            attributeValue2 = str;
            M69744a = str;
        }
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m74084f(xmlPullParser, "clearkey:Laurl") && xmlPullParser.next() == 4) {
                M69744a = M69744a;
                attributeValue2 = xmlPullParser.getText();
            } else if (XmlPullParserUtil.m74084f(xmlPullParser, "ms:laurl")) {
                M69744a = M69744a;
                attributeValue2 = xmlPullParser.getAttributeValue(null, "licenseUrl");
            } else if (M69744a == 0 && XmlPullParserUtil.m74085g(xmlPullParser, "pssh") && xmlPullParser.next() == 4) {
                byte[] bArrDecode = Base64.decode(xmlPullParser.getText(), 0);
                UUID uuidM69749f = PsshAtomUtil.m69749f(bArrDecode);
                if (uuidM69749f == null) {
                    Log.m73742i("MpdParser", "Skipping malformed cenc:pssh data");
                    uuid = uuidM69749f;
                    M69744a = 0;
                    attributeValue2 = attributeValue2;
                } else {
                    M69744a = bArrDecode;
                    uuid = uuidM69749f;
                    attributeValue2 = attributeValue2;
                }
            } else if (M69744a == 0) {
                UUID uuid2 = C9702C.f73346e;
                if (uuid2.equals(uuid) && XmlPullParserUtil.m74084f(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                    M69744a = PsshAtomUtil.m69744a(uuid2, Base64.decode(xmlPullParser.getText(), 0));
                    attributeValue2 = attributeValue2;
                } else {
                    m71419v(xmlPullParser);
                    M69744a = M69744a;
                    attributeValue2 = attributeValue2;
                }
            } else {
                m71419v(xmlPullParser);
                M69744a = M69744a;
                attributeValue2 = attributeValue2;
            }
        } while (!XmlPullParserUtil.m74082d(xmlPullParser, "ContentProtection"));
        return Pair.create(attributeValue, uuid != null ? new DrmInitData.SchemeData(uuid, attributeValue2, MimeTypes.VIDEO_MP4, M69744a) : null);
    }

    /* JADX INFO: renamed from: F */
    protected int m71423F(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    /* JADX INFO: renamed from: N */
    protected Pair m71424N(XmlPullParser xmlPullParser, String str, String str2, long j3, long j4, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        long jM71407W = m71407W(xmlPullParser, "id", 0L);
        long jM71407W2 = m71407W(xmlPullParser, IronSourceConstants.EVENTS_DURATION, C16907C.TIME_UNSET);
        long jM71407W3 = m71407W(xmlPullParser, "presentationTime", 0L);
        long jM73986O0 = Util.m73986O0(jM71407W2, 1000L, j3);
        long jM73986O1 = Util.m73986O0(jM71407W3 - j4, 1000000L, j3);
        String strM71413q0 = m71413q0(xmlPullParser, "messageData", null);
        byte[] bArrM71425O = m71425O(xmlPullParser, byteArrayOutputStream);
        Long lValueOf = Long.valueOf(jM73986O1);
        if (strM71413q0 != null) {
            bArrM71425O = Util.m74034i0(strM71413q0);
        }
        return Pair.create(lValueOf, m71434c(str, str2, jM71407W, jM73986O0, bArrM71425O));
    }

    /* JADX INFO: renamed from: O */
    protected byte[] m71425O(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        xmlSerializerNewSerializer.setOutput(byteArrayOutputStream, Charsets.f85968c.name());
        xmlPullParser.nextToken();
        while (!XmlPullParserUtil.m74082d(xmlPullParser, "Event")) {
            switch (xmlPullParser.getEventType()) {
                case 0:
                    xmlSerializerNewSerializer.startDocument(null, Boolean.FALSE);
                    break;
                case 1:
                    xmlSerializerNewSerializer.endDocument();
                    break;
                case 2:
                    xmlSerializerNewSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    for (int i3 = 0; i3 < xmlPullParser.getAttributeCount(); i3++) {
                        xmlSerializerNewSerializer.attribute(xmlPullParser.getAttributeNamespace(i3), xmlPullParser.getAttributeName(i3), xmlPullParser.getAttributeValue(i3));
                    }
                    break;
                case 3:
                    xmlSerializerNewSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    break;
                case 4:
                    xmlSerializerNewSerializer.text(xmlPullParser.getText());
                    break;
                case 5:
                    xmlSerializerNewSerializer.cdsect(xmlPullParser.getText());
                    break;
                case 6:
                    xmlSerializerNewSerializer.entityRef(xmlPullParser.getText());
                    break;
                case 7:
                    xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParser.getText());
                    break;
                case 8:
                    xmlSerializerNewSerializer.processingInstruction(xmlPullParser.getText());
                    break;
                case 9:
                    xmlSerializerNewSerializer.comment(xmlPullParser.getText());
                    break;
                case 10:
                    xmlSerializerNewSerializer.docdecl(xmlPullParser.getText());
                    break;
            }
            xmlPullParser.nextToken();
        }
        xmlSerializerNewSerializer.flush();
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: P */
    protected EventStream m71426P(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        ArrayList arrayList;
        String strM71413q0 = m71413q0(xmlPullParser, "schemeIdUri", "");
        String strM71413q1 = m71413q0(xmlPullParser, "value", "");
        long jM71407W = m71407W(xmlPullParser, "timescale", 1L);
        long jM71407W2 = m71407W(xmlPullParser, "presentationTimeOffset", 0L);
        ArrayList arrayList2 = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(512);
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.m74084f(xmlPullParser, "Event")) {
                byteArrayOutputStream = byteArrayOutputStream2;
                long j3 = jM71407W2;
                arrayList = arrayList2;
                arrayList.add(m71424N(xmlPullParser, strM71413q0, strM71413q1, jM71407W, j3, byteArrayOutputStream));
            } else {
                byteArrayOutputStream = byteArrayOutputStream2;
                arrayList = arrayList2;
                m71419v(xmlPullParser);
            }
            if (XmlPullParserUtil.m74082d(xmlPullParser, "EventStream")) {
                break;
            }
            arrayList2 = arrayList;
            byteArrayOutputStream2 = byteArrayOutputStream;
            jM71407W2 = jM71407W2;
        }
        long[] jArr = new long[arrayList.size()];
        EventMessage[] eventMessageArr = new EventMessage[arrayList.size()];
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            Pair pair = (Pair) arrayList.get(i3);
            jArr[i3] = ((Long) pair.first).longValue();
            eventMessageArr[i3] = (EventMessage) pair.second;
        }
        return m71436d(strM71413q0, strM71413q1, jM71407W, jArr, eventMessageArr);
    }

    /* JADX INFO: renamed from: S */
    protected RangedUri m71427S(XmlPullParser xmlPullParser) {
        return m71435c0(xmlPullParser, "sourceURL", "range");
    }

    /* JADX INFO: renamed from: U */
    protected String m71428U(XmlPullParser xmlPullParser) {
        return m71415r0(xmlPullParser, "Label");
    }

    /* JADX WARN: Code duplicated, block: B:66:0x019b  */
    /* JADX WARN: Code duplicated, block: B:68:0x019f  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x01dc A[LOOP:0: B:24:0x00a0->B:80:0x01dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x0197 A[SYNTHETIC] */
    /* JADX INFO: renamed from: X */
    protected DashManifest m71429X(XmlPullParser xmlPullParser, Uri uri) throws XmlPullParserException, IOException {
        long j3;
        ArrayList arrayList;
        ArrayList arrayList2;
        long j4;
        Throwable th;
        ArrayList arrayList3;
        long j5;
        DashManifestParser dashManifestParser = this;
        boolean zM71418u = dashManifestParser.m71418u(dashManifestParser.m71431a0(xmlPullParser, "profiles", new String[0]));
        long j6 = C16907C.TIME_UNSET;
        long jM71396G = m71396G(xmlPullParser, "availabilityStartTime", C16907C.TIME_UNSET);
        long jM71401L = m71401L(xmlPullParser, "mediaPresentationDuration", C16907C.TIME_UNSET);
        long jM71401L2 = m71401L(xmlPullParser, "minBufferTime", C16907C.TIME_UNSET);
        Throwable th2 = null;
        boolean zEquals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long jM71401L3 = zEquals ? m71401L(xmlPullParser, "minimumUpdatePeriod", C16907C.TIME_UNSET) : -9223372036854775807L;
        long jM71401L4 = zEquals ? m71401L(xmlPullParser, "timeShiftBufferDepth", C16907C.TIME_UNSET) : -9223372036854775807L;
        long jM71401L5 = zEquals ? m71401L(xmlPullParser, "suggestedPresentationDelay", C16907C.TIME_UNSET) : -9223372036854775807L;
        long jM71396G2 = m71396G(xmlPullParser, "publishTime", C16907C.TIME_UNSET);
        long jM71420A = zEquals ? 0L : -9223372036854775807L;
        ArrayList arrayListM80515l = Lists.m80515l(new BaseUrl(uri.toString(), uri.toString(), zM71418u ? 1 : Integer.MIN_VALUE, 1));
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        long j7 = zEquals ? -9223372036854775807L : 0L;
        ProgramInformation programInformationM71433b0 = null;
        UtcTimingElement utcTimingElementM71463v0 = null;
        Uri uriM73956e = null;
        ServiceDescriptionElement serviceDescriptionElementM71459p0 = null;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.m74084f(xmlPullParser, "BaseURL")) {
                if (!z2) {
                    jM71420A = dashManifestParser.m71420A(xmlPullParser, jM71420A);
                    z2 = true;
                }
                arrayList5.addAll(dashManifestParser.m71421B(xmlPullParser, arrayListM80515l, zM71418u));
            } else if (XmlPullParserUtil.m74084f(xmlPullParser, "ProgramInformation")) {
                programInformationM71433b0 = m71433b0(xmlPullParser);
            } else if (XmlPullParserUtil.m74084f(xmlPullParser, "UTCTiming")) {
                utcTimingElementM71463v0 = m71463v0(xmlPullParser);
            } else if (XmlPullParserUtil.m74084f(xmlPullParser, HttpHeaders.LOCATION)) {
                uriM73956e = UriUtil.m73956e(uri.toString(), xmlPullParser.nextText());
            } else {
                if (XmlPullParserUtil.m74084f(xmlPullParser, "ServiceDescription")) {
                    serviceDescriptionElementM71459p0 = m71459p0(xmlPullParser);
                } else {
                    if (!XmlPullParserUtil.m74084f(xmlPullParser, "Period") || z3) {
                        j3 = jM71420A;
                        arrayList = arrayList5;
                        arrayList2 = arrayListM80515l;
                        j4 = j6;
                        th = th2;
                        arrayList3 = arrayList4;
                        m71419v(xmlPullParser);
                    } else {
                        j3 = jM71420A;
                        arrayList = arrayList5;
                        arrayList2 = arrayListM80515l;
                        arrayList3 = arrayList4;
                        j4 = j6;
                        th = th2;
                        Pair pairM71430Z = m71430Z(xmlPullParser, !arrayList5.isEmpty() ? arrayList5 : arrayListM80515l, j7, j3, jM71396G, jM71401L4, zM71418u);
                        Period period = (Period) pairM71430Z.first;
                        if (period.f77713b != j4) {
                            long jLongValue = ((Long) pairM71430Z.second).longValue();
                            long j8 = jLongValue == j4 ? j4 : period.f77713b + jLongValue;
                            arrayList3.add(period);
                            j7 = j8;
                        } else {
                            if (!zEquals) {
                                throw ParserException.m67976c("Unable to determine start of period " + arrayList3.size(), th);
                            }
                            arrayList3 = arrayList3;
                            z3 = true;
                        }
                    }
                    jM71420A = j3;
                }
                if (XmlPullParserUtil.m74082d(xmlPullParser, "MPD")) {
                    if (jM71401L != j4) {
                        j5 = jM71401L;
                    } else if (j7 != j4) {
                        j5 = j7;
                    } else {
                        if (!zEquals) {
                            throw ParserException.m67976c("Unable to determine duration of static manifest.", th);
                        }
                        j5 = jM71401L;
                    }
                    if (arrayList3.isEmpty()) {
                        throw ParserException.m67976c("No periods found.", th);
                    }
                    return m71440f(jM71396G, j5, jM71401L2, zEquals, jM71401L3, jM71401L4, jM71401L5, jM71396G2, programInformationM71433b0, utcTimingElementM71463v0, serviceDescriptionElementM71459p0, uriM73956e, arrayList3);
                }
                dashManifestParser = this;
                arrayList4 = arrayList3;
                th2 = th;
                arrayList5 = arrayList;
                arrayListM80515l = arrayList2;
                j6 = j4;
            }
            arrayList = arrayList5;
            arrayList2 = arrayListM80515l;
            j4 = j6;
            th = th2;
            arrayList3 = arrayList4;
            if (XmlPullParserUtil.m74082d(xmlPullParser, "MPD")) {
                if (jM71401L != j4) {
                    j5 = jM71401L;
                } else if (j7 != j4) {
                    j5 = j7;
                } else {
                    if (!zEquals) {
                        throw ParserException.m67976c("Unable to determine duration of static manifest.", th);
                    }
                    j5 = jM71401L;
                }
                if (arrayList3.isEmpty()) {
                    return m71440f(jM71396G, j5, jM71401L2, zEquals, jM71401L3, jM71401L4, jM71401L5, jM71396G2, programInformationM71433b0, utcTimingElementM71463v0, serviceDescriptionElementM71459p0, uriM73956e, arrayList3);
                }
                throw ParserException.m67976c("No periods found.", th);
            }
            dashManifestParser = this;
            arrayList4 = arrayList3;
            th2 = th;
            arrayList5 = arrayList;
            arrayListM80515l = arrayList2;
            j6 = j4;
        }
    }

    /* JADX INFO: renamed from: Z */
    protected Pair m71430Z(XmlPullParser xmlPullParser, List list, long j3, long j4, long j5, long j6, boolean z2) throws XmlPullParserException, IOException {
        ArrayList arrayList;
        List list2;
        List list3;
        Object obj;
        long j7;
        SegmentBase segmentBaseM71451k0;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        Object obj2 = null;
        String attributeValue = xmlPullParser2.getAttributeValue(null, "id");
        long jM71401L = m71401L(xmlPullParser2, "start", j3);
        long j8 = C16907C.TIME_UNSET;
        long j9 = j5 != C16907C.TIME_UNSET ? j5 + jM71401L : -9223372036854775807L;
        long jM71401L2 = m71401L(xmlPullParser2, IronSourceConstants.EVENTS_DURATION, C16907C.TIME_UNSET);
        List arrayList2 = new ArrayList();
        List arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        long jM71420A = j4;
        long j10 = -9223372036854775807L;
        SegmentBase segmentBaseM71447i0 = null;
        Descriptor descriptorM71397H = null;
        boolean z3 = false;
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.m74084f(xmlPullParser2, "BaseURL")) {
                if (!z3) {
                    jM71420A = m71420A(xmlPullParser2, jM71420A);
                    z3 = true;
                }
                arrayList4.addAll(m71421B(xmlPullParser2, list, z2));
                list3 = arrayList3;
                arrayList = arrayList4;
                j7 = j8;
                obj = obj2;
                list2 = arrayList2;
            } else {
                if (XmlPullParserUtil.m74084f(xmlPullParser2, "AdaptationSet")) {
                    jM71420A = jM71420A;
                    arrayList = arrayList4;
                    list2 = arrayList2;
                    list2.add(m71465x(xmlPullParser, !arrayList4.isEmpty() ? arrayList4 : list, segmentBaseM71447i0, jM71401L2, jM71420A, j10, j9, j6, z2));
                    xmlPullParser2 = xmlPullParser;
                    list3 = arrayList3;
                } else {
                    jM71420A = jM71420A;
                    List list4 = arrayList3;
                    arrayList = arrayList4;
                    list2 = arrayList2;
                    xmlPullParser2 = xmlPullParser;
                    if (XmlPullParserUtil.m74084f(xmlPullParser2, "EventStream")) {
                        list4.add(m71426P(xmlPullParser));
                        list3 = list4;
                    } else if (XmlPullParserUtil.m74084f(xmlPullParser2, "SegmentBase")) {
                        list3 = list4;
                        segmentBaseM71447i0 = m71447i0(xmlPullParser2, null);
                        obj = null;
                        jM71420A = jM71420A;
                        j7 = C16907C.TIME_UNSET;
                    } else {
                        list3 = list4;
                        if (XmlPullParserUtil.m74084f(xmlPullParser2, "SegmentList")) {
                            long jM71420A2 = m71420A(xmlPullParser2, C16907C.TIME_UNSET);
                            obj = null;
                            segmentBaseM71451k0 = m71449j0(xmlPullParser, null, j9, jM71401L2, jM71420A, jM71420A2, j6);
                            j10 = jM71420A2;
                            j7 = C16907C.TIME_UNSET;
                        } else {
                            obj = null;
                            if (XmlPullParserUtil.m74084f(xmlPullParser2, "SegmentTemplate")) {
                                long jM71420A3 = m71420A(xmlPullParser2, C16907C.TIME_UNSET);
                                j7 = -9223372036854775807L;
                                segmentBaseM71451k0 = m71451k0(xmlPullParser, null, ImmutableList.m80208z(), j9, jM71401L2, jM71420A, jM71420A3, j6);
                                j10 = jM71420A3;
                            } else {
                                j7 = C16907C.TIME_UNSET;
                                if (XmlPullParserUtil.m74084f(xmlPullParser2, "AssetIdentifier")) {
                                    descriptorM71397H = m71397H(xmlPullParser2, "AssetIdentifier");
                                } else {
                                    m71419v(xmlPullParser);
                                }
                                jM71420A = jM71420A;
                            }
                        }
                        segmentBaseM71447i0 = segmentBaseM71451k0;
                    }
                }
                obj = null;
                j7 = C16907C.TIME_UNSET;
                jM71420A = jM71420A;
            }
            if (XmlPullParserUtil.m74082d(xmlPullParser2, "Period")) {
                return Pair.create(m71442g(attributeValue, jM71401L, list2, list3, descriptorM71397H), Long.valueOf(jM71401L2));
            }
            arrayList2 = list2;
            arrayList4 = arrayList;
            obj2 = obj;
            arrayList3 = list3;
            j8 = j7;
        }
    }

    /* JADX INFO: renamed from: a0 */
    protected String[] m71431a0(XmlPullParser xmlPullParser, String str, String[] strArr) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? strArr : attributeValue.split(StringUtils.COMMA);
    }

    /* JADX INFO: renamed from: b */
    protected AdaptationSet m71432b(long j3, int i3, List list, List list2, List list3, List list4) {
        return new AdaptationSet(j3, i3, list, list2, list3, list4);
    }

    /* JADX INFO: renamed from: b0 */
    protected ProgramInformation m71433b0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strNextText = null;
        String strM71413q0 = m71413q0(xmlPullParser, "moreInformationURL", null);
        String strM71413q1 = m71413q0(xmlPullParser, C12918ad.f95477p, null);
        String strNextText2 = null;
        String strNextText3 = null;
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.m74084f(xmlPullParser, "Title")) {
                strNextText = xmlPullParser.nextText();
            } else if (XmlPullParserUtil.m74084f(xmlPullParser, "Source")) {
                strNextText2 = xmlPullParser.nextText();
            } else if (XmlPullParserUtil.m74084f(xmlPullParser, "Copyright")) {
                strNextText3 = xmlPullParser.nextText();
            } else {
                m71419v(xmlPullParser);
            }
            String str = strNextText3;
            if (XmlPullParserUtil.m74082d(xmlPullParser, "ProgramInformation")) {
                return new ProgramInformation(strNextText, strNextText2, str, strM71413q0, strM71413q1);
            }
            strNextText3 = str;
        }
    }

    /* JADX INFO: renamed from: c */
    protected EventMessage m71434c(String str, String str2, long j3, long j4, byte[] bArr) {
        return new EventMessage(str, str2, j4, j3, bArr);
    }

    /* JADX INFO: renamed from: c0 */
    protected RangedUri m71435c0(XmlPullParser xmlPullParser, String str, String str2) {
        long j3;
        long j4;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split("-");
            j3 = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                j4 = (Long.parseLong(strArrSplit[1]) - j3) + 1;
            }
            return m71444h(attributeValue, j3, j4);
        }
        j3 = 0;
        j4 = -1;
        return m71444h(attributeValue, j3, j4);
    }

    /* JADX INFO: renamed from: d */
    protected EventStream m71436d(String str, String str2, long j3, long[] jArr, EventMessage[] eventMessageArr) {
        return new EventStream(str, str2, j3, jArr, eventMessageArr);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x01ee A[LOOP:0: B:3:0x006a->B:57:0x01ee, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0198 A[EDGE_INSN: B:58:0x0198->B:47:0x0198 BREAK  A[LOOP:0: B:3:0x006a->B:57:0x01ee], SYNTHETIC] */
    /* JADX INFO: renamed from: d0 */
    protected RepresentationInfo m71437d0(XmlPullParser xmlPullParser, List list, String str, String str2, int i3, int i4, float f3, int i5, int i6, String str3, List list2, List list3, List list4, List list5, SegmentBase segmentBase, long j3, long j4, long j5, long j6, long j7, boolean z2) throws XmlPullParserException, IOException {
        long j8;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        long jM71420A;
        ArrayList arrayList6;
        SegmentBase singleSegmentBase;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        int iM71405T = m71405T(xmlPullParser, "bandwidth", -1);
        String strM71413q0 = m71413q0(xmlPullParser, "mimeType", str);
        String strM71413q1 = m71413q0(xmlPullParser, "codecs", str2);
        int iM71405T2 = m71405T(xmlPullParser, "width", i3);
        int iM71405T3 = m71405T(xmlPullParser, "height", i4);
        float fM71404R = m71404R(xmlPullParser, f3);
        int iM71405T4 = m71405T(xmlPullParser, "audioSamplingRate", i6);
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList(list4);
        ArrayList arrayList13 = new ArrayList(list5);
        int iM71467z = i5;
        SegmentBase segmentBaseM71451k0 = segmentBase;
        long jM71420A2 = j5;
        String str4 = null;
        boolean z3 = false;
        long j9 = j6;
        ArrayList arrayList14 = new ArrayList();
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.m74084f(xmlPullParser, "BaseURL")) {
                if (!z3) {
                    jM71420A2 = m71420A(xmlPullParser, jM71420A2);
                    z3 = true;
                }
                arrayList14.addAll(m71421B(xmlPullParser, list, z2));
            } else {
                if (XmlPullParserUtil.m74084f(xmlPullParser, "AudioChannelConfiguration")) {
                    singleSegmentBase = segmentBaseM71451k0;
                    iM71467z = m71467z(xmlPullParser);
                    arrayList4 = arrayList11;
                    arrayList5 = arrayList13;
                    arrayList9 = arrayList14;
                } else if (XmlPullParserUtil.m74084f(xmlPullParser, "SegmentBase")) {
                    segmentBaseM71451k0 = m71447i0(xmlPullParser, (SegmentBase.SingleSegmentBase) segmentBaseM71451k0);
                } else {
                    if (XmlPullParserUtil.m74084f(xmlPullParser, "SegmentList")) {
                        jM71420A = m71420A(xmlPullParser, j9);
                        j8 = jM71420A2;
                        arrayList8 = arrayList14;
                        arrayList = arrayList13;
                        arrayList2 = arrayList11;
                        arrayList3 = arrayList12;
                        segmentBaseM71451k0 = m71449j0(xmlPullParser, (SegmentBase.SegmentList) segmentBaseM71451k0, j3, j4, j8, jM71420A, j7);
                    } else {
                        j8 = jM71420A2;
                        ArrayList arrayList15 = arrayList14;
                        arrayList = arrayList13;
                        arrayList2 = arrayList11;
                        arrayList3 = arrayList12;
                        if (XmlPullParserUtil.m74084f(xmlPullParser, "SegmentTemplate")) {
                            jM71420A = m71420A(xmlPullParser, j9);
                            segmentBaseM71451k0 = m71451k0(xmlPullParser, (SegmentBase.SegmentTemplate) segmentBaseM71451k0, list5, j3, j4, j8, jM71420A, j7);
                            arrayList8 = arrayList15;
                        } else {
                            arrayList10 = arrayList10;
                            if (XmlPullParserUtil.m74084f(xmlPullParser, "ContentProtection")) {
                                Pair pairM71422E = m71422E(xmlPullParser);
                                Object obj = pairM71422E.first;
                                if (obj != null) {
                                    str4 = (String) obj;
                                }
                                Object obj2 = pairM71422E.second;
                                if (obj2 != null) {
                                    arrayList10.add((DrmInitData.SchemeData) obj2);
                                }
                                arrayList7 = arrayList15;
                                jM71420A2 = j8;
                                arrayList5 = arrayList;
                                arrayList4 = arrayList2;
                                arrayList12 = arrayList3;
                                arrayList6 = arrayList7;
                            } else {
                                if (XmlPullParserUtil.m74084f(xmlPullParser, "InbandEventStream")) {
                                    arrayList4 = arrayList2;
                                    arrayList4.add(m71397H(xmlPullParser, "InbandEventStream"));
                                    arrayList5 = arrayList;
                                    arrayList12 = arrayList3;
                                } else {
                                    arrayList4 = arrayList2;
                                    if (XmlPullParserUtil.m74084f(xmlPullParser, "EssentialProperty")) {
                                        arrayList12 = arrayList3;
                                        arrayList12.add(m71397H(xmlPullParser, "EssentialProperty"));
                                        arrayList5 = arrayList;
                                    } else {
                                        arrayList12 = arrayList3;
                                        if (XmlPullParserUtil.m74084f(xmlPullParser, "SupplementalProperty")) {
                                            arrayList5 = arrayList;
                                            arrayList5.add(m71397H(xmlPullParser, "SupplementalProperty"));
                                        } else {
                                            arrayList5 = arrayList;
                                            m71419v(xmlPullParser);
                                        }
                                    }
                                }
                                iM71467z = iM71467z;
                                jM71420A2 = j8;
                                arrayList6 = arrayList15;
                            }
                        }
                        singleSegmentBase = segmentBaseM71451k0;
                        arrayList9 = arrayList6;
                    }
                    j9 = jM71420A;
                    arrayList7 = arrayList8;
                    jM71420A2 = j8;
                    arrayList5 = arrayList;
                    arrayList4 = arrayList2;
                    arrayList12 = arrayList3;
                    arrayList6 = arrayList7;
                    singleSegmentBase = segmentBaseM71451k0;
                    arrayList9 = arrayList6;
                }
                if (XmlPullParserUtil.m74082d(xmlPullParser, "Representation")) {
                    break;
                }
                arrayList13 = arrayList5;
                arrayList11 = arrayList4;
                arrayList10 = arrayList10;
                segmentBaseM71451k0 = singleSegmentBase;
                iM71467z = iM71467z;
                arrayList14 = arrayList9;
            }
            iM71467z = iM71467z;
            singleSegmentBase = segmentBaseM71451k0;
            arrayList4 = arrayList11;
            arrayList5 = arrayList13;
            arrayList9 = arrayList14;
            if (XmlPullParserUtil.m74082d(xmlPullParser, "Representation")) {
                break;
                break;
            }
            arrayList13 = arrayList5;
            arrayList11 = arrayList4;
            arrayList10 = arrayList10;
            segmentBaseM71451k0 = singleSegmentBase;
            iM71467z = iM71467z;
            arrayList14 = arrayList9;
        }
        List list6 = arrayList5;
        List list7 = arrayList12;
        ArrayList arrayList16 = arrayList4;
        Format formatM71438e = m71438e(attributeValue, strM71413q0, iM71405T2, iM71405T3, fM71404R, iM71467z, iM71405T4, iM71405T, str3, list2, list3, strM71413q1, list7, list6);
        if (singleSegmentBase == null) {
            singleSegmentBase = new SegmentBase.SingleSegmentBase();
        }
        boolean zIsEmpty = arrayList9.isEmpty();
        List list8 = arrayList9;
        if (zIsEmpty) {
            list8 = list;
        }
        return new RepresentationInfo(formatM71438e, list8, singleSegmentBase, str4, arrayList10, arrayList16, list7, list6, -1L);
    }

    /* JADX INFO: renamed from: e */
    protected Format m71438e(String str, String str2, int i3, int i4, float f3, int i5, int i6, int i7, String str3, List list, List list2, String str4, List list3, List list4) {
        String str5 = str4;
        String strM71417t = m71417t(str2, str5);
        if (MimeTypes.AUDIO_E_AC3.equals(strM71417t)) {
            strM71417t = m71402M(list4);
            if (MimeTypes.AUDIO_E_AC3_JOC.equals(strM71417t)) {
                str5 = "ec+3";
            }
        }
        int iM71458o0 = m71458o0(list);
        int iM71445h0 = m71445h0(list) | m71439e0(list2) | m71443g0(list3) | m71443g0(list4);
        Pair pairM71460s0 = m71460s0(list3);
        Format.Builder builderM67625X = new Format.Builder().m67622U(str).m67614M(str2).m67634g0(strM71417t).m67612K(str5).m67629b0(i7).m67636i0(iM71458o0).m67632e0(iM71445h0).m67625X(str3);
        int iM71395D = -1;
        Format.Builder builderM67640m0 = builderM67625X.m67639l0(pairM71460s0 != null ? ((Integer) pairM71460s0.first).intValue() : -1).m67640m0(pairM71460s0 != null ? ((Integer) pairM71460s0.second).intValue() : -1);
        if (com.google.android.exoplayer2.util.MimeTypes.m73782s(strM71417t)) {
            builderM67640m0.m67641n0(i3).m67620S(i4).m67619R(f3);
        } else if (com.google.android.exoplayer2.util.MimeTypes.m73778o(strM71417t)) {
            builderM67640m0.m67611J(i5).m67635h0(i6);
        } else if (com.google.android.exoplayer2.util.MimeTypes.m73781r(strM71417t)) {
            if (MimeTypes.APPLICATION_CEA608.equals(strM71417t)) {
                iM71395D = m71394C(list2);
            } else if (MimeTypes.APPLICATION_CEA708.equals(strM71417t)) {
                iM71395D = m71395D(list2);
            }
            builderM67640m0.m67609H(iM71395D);
        } else if (com.google.android.exoplayer2.util.MimeTypes.m73779p(strM71417t)) {
            builderM67640m0.m67641n0(i3).m67620S(i4);
        }
        return builderM67640m0.m67608G();
    }

    /* JADX INFO: renamed from: e0 */
    protected int m71439e0(List list) {
        int iM71461t0;
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            Descriptor descriptor = (Descriptor) list.get(i4);
            if (Ascii.m79165a("urn:mpeg:dash:role:2011", descriptor.f77704a)) {
                iM71461t0 = m71441f0(descriptor.f77705b);
            } else {
                if (Ascii.m79165a("urn:tva:metadata:cs:AudioPurposeCS:2007", descriptor.f77704a)) {
                    iM71461t0 = m71461t0(descriptor.f77705b);
                }
            }
            i3 |= iM71461t0;
        }
        return i3;
    }

    /* JADX INFO: renamed from: f */
    protected DashManifest m71440f(long j3, long j4, long j5, boolean z2, long j6, long j7, long j8, long j9, ProgramInformation programInformation, UtcTimingElement utcTimingElement, ServiceDescriptionElement serviceDescriptionElement, Uri uri, List list) {
        return new DashManifest(j3, j4, j5, z2, j6, j7, j8, j9, programInformation, utcTimingElement, serviceDescriptionElement, uri, list);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: f0 */
    protected int m71441f0(String str) {
        if (str == null) {
            return 0;
        }
        byte b3 = -1;
        switch (str.hashCode()) {
            case -2060497896:
                if (str.equals("subtitle")) {
                    b3 = 0;
                }
                break;
            case -1724546052:
                if (str.equals("description")) {
                    b3 = 1;
                }
                break;
            case -1580883024:
                if (str.equals("enhanced-audio-intelligibility")) {
                    b3 = 2;
                }
                break;
            case -1574842690:
                if (str.equals("forced_subtitle")) {
                    b3 = 3;
                }
                break;
            case -1408024454:
                if (str.equals("alternate")) {
                    b3 = 4;
                }
                break;
            case -1396432756:
                if (str.equals("forced-subtitle")) {
                    b3 = 5;
                }
                break;
            case 99825:
                if (str.equals("dub")) {
                    b3 = 6;
                }
                break;
            case 3343801:
                if (str.equals(C14170v8.h.f104162Z)) {
                    b3 = 7;
                }
                break;
            case 3530173:
                if (str.equals("sign")) {
                    b3 = 8;
                }
                break;
            case 552573414:
                if (str.equals("caption")) {
                    b3 = 9;
                }
                break;
            case 899152809:
                if (str.equals("commentary")) {
                    b3 = 10;
                }
                break;
            case 1629013393:
                if (str.equals("emergency")) {
                    b3 = com.applovin.exoplayer2.common.base.Ascii.f52493VT;
                }
                break;
            case 1855372047:
                if (str.equals("supplementary")) {
                    b3 = com.applovin.exoplayer2.common.base.Ascii.f52482FF;
                }
                break;
        }
        switch (b3) {
            case 0:
            case 3:
            case 5:
                return 128;
            case 1:
                return 512;
            case 2:
                return C13781a.f101803n;
            case 4:
                return 2;
            case 6:
                return 16;
            case 7:
                return 1;
            case 8:
                return 256;
            case 9:
                return 64;
            case 10:
                return 8;
            case 11:
                return 32;
            case 12:
                return 4;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: g */
    protected Period m71442g(String str, long j3, List list, List list2, Descriptor descriptor) {
        return new Period(str, j3, list, list2, descriptor);
    }

    /* JADX INFO: renamed from: g0 */
    protected int m71443g0(List list) {
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            if (Ascii.m79165a("http://dashif.org/guidelines/trickmode", ((Descriptor) list.get(i4)).f77704a)) {
                i3 = Http2.INITIAL_MAX_FRAME_SIZE;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: h */
    protected RangedUri m71444h(String str, long j3, long j4) {
        return new RangedUri(str, j3, j4);
    }

    /* JADX INFO: renamed from: h0 */
    protected int m71445h0(List list) {
        int iM71441f0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            Descriptor descriptor = (Descriptor) list.get(i3);
            if (Ascii.m79165a("urn:mpeg:dash:role:2011", descriptor.f77704a)) {
                iM71441f0 |= m71441f0(descriptor.f77705b);
            }
        }
        return iM71441f0;
    }

    /* JADX INFO: renamed from: i */
    protected Representation m71446i(RepresentationInfo representationInfo, String str, String str2, ArrayList arrayList, ArrayList arrayList2) {
        Format.Builder builderM67570b = representationInfo.f77695a.m67570b();
        if (str != null) {
            builderM67570b.m67624W(str);
        }
        String str3 = representationInfo.f77698d;
        if (str3 != null) {
            str2 = str3;
        }
        ArrayList arrayList3 = representationInfo.f77699e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            m71412q(arrayList3);
            m71414r(arrayList3);
            builderM67570b.m67616O(new DrmInitData(str2, arrayList3));
        }
        ArrayList arrayList4 = representationInfo.f77700f;
        arrayList4.addAll(arrayList2);
        return Representation.m71473n(representationInfo.f77701g, builderM67570b.m67608G(), representationInfo.f77696b, representationInfo.f77697c, arrayList4, representationInfo.f77702h, representationInfo.f77703i, null);
    }

    /* JADX INFO: renamed from: i0 */
    protected SegmentBase.SingleSegmentBase m71447i0(XmlPullParser xmlPullParser, SegmentBase.SingleSegmentBase singleSegmentBase) throws XmlPullParserException, IOException {
        long j3;
        long j4;
        long jM71407W = m71407W(xmlPullParser, "timescale", singleSegmentBase != null ? singleSegmentBase.f77741b : 1L);
        long jM71407W2 = m71407W(xmlPullParser, "presentationTimeOffset", singleSegmentBase != null ? singleSegmentBase.f77742c : 0L);
        long j5 = singleSegmentBase != null ? singleSegmentBase.f77755d : 0L;
        long j6 = singleSegmentBase != null ? singleSegmentBase.f77756e : 0L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] strArrSplit = attributeValue.split("-");
            j4 = Long.parseLong(strArrSplit[0]);
            j3 = (Long.parseLong(strArrSplit[1]) - j4) + 1;
        } else {
            j3 = j6;
            j4 = j5;
        }
        RangedUri rangedUriM71427S = singleSegmentBase != null ? singleSegmentBase.f77740a : null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m74084f(xmlPullParser, "Initialization")) {
                rangedUriM71427S = m71427S(xmlPullParser);
            } else {
                m71419v(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m74082d(xmlPullParser, "SegmentBase"));
        return m71454m(rangedUriM71427S, jM71407W, jM71407W2, j4, j3);
    }

    /* JADX INFO: renamed from: j */
    protected SegmentBase.SegmentList m71448j(RangedUri rangedUri, long j3, long j4, long j5, long j6, List list, long j7, List list2, long j8, long j9) {
        return new SegmentBase.SegmentList(rangedUri, j3, j4, j5, j6, list, j7, list2, Util.m73960B0(j8), Util.m73960B0(j9));
    }

    /* JADX INFO: renamed from: j0 */
    protected SegmentBase.SegmentList m71449j0(XmlPullParser xmlPullParser, SegmentBase.SegmentList segmentList, long j3, long j4, long j5, long j6, long j7) throws XmlPullParserException, IOException {
        long jM71407W = m71407W(xmlPullParser, "timescale", segmentList != null ? segmentList.f77741b : 1L);
        long jM71407W2 = m71407W(xmlPullParser, "presentationTimeOffset", segmentList != null ? segmentList.f77742c : 0L);
        long jM71407W3 = m71407W(xmlPullParser, IronSourceConstants.EVENTS_DURATION, segmentList != null ? segmentList.f77744e : C16907C.TIME_UNSET);
        long jM71407W4 = m71407W(xmlPullParser, "startNumber", segmentList != null ? segmentList.f77743d : 1L);
        long jM71416s = m71416s(j5, j6);
        List listM71453l0 = null;
        List arrayList = null;
        RangedUri rangedUriM71427S = null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m74084f(xmlPullParser, "Initialization")) {
                rangedUriM71427S = m71427S(xmlPullParser);
            } else if (XmlPullParserUtil.m74084f(xmlPullParser, "SegmentTimeline")) {
                listM71453l0 = m71453l0(xmlPullParser, jM71407W, j4);
            } else if (XmlPullParserUtil.m74084f(xmlPullParser, "SegmentURL")) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(m71455m0(xmlPullParser));
            } else {
                m71419v(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m74082d(xmlPullParser, "SegmentList"));
        if (segmentList != null) {
            if (rangedUriM71427S == null) {
                rangedUriM71427S = segmentList.f77740a;
            }
            if (listM71453l0 == null) {
                listM71453l0 = segmentList.f77745f;
            }
            if (arrayList == null) {
                arrayList = segmentList.f77749j;
            }
        }
        return m71448j(rangedUriM71427S, jM71407W, jM71407W2, jM71407W4, jM71407W3, listM71453l0, jM71416s, arrayList, j7, j3);
    }

    /* JADX INFO: renamed from: k */
    protected SegmentBase.SegmentTemplate m71450k(RangedUri rangedUri, long j3, long j4, long j5, long j6, long j7, List list, long j8, UrlTemplate urlTemplate, UrlTemplate urlTemplate2, long j9, long j10) {
        return new SegmentBase.SegmentTemplate(rangedUri, j3, j4, j5, j6, j7, list, j8, urlTemplate, urlTemplate2, Util.m73960B0(j9), Util.m73960B0(j10));
    }

    /* JADX INFO: renamed from: k0 */
    protected SegmentBase.SegmentTemplate m71451k0(XmlPullParser xmlPullParser, SegmentBase.SegmentTemplate segmentTemplate, List list, long j3, long j4, long j5, long j6, long j7) throws XmlPullParserException, IOException {
        long jM71407W = m71407W(xmlPullParser, "timescale", segmentTemplate != null ? segmentTemplate.f77741b : 1L);
        long jM71407W2 = m71407W(xmlPullParser, "presentationTimeOffset", segmentTemplate != null ? segmentTemplate.f77742c : 0L);
        long jM71407W3 = m71407W(xmlPullParser, IronSourceConstants.EVENTS_DURATION, segmentTemplate != null ? segmentTemplate.f77744e : C16907C.TIME_UNSET);
        long jM71407W4 = m71407W(xmlPullParser, "startNumber", segmentTemplate != null ? segmentTemplate.f77743d : 1L);
        long jM71406V = m71406V(list);
        long jM71416s = m71416s(j5, j6);
        List listM71453l0 = null;
        UrlTemplate urlTemplateM71462u0 = m71462u0(xmlPullParser, C14170v8.h.f104142I0, segmentTemplate != null ? segmentTemplate.f77751k : null);
        UrlTemplate urlTemplateM71462u1 = m71462u0(xmlPullParser, GatewayException.GATEWAY_RESPONSE_DEPTH_INITIALIZATION, segmentTemplate != null ? segmentTemplate.f77750j : null);
        RangedUri rangedUriM71427S = null;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m74084f(xmlPullParser, "Initialization")) {
                rangedUriM71427S = m71427S(xmlPullParser);
            } else if (XmlPullParserUtil.m74084f(xmlPullParser, "SegmentTimeline")) {
                listM71453l0 = m71453l0(xmlPullParser, jM71407W, j4);
            } else {
                m71419v(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m74082d(xmlPullParser, "SegmentTemplate"));
        if (segmentTemplate != null) {
            if (rangedUriM71427S == null) {
                rangedUriM71427S = segmentTemplate.f77740a;
            }
            if (listM71453l0 == null) {
                listM71453l0 = segmentTemplate.f77745f;
            }
        }
        return m71450k(rangedUriM71427S, jM71407W, jM71407W2, jM71407W4, jM71406V, jM71407W3, listM71453l0, jM71416s, urlTemplateM71462u1, urlTemplateM71462u0, j7, j3);
    }

    /* JADX INFO: renamed from: l */
    protected SegmentBase.SegmentTimelineElement m71452l(long j3, long j4) {
        return new SegmentBase.SegmentTimelineElement(j3, j4);
    }

    /* JADX INFO: renamed from: l0 */
    protected List m71453l0(XmlPullParser xmlPullParser, long j3, long j4) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long jM71409a = 0;
        long jM71407W = -9223372036854775807L;
        boolean z2 = false;
        int iM71405T = 0;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m74084f(xmlPullParser, "S")) {
                long jM71407W2 = m71407W(xmlPullParser, "t", C16907C.TIME_UNSET);
                if (z2) {
                    jM71409a = m71409a(arrayList, jM71409a, jM71407W, iM71405T, jM71407W2);
                }
                if (jM71407W2 == C16907C.TIME_UNSET) {
                    jM71407W2 = jM71409a;
                }
                jM71407W = m71407W(xmlPullParser, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, C16907C.TIME_UNSET);
                iM71405T = m71405T(xmlPullParser, "r", 0);
                jM71409a = jM71407W2;
                z2 = true;
            } else {
                m71419v(xmlPullParser);
            }
        } while (!XmlPullParserUtil.m74082d(xmlPullParser, "SegmentTimeline"));
        if (z2) {
            m71409a(arrayList, jM71409a, jM71407W, iM71405T, Util.m73986O0(j4, j3, 1000L));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    protected SegmentBase.SingleSegmentBase m71454m(RangedUri rangedUri, long j3, long j4, long j5, long j6) {
        return new SegmentBase.SingleSegmentBase(rangedUri, j3, j4, j5, j6);
    }

    /* JADX INFO: renamed from: m0 */
    protected RangedUri m71455m0(XmlPullParser xmlPullParser) {
        return m71435c0(xmlPullParser, C14170v8.h.f104142I0, "mediaRange");
    }

    /* JADX INFO: renamed from: n */
    protected UtcTimingElement m71456n(String str, String str2) {
        return new UtcTimingElement(str, str2);
    }

    /* JADX INFO: renamed from: n0 */
    protected int m71457n0(String str) {
        if (str == null) {
            return 0;
        }
        return (str.equals("forced_subtitle") || str.equals("forced-subtitle")) ? 2 : 0;
    }

    /* JADX INFO: renamed from: o0 */
    protected int m71458o0(List list) {
        int iM71457n0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            Descriptor descriptor = (Descriptor) list.get(i3);
            if (Ascii.m79165a("urn:mpeg:dash:role:2011", descriptor.f77704a)) {
                iM71457n0 |= m71457n0(descriptor.f77705b);
            }
        }
        return iM71457n0;
    }

    /* JADX INFO: renamed from: p0 */
    protected ServiceDescriptionElement m71459p0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        long jM71407W = -9223372036854775807L;
        long jM71407W2 = -9223372036854775807L;
        long jM71407W3 = -9223372036854775807L;
        float fM71403Q = -3.4028235E38f;
        float fM71403Q2 = -3.4028235E38f;
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.m74084f(xmlPullParser, "Latency")) {
                jM71407W = m71407W(xmlPullParser, "target", C16907C.TIME_UNSET);
                jM71407W2 = m71407W(xmlPullParser, "min", C16907C.TIME_UNSET);
                jM71407W3 = m71407W(xmlPullParser, AppLovinMediationProvider.MAX, C16907C.TIME_UNSET);
            } else if (XmlPullParserUtil.m74084f(xmlPullParser, "PlaybackRate")) {
                fM71403Q = m71403Q(xmlPullParser, "min", -3.4028235E38f);
                fM71403Q2 = m71403Q(xmlPullParser, AppLovinMediationProvider.MAX, -3.4028235E38f);
            }
            long j3 = jM71407W;
            long j4 = jM71407W2;
            long j5 = jM71407W3;
            float f3 = fM71403Q;
            float f4 = fM71403Q2;
            if (XmlPullParserUtil.m74082d(xmlPullParser, "ServiceDescription")) {
                return new ServiceDescriptionElement(j3, j4, j5, f3, f4);
            }
            jM71407W = j3;
            jM71407W2 = j4;
            jM71407W3 = j5;
            fM71403Q = f3;
            fM71403Q2 = f4;
        }
    }

    /* JADX INFO: renamed from: s0 */
    protected Pair m71460s0(List list) {
        String str;
        for (int i3 = 0; i3 < list.size(); i3++) {
            Descriptor descriptor = (Descriptor) list.get(i3);
            if ((Ascii.m79165a("http://dashif.org/thumbnail_tile", descriptor.f77704a) || Ascii.m79165a("http://dashif.org/guidelines/thumbnail_tile", descriptor.f77704a)) && (str = descriptor.f77705b) != null) {
                String[] strArrM73998U0 = Util.m73998U0(str, "x");
                if (strArrM73998U0.length != 2) {
                    continue;
                } else {
                    try {
                        return Pair.create(Integer.valueOf(Integer.parseInt(strArrM73998U0[0])), Integer.valueOf(Integer.parseInt(strArrM73998U0[1])));
                    } catch (NumberFormatException unused) {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t0 */
    protected int m71461t0(String str) {
        if (str == null) {
            return 0;
        }
        byte b3 = -1;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    b3 = 0;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    b3 = 1;
                }
                break;
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                if (str.equals("3")) {
                    b3 = 2;
                }
                break;
            case IronSourceConstants.SET_USER_ID /* 52 */:
                if (str.equals("4")) {
                    b3 = 3;
                }
                break;
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                if (str.equals("6")) {
                    b3 = 4;
                }
                break;
        }
        switch (b3) {
            case 0:
                return 512;
            case 1:
                return C13781a.f101803n;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 1;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: u0 */
    protected UrlTemplate m71462u0(XmlPullParser xmlPullParser, String str, UrlTemplate urlTemplate) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? UrlTemplate.m71491b(attributeValue) : urlTemplate;
    }

    /* JADX INFO: renamed from: v0 */
    protected UtcTimingElement m71463v0(XmlPullParser xmlPullParser) {
        return m71456n(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public DashManifest parse(Uri uri, InputStream inputStream) throws ParserException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f77694a.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            if (xmlPullParserNewPullParser.next() == 2 && "MPD".equals(xmlPullParserNewPullParser.getName())) {
                return m71429X(xmlPullParserNewPullParser, uri);
            }
            throw ParserException.m67976c("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e3) {
            throw ParserException.m67976c(null, e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x030f A[LOOP:0: B:3:0x007e->B:71:0x030f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x02d0 A[EDGE_INSN: B:72:0x02d0->B:65:0x02d0 BREAK  A[LOOP:0: B:3:0x007e->B:71:0x030f], SYNTHETIC] */
    /* JADX INFO: renamed from: x */
    protected AdaptationSet m71465x(XmlPullParser xmlPullParser, List list, SegmentBase segmentBase, long j3, long j4, long j5, long j6, long j7, boolean z2) throws XmlPullParserException, IOException {
        long j8;
        ArrayList arrayList;
        Object obj;
        long j9;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        String str;
        ArrayList arrayList6;
        int i3;
        ArrayList arrayList7;
        long jM71420A;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        long jM71407W = m71407W(xmlPullParser2, "id", -1L);
        int iM71423F = m71423F(xmlPullParser);
        String attributeValue = xmlPullParser2.getAttributeValue(null, "mimeType");
        String attributeValue2 = xmlPullParser2.getAttributeValue(null, "codecs");
        int iM71405T = m71405T(xmlPullParser2, "width", -1);
        int iM71405T2 = m71405T(xmlPullParser2, "height", -1);
        float fM71404R = m71404R(xmlPullParser2, -1.0f);
        int iM71405T3 = m71405T(xmlPullParser2, "audioSamplingRate", -1);
        String str2 = C12918ad.f95477p;
        String attributeValue3 = xmlPullParser2.getAttributeValue(null, C12918ad.f95477p);
        String attributeValue4 = xmlPullParser2.getAttributeValue(null, "label");
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        SegmentBase segmentBaseM71451k0 = segmentBase;
        int i4 = iM71423F;
        String str3 = attributeValue3;
        String strM71428U = attributeValue4;
        String str4 = null;
        int iM71467z = -1;
        boolean z3 = false;
        long jM71420A2 = j4;
        long j10 = j5;
        while (true) {
            xmlPullParser.next();
            if (XmlPullParserUtil.m74084f(xmlPullParser2, "BaseURL")) {
                if (!z3) {
                    jM71420A2 = m71420A(xmlPullParser2, jM71420A2);
                    z3 = true;
                }
                j8 = j10;
                arrayList = arrayList9;
                arrayList15.addAll(m71421B(xmlPullParser2, list, z2));
            } else {
                j8 = j10;
                arrayList = arrayList9;
                if (XmlPullParserUtil.m74084f(xmlPullParser2, "ContentProtection")) {
                    Pair pairM71422E = m71422E(xmlPullParser);
                    Object obj2 = pairM71422E.first;
                    if (obj2 != null) {
                        str4 = (String) obj2;
                    }
                    Object obj3 = pairM71422E.second;
                    if (obj3 != null) {
                        arrayList8.add((DrmInitData.SchemeData) obj3);
                    }
                } else {
                    if (XmlPullParserUtil.m74084f(xmlPullParser2, "ContentComponent")) {
                        String strM71411p = m71411p(str3, xmlPullParser2.getAttributeValue(null, str2));
                        int iM71410o = m71410o(i4, m71423F(xmlPullParser));
                        str = strM71411p;
                        obj = null;
                        j9 = jM71420A2;
                        arrayList6 = arrayList14;
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList12;
                        arrayList4 = arrayList11;
                        arrayList5 = arrayList10;
                        i3 = iM71410o;
                        arrayList7 = arrayList;
                    } else {
                        int i5 = i4;
                        String str5 = str3;
                        if (XmlPullParserUtil.m74084f(xmlPullParser2, "Role")) {
                            arrayList11.add(m71397H(xmlPullParser2, "Role"));
                        } else if (XmlPullParserUtil.m74084f(xmlPullParser2, "AudioChannelConfiguration")) {
                            iM71467z = m71467z(xmlPullParser);
                        } else if (XmlPullParserUtil.m74084f(xmlPullParser2, "Accessibility")) {
                            arrayList10.add(m71397H(xmlPullParser2, "Accessibility"));
                        } else if (XmlPullParserUtil.m74084f(xmlPullParser2, "EssentialProperty")) {
                            arrayList12.add(m71397H(xmlPullParser2, "EssentialProperty"));
                        } else if (XmlPullParserUtil.m74084f(xmlPullParser2, "SupplementalProperty")) {
                            arrayList13.add(m71397H(xmlPullParser2, "SupplementalProperty"));
                        } else if (XmlPullParserUtil.m74084f(xmlPullParser2, "Representation")) {
                            j9 = jM71420A2;
                            arrayList2 = arrayList13;
                            arrayList3 = arrayList12;
                            arrayList4 = arrayList11;
                            arrayList5 = arrayList10;
                            obj = null;
                            str = str5;
                            RepresentationInfo representationInfoM71437d0 = m71437d0(xmlPullParser, !arrayList15.isEmpty() ? arrayList15 : list, attributeValue, attributeValue2, iM71405T, iM71405T2, fM71404R, iM71467z, iM71405T3, str5, arrayList4, arrayList5, arrayList3, arrayList2, segmentBaseM71451k0, j6, j3, j9, j8, j7, z2);
                            int iM71410o2 = m71410o(i5, com.google.android.exoplayer2.util.MimeTypes.m73774k(representationInfoM71437d0.f77695a.f73597n));
                            arrayList6 = arrayList14;
                            arrayList6.add(representationInfoM71437d0);
                            xmlPullParser2 = xmlPullParser;
                            i3 = iM71410o2;
                            arrayList7 = arrayList;
                        } else {
                            obj = null;
                            j9 = jM71420A2;
                            arrayList15 = arrayList15;
                            arrayList2 = arrayList13;
                            arrayList3 = arrayList12;
                            arrayList4 = arrayList11;
                            arrayList5 = arrayList10;
                            arrayList8 = arrayList8;
                            str2 = str2;
                            str = str5;
                            arrayList6 = arrayList14;
                            xmlPullParser2 = xmlPullParser;
                            if (XmlPullParserUtil.m74084f(xmlPullParser2, "SegmentBase")) {
                                segmentBaseM71451k0 = m71447i0(xmlPullParser2, (SegmentBase.SingleSegmentBase) segmentBaseM71451k0);
                                i3 = i5;
                                arrayList7 = arrayList;
                                j10 = j8;
                                xmlPullParser2 = xmlPullParser2;
                            } else {
                                if (XmlPullParserUtil.m74084f(xmlPullParser2, "SegmentList")) {
                                    jM71420A = m71420A(xmlPullParser2, j8);
                                    i3 = i5;
                                    segmentBaseM71451k0 = m71449j0(xmlPullParser, (SegmentBase.SegmentList) segmentBaseM71451k0, j6, j3, j9, jM71420A, j7);
                                } else {
                                    j10 = j8;
                                    i3 = i5;
                                    if (XmlPullParserUtil.m74084f(xmlPullParser2, "SegmentTemplate")) {
                                        jM71420A = m71420A(xmlPullParser2, j10);
                                        segmentBaseM71451k0 = m71451k0(xmlPullParser, (SegmentBase.SegmentTemplate) segmentBaseM71451k0, arrayList2, j6, j3, j9, jM71420A, j7);
                                    } else {
                                        xmlPullParser2 = xmlPullParser2;
                                        if (XmlPullParserUtil.m74084f(xmlPullParser2, "InbandEventStream")) {
                                            arrayList7 = arrayList;
                                            arrayList7.add(m71397H(xmlPullParser2, "InbandEventStream"));
                                        } else {
                                            arrayList7 = arrayList;
                                            if (XmlPullParserUtil.m74084f(xmlPullParser2, "Label")) {
                                                strM71428U = m71428U(xmlPullParser);
                                            } else if (XmlPullParserUtil.m74083e(xmlPullParser)) {
                                                m71466y(xmlPullParser);
                                            }
                                        }
                                    }
                                }
                                j10 = jM71420A;
                                arrayList7 = arrayList;
                            }
                        }
                        obj = null;
                        j9 = jM71420A2;
                        arrayList15 = arrayList15;
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList12;
                        arrayList4 = arrayList11;
                        arrayList5 = arrayList10;
                        arrayList8 = arrayList8;
                        str2 = str2;
                        i3 = i5;
                        str = str5;
                        arrayList7 = arrayList;
                        j10 = j8;
                        arrayList6 = arrayList14;
                    }
                    j10 = j8;
                }
                if (XmlPullParserUtil.m74082d(xmlPullParser2, "AdaptationSet")) {
                    break;
                }
                arrayList9 = arrayList7;
                arrayList14 = arrayList6;
                jM71420A2 = j9;
                arrayList15 = arrayList15;
                arrayList13 = arrayList2;
                arrayList12 = arrayList3;
                arrayList11 = arrayList4;
                arrayList10 = arrayList5;
                arrayList8 = arrayList8;
                str2 = str2;
                i4 = i3;
                str3 = str;
            }
            j10 = j8;
            arrayList15 = arrayList15;
            arrayList6 = arrayList14;
            arrayList2 = arrayList13;
            arrayList3 = arrayList12;
            arrayList4 = arrayList11;
            arrayList5 = arrayList10;
            arrayList8 = arrayList8;
            str2 = str2;
            i3 = i4;
            str = str3;
            obj = null;
            j9 = jM71420A2;
            arrayList7 = arrayList;
            if (XmlPullParserUtil.m74082d(xmlPullParser2, "AdaptationSet")) {
                break;
                break;
            }
            arrayList9 = arrayList7;
            arrayList14 = arrayList6;
            jM71420A2 = j9;
            arrayList15 = arrayList15;
            arrayList13 = arrayList2;
            arrayList12 = arrayList3;
            arrayList11 = arrayList4;
            arrayList10 = arrayList5;
            arrayList8 = arrayList8;
            str2 = str2;
            i4 = i3;
            str3 = str;
        }
        List arrayList16 = new ArrayList(arrayList6.size());
        for (int i6 = 0; i6 < arrayList6.size(); i6++) {
            arrayList16.add(m71446i((RepresentationInfo) arrayList6.get(i6), strM71428U, str4, arrayList8, arrayList7));
        }
        return m71432b(jM71407W, i3, arrayList16, arrayList5, arrayList3, arrayList2);
    }

    /* JADX INFO: renamed from: y */
    protected void m71466y(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        m71419v(xmlPullParser);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0012  */
    /* JADX INFO: renamed from: z */
    protected int m71467z(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strM71413q0 = m71413q0(xmlPullParser, "schemeIdUri", null);
        strM71413q0.hashCode();
        int iM71399J = -1;
        switch (strM71413q0) {
            case "urn:dts:dash:audio_channel_configuration:2012":
            case "tag:dts.com,2014:dash:audio_channel_configuration:2012":
                iM71399J = m71399J(xmlPullParser);
                break;
            case "urn:mpeg:dash:23003:3:audio_channel_configuration:2011":
                iM71399J = m71405T(xmlPullParser, "value", -1);
                break;
            case "tag:dolby.com,2014:dash:audio_channel_configuration:2011":
            case "urn:dolby:dash:audio_channel_configuration:2011":
                iM71399J = m71398I(xmlPullParser);
                break;
            case "urn:mpeg:mpegB:cicp:ChannelConfiguration":
                iM71399J = m71408Y(xmlPullParser);
                break;
            case "tag:dts.com,2018:uhd:audio_channel_configuration":
                iM71399J = m71400K(xmlPullParser);
                break;
        }
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.m74082d(xmlPullParser, "AudioChannelConfiguration"));
        return iM71399J;
    }
}
