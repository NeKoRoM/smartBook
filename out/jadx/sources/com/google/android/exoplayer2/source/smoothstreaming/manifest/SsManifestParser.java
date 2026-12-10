package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Util;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public class SsManifestParser implements ParsingLoadable.Parser<SsManifest> {

    /* JADX INFO: renamed from: a */
    private final XmlPullParserFactory f78705a;

    /* JADX INFO: loaded from: classes10.dex */
    private static abstract class ElementParser {

        /* JADX INFO: renamed from: a */
        private final String f78706a;

        /* JADX INFO: renamed from: b */
        private final String f78707b;

        /* JADX INFO: renamed from: c */
        private final ElementParser f78708c;

        /* JADX INFO: renamed from: d */
        private final List f78709d = new LinkedList();

        public ElementParser(ElementParser elementParser, String str, String str2) {
            this.f78708c = elementParser;
            this.f78706a = str;
            this.f78707b = str2;
        }

        /* JADX INFO: renamed from: e */
        private ElementParser m72180e(ElementParser elementParser, String str, String str2) {
            if ("QualityLevel".equals(str)) {
                return new QualityLevelParser(elementParser, str2);
            }
            if ("Protection".equals(str)) {
                return new ProtectionParser(elementParser, str2);
            }
            if ("StreamIndex".equals(str)) {
                return new StreamIndexParser(elementParser, str2);
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        protected void mo72181a(Object obj) {
        }

        /* JADX INFO: renamed from: b */
        protected abstract Object mo72182b();

        /* JADX INFO: renamed from: c */
        protected final Object m72183c(String str) {
            for (int i3 = 0; i3 < this.f78709d.size(); i3++) {
                Pair pair = (Pair) this.f78709d.get(i3);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            ElementParser elementParser = this.f78708c;
            if (elementParser == null) {
                return null;
            }
            return elementParser.m72183c(str);
        }

        /* JADX INFO: renamed from: d */
        protected boolean mo72184d(String str) {
            return false;
        }

        /* JADX INFO: renamed from: f */
        public final Object m72185f(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            boolean z2 = false;
            int i3 = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                if (eventType == 1) {
                    return null;
                }
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (this.f78707b.equals(name)) {
                        mo72193n(xmlPullParser);
                        z2 = true;
                    } else if (z2) {
                        if (i3 > 0) {
                            i3++;
                        } else if (mo72184d(name)) {
                            mo72193n(xmlPullParser);
                        } else {
                            ElementParser elementParserM72180e = m72180e(this, name, this.f78706a);
                            if (elementParserM72180e == null) {
                                i3 = 1;
                            } else {
                                mo72181a(elementParserM72180e.m72185f(xmlPullParser));
                            }
                        }
                    }
                } else if (eventType != 3) {
                    if (eventType == 4 && z2 && i3 == 0) {
                        mo72194o(xmlPullParser);
                    }
                } else if (!z2) {
                    continue;
                } else if (i3 > 0) {
                    i3--;
                } else {
                    String name2 = xmlPullParser.getName();
                    mo72187h(xmlPullParser);
                    if (!mo72184d(name2)) {
                        return mo72182b();
                    }
                }
                xmlPullParser.next();
            }
        }

        /* JADX INFO: renamed from: g */
        protected final boolean m72186g(XmlPullParser xmlPullParser, String str, boolean z2) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            return attributeValue != null ? Boolean.parseBoolean(attributeValue) : z2;
        }

        /* JADX INFO: renamed from: h */
        protected void mo72187h(XmlPullParser xmlPullParser) {
        }

        /* JADX INFO: renamed from: i */
        protected final int m72188i(XmlPullParser xmlPullParser, String str, int i3) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return i3;
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e3) {
                throw ParserException.m67976c(null, e3);
            }
        }

        /* JADX INFO: renamed from: j */
        protected final long m72189j(XmlPullParser xmlPullParser, String str, long j3) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return j3;
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e3) {
                throw ParserException.m67976c(null, e3);
            }
        }

        /* JADX INFO: renamed from: k */
        protected final int m72190k(XmlPullParser xmlPullParser, String str) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                throw new MissingFieldException(str);
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e3) {
                throw ParserException.m67976c(null, e3);
            }
        }

        /* JADX INFO: renamed from: l */
        protected final long m72191l(XmlPullParser xmlPullParser, String str) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                throw new MissingFieldException(str);
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e3) {
                throw ParserException.m67976c(null, e3);
            }
        }

        /* JADX INFO: renamed from: m */
        protected final String m72192m(XmlPullParser xmlPullParser, String str) throws MissingFieldException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new MissingFieldException(str);
        }

        /* JADX INFO: renamed from: n */
        protected void mo72193n(XmlPullParser xmlPullParser) {
        }

        /* JADX INFO: renamed from: o */
        protected void mo72194o(XmlPullParser xmlPullParser) {
        }

        /* JADX INFO: renamed from: p */
        protected final void m72195p(String str, Object obj) {
            this.f78709d.add(Pair.create(str, obj));
        }
    }

    public static class MissingFieldException extends ParserException {
        public MissingFieldException(String str) {
            super("Missing required field: " + str, null, true, 4);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class ProtectionParser extends ElementParser {

        /* JADX INFO: renamed from: e */
        private boolean f78710e;

        /* JADX INFO: renamed from: f */
        private UUID f78711f;

        /* JADX INFO: renamed from: g */
        private byte[] f78712g;

        public ProtectionParser(ElementParser elementParser, String str) {
            super(elementParser, str, "Protection");
        }

        /* JADX INFO: renamed from: q */
        private static TrackEncryptionBox[] m72196q(byte[] bArr) {
            return new TrackEncryptionBox[]{new TrackEncryptionBox(true, null, 8, m72197r(bArr), 0, 0, null)};
        }

        /* JADX INFO: renamed from: r */
        private static byte[] m72197r(byte[] bArr) {
            StringBuilder sb = new StringBuilder();
            for (int i3 = 0; i3 < bArr.length; i3 += 2) {
                sb.append((char) bArr[i3]);
            }
            String string = sb.toString();
            byte[] bArrDecode = Base64.decode(string.substring(string.indexOf("<KID>") + 5, string.indexOf("</KID>")), 0);
            m72199t(bArrDecode, 0, 3);
            m72199t(bArrDecode, 1, 2);
            m72199t(bArrDecode, 4, 5);
            m72199t(bArrDecode, 6, 7);
            return bArrDecode;
        }

        /* JADX INFO: renamed from: s */
        private static String m72198s(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }

        /* JADX INFO: renamed from: t */
        private static void m72199t(byte[] bArr, int i3, int i4) {
            byte b3 = bArr[i3];
            bArr[i3] = bArr[i4];
            bArr[i4] = b3;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* JADX INFO: renamed from: b */
        public Object mo72182b() {
            UUID uuid = this.f78711f;
            return new SsManifest.ProtectionElement(uuid, PsshAtomUtil.m69744a(uuid, this.f78712g), m72196q(this.f78712g));
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* JADX INFO: renamed from: d */
        public boolean mo72184d(String str) {
            return "ProtectionHeader".equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* JADX INFO: renamed from: h */
        public void mo72187h(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f78710e = false;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* JADX INFO: renamed from: n */
        public void mo72193n(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f78710e = true;
                this.f78711f = UUID.fromString(m72198s(xmlPullParser.getAttributeValue(null, "SystemID")));
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* JADX INFO: renamed from: o */
        public void mo72194o(XmlPullParser xmlPullParser) {
            if (this.f78710e) {
                this.f78712g = Base64.decode(xmlPullParser.getText(), 0);
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class QualityLevelParser extends ElementParser {

        /* JADX INFO: renamed from: e */
        private Format f78713e;

        public QualityLevelParser(ElementParser elementParser, String str) {
            super(elementParser, str, "QualityLevel");
        }

        /* JADX INFO: renamed from: q */
        private static List m72200q(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] bArrM73975J = Util.m73975J(str);
                byte[][] bArrM73622j = CodecSpecificDataUtil.m73622j(bArrM73975J);
                if (bArrM73622j == null) {
                    arrayList.add(bArrM73975J);
                } else {
                    Collections.addAll(arrayList, bArrM73622j);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: r */
        private static String m72201r(String str) {
            if (str.equalsIgnoreCase("H264") || str.equalsIgnoreCase("X264") || str.equalsIgnoreCase("AVC1") || str.equalsIgnoreCase("DAVC")) {
                return "video/avc";
            }
            if (str.equalsIgnoreCase("AAC") || str.equalsIgnoreCase("AACL") || str.equalsIgnoreCase("AACH") || str.equalsIgnoreCase("AACP")) {
                return MimeTypes.AUDIO_AAC;
            }
            if (str.equalsIgnoreCase("TTML") || str.equalsIgnoreCase("DFXP")) {
                return MimeTypes.APPLICATION_TTML;
            }
            if (str.equalsIgnoreCase("ac-3") || str.equalsIgnoreCase("dac3")) {
                return MimeTypes.AUDIO_AC3;
            }
            if (str.equalsIgnoreCase("ec-3") || str.equalsIgnoreCase("dec3")) {
                return MimeTypes.AUDIO_E_AC3;
            }
            if (str.equalsIgnoreCase("dtsc")) {
                return MimeTypes.AUDIO_DTS;
            }
            if (str.equalsIgnoreCase("dtsh") || str.equalsIgnoreCase("dtsl")) {
                return MimeTypes.AUDIO_DTS_HD;
            }
            if (str.equalsIgnoreCase("dtse")) {
                return MimeTypes.AUDIO_DTS_EXPRESS;
            }
            if (str.equalsIgnoreCase("opus")) {
                return MimeTypes.AUDIO_OPUS;
            }
            return null;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* JADX INFO: renamed from: b */
        public Object mo72182b() {
            return this.f78713e;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* JADX INFO: renamed from: n */
        public void mo72193n(XmlPullParser xmlPullParser) throws ParserException {
            int i3;
            Format.Builder builder = new Format.Builder();
            String strM72201r = m72201r(m72192m(xmlPullParser, "FourCC"));
            int iIntValue = ((Integer) m72183c("Type")).intValue();
            if (iIntValue == 2) {
                builder.m67614M(MimeTypes.VIDEO_MP4).m67641n0(m72190k(xmlPullParser, "MaxWidth")).m67620S(m72190k(xmlPullParser, "MaxHeight")).m67623V(m72200q(xmlPullParser.getAttributeValue(null, "CodecPrivateData")));
            } else if (iIntValue == 1) {
                if (strM72201r == null) {
                    strM72201r = MimeTypes.AUDIO_AAC;
                }
                int iM72190k = m72190k(xmlPullParser, "Channels");
                int iM72190k2 = m72190k(xmlPullParser, "SamplingRate");
                List listM72200q = m72200q(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                if (listM72200q.isEmpty() && MimeTypes.AUDIO_AAC.equals(strM72201r)) {
                    listM72200q = Collections.singletonList(AacUtil.m68642a(iM72190k2, iM72190k));
                }
                builder.m67614M(MimeTypes.AUDIO_MP4).m67611J(iM72190k).m67635h0(iM72190k2).m67623V(listM72200q);
            } else if (iIntValue == 3) {
                String str = (String) m72183c("Subtype");
                if (str == null) {
                    i3 = 0;
                } else if (str.equals("CAPT")) {
                    i3 = 64;
                } else if (str.equals("DESC")) {
                    i3 = 1024;
                } else {
                    i3 = 0;
                }
                builder.m67614M(MimeTypes.APPLICATION_MP4).m67632e0(i3);
            } else {
                builder.m67614M(MimeTypes.APPLICATION_MP4);
            }
            this.f78713e = builder.m67622U(xmlPullParser.getAttributeValue(null, "Index")).m67624W((String) m72183c("Name")).m67634g0(strM72201r).m67610I(m72190k(xmlPullParser, "Bitrate")).m67625X((String) m72183c("Language")).m67608G();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class SmoothStreamingMediaParser extends ElementParser {

        /* JADX INFO: renamed from: e */
        private final List f78714e;

        /* JADX INFO: renamed from: f */
        private int f78715f;

        /* JADX INFO: renamed from: g */
        private int f78716g;

        /* JADX INFO: renamed from: h */
        private long f78717h;

        /* JADX INFO: renamed from: i */
        private long f78718i;

        /* JADX INFO: renamed from: j */
        private long f78719j;

        /* JADX INFO: renamed from: k */
        private int f78720k;

        /* JADX INFO: renamed from: l */
        private boolean f78721l;

        /* JADX INFO: renamed from: m */
        private SsManifest.ProtectionElement f78722m;

        public SmoothStreamingMediaParser(ElementParser elementParser, String str) {
            super(elementParser, str, "SmoothStreamingMedia");
            this.f78720k = -1;
            this.f78722m = null;
            this.f78714e = new LinkedList();
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* JADX INFO: renamed from: a */
        public void mo72181a(Object obj) {
            if (obj instanceof SsManifest.StreamElement) {
                this.f78714e.add((SsManifest.StreamElement) obj);
            } else if (obj instanceof SsManifest.ProtectionElement) {
                Assertions.m73588g(this.f78722m == null);
                this.f78722m = (SsManifest.ProtectionElement) obj;
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* JADX INFO: renamed from: b */
        public Object mo72182b() {
            int size = this.f78714e.size();
            SsManifest.StreamElement[] streamElementArr = new SsManifest.StreamElement[size];
            this.f78714e.toArray(streamElementArr);
            if (this.f78722m != null) {
                SsManifest.ProtectionElement protectionElement = this.f78722m;
                DrmInitData drmInitData = new DrmInitData(new DrmInitData.SchemeData(protectionElement.f78686a, MimeTypes.VIDEO_MP4, protectionElement.f78687b));
                for (int i3 = 0; i3 < size; i3++) {
                    SsManifest.StreamElement streamElement = streamElementArr[i3];
                    int i4 = streamElement.f78689a;
                    if (i4 == 2 || i4 == 1) {
                        Format[] formatArr = streamElement.f78698j;
                        for (int i5 = 0; i5 < formatArr.length; i5++) {
                            formatArr[i5] = formatArr[i5].m67570b().m67616O(drmInitData).m67608G();
                        }
                    }
                }
            }
            return new SsManifest(this.f78715f, this.f78716g, this.f78717h, this.f78718i, this.f78719j, this.f78720k, this.f78721l, this.f78722m, streamElementArr);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* JADX INFO: renamed from: n */
        public void mo72193n(XmlPullParser xmlPullParser) {
            this.f78715f = m72190k(xmlPullParser, "MajorVersion");
            this.f78716g = m72190k(xmlPullParser, "MinorVersion");
            this.f78717h = m72189j(xmlPullParser, "TimeScale", 10000000L);
            this.f78718i = m72191l(xmlPullParser, "Duration");
            this.f78719j = m72189j(xmlPullParser, "DVRWindowLength", 0L);
            this.f78720k = m72188i(xmlPullParser, "LookaheadCount", -1);
            this.f78721l = m72186g(xmlPullParser, "IsLive", false);
            m72195p("TimeScale", Long.valueOf(this.f78717h));
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class StreamIndexParser extends ElementParser {

        /* JADX INFO: renamed from: e */
        private final String f78723e;

        /* JADX INFO: renamed from: f */
        private final List f78724f;

        /* JADX INFO: renamed from: g */
        private int f78725g;

        /* JADX INFO: renamed from: h */
        private String f78726h;

        /* JADX INFO: renamed from: i */
        private long f78727i;

        /* JADX INFO: renamed from: j */
        private String f78728j;

        /* JADX INFO: renamed from: k */
        private String f78729k;

        /* JADX INFO: renamed from: l */
        private int f78730l;

        /* JADX INFO: renamed from: m */
        private int f78731m;

        /* JADX INFO: renamed from: n */
        private int f78732n;

        /* JADX INFO: renamed from: o */
        private int f78733o;

        /* JADX INFO: renamed from: p */
        private String f78734p;

        /* JADX INFO: renamed from: q */
        private ArrayList f78735q;

        /* JADX INFO: renamed from: r */
        private long f78736r;

        public StreamIndexParser(ElementParser elementParser, String str) {
            super(elementParser, str, "StreamIndex");
            this.f78723e = str;
            this.f78724f = new LinkedList();
        }

        /* JADX INFO: renamed from: q */
        private void m72202q(XmlPullParser xmlPullParser) throws ParserException {
            int iM72204s = m72204s(xmlPullParser);
            this.f78725g = iM72204s;
            m72195p("Type", Integer.valueOf(iM72204s));
            if (this.f78725g == 3) {
                this.f78726h = m72192m(xmlPullParser, "Subtype");
            } else {
                this.f78726h = xmlPullParser.getAttributeValue(null, "Subtype");
            }
            m72195p("Subtype", this.f78726h);
            String attributeValue = xmlPullParser.getAttributeValue(null, "Name");
            this.f78728j = attributeValue;
            m72195p("Name", attributeValue);
            this.f78729k = m72192m(xmlPullParser, "Url");
            this.f78730l = m72188i(xmlPullParser, "MaxWidth", -1);
            this.f78731m = m72188i(xmlPullParser, "MaxHeight", -1);
            this.f78732n = m72188i(xmlPullParser, "DisplayWidth", -1);
            this.f78733o = m72188i(xmlPullParser, "DisplayHeight", -1);
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "Language");
            this.f78734p = attributeValue2;
            m72195p("Language", attributeValue2);
            long jM72188i = m72188i(xmlPullParser, "TimeScale", -1);
            this.f78727i = jM72188i;
            if (jM72188i == -1) {
                this.f78727i = ((Long) m72183c("TimeScale")).longValue();
            }
            this.f78735q = new ArrayList();
        }

        /* JADX INFO: renamed from: r */
        private void m72203r(XmlPullParser xmlPullParser) throws ParserException {
            int size = this.f78735q.size();
            long jM72189j = m72189j(xmlPullParser, "t", C16907C.TIME_UNSET);
            int i3 = 1;
            if (jM72189j == C16907C.TIME_UNSET) {
                if (size == 0) {
                    jM72189j = 0;
                } else {
                    if (this.f78736r == -1) {
                        throw ParserException.m67976c("Unable to infer start time", null);
                    }
                    jM72189j = ((Long) this.f78735q.get(size - 1)).longValue() + this.f78736r;
                }
            }
            this.f78735q.add(Long.valueOf(jM72189j));
            this.f78736r = m72189j(xmlPullParser, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, C16907C.TIME_UNSET);
            long jM72189j2 = m72189j(xmlPullParser, "r", 1L);
            if (jM72189j2 > 1 && this.f78736r == C16907C.TIME_UNSET) {
                throw ParserException.m67976c("Repeated chunk with unspecified duration", null);
            }
            while (true) {
                long j3 = i3;
                if (j3 >= jM72189j2) {
                    return;
                }
                this.f78735q.add(Long.valueOf((this.f78736r * j3) + jM72189j));
                i3++;
            }
        }

        /* JADX INFO: renamed from: s */
        private int m72204s(XmlPullParser xmlPullParser) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
            if (attributeValue == null) {
                throw new MissingFieldException("Type");
            }
            if ("audio".equalsIgnoreCase(attributeValue)) {
                return 1;
            }
            if ("video".equalsIgnoreCase(attributeValue)) {
                return 2;
            }
            if ("text".equalsIgnoreCase(attributeValue)) {
                return 3;
            }
            throw ParserException.m67976c("Invalid key value[" + attributeValue + C14170v8.i.f104248e, null);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* JADX INFO: renamed from: a */
        public void mo72181a(Object obj) {
            if (obj instanceof Format) {
                this.f78724f.add((Format) obj);
            }
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* JADX INFO: renamed from: b */
        public Object mo72182b() {
            Format[] formatArr = new Format[this.f78724f.size()];
            this.f78724f.toArray(formatArr);
            return new SsManifest.StreamElement(this.f78723e, this.f78729k, this.f78725g, this.f78726h, this.f78727i, this.f78728j, this.f78730l, this.f78731m, this.f78732n, this.f78733o, this.f78734p, formatArr, this.f78735q, this.f78736r);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* JADX INFO: renamed from: d */
        public boolean mo72184d(String str) {
            return "c".equals(str);
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser.ElementParser
        /* JADX INFO: renamed from: n */
        public void mo72193n(XmlPullParser xmlPullParser) throws ParserException {
            if ("c".equals(xmlPullParser.getName())) {
                m72203r(xmlPullParser);
            } else {
                m72202q(xmlPullParser);
            }
        }
    }

    public SsManifestParser() {
        try {
            this.f78705a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e3) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e3);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SsManifest parse(Uri uri, InputStream inputStream) throws ParserException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f78705a.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            return (SsManifest) new SmoothStreamingMediaParser(null, uri.toString()).m72185f(xmlPullParserNewPullParser);
        } catch (XmlPullParserException e3) {
            throw ParserException.m67976c(null, e3);
        }
    }
}
