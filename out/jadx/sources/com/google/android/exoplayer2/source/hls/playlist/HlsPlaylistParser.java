package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.exoplayer2.C9702C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.Iterables;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class HlsPlaylistParser implements ParsingLoadable.Parser<HlsPlaylist> {

    /* JADX INFO: renamed from: a */
    private final HlsMultivariantPlaylist f78169a;

    /* JADX INFO: renamed from: b */
    private final HlsMediaPlaylist f78170b;

    /* JADX INFO: renamed from: c */
    private static final Pattern f78145c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: d */
    private static final Pattern f78146d = Pattern.compile("VIDEO=\"(.+?)\"");

    /* JADX INFO: renamed from: e */
    private static final Pattern f78147e = Pattern.compile("AUDIO=\"(.+?)\"");

    /* JADX INFO: renamed from: f */
    private static final Pattern f78148f = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* JADX INFO: renamed from: g */
    private static final Pattern f78149g = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* JADX INFO: renamed from: h */
    private static final Pattern f78150h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: i */
    private static final Pattern f78151i = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* JADX INFO: renamed from: j */
    private static final Pattern f78152j = Pattern.compile("CODECS=\"(.+?)\"");

    /* JADX INFO: renamed from: k */
    private static final Pattern f78153k = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* JADX INFO: renamed from: l */
    private static final Pattern f78154l = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: m */
    private static final Pattern f78155m = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* JADX INFO: renamed from: n */
    private static final Pattern f78156n = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: o */
    private static final Pattern f78157o = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: p */
    private static final Pattern f78158p = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* JADX INFO: renamed from: q */
    private static final Pattern f78159q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* JADX INFO: renamed from: r */
    private static final Pattern f78160r = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: s */
    private static final Pattern f78161s = m71744b("CAN-SKIP-DATERANGES");

    /* JADX INFO: renamed from: t */
    private static final Pattern f78162t = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* JADX INFO: renamed from: u */
    private static final Pattern f78163u = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: v */
    private static final Pattern f78164v = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: w */
    private static final Pattern f78165w = m71744b("CAN-BLOCK-RELOAD");

    /* JADX INFO: renamed from: x */
    private static final Pattern f78166x = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* JADX INFO: renamed from: y */
    private static final Pattern f78167y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: z */
    private static final Pattern f78168z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* JADX INFO: renamed from: A */
    private static final Pattern f78117A = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* JADX INFO: renamed from: B */
    private static final Pattern f78118B = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* JADX INFO: renamed from: C */
    private static final Pattern f78119C = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* JADX INFO: renamed from: D */
    private static final Pattern f78120D = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* JADX INFO: renamed from: E */
    private static final Pattern f78121E = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* JADX INFO: renamed from: F */
    private static final Pattern f78122F = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* JADX INFO: renamed from: G */
    private static final Pattern f78123G = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* JADX INFO: renamed from: H */
    private static final Pattern f78124H = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* JADX INFO: renamed from: I */
    private static final Pattern f78125I = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* JADX INFO: renamed from: J */
    private static final Pattern f78126J = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* JADX INFO: renamed from: K */
    private static final Pattern f78127K = Pattern.compile("URI=\"(.+?)\"");

    /* JADX INFO: renamed from: L */
    private static final Pattern f78128L = Pattern.compile("IV=([^,.*]+)");

    /* JADX INFO: renamed from: M */
    private static final Pattern f78129M = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* JADX INFO: renamed from: N */
    private static final Pattern f78130N = Pattern.compile("TYPE=(PART|MAP)");

    /* JADX INFO: renamed from: O */
    private static final Pattern f78131O = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* JADX INFO: renamed from: P */
    private static final Pattern f78132P = Pattern.compile("NAME=\"(.+?)\"");

    /* JADX INFO: renamed from: Q */
    private static final Pattern f78133Q = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* JADX INFO: renamed from: R */
    private static final Pattern f78134R = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* JADX INFO: renamed from: S */
    private static final Pattern f78135S = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* JADX INFO: renamed from: T */
    private static final Pattern f78136T = m71744b("AUTOSELECT");

    /* JADX INFO: renamed from: U */
    private static final Pattern f78137U = m71744b("DEFAULT");

    /* JADX INFO: renamed from: V */
    private static final Pattern f78138V = m71744b("FORCED");

    /* JADX INFO: renamed from: W */
    private static final Pattern f78139W = m71744b("INDEPENDENT");

    /* JADX INFO: renamed from: X */
    private static final Pattern f78140X = m71744b("GAP");

    /* JADX INFO: renamed from: Y */
    private static final Pattern f78141Y = m71744b("PRECISE");

    /* JADX INFO: renamed from: Z */
    private static final Pattern f78142Z = Pattern.compile("VALUE=\"(.+?)\"");

    /* JADX INFO: renamed from: a0 */
    private static final Pattern f78143a0 = Pattern.compile("IMPORT=\"(.+?)\"");

    /* JADX INFO: renamed from: b0 */
    private static final Pattern f78144b0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* JADX INFO: loaded from: classes9.dex */
    public static final class DeltaUpdateException extends IOException {
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class LineIterator {

        /* JADX INFO: renamed from: a */
        private final BufferedReader f78171a;

        /* JADX INFO: renamed from: b */
        private final Queue f78172b;

        /* JADX INFO: renamed from: c */
        private String f78173c;

        public LineIterator(Queue queue, BufferedReader bufferedReader) {
            this.f78172b = queue;
            this.f78171a = bufferedReader;
        }

        /* JADX INFO: renamed from: a */
        public boolean m71769a() throws IOException {
            String strTrim;
            if (this.f78173c != null) {
                return true;
            }
            if (!this.f78172b.isEmpty()) {
                this.f78173c = (String) Assertions.m73586e((String) this.f78172b.poll());
                return true;
            }
            do {
                String line = this.f78171a.readLine();
                this.f78173c = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.f78173c = strTrim;
            } while (strTrim.isEmpty());
            return true;
        }

        /* JADX INFO: renamed from: b */
        public String m71770b() {
            if (!m71769a()) {
                throw new NoSuchElementException();
            }
            String str = this.f78173c;
            this.f78173c = null;
            return str;
        }
    }

    public HlsPlaylistParser() {
        this(HlsMultivariantPlaylist.f78093n, null);
    }

    public HlsPlaylistParser(HlsMultivariantPlaylist hlsMultivariantPlaylist, HlsMediaPlaylist hlsMediaPlaylist) {
        this.f78169a = hlsMultivariantPlaylist;
        this.f78170b = hlsMediaPlaylist;
    }

    /* JADX INFO: renamed from: A */
    private static String m71741A(String str, Map map) {
        Matcher matcher = f78144b0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: B */
    private static int m71742B(BufferedReader bufferedReader, boolean z2, int i3) throws IOException {
        while (i3 != -1 && Character.isWhitespace(i3) && (z2 || !Util.m74059u0(i3))) {
            i3 = bufferedReader.read();
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m71743a(BufferedReader bufferedReader) throws IOException {
        int i3 = bufferedReader.read();
        if (i3 == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            i3 = bufferedReader.read();
        }
        int iM71742B = m71742B(bufferedReader, true, i3);
        for (int i4 = 0; i4 < 7; i4++) {
            if (iM71742B != "#EXTM3U".charAt(i4)) {
                return false;
            }
            iM71742B = bufferedReader.read();
        }
        return Util.m74059u0(m71742B(bufferedReader, false, iM71742B));
    }

    /* JADX INFO: renamed from: b */
    private static Pattern m71744b(String str) {
        return Pattern.compile(str + "=(NO|YES)");
    }

    /* JADX INFO: renamed from: c */
    private static DrmInitData m71745c(String str, DrmInitData.SchemeData[] schemeDataArr) {
        DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
        for (int i3 = 0; i3 < schemeDataArr.length; i3++) {
            schemeDataArr2[i3] = schemeDataArr[i3].m69184b(null);
        }
        return new DrmInitData(str, schemeDataArr2);
    }

    /* JADX INFO: renamed from: d */
    private static String m71746d(long j3, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j3);
    }

    /* JADX INFO: renamed from: e */
    private static HlsMultivariantPlaylist.Variant m71747e(ArrayList arrayList, String str) {
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            HlsMultivariantPlaylist.Variant variant = (HlsMultivariantPlaylist.Variant) arrayList.get(i3);
            if (str.equals(variant.f78111d)) {
                return variant;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private static HlsMultivariantPlaylist.Variant m71748f(ArrayList arrayList, String str) {
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            HlsMultivariantPlaylist.Variant variant = (HlsMultivariantPlaylist.Variant) arrayList.get(i3);
            if (str.equals(variant.f78112e)) {
                return variant;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private static HlsMultivariantPlaylist.Variant m71749g(ArrayList arrayList, String str) {
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            HlsMultivariantPlaylist.Variant variant = (HlsMultivariantPlaylist.Variant) arrayList.get(i3);
            if (str.equals(variant.f78110c)) {
                return variant;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private static double m71750i(String str, Pattern pattern) {
        return Double.parseDouble(m71766y(str, pattern, Collections.emptyMap()));
    }

    /* JADX INFO: renamed from: j */
    private static DrmInitData.SchemeData m71751j(String str, String str2, Map map) throws ParserException {
        String strM71761t = m71761t(str, f78126J, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String strM71766y = m71766y(str, f78127K, map);
            return new DrmInitData.SchemeData(C9702C.f73345d, MimeTypes.VIDEO_MP4, Base64.decode(strM71766y.substring(strM71766y.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            return new DrmInitData.SchemeData(C9702C.f73345d, "hls", Util.m74034i0(str));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strM71761t)) {
            return null;
        }
        String strM71766y2 = m71766y(str, f78127K, map);
        byte[] bArrDecode = Base64.decode(strM71766y2.substring(strM71766y2.indexOf(44)), 0);
        UUID uuid = C9702C.f73346e;
        return new DrmInitData.SchemeData(uuid, MimeTypes.VIDEO_MP4, PsshAtomUtil.m69744a(uuid, bArrDecode));
    }

    /* JADX INFO: renamed from: k */
    private static String m71752k(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? C16907C.CENC_TYPE_cenc : C16907C.CENC_TYPE_cbcs;
    }

    /* JADX INFO: renamed from: l */
    private static int m71753l(String str, Pattern pattern) {
        return Integer.parseInt(m71766y(str, pattern, Collections.emptyMap()));
    }

    /* JADX INFO: renamed from: m */
    private static long m71754m(String str, Pattern pattern) {
        return Long.parseLong(m71766y(str, pattern, Collections.emptyMap()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    private static HlsMediaPlaylist m71755n(HlsMultivariantPlaylist hlsMultivariantPlaylist, HlsMediaPlaylist hlsMediaPlaylist, LineIterator lineIterator, String str) throws DeltaUpdateException, ParserException {
        ArrayList arrayList;
        ArrayList arrayList2;
        String str2;
        int i3;
        HlsMediaPlaylist.Part part;
        String strM71762u;
        long j3;
        long j4;
        Object drmInitData;
        long j5;
        long j6;
        hlsMultivariantPlaylist = hlsMultivariantPlaylist;
        hlsMediaPlaylist = hlsMediaPlaylist;
        boolean z2 = hlsMultivariantPlaylist.f78116c;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        HlsMediaPlaylist.ServerControl serverControl = new HlsMediaPlaylist.ServerControl(C16907C.TIME_UNSET, false, C16907C.TIME_UNSET, C16907C.TIME_UNSET, false);
        TreeMap treeMap = new TreeMap();
        boolean z3 = false;
        String str3 = "";
        boolean z4 = z2;
        HlsMediaPlaylist.ServerControl serverControlM71765x = serverControl;
        String strM71761t = str3;
        int i4 = 0;
        String strM71766y = null;
        long jM71750i = C16907C.TIME_UNSET;
        boolean zM71757p = false;
        long jM73960B0 = 0;
        boolean z5 = false;
        int i5 = 0;
        long j7 = 0;
        int iM71753l = 1;
        long jM71753l = C16907C.TIME_UNSET;
        long jM71750i2 = C16907C.TIME_UNSET;
        boolean z6 = false;
        DrmInitData drmInitDataM71745c = null;
        long j8 = 0;
        Object obj = null;
        long j9 = 0;
        boolean z7 = false;
        long j10 = -1;
        String str4 = null;
        String strM71752k = null;
        int i6 = 0;
        long j11 = 0;
        long jM71754m = 0;
        boolean z8 = false;
        HlsMediaPlaylist.Segment segment = null;
        long jM71767z = 0;
        long j12 = 0;
        ArrayList arrayList7 = arrayList4;
        HlsMediaPlaylist.Part part2 = null;
        while (lineIterator.m71769a()) {
            String strM71770b = lineIterator.m71770b();
            if (strM71770b.startsWith("#EXT")) {
                arrayList6.add(strM71770b);
            }
            if (strM71770b.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strM71766y2 = m71766y(strM71770b, f78159q, map);
                if ("VOD".equals(strM71766y2)) {
                    i4 = 1;
                } else if ("EVENT".equals(strM71766y2)) {
                    i4 = 2;
                }
            } else if (strM71770b.equals("#EXT-X-I-FRAMES-ONLY")) {
                z8 = true;
            } else if (strM71770b.startsWith("#EXT-X-START")) {
                jM71750i = (long) (m71750i(strM71770b, f78119C) * 1000000.0d);
                zM71757p = m71757p(strM71770b, f78141Y, z3);
            } else if (strM71770b.startsWith("#EXT-X-SERVER-CONTROL")) {
                serverControlM71765x = m71765x(strM71770b);
            } else if (strM71770b.startsWith("#EXT-X-PART-INF")) {
                jM71750i2 = (long) (m71750i(strM71770b, f78157o) * 1000000.0d);
            } else if (strM71770b.startsWith("#EXT-X-MAP")) {
                String strM71766y3 = m71766y(strM71770b, f78127K, map);
                String strM71762u2 = m71762u(strM71770b, f78121E, map);
                if (strM71762u2 != null) {
                    String[] strArrM73998U0 = Util.m73998U0(strM71762u2, "@");
                    j10 = Long.parseLong(strArrM73998U0[z3 ? 1 : 0]);
                    if (strArrM73998U0.length > 1) {
                        j8 = Long.parseLong(strArrM73998U0[1]);
                    }
                }
                if (j10 == -1) {
                    j8 = 0;
                }
                String str5 = str4;
                if (strM71766y != null && str5 == null) {
                    throw ParserException.m67976c("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                }
                segment = new HlsMediaPlaylist.Segment(strM71766y3, j8, j10, strM71766y, str5);
                if (j10 != -1) {
                    j8 += j10;
                }
                str4 = str5;
                j10 = -1;
            } else {
                String str6 = str4;
                if (strM71770b.startsWith("#EXT-X-TARGETDURATION")) {
                    jM71753l = 1000000 * ((long) m71753l(strM71770b, f78155m));
                } else {
                    if (strM71770b.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        jM71754m = m71754m(strM71770b, f78166x);
                        str4 = str6;
                        j7 = jM71754m;
                    } else if (strM71770b.startsWith("#EXT-X-VERSION")) {
                        iM71753l = m71753l(strM71770b, f78158p);
                    } else {
                        if (strM71770b.startsWith("#EXT-X-DEFINE")) {
                            String strM71762u3 = m71762u(strM71770b, f78143a0, map);
                            if (strM71762u3 != null) {
                                String str7 = (String) hlsMultivariantPlaylist.f78102l.get(strM71762u3);
                                if (str7 != null) {
                                    map.put(strM71762u3, str7);
                                }
                            } else {
                                map.put(m71766y(strM71770b, f78132P, map), m71766y(strM71770b, f78142Z, map));
                            }
                            arrayList = arrayList7;
                            arrayList2 = arrayList6;
                            str2 = strM71752k;
                            i3 = i4;
                        } else if (strM71770b.startsWith("#EXTINF")) {
                            jM71767z = m71767z(strM71770b, f78167y);
                            strM71761t = m71761t(strM71770b, f78168z, str3, map);
                        } else {
                            String str8 = str3;
                            if (strM71770b.startsWith("#EXT-X-SKIP")) {
                                int iM71753l2 = m71753l(strM71770b, f78162t);
                                Assertions.m73588g(hlsMediaPlaylist != null && arrayList3.isEmpty());
                                int i7 = (int) (j7 - ((HlsMediaPlaylist) Util.m74036j(hlsMediaPlaylist)).f78058k);
                                int i8 = iM71753l2 + i7;
                                if (i7 < 0 || i8 > hlsMediaPlaylist.f78065r.size()) {
                                    throw new DeltaUpdateException();
                                }
                                str3 = str8;
                                String str9 = str6;
                                long j13 = j11;
                                while (i7 < i8) {
                                    HlsMediaPlaylist.Segment segmentM71732b = (HlsMediaPlaylist.Segment) hlsMediaPlaylist.f78065r.get(i7);
                                    ArrayList arrayList8 = arrayList7;
                                    ArrayList arrayList9 = arrayList6;
                                    if (j7 != hlsMediaPlaylist.f78058k) {
                                        segmentM71732b = segmentM71732b.m71732b(j13, (hlsMediaPlaylist.f78057j - i5) + segmentM71732b.f78080f);
                                    }
                                    arrayList3.add(segmentM71732b);
                                    j13 += segmentM71732b.f78079d;
                                    long j14 = segmentM71732b.f78086l;
                                    if (j14 != -1) {
                                        j8 = segmentM71732b.f78085k + j14;
                                    }
                                    int i9 = segmentM71732b.f78080f;
                                    HlsMediaPlaylist.Segment segment2 = segmentM71732b.f78078c;
                                    DrmInitData drmInitData2 = segmentM71732b.f78082h;
                                    String str10 = segmentM71732b.f78083i;
                                    String str11 = segmentM71732b.f78084j;
                                    if (str11 == null || !str11.equals(Long.toHexString(jM71754m))) {
                                        str9 = segmentM71732b.f78084j;
                                    }
                                    jM71754m++;
                                    i7++;
                                    hlsMediaPlaylist = hlsMediaPlaylist;
                                    obj = drmInitData2;
                                    strM71766y = str10;
                                    j9 = j13;
                                    i8 = i8;
                                    i6 = i9;
                                    segment = segment2;
                                    arrayList7 = arrayList8;
                                    arrayList6 = arrayList9;
                                }
                                hlsMultivariantPlaylist = hlsMultivariantPlaylist;
                                hlsMediaPlaylist = hlsMediaPlaylist;
                                j11 = j13;
                                str4 = str9;
                            } else {
                                ArrayList arrayList10 = arrayList7;
                                arrayList2 = arrayList6;
                                str3 = str8;
                                if (strM71770b.startsWith("#EXT-X-KEY")) {
                                    String strM71766y4 = m71766y(strM71770b, f78124H, map);
                                    String strM71761t2 = m71761t(strM71770b, f78125I, "identity", map);
                                    if ("NONE".equals(strM71766y4)) {
                                        treeMap.clear();
                                        strM71762u = null;
                                        strM71766y = null;
                                    } else {
                                        strM71762u = m71762u(strM71770b, f78128L, map);
                                        if ("identity".equals(strM71761t2)) {
                                            if ("AES-128".equals(strM71766y4)) {
                                                strM71766y = m71766y(strM71770b, f78127K, map);
                                            }
                                            str4 = strM71762u;
                                        } else {
                                            String str12 = strM71752k;
                                            strM71752k = str12 == null ? m71752k(strM71766y4) : str12;
                                            DrmInitData.SchemeData schemeDataM71751j = m71751j(strM71770b, strM71761t2, map);
                                            if (schemeDataM71751j != null) {
                                                treeMap.put(strM71761t2, schemeDataM71751j);
                                                strM71766y = null;
                                            }
                                            str4 = strM71762u;
                                        }
                                        strM71766y = null;
                                        str4 = strM71762u;
                                    }
                                    obj = strM71766y;
                                    str4 = strM71762u;
                                } else {
                                    String str13 = strM71752k;
                                    if (strM71770b.startsWith("#EXT-X-BYTERANGE")) {
                                        String[] strArrM73998U1 = Util.m73998U0(m71766y(strM71770b, f78120D, map), "@");
                                        j10 = Long.parseLong(strArrM73998U1[0]);
                                        if (strArrM73998U1.length > 1) {
                                            j8 = Long.parseLong(strArrM73998U1[1]);
                                        }
                                    } else if (strM71770b.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                        i5 = Integer.parseInt(strM71770b.substring(strM71770b.indexOf(58) + 1));
                                        hlsMultivariantPlaylist = hlsMultivariantPlaylist;
                                        hlsMediaPlaylist = hlsMediaPlaylist;
                                        strM71752k = str13;
                                        str4 = str6;
                                        arrayList7 = arrayList10;
                                        arrayList6 = arrayList2;
                                        z3 = false;
                                        z5 = true;
                                    } else if (strM71770b.equals("#EXT-X-DISCONTINUITY")) {
                                        i6++;
                                    } else {
                                        if (strM71770b.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                            if (jM73960B0 == 0) {
                                                jM73960B0 = Util.m73960B0(Util.m73974I0(strM71770b.substring(strM71770b.indexOf(58) + 1))) - j11;
                                            } else {
                                                i3 = i4;
                                                str2 = str13;
                                            }
                                        } else if (strM71770b.equals("#EXT-X-GAP")) {
                                            hlsMultivariantPlaylist = hlsMultivariantPlaylist;
                                            hlsMediaPlaylist = hlsMediaPlaylist;
                                            strM71752k = str13;
                                            str4 = str6;
                                            arrayList7 = arrayList10;
                                            arrayList6 = arrayList2;
                                            z3 = false;
                                            z7 = true;
                                        } else if (strM71770b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                            hlsMultivariantPlaylist = hlsMultivariantPlaylist;
                                            hlsMediaPlaylist = hlsMediaPlaylist;
                                            strM71752k = str13;
                                            str4 = str6;
                                            arrayList7 = arrayList10;
                                            arrayList6 = arrayList2;
                                            z3 = false;
                                            z4 = true;
                                        } else if (strM71770b.equals("#EXT-X-ENDLIST")) {
                                            hlsMultivariantPlaylist = hlsMultivariantPlaylist;
                                            hlsMediaPlaylist = hlsMediaPlaylist;
                                            strM71752k = str13;
                                            str4 = str6;
                                            arrayList7 = arrayList10;
                                            arrayList6 = arrayList2;
                                            z3 = false;
                                            z6 = true;
                                        } else if (strM71770b.startsWith("#EXT-X-RENDITION-REPORT")) {
                                            i3 = i4;
                                            str2 = str13;
                                            arrayList5.add(new HlsMediaPlaylist.RenditionReport(Uri.parse(UriUtil.m73955d(str, m71766y(strM71770b, f78127K, map))), m71760s(strM71770b, f78117A, -1L), m71759r(strM71770b, f78118B, -1)));
                                        } else {
                                            i3 = i4;
                                            str2 = str13;
                                            if (!strM71770b.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                jM71754m = jM71754m;
                                                if (strM71770b.startsWith("#EXT-X-PART")) {
                                                    String strM71746d = m71746d(jM71754m, strM71766y, str6);
                                                    String strM71766y5 = m71766y(strM71770b, f78127K, map);
                                                    long jM71750i3 = (long) (m71750i(strM71770b, f78156n) * 1000000.0d);
                                                    part = part2;
                                                    boolean zM71757p2 = m71757p(strM71770b, f78139W, false) | (z4 && arrayList10.isEmpty());
                                                    boolean zM71757p3 = m71757p(strM71770b, f78140X, false);
                                                    String strM71762u4 = m71762u(strM71770b, f78121E, map);
                                                    if (strM71762u4 != null) {
                                                        String[] strArrM73998U2 = Util.m73998U0(strM71762u4, "@");
                                                        j6 = Long.parseLong(strArrM73998U2[0]);
                                                        if (strArrM73998U2.length > 1) {
                                                            j12 = Long.parseLong(strArrM73998U2[1]);
                                                        }
                                                        j5 = -1;
                                                    } else {
                                                        j5 = -1;
                                                        j6 = -1;
                                                    }
                                                    if (j6 == j5) {
                                                        j12 = 0;
                                                    }
                                                    if (obj == null && !treeMap.isEmpty()) {
                                                        DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                        DrmInitData drmInitData3 = new DrmInitData(str2, schemeDataArr);
                                                        if (drmInitDataM71745c == null) {
                                                            drmInitDataM71745c = m71745c(str2, schemeDataArr);
                                                        }
                                                        obj = drmInitData3;
                                                    }
                                                    arrayList = arrayList10;
                                                    arrayList.add(new HlsMediaPlaylist.Part(strM71766y5, segment, jM71750i3, i6, j9, obj, strM71766y, strM71746d, j12, j6, zM71757p3, zM71757p2, false));
                                                    j9 += jM71750i3;
                                                    if (j6 != j5) {
                                                        j12 += j6;
                                                    }
                                                } else {
                                                    part = part2;
                                                    arrayList = arrayList10;
                                                    if (!strM71770b.startsWith("#")) {
                                                        String strM71746d2 = m71746d(jM71754m, strM71766y, str6);
                                                        long j15 = jM71754m + 1;
                                                        String strM71741A = m71741A(strM71770b, map);
                                                        HlsMediaPlaylist.Segment segment3 = (HlsMediaPlaylist.Segment) map2.get(strM71741A);
                                                        if (j10 == -1) {
                                                            j3 = 0;
                                                        } else {
                                                            if (z8 && segment == null && segment3 == null) {
                                                                segment3 = new HlsMediaPlaylist.Segment(strM71741A, 0L, j8, null, null);
                                                                map2.put(strM71741A, segment3);
                                                            }
                                                            j3 = j8;
                                                        }
                                                        if (obj != null || treeMap.isEmpty()) {
                                                            j4 = j15;
                                                            drmInitData = obj;
                                                        } else {
                                                            j4 = j15;
                                                            DrmInitData.SchemeData[] schemeDataArr2 = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                            drmInitData = new DrmInitData(str2, schemeDataArr2);
                                                            if (drmInitDataM71745c == null) {
                                                                drmInitDataM71745c = m71745c(str2, schemeDataArr2);
                                                            }
                                                        }
                                                        arrayList3.add(new HlsMediaPlaylist.Segment(strM71741A, segment != null ? segment : segment3, strM71761t, jM71767z, i6, j11, drmInitData, strM71766y, strM71746d2, j3, j10, z7, arrayList));
                                                        j9 = j11 + jM71767z;
                                                        arrayList7 = new ArrayList();
                                                        if (j10 != -1) {
                                                            j3 += j10;
                                                        }
                                                        j8 = j3;
                                                        hlsMultivariantPlaylist = hlsMultivariantPlaylist;
                                                        hlsMediaPlaylist = hlsMediaPlaylist;
                                                        str4 = str6;
                                                        obj = drmInitData;
                                                        strM71761t = str3;
                                                        j11 = j9;
                                                        i4 = i3;
                                                        part2 = part;
                                                        arrayList6 = arrayList2;
                                                        z7 = false;
                                                        j10 = -1;
                                                        jM71767z = 0;
                                                        strM71752k = str2;
                                                        jM71754m = j4;
                                                    }
                                                }
                                                hlsMultivariantPlaylist = hlsMultivariantPlaylist;
                                                hlsMediaPlaylist = hlsMediaPlaylist;
                                                str4 = str6;
                                                i4 = i3;
                                                part2 = part;
                                                jM71754m = jM71754m;
                                                strM71752k = str2;
                                                arrayList7 = arrayList;
                                                arrayList6 = arrayList2;
                                            } else if (part2 == null && "PART".equals(m71766y(strM71770b, f78130N, map))) {
                                                String strM71766y6 = m71766y(strM71770b, f78127K, map);
                                                long jM71760s = m71760s(strM71770b, f78122F, -1L);
                                                long jM71760s2 = m71760s(strM71770b, f78123G, -1L);
                                                long j16 = jM71754m;
                                                String strM71746d3 = m71746d(j16, strM71766y, str6);
                                                if (obj == null && !treeMap.isEmpty()) {
                                                    DrmInitData.SchemeData[] schemeDataArr3 = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                    DrmInitData drmInitData4 = new DrmInitData(str2, schemeDataArr3);
                                                    if (drmInitDataM71745c == null) {
                                                        drmInitDataM71745c = m71745c(str2, schemeDataArr3);
                                                    }
                                                    obj = drmInitData4;
                                                }
                                                if (jM71760s == -1 || jM71760s2 != -1) {
                                                    part2 = new HlsMediaPlaylist.Part(strM71766y6, segment, 0L, i6, j9, obj, strM71766y, strM71746d3, jM71760s != -1 ? jM71760s : 0L, jM71760s2, false, false, true);
                                                }
                                                hlsMultivariantPlaylist = hlsMultivariantPlaylist;
                                                hlsMediaPlaylist = hlsMediaPlaylist;
                                                jM71754m = j16;
                                                str4 = str6;
                                                arrayList7 = arrayList10;
                                                i4 = i3;
                                                arrayList6 = arrayList2;
                                                strM71752k = str2;
                                            }
                                        }
                                        arrayList = arrayList10;
                                    }
                                    strM71752k = str13;
                                    str4 = str6;
                                }
                                arrayList7 = arrayList10;
                                arrayList6 = arrayList2;
                            }
                        }
                        part = part2;
                        hlsMultivariantPlaylist = hlsMultivariantPlaylist;
                        hlsMediaPlaylist = hlsMediaPlaylist;
                        str4 = str6;
                        i4 = i3;
                        part2 = part;
                        jM71754m = jM71754m;
                        strM71752k = str2;
                        arrayList7 = arrayList;
                        arrayList6 = arrayList2;
                    }
                    z3 = false;
                }
                str4 = str6;
                z3 = false;
            }
        }
        int i10 = i4;
        HlsMediaPlaylist.Part part3 = part2;
        ArrayList arrayList11 = arrayList7;
        ArrayList arrayList12 = arrayList6;
        HashMap map3 = new HashMap();
        for (int i11 = 0; i11 < arrayList5.size(); i11++) {
            HlsMediaPlaylist.RenditionReport renditionReport = (HlsMediaPlaylist.RenditionReport) arrayList5.get(i11);
            long size = renditionReport.f78073b;
            if (size == -1) {
                size = (j7 + ((long) arrayList3.size())) - (arrayList11.isEmpty() ? 1L : 0L);
            }
            int size2 = renditionReport.f78074c;
            if (size2 == -1 && jM71750i2 != C16907C.TIME_UNSET) {
                size2 = (arrayList11.isEmpty() ? ((HlsMediaPlaylist.Segment) Iterables.m80393i(arrayList3)).f78076o : arrayList11).size() - 1;
            }
            Uri uri = renditionReport.f78072a;
            map3.put(uri, new HlsMediaPlaylist.RenditionReport(uri, size, size2));
        }
        if (part3 != null) {
            arrayList11.add(part3);
        }
        return new HlsMediaPlaylist(i10, str, arrayList12, jM71750i, zM71757p, jM73960B0, z5, i5, j7, iM71753l, jM71753l, jM71750i2, z4, z6, jM73960B0 != 0, drmInitDataM71745c, arrayList3, arrayList11, serverControlM71765x, map3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:78:0x0315  */
    /* JADX WARN: Failed to find 'out' block for switch in B:95:0x0342. Please report as an issue. */
    /* JADX INFO: renamed from: o */
    private static HlsMultivariantPlaylist m71756o(LineIterator lineIterator, String str) throws IOException {
        ArrayList arrayList;
        String strM73770g;
        int i3;
        String str2;
        int i4;
        String strM73770g2;
        int i5;
        int i6;
        int i7;
        Uri uriM73956e;
        HashMap map;
        int i8 = 1;
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        boolean z2 = false;
        boolean zContains = false;
        while (true) {
            boolean zM71769a = lineIterator.m71769a();
            String str3 = MimeTypes.APPLICATION_M3U8;
            if (!zM71769a) {
                HashMap map4 = map2;
                ArrayList arrayList10 = arrayList3;
                ArrayList arrayList11 = arrayList4;
                ArrayList arrayList12 = arrayList5;
                ArrayList arrayList13 = arrayList6;
                ArrayList arrayList14 = arrayList7;
                ArrayList arrayList15 = arrayList8;
                ArrayList arrayList16 = arrayList9;
                ArrayList arrayList17 = new ArrayList();
                HashSet hashSet = new HashSet();
                int i9 = 0;
                while (i9 < arrayList2.size()) {
                    HlsMultivariantPlaylist.Variant variant = (HlsMultivariantPlaylist.Variant) arrayList2.get(i9);
                    if (hashSet.add(variant.f78108a)) {
                        Assertions.m73588g(variant.f78109b.f73595l == null);
                        i5 = 1;
                        arrayList17.add(variant.m71740a(variant.f78109b.m67570b().m67627Z(new Metadata(new HlsTrackMetadataEntry(null, null, (List) Assertions.m73586e((ArrayList) map4.get(variant.f78108a))))).m67608G()));
                    } else {
                        i5 = 1;
                    }
                    i9 += i5;
                }
                Uri uri = null;
                ArrayList arrayList18 = null;
                Format formatM67608G = null;
                int i10 = 0;
                while (i10 < arrayList14.size()) {
                    ArrayList arrayList19 = arrayList14;
                    String str4 = (String) arrayList19.get(i10);
                    String strM71766y = m71766y(str4, f78133Q, map3);
                    String strM71766y2 = m71766y(str4, f78132P, map3);
                    Format.Builder builderM67625X = new Format.Builder().m67622U(strM71766y + StringUtils.PROCESS_POSTFIX_DELIMITER + strM71766y2).m67624W(strM71766y2).m67614M(str3).m67636i0(m71764w(str4)).m67632e0(m71763v(str4, map3)).m67625X(m71762u(str4, f78131O, map3));
                    String strM71762u = m71762u(str4, f78127K, map3);
                    Uri uriM73956e2 = strM71762u == null ? uri : UriUtil.m73956e(str, strM71762u);
                    String str5 = str3;
                    arrayList14 = arrayList19;
                    Metadata metadata = new Metadata(new HlsTrackMetadataEntry(strM71766y, strM71766y2, Collections.emptyList()));
                    String strM71766y3 = m71766y(str4, f78129M, map3);
                    strM71766y3.hashCode();
                    switch (strM71766y3) {
                        case "SUBTITLES":
                            arrayList11 = arrayList11;
                            arrayList = arrayList10;
                            HlsMultivariantPlaylist.Variant variantM71748f = m71748f(arrayList2, strM71766y);
                            if (variantM71748f != null) {
                                String strM73979L = Util.m73979L(variantM71748f.f78109b.f73594k, 3);
                                builderM67625X.m67612K(strM73979L);
                                strM73770g = com.google.android.exoplayer2.util.MimeTypes.m73770g(strM73979L);
                            } else {
                                strM73770g = null;
                            }
                            if (strM73770g == null) {
                                strM73770g = MimeTypes.TEXT_VTT;
                            }
                            builderM67625X.m67634g0(strM73770g).m67627Z(metadata);
                            if (uriM73956e2 != null) {
                                HlsMultivariantPlaylist.Rendition rendition = new HlsMultivariantPlaylist.Rendition(uriM73956e2, builderM67625X.m67608G(), strM71766y, strM71766y2);
                                arrayList12 = arrayList12;
                                arrayList12.add(rendition);
                            } else {
                                arrayList12 = arrayList12;
                                Log.m73742i("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                            }
                            i4 = 1;
                            break;
                        case "CLOSED-CAPTIONS":
                            arrayList11 = arrayList11;
                            arrayList = arrayList10;
                            String strM71766y4 = m71766y(str4, f78135S, map3);
                            if (strM71766y4.startsWith("CC")) {
                                i3 = Integer.parseInt(strM71766y4.substring(2));
                                str2 = MimeTypes.APPLICATION_CEA608;
                            } else {
                                i3 = Integer.parseInt(strM71766y4.substring(7));
                                str2 = MimeTypes.APPLICATION_CEA708;
                            }
                            if (arrayList18 == null) {
                                arrayList18 = new ArrayList();
                            }
                            builderM67625X.m67634g0(str2).m67609H(i3);
                            arrayList18.add(builderM67625X.m67608G());
                            i4 = 1;
                            break;
                        case "AUDIO":
                            arrayList = arrayList10;
                            HlsMultivariantPlaylist.Variant variantM71747e = m71747e(arrayList2, strM71766y);
                            if (variantM71747e != null) {
                                String strM73979L2 = Util.m73979L(variantM71747e.f78109b.f73594k, 1);
                                builderM67625X.m67612K(strM73979L2);
                                strM73770g2 = com.google.android.exoplayer2.util.MimeTypes.m73770g(strM73979L2);
                            } else {
                                strM73770g2 = null;
                            }
                            String strM71762u2 = m71762u(str4, f78151i, map3);
                            if (strM71762u2 != null) {
                                builderM67625X.m67611J(Integer.parseInt(Util.m74000V0(strM71762u2, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)[0]));
                                if (MimeTypes.AUDIO_E_AC3.equals(strM73770g2) && strM71762u2.endsWith("/JOC")) {
                                    builderM67625X.m67612K("ec+3");
                                    strM73770g2 = MimeTypes.AUDIO_E_AC3_JOC;
                                }
                            }
                            builderM67625X.m67634g0(strM73770g2);
                            if (uriM73956e2 == null) {
                                arrayList11 = arrayList11;
                                if (variantM71747e != null) {
                                    formatM67608G = builderM67625X.m67608G();
                                    i4 = 1;
                                }
                                break;
                            } else {
                                builderM67625X.m67627Z(metadata);
                                arrayList11 = arrayList11;
                                arrayList11.add(new HlsMultivariantPlaylist.Rendition(uriM73956e2, builderM67625X.m67608G(), strM71766y, strM71766y2));
                            }
                            arrayList12 = arrayList12;
                            i4 = 1;
                            break;
                        case "VIDEO":
                            HlsMultivariantPlaylist.Variant variantM71749g = m71749g(arrayList2, strM71766y);
                            if (variantM71749g != null) {
                                Format format = variantM71749g.f78109b;
                                String strM73979L3 = Util.m73979L(format.f73594k, 2);
                                builderM67625X.m67612K(strM73979L3).m67634g0(com.google.android.exoplayer2.util.MimeTypes.m73770g(strM73979L3)).m67641n0(format.f73602s).m67620S(format.f73603t).m67619R(format.f73604u);
                            }
                            if (uriM73956e2 != null) {
                                builderM67625X.m67627Z(metadata);
                                arrayList = arrayList10;
                                arrayList.add(new HlsMultivariantPlaylist.Rendition(uriM73956e2, builderM67625X.m67608G(), strM71766y, strM71766y2));
                            }
                            i4 = 1;
                        default:
                            arrayList = arrayList10;
                            i4 = 1;
                            break;
                    }
                    i10 += i4;
                    arrayList10 = arrayList;
                    arrayList12 = arrayList12;
                    arrayList11 = arrayList11;
                    str3 = str5;
                    uri = null;
                }
                return new HlsMultivariantPlaylist(str, arrayList16, arrayList17, arrayList10, arrayList11, arrayList12, arrayList13, formatM67608G, zContains ? Collections.emptyList() : arrayList18, z2, map3, arrayList15);
            }
            String strM71770b = lineIterator.m71770b();
            if (strM71770b.startsWith("#EXT")) {
                arrayList9.add(strM71770b);
            }
            boolean zStartsWith = strM71770b.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            if (strM71770b.startsWith("#EXT-X-DEFINE")) {
                map3.put(m71766y(strM71770b, f78132P, map3), m71766y(strM71770b, f78142Z, map3));
            } else {
                if (strM71770b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    map = map2;
                    arrayList4 = arrayList4;
                    arrayList5 = arrayList5;
                    z2 = true;
                } else if (strM71770b.startsWith("#EXT-X-MEDIA")) {
                    arrayList7.add(strM71770b);
                } else if (strM71770b.startsWith("#EXT-X-SESSION-KEY")) {
                    DrmInitData.SchemeData schemeDataM71751j = m71751j(strM71770b, m71761t(strM71770b, f78125I, "identity", map3), map3);
                    if (schemeDataM71751j != null) {
                        String strM71752k = m71752k(m71766y(strM71770b, f78124H, map3));
                        DrmInitData.SchemeData[] schemeDataArr = new DrmInitData.SchemeData[i8];
                        schemeDataArr[0] = schemeDataM71751j;
                        arrayList8.add(new DrmInitData(strM71752k, schemeDataArr));
                    }
                } else if (strM71770b.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                    zContains |= strM71770b.contains("CLOSED-CAPTIONS=NONE");
                    int i11 = zStartsWith ? Http2.INITIAL_MAX_FRAME_SIZE : 0;
                    int iM71753l = m71753l(strM71770b, f78150h);
                    int iM71759r = m71759r(strM71770b, f78145c, -1);
                    String strM71762u3 = m71762u(strM71770b, f78152j, map3);
                    String strM71762u4 = m71762u(strM71770b, f78153k, map3);
                    if (strM71762u4 != null) {
                        String[] strArrM73998U0 = Util.m73998U0(strM71762u4, "x");
                        i7 = Integer.parseInt(strArrM73998U0[0]);
                        i6 = Integer.parseInt(strArrM73998U0[1]);
                        if (i7 <= 0 || i6 <= 0) {
                            i6 = -1;
                            i7 = -1;
                        }
                    } else {
                        i6 = -1;
                        i7 = -1;
                    }
                    String strM71762u5 = m71762u(strM71770b, f78154l, map3);
                    float f3 = strM71762u5 != null ? Float.parseFloat(strM71762u5) : -1.0f;
                    String strM71762u6 = m71762u(strM71770b, f78146d, map3);
                    String strM71762u7 = m71762u(strM71770b, f78147e, map3);
                    HashMap map5 = map2;
                    String strM71762u8 = m71762u(strM71770b, f78148f, map3);
                    String strM71762u9 = m71762u(strM71770b, f78149g, map3);
                    if (zStartsWith) {
                        uriM73956e = UriUtil.m73956e(str, m71766y(strM71770b, f78127K, map3));
                    } else {
                        if (!lineIterator.m71769a()) {
                            throw ParserException.m67976c("#EXT-X-STREAM-INF must be followed by another line", null);
                        }
                        uriM73956e = UriUtil.m73956e(str, m71741A(lineIterator.m71770b(), map3));
                    }
                    arrayList2.add(new HlsMultivariantPlaylist.Variant(uriM73956e, new Format.Builder().m67621T(arrayList2.size()).m67614M(MimeTypes.APPLICATION_M3U8).m67612K(strM71762u3).m67610I(iM71759r).m67629b0(iM71753l).m67641n0(i7).m67620S(i6).m67619R(f3).m67632e0(i11).m67608G(), strM71762u6, strM71762u7, strM71762u8, strM71762u9));
                    map = map5;
                    ArrayList arrayList20 = (ArrayList) map.get(uriM73956e);
                    if (arrayList20 == null) {
                        arrayList20 = new ArrayList();
                        map.put(uriM73956e, arrayList20);
                    }
                    arrayList20.add(new HlsTrackMetadataEntry.VariantInfo(iM71759r, iM71753l, strM71762u6, strM71762u7, strM71762u8, strM71762u9));
                }
                map2 = map;
                arrayList8 = arrayList8;
                arrayList6 = arrayList6;
                arrayList9 = arrayList9;
                arrayList5 = arrayList5;
                arrayList4 = arrayList4;
                arrayList3 = arrayList3;
                arrayList7 = arrayList7;
                i8 = 1;
            }
            map = map2;
            arrayList4 = arrayList4;
            arrayList5 = arrayList5;
            map2 = map;
            arrayList8 = arrayList8;
            arrayList6 = arrayList6;
            arrayList9 = arrayList9;
            arrayList5 = arrayList5;
            arrayList4 = arrayList4;
            arrayList3 = arrayList3;
            arrayList7 = arrayList7;
            i8 = 1;
        }
    }

    /* JADX INFO: renamed from: p */
    private static boolean m71757p(String str, Pattern pattern, boolean z2) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z2;
    }

    /* JADX INFO: renamed from: q */
    private static double m71758q(String str, Pattern pattern, double d3) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Double.parseDouble((String) Assertions.m73586e(matcher.group(1))) : d3;
    }

    /* JADX INFO: renamed from: r */
    private static int m71759r(String str, Pattern pattern, int i3) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Integer.parseInt((String) Assertions.m73586e(matcher.group(1))) : i3;
    }

    /* JADX INFO: renamed from: s */
    private static long m71760s(String str, Pattern pattern, long j3) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Long.parseLong((String) Assertions.m73586e(matcher.group(1))) : j3;
    }

    /* JADX INFO: renamed from: t */
    private static String m71761t(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = (String) Assertions.m73586e(matcher.group(1));
        }
        return (map.isEmpty() || str2 == null) ? str2 : m71741A(str2, map);
    }

    /* JADX INFO: renamed from: u */
    private static String m71762u(String str, Pattern pattern, Map map) {
        return m71761t(str, pattern, null, map);
    }

    /* JADX INFO: renamed from: v */
    private static int m71763v(String str, Map map) {
        String strM71762u = m71762u(str, f78134R, map);
        if (TextUtils.isEmpty(strM71762u)) {
            return 0;
        }
        String[] strArrM73998U0 = Util.m73998U0(strM71762u, StringUtils.COMMA);
        int i3 = Util.m74054s(strArrM73998U0, "public.accessibility.describes-video") ? 512 : 0;
        if (Util.m74054s(strArrM73998U0, "public.accessibility.transcribes-spoken-dialog")) {
            i3 |= 4096;
        }
        if (Util.m74054s(strArrM73998U0, "public.accessibility.describes-music-and-sound")) {
            i3 |= 1024;
        }
        return Util.m74054s(strArrM73998U0, "public.easy-to-read") ? i3 | Segment.SIZE : i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX INFO: renamed from: w */
    private static int m71764w(String str) {
        boolean zM71757p = m71757p(str, f78137U, false);
        ?? r2 = zM71757p;
        if (m71757p(str, f78138V, false)) {
            r2 = (zM71757p ? 1 : 0) | 2;
        }
        return m71757p(str, f78136T, false) ? r2 | 4 : r2;
    }

    /* JADX INFO: renamed from: x */
    private static HlsMediaPlaylist.ServerControl m71765x(String str) {
        double dM71758q = m71758q(str, f78160r, -9.223372036854776E18d);
        long j3 = C16907C.TIME_UNSET;
        long j4 = dM71758q == -9.223372036854776E18d ? -9223372036854775807L : (long) (dM71758q * 1000000.0d);
        boolean zM71757p = m71757p(str, f78161s, false);
        double dM71758q2 = m71758q(str, f78163u, -9.223372036854776E18d);
        long j5 = dM71758q2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dM71758q2 * 1000000.0d);
        double dM71758q3 = m71758q(str, f78164v, -9.223372036854776E18d);
        if (dM71758q3 != -9.223372036854776E18d) {
            j3 = (long) (dM71758q3 * 1000000.0d);
        }
        return new HlsMediaPlaylist.ServerControl(j4, zM71757p, j5, j3, m71757p(str, f78165w, false));
    }

    /* JADX INFO: renamed from: y */
    private static String m71766y(String str, Pattern pattern, Map map) throws ParserException {
        String strM71762u = m71762u(str, pattern, map);
        if (strM71762u != null) {
            return strM71762u;
        }
        throw ParserException.m67976c("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    /* JADX INFO: renamed from: z */
    private static long m71767z(String str, Pattern pattern) {
        return new BigDecimal(m71766y(str, pattern, Collections.emptyMap())).multiply(new BigDecimal(1000000L)).longValue();
    }

    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public HlsPlaylist parse(Uri uri, InputStream inputStream) throws ParserException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (!m71743a(bufferedReader)) {
                throw ParserException.m67976c("Input does not start with the #EXTM3U header.", null);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    Util.m74044n(bufferedReader);
                    throw ParserException.m67976c("Failed to parse the playlist, could not identify any tags.", null);
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        arrayDeque.add(strTrim);
                        HlsMultivariantPlaylist hlsMultivariantPlaylistM71756o = m71756o(new LineIterator(arrayDeque, bufferedReader), uri.toString());
                        Util.m74044n(bufferedReader);
                        return hlsMultivariantPlaylistM71756o;
                    }
                    if (!strTrim.startsWith("#EXT-X-TARGETDURATION") && !strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") && !strTrim.startsWith("#EXTINF") && !strTrim.startsWith("#EXT-X-KEY") && !strTrim.startsWith("#EXT-X-BYTERANGE") && !strTrim.equals("#EXT-X-DISCONTINUITY") && !strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") && !strTrim.equals("#EXT-X-ENDLIST")) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    HlsMediaPlaylist hlsMediaPlaylistM71755n = m71755n(this.f78169a, this.f78170b, new LineIterator(arrayDeque, bufferedReader), uri.toString());
                    Util.m74044n(bufferedReader);
                    return hlsMediaPlaylistM71755n;
                }
            }
        } catch (Throwable th) {
            Util.m74044n(bufferedReader);
            throw th;
        }
    }
}
