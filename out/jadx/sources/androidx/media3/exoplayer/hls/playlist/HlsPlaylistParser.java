package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.common.C2433C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.UriUtil;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.hls.HlsTrackMetadataEntry;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import androidx.media3.extractor.mp4.PsshAtomUtil;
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

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class HlsPlaylistParser implements ParsingLoadable.Parser<HlsPlaylist> {

    /* JADX INFO: renamed from: a */
    private final HlsMultivariantPlaylist f42071a;

    /* JADX INFO: renamed from: b */
    private final HlsMediaPlaylist f42072b;

    /* JADX INFO: renamed from: c */
    private static final Pattern f42047c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: d */
    private static final Pattern f42048d = Pattern.compile("VIDEO=\"(.+?)\"");

    /* JADX INFO: renamed from: e */
    private static final Pattern f42049e = Pattern.compile("AUDIO=\"(.+?)\"");

    /* JADX INFO: renamed from: f */
    private static final Pattern f42050f = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* JADX INFO: renamed from: g */
    private static final Pattern f42051g = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* JADX INFO: renamed from: h */
    private static final Pattern f42052h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: i */
    private static final Pattern f42053i = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* JADX INFO: renamed from: j */
    private static final Pattern f42054j = Pattern.compile("CODECS=\"(.+?)\"");

    /* JADX INFO: renamed from: k */
    private static final Pattern f42055k = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* JADX INFO: renamed from: l */
    private static final Pattern f42056l = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: m */
    private static final Pattern f42057m = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* JADX INFO: renamed from: n */
    private static final Pattern f42058n = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: o */
    private static final Pattern f42059o = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: p */
    private static final Pattern f42060p = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* JADX INFO: renamed from: q */
    private static final Pattern f42061q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* JADX INFO: renamed from: r */
    private static final Pattern f42062r = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: s */
    private static final Pattern f42063s = m35339b("CAN-SKIP-DATERANGES");

    /* JADX INFO: renamed from: t */
    private static final Pattern f42064t = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* JADX INFO: renamed from: u */
    private static final Pattern f42065u = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: v */
    private static final Pattern f42066v = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: w */
    private static final Pattern f42067w = m35339b("CAN-BLOCK-RELOAD");

    /* JADX INFO: renamed from: x */
    private static final Pattern f42068x = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* JADX INFO: renamed from: y */
    private static final Pattern f42069y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: z */
    private static final Pattern f42070z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* JADX INFO: renamed from: A */
    private static final Pattern f42019A = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* JADX INFO: renamed from: B */
    private static final Pattern f42020B = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* JADX INFO: renamed from: C */
    private static final Pattern f42021C = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* JADX INFO: renamed from: D */
    private static final Pattern f42022D = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* JADX INFO: renamed from: E */
    private static final Pattern f42023E = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* JADX INFO: renamed from: F */
    private static final Pattern f42024F = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* JADX INFO: renamed from: G */
    private static final Pattern f42025G = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* JADX INFO: renamed from: H */
    private static final Pattern f42026H = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* JADX INFO: renamed from: I */
    private static final Pattern f42027I = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* JADX INFO: renamed from: J */
    private static final Pattern f42028J = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* JADX INFO: renamed from: K */
    private static final Pattern f42029K = Pattern.compile("URI=\"(.+?)\"");

    /* JADX INFO: renamed from: L */
    private static final Pattern f42030L = Pattern.compile("IV=([^,.*]+)");

    /* JADX INFO: renamed from: M */
    private static final Pattern f42031M = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* JADX INFO: renamed from: N */
    private static final Pattern f42032N = Pattern.compile("TYPE=(PART|MAP)");

    /* JADX INFO: renamed from: O */
    private static final Pattern f42033O = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* JADX INFO: renamed from: P */
    private static final Pattern f42034P = Pattern.compile("NAME=\"(.+?)\"");

    /* JADX INFO: renamed from: Q */
    private static final Pattern f42035Q = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* JADX INFO: renamed from: R */
    private static final Pattern f42036R = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* JADX INFO: renamed from: S */
    private static final Pattern f42037S = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* JADX INFO: renamed from: T */
    private static final Pattern f42038T = m35339b("AUTOSELECT");

    /* JADX INFO: renamed from: U */
    private static final Pattern f42039U = m35339b("DEFAULT");

    /* JADX INFO: renamed from: V */
    private static final Pattern f42040V = m35339b("FORCED");

    /* JADX INFO: renamed from: W */
    private static final Pattern f42041W = m35339b("INDEPENDENT");

    /* JADX INFO: renamed from: X */
    private static final Pattern f42042X = m35339b("GAP");

    /* JADX INFO: renamed from: Y */
    private static final Pattern f42043Y = m35339b("PRECISE");

    /* JADX INFO: renamed from: Z */
    private static final Pattern f42044Z = Pattern.compile("VALUE=\"(.+?)\"");

    /* JADX INFO: renamed from: a0 */
    private static final Pattern f42045a0 = Pattern.compile("IMPORT=\"(.+?)\"");

    /* JADX INFO: renamed from: b0 */
    private static final Pattern f42046b0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* JADX INFO: loaded from: classes13.dex */
    public static final class DeltaUpdateException extends IOException {
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class LineIterator {

        /* JADX INFO: renamed from: a */
        private final BufferedReader f42073a;

        /* JADX INFO: renamed from: b */
        private final Queue f42074b;

        /* JADX INFO: renamed from: c */
        private String f42075c;

        public LineIterator(Queue queue, BufferedReader bufferedReader) {
            this.f42074b = queue;
            this.f42073a = bufferedReader;
        }

        /* JADX INFO: renamed from: a */
        public boolean m35364a() throws IOException {
            String strTrim;
            if (this.f42075c != null) {
                return true;
            }
            if (!this.f42074b.isEmpty()) {
                this.f42075c = (String) Assertions.m32644e((String) this.f42074b.poll());
                return true;
            }
            do {
                String line = this.f42073a.readLine();
                this.f42075c = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.f42075c = strTrim;
            } while (strTrim.isEmpty());
            return true;
        }

        /* JADX INFO: renamed from: b */
        public String m35365b() {
            if (!m35364a()) {
                throw new NoSuchElementException();
            }
            String str = this.f42075c;
            this.f42075c = null;
            return str;
        }
    }

    public HlsPlaylistParser() {
        this(HlsMultivariantPlaylist.f41995n, null);
    }

    public HlsPlaylistParser(HlsMultivariantPlaylist hlsMultivariantPlaylist, HlsMediaPlaylist hlsMediaPlaylist) {
        this.f42071a = hlsMultivariantPlaylist;
        this.f42072b = hlsMediaPlaylist;
    }

    /* JADX INFO: renamed from: A */
    private static String m35336A(String str, Map map) {
        Matcher matcher = f42046b0.matcher(str);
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
    private static int m35337B(BufferedReader bufferedReader, boolean z2, int i3) throws IOException {
        while (i3 != -1 && Character.isWhitespace(i3) && (z2 || !Util.m33039y0(i3))) {
            i3 = bufferedReader.read();
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m35338a(BufferedReader bufferedReader) throws IOException {
        int i3 = bufferedReader.read();
        if (i3 == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            i3 = bufferedReader.read();
        }
        int iM35337B = m35337B(bufferedReader, true, i3);
        for (int i4 = 0; i4 < 7; i4++) {
            if (iM35337B != "#EXTM3U".charAt(i4)) {
                return false;
            }
            iM35337B = bufferedReader.read();
        }
        return Util.m33039y0(m35337B(bufferedReader, false, iM35337B));
    }

    /* JADX INFO: renamed from: b */
    private static Pattern m35339b(String str) {
        return Pattern.compile(str + "=(NO|YES)");
    }

    /* JADX INFO: renamed from: c */
    private static DrmInitData m35340c(String str, DrmInitData.SchemeData[] schemeDataArr) {
        DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
        for (int i3 = 0; i3 < schemeDataArr.length; i3++) {
            schemeDataArr2[i3] = schemeDataArr[i3].m31822a(null);
        }
        return new DrmInitData(str, schemeDataArr2);
    }

    /* JADX INFO: renamed from: d */
    private static String m35341d(long j3, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j3);
    }

    /* JADX INFO: renamed from: e */
    private static HlsMultivariantPlaylist.Variant m35342e(ArrayList arrayList, String str) {
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            HlsMultivariantPlaylist.Variant variant = (HlsMultivariantPlaylist.Variant) arrayList.get(i3);
            if (str.equals(variant.f42013d)) {
                return variant;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private static HlsMultivariantPlaylist.Variant m35343f(ArrayList arrayList, String str) {
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            HlsMultivariantPlaylist.Variant variant = (HlsMultivariantPlaylist.Variant) arrayList.get(i3);
            if (str.equals(variant.f42014e)) {
                return variant;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private static HlsMultivariantPlaylist.Variant m35344g(ArrayList arrayList, String str) {
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            HlsMultivariantPlaylist.Variant variant = (HlsMultivariantPlaylist.Variant) arrayList.get(i3);
            if (str.equals(variant.f42012c)) {
                return variant;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private static double m35345i(String str, Pattern pattern) {
        return Double.parseDouble(m35361y(str, pattern, Collections.emptyMap()));
    }

    /* JADX INFO: renamed from: j */
    private static DrmInitData.SchemeData m35346j(String str, String str2, Map map) throws ParserException {
        String strM35356t = m35356t(str, f42028J, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String strM35361y = m35361y(str, f42029K, map);
            return new DrmInitData.SchemeData(C2433C.f38840d, MimeTypes.VIDEO_MP4, Base64.decode(strM35361y.substring(strM35361y.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            return new DrmInitData.SchemeData(C2433C.f38840d, "hls", Util.m33018o0(str));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strM35356t)) {
            return null;
        }
        String strM35361y2 = m35361y(str, f42029K, map);
        byte[] bArrDecode = Base64.decode(strM35361y2.substring(strM35361y2.indexOf(44)), 0);
        UUID uuid = C2433C.f38841e;
        return new DrmInitData.SchemeData(uuid, MimeTypes.VIDEO_MP4, PsshAtomUtil.m37809a(uuid, bArrDecode));
    }

    /* JADX INFO: renamed from: k */
    private static String m35347k(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? C16907C.CENC_TYPE_cenc : C16907C.CENC_TYPE_cbcs;
    }

    /* JADX INFO: renamed from: l */
    private static int m35348l(String str, Pattern pattern) {
        return Integer.parseInt(m35361y(str, pattern, Collections.emptyMap()));
    }

    /* JADX INFO: renamed from: m */
    private static long m35349m(String str, Pattern pattern) {
        return Long.parseLong(m35361y(str, pattern, Collections.emptyMap()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    private static HlsMediaPlaylist m35350n(HlsMultivariantPlaylist hlsMultivariantPlaylist, HlsMediaPlaylist hlsMediaPlaylist, LineIterator lineIterator, String str) throws DeltaUpdateException, ParserException {
        ArrayList arrayList;
        ArrayList arrayList2;
        String str2;
        int i3;
        HlsMediaPlaylist.Part part;
        String strM35357u;
        long j3;
        long j4;
        Object drmInitData;
        long j5;
        long j6;
        hlsMultivariantPlaylist = hlsMultivariantPlaylist;
        hlsMediaPlaylist = hlsMediaPlaylist;
        boolean z2 = hlsMultivariantPlaylist.f42018c;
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
        HlsMediaPlaylist.ServerControl serverControlM35360x = serverControl;
        String strM35356t = str3;
        int i4 = 0;
        String strM35361y = null;
        long jM35345i = C16907C.TIME_UNSET;
        boolean zM35352p = false;
        long jM32936G0 = 0;
        boolean z5 = false;
        int i5 = 0;
        long j7 = 0;
        int iM35348l = 1;
        long jM35348l = C16907C.TIME_UNSET;
        long jM35345i2 = C16907C.TIME_UNSET;
        boolean z6 = false;
        DrmInitData drmInitDataM35340c = null;
        long j8 = 0;
        Object obj = null;
        long j9 = 0;
        boolean z7 = false;
        long j10 = -1;
        String str4 = null;
        String strM35347k = null;
        int i6 = 0;
        long j11 = 0;
        long jM35349m = 0;
        boolean z8 = false;
        HlsMediaPlaylist.Segment segment = null;
        long jM35362z = 0;
        long j12 = 0;
        ArrayList arrayList7 = arrayList4;
        HlsMediaPlaylist.Part part2 = null;
        while (lineIterator.m35364a()) {
            String strM35365b = lineIterator.m35365b();
            if (strM35365b.startsWith("#EXT")) {
                arrayList6.add(strM35365b);
            }
            if (strM35365b.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strM35361y2 = m35361y(strM35365b, f42061q, map);
                if ("VOD".equals(strM35361y2)) {
                    i4 = 1;
                } else if ("EVENT".equals(strM35361y2)) {
                    i4 = 2;
                }
            } else if (strM35365b.equals("#EXT-X-I-FRAMES-ONLY")) {
                z8 = true;
            } else if (strM35365b.startsWith("#EXT-X-START")) {
                jM35345i = (long) (m35345i(strM35365b, f42021C) * 1000000.0d);
                zM35352p = m35352p(strM35365b, f42043Y, z3);
            } else if (strM35365b.startsWith("#EXT-X-SERVER-CONTROL")) {
                serverControlM35360x = m35360x(strM35365b);
            } else if (strM35365b.startsWith("#EXT-X-PART-INF")) {
                jM35345i2 = (long) (m35345i(strM35365b, f42059o) * 1000000.0d);
            } else if (strM35365b.startsWith("#EXT-X-MAP")) {
                String strM35361y3 = m35361y(strM35365b, f42029K, map);
                String strM35357u2 = m35357u(strM35365b, f42023E, map);
                if (strM35357u2 != null) {
                    String[] strArrM32977a1 = Util.m32977a1(strM35357u2, "@");
                    j10 = Long.parseLong(strArrM32977a1[z3 ? 1 : 0]);
                    if (strArrM32977a1.length > 1) {
                        j8 = Long.parseLong(strArrM32977a1[1]);
                    }
                }
                if (j10 == -1) {
                    j8 = 0;
                }
                String str5 = str4;
                if (strM35361y != null && str5 == null) {
                    throw ParserException.m32135c("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                }
                segment = new HlsMediaPlaylist.Segment(strM35361y3, j8, j10, strM35361y, str5);
                if (j10 != -1) {
                    j8 += j10;
                }
                str4 = str5;
                j10 = -1;
            } else {
                String str6 = str4;
                if (strM35365b.startsWith("#EXT-X-TARGETDURATION")) {
                    jM35348l = 1000000 * ((long) m35348l(strM35365b, f42057m));
                } else {
                    if (strM35365b.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        jM35349m = m35349m(strM35365b, f42068x);
                        str4 = str6;
                        j7 = jM35349m;
                    } else if (strM35365b.startsWith("#EXT-X-VERSION")) {
                        iM35348l = m35348l(strM35365b, f42060p);
                    } else {
                        if (strM35365b.startsWith("#EXT-X-DEFINE")) {
                            String strM35357u3 = m35357u(strM35365b, f42045a0, map);
                            if (strM35357u3 != null) {
                                String str7 = (String) hlsMultivariantPlaylist.f42004l.get(strM35357u3);
                                if (str7 != null) {
                                    map.put(strM35357u3, str7);
                                }
                            } else {
                                map.put(m35361y(strM35365b, f42034P, map), m35361y(strM35365b, f42044Z, map));
                            }
                            arrayList = arrayList7;
                            arrayList2 = arrayList6;
                            str2 = strM35347k;
                            i3 = i4;
                        } else if (strM35365b.startsWith("#EXTINF")) {
                            jM35362z = m35362z(strM35365b, f42069y);
                            strM35356t = m35356t(strM35365b, f42070z, str3, map);
                        } else {
                            String str8 = str3;
                            if (strM35365b.startsWith("#EXT-X-SKIP")) {
                                int iM35348l2 = m35348l(strM35365b, f42064t);
                                Assertions.m32646g(hlsMediaPlaylist != null && arrayList3.isEmpty());
                                int i7 = (int) (j7 - ((HlsMediaPlaylist) Util.m32999i(hlsMediaPlaylist)).f41960k);
                                int i8 = iM35348l2 + i7;
                                if (i7 < 0 || i8 > hlsMediaPlaylist.f41967r.size()) {
                                    throw new DeltaUpdateException();
                                }
                                str3 = str8;
                                String str9 = str6;
                                long j13 = j11;
                                while (i7 < i8) {
                                    HlsMediaPlaylist.Segment segmentM35327b = (HlsMediaPlaylist.Segment) hlsMediaPlaylist.f41967r.get(i7);
                                    ArrayList arrayList8 = arrayList7;
                                    ArrayList arrayList9 = arrayList6;
                                    if (j7 != hlsMediaPlaylist.f41960k) {
                                        segmentM35327b = segmentM35327b.m35327b(j13, (hlsMediaPlaylist.f41959j - i5) + segmentM35327b.f41982f);
                                    }
                                    arrayList3.add(segmentM35327b);
                                    j13 += segmentM35327b.f41981d;
                                    long j14 = segmentM35327b.f41988l;
                                    if (j14 != -1) {
                                        j8 = segmentM35327b.f41987k + j14;
                                    }
                                    int i9 = segmentM35327b.f41982f;
                                    HlsMediaPlaylist.Segment segment2 = segmentM35327b.f41980c;
                                    DrmInitData drmInitData2 = segmentM35327b.f41984h;
                                    String str10 = segmentM35327b.f41985i;
                                    String str11 = segmentM35327b.f41986j;
                                    if (str11 == null || !str11.equals(Long.toHexString(jM35349m))) {
                                        str9 = segmentM35327b.f41986j;
                                    }
                                    jM35349m++;
                                    i7++;
                                    hlsMediaPlaylist = hlsMediaPlaylist;
                                    obj = drmInitData2;
                                    strM35361y = str10;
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
                                if (strM35365b.startsWith("#EXT-X-KEY")) {
                                    String strM35361y4 = m35361y(strM35365b, f42026H, map);
                                    String strM35356t2 = m35356t(strM35365b, f42027I, "identity", map);
                                    if ("NONE".equals(strM35361y4)) {
                                        treeMap.clear();
                                        strM35357u = null;
                                        strM35361y = null;
                                    } else {
                                        strM35357u = m35357u(strM35365b, f42030L, map);
                                        if ("identity".equals(strM35356t2)) {
                                            if ("AES-128".equals(strM35361y4)) {
                                                strM35361y = m35361y(strM35365b, f42029K, map);
                                            }
                                            str4 = strM35357u;
                                        } else {
                                            String str12 = strM35347k;
                                            strM35347k = str12 == null ? m35347k(strM35361y4) : str12;
                                            DrmInitData.SchemeData schemeDataM35346j = m35346j(strM35365b, strM35356t2, map);
                                            if (schemeDataM35346j != null) {
                                                treeMap.put(strM35356t2, schemeDataM35346j);
                                                strM35361y = null;
                                            }
                                            str4 = strM35357u;
                                        }
                                        strM35361y = null;
                                        str4 = strM35357u;
                                    }
                                    obj = strM35361y;
                                    str4 = strM35357u;
                                } else {
                                    String str13 = strM35347k;
                                    if (strM35365b.startsWith("#EXT-X-BYTERANGE")) {
                                        String[] strArrM32977a2 = Util.m32977a1(m35361y(strM35365b, f42022D, map), "@");
                                        j10 = Long.parseLong(strArrM32977a2[0]);
                                        if (strArrM32977a2.length > 1) {
                                            j8 = Long.parseLong(strArrM32977a2[1]);
                                        }
                                    } else if (strM35365b.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                        i5 = Integer.parseInt(strM35365b.substring(strM35365b.indexOf(58) + 1));
                                        hlsMultivariantPlaylist = hlsMultivariantPlaylist;
                                        hlsMediaPlaylist = hlsMediaPlaylist;
                                        strM35347k = str13;
                                        str4 = str6;
                                        arrayList7 = arrayList10;
                                        arrayList6 = arrayList2;
                                        z3 = false;
                                        z5 = true;
                                    } else if (strM35365b.equals("#EXT-X-DISCONTINUITY")) {
                                        i6++;
                                    } else {
                                        if (strM35365b.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                            if (jM32936G0 == 0) {
                                                jM32936G0 = Util.m32936G0(Util.m32950N0(strM35365b.substring(strM35365b.indexOf(58) + 1))) - j11;
                                            } else {
                                                i3 = i4;
                                                str2 = str13;
                                            }
                                        } else if (strM35365b.equals("#EXT-X-GAP")) {
                                            hlsMultivariantPlaylist = hlsMultivariantPlaylist;
                                            hlsMediaPlaylist = hlsMediaPlaylist;
                                            strM35347k = str13;
                                            str4 = str6;
                                            arrayList7 = arrayList10;
                                            arrayList6 = arrayList2;
                                            z3 = false;
                                            z7 = true;
                                        } else if (strM35365b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                            hlsMultivariantPlaylist = hlsMultivariantPlaylist;
                                            hlsMediaPlaylist = hlsMediaPlaylist;
                                            strM35347k = str13;
                                            str4 = str6;
                                            arrayList7 = arrayList10;
                                            arrayList6 = arrayList2;
                                            z3 = false;
                                            z4 = true;
                                        } else if (strM35365b.equals("#EXT-X-ENDLIST")) {
                                            hlsMultivariantPlaylist = hlsMultivariantPlaylist;
                                            hlsMediaPlaylist = hlsMediaPlaylist;
                                            strM35347k = str13;
                                            str4 = str6;
                                            arrayList7 = arrayList10;
                                            arrayList6 = arrayList2;
                                            z3 = false;
                                            z6 = true;
                                        } else if (strM35365b.startsWith("#EXT-X-RENDITION-REPORT")) {
                                            i3 = i4;
                                            str2 = str13;
                                            arrayList5.add(new HlsMediaPlaylist.RenditionReport(Uri.parse(UriUtil.m32921d(str, m35361y(strM35365b, f42029K, map))), m35355s(strM35365b, f42019A, -1L), m35354r(strM35365b, f42020B, -1)));
                                        } else {
                                            i3 = i4;
                                            str2 = str13;
                                            if (!strM35365b.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                jM35349m = jM35349m;
                                                if (strM35365b.startsWith("#EXT-X-PART")) {
                                                    String strM35341d = m35341d(jM35349m, strM35361y, str6);
                                                    String strM35361y5 = m35361y(strM35365b, f42029K, map);
                                                    long jM35345i3 = (long) (m35345i(strM35365b, f42058n) * 1000000.0d);
                                                    part = part2;
                                                    boolean zM35352p2 = m35352p(strM35365b, f42041W, false) | (z4 && arrayList10.isEmpty());
                                                    boolean zM35352p3 = m35352p(strM35365b, f42042X, false);
                                                    String strM35357u4 = m35357u(strM35365b, f42023E, map);
                                                    if (strM35357u4 != null) {
                                                        String[] strArrM32977a3 = Util.m32977a1(strM35357u4, "@");
                                                        j6 = Long.parseLong(strArrM32977a3[0]);
                                                        if (strArrM32977a3.length > 1) {
                                                            j12 = Long.parseLong(strArrM32977a3[1]);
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
                                                        if (drmInitDataM35340c == null) {
                                                            drmInitDataM35340c = m35340c(str2, schemeDataArr);
                                                        }
                                                        obj = drmInitData3;
                                                    }
                                                    arrayList = arrayList10;
                                                    arrayList.add(new HlsMediaPlaylist.Part(strM35361y5, segment, jM35345i3, i6, j9, obj, strM35361y, strM35341d, j12, j6, zM35352p3, zM35352p2, false));
                                                    j9 += jM35345i3;
                                                    if (j6 != j5) {
                                                        j12 += j6;
                                                    }
                                                } else {
                                                    part = part2;
                                                    arrayList = arrayList10;
                                                    if (!strM35365b.startsWith("#")) {
                                                        String strM35341d2 = m35341d(jM35349m, strM35361y, str6);
                                                        long j15 = jM35349m + 1;
                                                        String strM35336A = m35336A(strM35365b, map);
                                                        HlsMediaPlaylist.Segment segment3 = (HlsMediaPlaylist.Segment) map2.get(strM35336A);
                                                        if (j10 == -1) {
                                                            j3 = 0;
                                                        } else {
                                                            if (z8 && segment == null && segment3 == null) {
                                                                segment3 = new HlsMediaPlaylist.Segment(strM35336A, 0L, j8, null, null);
                                                                map2.put(strM35336A, segment3);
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
                                                            if (drmInitDataM35340c == null) {
                                                                drmInitDataM35340c = m35340c(str2, schemeDataArr2);
                                                            }
                                                        }
                                                        arrayList3.add(new HlsMediaPlaylist.Segment(strM35336A, segment != null ? segment : segment3, strM35356t, jM35362z, i6, j11, drmInitData, strM35361y, strM35341d2, j3, j10, z7, arrayList));
                                                        j9 = j11 + jM35362z;
                                                        arrayList7 = new ArrayList();
                                                        if (j10 != -1) {
                                                            j3 += j10;
                                                        }
                                                        j8 = j3;
                                                        hlsMultivariantPlaylist = hlsMultivariantPlaylist;
                                                        hlsMediaPlaylist = hlsMediaPlaylist;
                                                        str4 = str6;
                                                        obj = drmInitData;
                                                        strM35356t = str3;
                                                        j11 = j9;
                                                        i4 = i3;
                                                        part2 = part;
                                                        arrayList6 = arrayList2;
                                                        z7 = false;
                                                        j10 = -1;
                                                        jM35362z = 0;
                                                        strM35347k = str2;
                                                        jM35349m = j4;
                                                    }
                                                }
                                                hlsMultivariantPlaylist = hlsMultivariantPlaylist;
                                                hlsMediaPlaylist = hlsMediaPlaylist;
                                                str4 = str6;
                                                i4 = i3;
                                                part2 = part;
                                                jM35349m = jM35349m;
                                                strM35347k = str2;
                                                arrayList7 = arrayList;
                                                arrayList6 = arrayList2;
                                            } else if (part2 == null && "PART".equals(m35361y(strM35365b, f42032N, map))) {
                                                String strM35361y6 = m35361y(strM35365b, f42029K, map);
                                                long jM35355s = m35355s(strM35365b, f42024F, -1L);
                                                long jM35355s2 = m35355s(strM35365b, f42025G, -1L);
                                                long j16 = jM35349m;
                                                String strM35341d3 = m35341d(j16, strM35361y, str6);
                                                if (obj == null && !treeMap.isEmpty()) {
                                                    DrmInitData.SchemeData[] schemeDataArr3 = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                    DrmInitData drmInitData4 = new DrmInitData(str2, schemeDataArr3);
                                                    if (drmInitDataM35340c == null) {
                                                        drmInitDataM35340c = m35340c(str2, schemeDataArr3);
                                                    }
                                                    obj = drmInitData4;
                                                }
                                                if (jM35355s == -1 || jM35355s2 != -1) {
                                                    part2 = new HlsMediaPlaylist.Part(strM35361y6, segment, 0L, i6, j9, obj, strM35361y, strM35341d3, jM35355s != -1 ? jM35355s : 0L, jM35355s2, false, false, true);
                                                }
                                                hlsMultivariantPlaylist = hlsMultivariantPlaylist;
                                                hlsMediaPlaylist = hlsMediaPlaylist;
                                                jM35349m = j16;
                                                str4 = str6;
                                                arrayList7 = arrayList10;
                                                i4 = i3;
                                                arrayList6 = arrayList2;
                                                strM35347k = str2;
                                            }
                                        }
                                        arrayList = arrayList10;
                                    }
                                    strM35347k = str13;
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
                        jM35349m = jM35349m;
                        strM35347k = str2;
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
            long size = renditionReport.f41975b;
            if (size == -1) {
                size = (j7 + ((long) arrayList3.size())) - (arrayList11.isEmpty() ? 1L : 0L);
            }
            int size2 = renditionReport.f41976c;
            if (size2 == -1 && jM35345i2 != C16907C.TIME_UNSET) {
                size2 = (arrayList11.isEmpty() ? ((HlsMediaPlaylist.Segment) Iterables.m80393i(arrayList3)).f41978o : arrayList11).size() - 1;
            }
            Uri uri = renditionReport.f41974a;
            map3.put(uri, new HlsMediaPlaylist.RenditionReport(uri, size, size2));
        }
        if (part3 != null) {
            arrayList11.add(part3);
        }
        return new HlsMediaPlaylist(i10, str, arrayList12, jM35345i, zM35352p, jM32936G0, z5, i5, j7, iM35348l, jM35348l, jM35345i2, z4, z6, jM32936G0 != 0, drmInitDataM35340c, arrayList3, arrayList11, serverControlM35360x, map3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:78:0x0315  */
    /* JADX WARN: Failed to find 'out' block for switch in B:95:0x0342. Please report as an issue. */
    /* JADX INFO: renamed from: o */
    private static HlsMultivariantPlaylist m35351o(LineIterator lineIterator, String str) throws IOException {
        ArrayList arrayList;
        String strM32119g;
        int i3;
        String str2;
        int i4;
        String strM32119g2;
        int i5;
        int i6;
        int i7;
        Uri uriM32922e;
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
            boolean zM35364a = lineIterator.m35364a();
            String str3 = MimeTypes.APPLICATION_M3U8;
            if (!zM35364a) {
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
                    if (hashSet.add(variant.f42010a)) {
                        Assertions.m32646g(variant.f42011b.f38945l == null);
                        i5 = 1;
                        arrayList17.add(variant.m35335a(variant.f42011b.m31843b().m31902b0(new Metadata(new HlsTrackMetadataEntry(null, null, (List) Assertions.m32644e((ArrayList) map4.get(variant.f42010a))))).m31882H()));
                    } else {
                        i5 = 1;
                    }
                    i9 += i5;
                }
                Uri uri = null;
                ArrayList arrayList18 = null;
                Format formatM31882H = null;
                int i10 = 0;
                while (i10 < arrayList14.size()) {
                    ArrayList arrayList19 = arrayList14;
                    String str4 = (String) arrayList19.get(i10);
                    String strM35361y = m35361y(str4, f42035Q, map3);
                    String strM35361y2 = m35361y(str4, f42034P, map3);
                    Format.Builder builderM31900Z = new Format.Builder().m31897W(strM35361y + StringUtils.PROCESS_POSTFIX_DELIMITER + strM35361y2).m31899Y(strM35361y2).m31888N(str3).m31911k0(m35359w(str4)).m31907g0(m35358v(str4, map3)).m31900Z(m35357u(str4, f42033O, map3));
                    String strM35357u = m35357u(str4, f42029K, map3);
                    Uri uriM32922e2 = strM35357u == null ? uri : UriUtil.m32922e(str, strM35357u);
                    String str5 = str3;
                    arrayList14 = arrayList19;
                    Metadata metadata = new Metadata(new HlsTrackMetadataEntry(strM35361y, strM35361y2, Collections.emptyList()));
                    String strM35361y3 = m35361y(str4, f42031M, map3);
                    strM35361y3.hashCode();
                    switch (strM35361y3) {
                        case "SUBTITLES":
                            arrayList11 = arrayList11;
                            arrayList = arrayList10;
                            HlsMultivariantPlaylist.Variant variantM35343f = m35343f(arrayList2, strM35361y);
                            if (variantM35343f != null) {
                                String strM32947M = Util.m32947M(variantM35343f.f42011b.f38944k, 3);
                                builderM31900Z.m31886L(strM32947M);
                                strM32119g = androidx.media3.common.MimeTypes.m32119g(strM32947M);
                            } else {
                                strM32119g = null;
                            }
                            if (strM32119g == null) {
                                strM32119g = MimeTypes.TEXT_VTT;
                            }
                            builderM31900Z.m31909i0(strM32119g).m31902b0(metadata);
                            if (uriM32922e2 != null) {
                                HlsMultivariantPlaylist.Rendition rendition = new HlsMultivariantPlaylist.Rendition(uriM32922e2, builderM31900Z.m31882H(), strM35361y, strM35361y2);
                                arrayList12 = arrayList12;
                                arrayList12.add(rendition);
                            } else {
                                arrayList12 = arrayList12;
                                Log.m32767i("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                            }
                            i4 = 1;
                            break;
                        case "CLOSED-CAPTIONS":
                            arrayList11 = arrayList11;
                            arrayList = arrayList10;
                            String strM35361y4 = m35361y(str4, f42037S, map3);
                            if (strM35361y4.startsWith("CC")) {
                                i3 = Integer.parseInt(strM35361y4.substring(2));
                                str2 = MimeTypes.APPLICATION_CEA608;
                            } else {
                                i3 = Integer.parseInt(strM35361y4.substring(7));
                                str2 = MimeTypes.APPLICATION_CEA708;
                            }
                            if (arrayList18 == null) {
                                arrayList18 = new ArrayList();
                            }
                            builderM31900Z.m31909i0(str2).m31883I(i3);
                            arrayList18.add(builderM31900Z.m31882H());
                            i4 = 1;
                            break;
                        case "AUDIO":
                            arrayList = arrayList10;
                            HlsMultivariantPlaylist.Variant variantM35342e = m35342e(arrayList2, strM35361y);
                            if (variantM35342e != null) {
                                String strM32947M2 = Util.m32947M(variantM35342e.f42011b.f38944k, 1);
                                builderM31900Z.m31886L(strM32947M2);
                                strM32119g2 = androidx.media3.common.MimeTypes.m32119g(strM32947M2);
                            } else {
                                strM32119g2 = null;
                            }
                            String strM35357u2 = m35357u(str4, f42053i, map3);
                            if (strM35357u2 != null) {
                                builderM31900Z.m31885K(Integer.parseInt(Util.m32980b1(strM35357u2, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)[0]));
                                if (MimeTypes.AUDIO_E_AC3.equals(strM32119g2) && strM35357u2.endsWith("/JOC")) {
                                    builderM31900Z.m31886L("ec+3");
                                    strM32119g2 = MimeTypes.AUDIO_E_AC3_JOC;
                                }
                            }
                            builderM31900Z.m31909i0(strM32119g2);
                            if (uriM32922e2 == null) {
                                arrayList11 = arrayList11;
                                if (variantM35342e != null) {
                                    formatM31882H = builderM31900Z.m31882H();
                                    i4 = 1;
                                }
                                break;
                            } else {
                                builderM31900Z.m31902b0(metadata);
                                arrayList11 = arrayList11;
                                arrayList11.add(new HlsMultivariantPlaylist.Rendition(uriM32922e2, builderM31900Z.m31882H(), strM35361y, strM35361y2));
                            }
                            arrayList12 = arrayList12;
                            i4 = 1;
                            break;
                        case "VIDEO":
                            HlsMultivariantPlaylist.Variant variantM35344g = m35344g(arrayList2, strM35361y);
                            if (variantM35344g != null) {
                                Format format = variantM35344g.f42011b;
                                String strM32947M3 = Util.m32947M(format.f38944k, 2);
                                builderM31900Z.m31886L(strM32947M3).m31909i0(androidx.media3.common.MimeTypes.m32119g(strM32947M3)).m31916p0(format.f38952s).m31895U(format.f38953t).m31894T(format.f38954u);
                            }
                            if (uriM32922e2 != null) {
                                builderM31900Z.m31902b0(metadata);
                                arrayList = arrayList10;
                                arrayList.add(new HlsMultivariantPlaylist.Rendition(uriM32922e2, builderM31900Z.m31882H(), strM35361y, strM35361y2));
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
                return new HlsMultivariantPlaylist(str, arrayList16, arrayList17, arrayList10, arrayList11, arrayList12, arrayList13, formatM31882H, zContains ? Collections.emptyList() : arrayList18, z2, map3, arrayList15);
            }
            String strM35365b = lineIterator.m35365b();
            if (strM35365b.startsWith("#EXT")) {
                arrayList9.add(strM35365b);
            }
            boolean zStartsWith = strM35365b.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            if (strM35365b.startsWith("#EXT-X-DEFINE")) {
                map3.put(m35361y(strM35365b, f42034P, map3), m35361y(strM35365b, f42044Z, map3));
            } else {
                if (strM35365b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    map = map2;
                    arrayList4 = arrayList4;
                    arrayList5 = arrayList5;
                    z2 = true;
                } else if (strM35365b.startsWith("#EXT-X-MEDIA")) {
                    arrayList7.add(strM35365b);
                } else if (strM35365b.startsWith("#EXT-X-SESSION-KEY")) {
                    DrmInitData.SchemeData schemeDataM35346j = m35346j(strM35365b, m35356t(strM35365b, f42027I, "identity", map3), map3);
                    if (schemeDataM35346j != null) {
                        String strM35347k = m35347k(m35361y(strM35365b, f42026H, map3));
                        DrmInitData.SchemeData[] schemeDataArr = new DrmInitData.SchemeData[i8];
                        schemeDataArr[0] = schemeDataM35346j;
                        arrayList8.add(new DrmInitData(strM35347k, schemeDataArr));
                    }
                } else if (strM35365b.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                    zContains |= strM35365b.contains("CLOSED-CAPTIONS=NONE");
                    int i11 = zStartsWith ? Http2.INITIAL_MAX_FRAME_SIZE : 0;
                    int iM35348l = m35348l(strM35365b, f42052h);
                    int iM35354r = m35354r(strM35365b, f42047c, -1);
                    String strM35357u3 = m35357u(strM35365b, f42054j, map3);
                    String strM35357u4 = m35357u(strM35365b, f42055k, map3);
                    if (strM35357u4 != null) {
                        String[] strArrM32977a1 = Util.m32977a1(strM35357u4, "x");
                        i7 = Integer.parseInt(strArrM32977a1[0]);
                        i6 = Integer.parseInt(strArrM32977a1[1]);
                        if (i7 <= 0 || i6 <= 0) {
                            i6 = -1;
                            i7 = -1;
                        }
                    } else {
                        i6 = -1;
                        i7 = -1;
                    }
                    String strM35357u5 = m35357u(strM35365b, f42056l, map3);
                    float f3 = strM35357u5 != null ? Float.parseFloat(strM35357u5) : -1.0f;
                    String strM35357u6 = m35357u(strM35365b, f42048d, map3);
                    String strM35357u7 = m35357u(strM35365b, f42049e, map3);
                    HashMap map5 = map2;
                    String strM35357u8 = m35357u(strM35365b, f42050f, map3);
                    String strM35357u9 = m35357u(strM35365b, f42051g, map3);
                    if (zStartsWith) {
                        uriM32922e = UriUtil.m32922e(str, m35361y(strM35365b, f42029K, map3));
                    } else {
                        if (!lineIterator.m35364a()) {
                            throw ParserException.m32135c("#EXT-X-STREAM-INF must be followed by another line", null);
                        }
                        uriM32922e = UriUtil.m32922e(str, m35336A(lineIterator.m35365b(), map3));
                    }
                    arrayList2.add(new HlsMultivariantPlaylist.Variant(uriM32922e, new Format.Builder().m31896V(arrayList2.size()).m31888N(MimeTypes.APPLICATION_M3U8).m31886L(strM35357u3).m31884J(iM35354r).m31904d0(iM35348l).m31916p0(i7).m31895U(i6).m31894T(f3).m31907g0(i11).m31882H(), strM35357u6, strM35357u7, strM35357u8, strM35357u9));
                    map = map5;
                    ArrayList arrayList20 = (ArrayList) map.get(uriM32922e);
                    if (arrayList20 == null) {
                        arrayList20 = new ArrayList();
                        map.put(uriM32922e, arrayList20);
                    }
                    arrayList20.add(new HlsTrackMetadataEntry.VariantInfo(iM35354r, iM35348l, strM35357u6, strM35357u7, strM35357u8, strM35357u9));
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
    private static boolean m35352p(String str, Pattern pattern, boolean z2) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? "YES".equals(matcher.group(1)) : z2;
    }

    /* JADX INFO: renamed from: q */
    private static double m35353q(String str, Pattern pattern, double d3) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Double.parseDouble((String) Assertions.m32644e(matcher.group(1))) : d3;
    }

    /* JADX INFO: renamed from: r */
    private static int m35354r(String str, Pattern pattern, int i3) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Integer.parseInt((String) Assertions.m32644e(matcher.group(1))) : i3;
    }

    /* JADX INFO: renamed from: s */
    private static long m35355s(String str, Pattern pattern, long j3) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? Long.parseLong((String) Assertions.m32644e(matcher.group(1))) : j3;
    }

    /* JADX INFO: renamed from: t */
    private static String m35356t(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = (String) Assertions.m32644e(matcher.group(1));
        }
        return (map.isEmpty() || str2 == null) ? str2 : m35336A(str2, map);
    }

    /* JADX INFO: renamed from: u */
    private static String m35357u(String str, Pattern pattern, Map map) {
        return m35356t(str, pattern, null, map);
    }

    /* JADX INFO: renamed from: v */
    private static int m35358v(String str, Map map) {
        String strM35357u = m35357u(str, f42036R, map);
        if (TextUtils.isEmpty(strM35357u)) {
            return 0;
        }
        String[] strArrM32977a1 = Util.m32977a1(strM35357u, StringUtils.COMMA);
        int i3 = Util.m33024r(strArrM32977a1, "public.accessibility.describes-video") ? 512 : 0;
        if (Util.m33024r(strArrM32977a1, "public.accessibility.transcribes-spoken-dialog")) {
            i3 |= 4096;
        }
        if (Util.m33024r(strArrM32977a1, "public.accessibility.describes-music-and-sound")) {
            i3 |= 1024;
        }
        return Util.m33024r(strArrM32977a1, "public.easy-to-read") ? i3 | Segment.SIZE : i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX INFO: renamed from: w */
    private static int m35359w(String str) {
        boolean zM35352p = m35352p(str, f42039U, false);
        ?? r2 = zM35352p;
        if (m35352p(str, f42040V, false)) {
            r2 = (zM35352p ? 1 : 0) | 2;
        }
        return m35352p(str, f42038T, false) ? r2 | 4 : r2;
    }

    /* JADX INFO: renamed from: x */
    private static HlsMediaPlaylist.ServerControl m35360x(String str) {
        double dM35353q = m35353q(str, f42062r, -9.223372036854776E18d);
        long j3 = C16907C.TIME_UNSET;
        long j4 = dM35353q == -9.223372036854776E18d ? -9223372036854775807L : (long) (dM35353q * 1000000.0d);
        boolean zM35352p = m35352p(str, f42063s, false);
        double dM35353q2 = m35353q(str, f42065u, -9.223372036854776E18d);
        long j5 = dM35353q2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dM35353q2 * 1000000.0d);
        double dM35353q3 = m35353q(str, f42066v, -9.223372036854776E18d);
        if (dM35353q3 != -9.223372036854776E18d) {
            j3 = (long) (dM35353q3 * 1000000.0d);
        }
        return new HlsMediaPlaylist.ServerControl(j4, zM35352p, j5, j3, m35352p(str, f42067w, false));
    }

    /* JADX INFO: renamed from: y */
    private static String m35361y(String str, Pattern pattern, Map map) throws ParserException {
        String strM35357u = m35357u(str, pattern, map);
        if (strM35357u != null) {
            return strM35357u;
        }
        throw ParserException.m32135c("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    /* JADX INFO: renamed from: z */
    private static long m35362z(String str, Pattern pattern) {
        return new BigDecimal(m35361y(str, pattern, Collections.emptyMap())).multiply(new BigDecimal(1000000L)).longValue();
    }

    @Override // androidx.media3.exoplayer.upstream.ParsingLoadable.Parser
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public HlsPlaylist parse(Uri uri, InputStream inputStream) throws ParserException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (!m35338a(bufferedReader)) {
                throw ParserException.m32135c("Input does not start with the #EXTM3U header.", null);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    Util.m33011m(bufferedReader);
                    throw ParserException.m32135c("Failed to parse the playlist, could not identify any tags.", null);
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        arrayDeque.add(strTrim);
                        HlsMultivariantPlaylist hlsMultivariantPlaylistM35351o = m35351o(new LineIterator(arrayDeque, bufferedReader), uri.toString());
                        Util.m33011m(bufferedReader);
                        return hlsMultivariantPlaylistM35351o;
                    }
                    if (!strTrim.startsWith("#EXT-X-TARGETDURATION") && !strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") && !strTrim.startsWith("#EXTINF") && !strTrim.startsWith("#EXT-X-KEY") && !strTrim.startsWith("#EXT-X-BYTERANGE") && !strTrim.equals("#EXT-X-DISCONTINUITY") && !strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") && !strTrim.equals("#EXT-X-ENDLIST")) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    HlsMediaPlaylist hlsMediaPlaylistM35350n = m35350n(this.f42071a, this.f42072b, new LineIterator(arrayDeque, bufferedReader), uri.toString());
                    Util.m33011m(bufferedReader);
                    return hlsMediaPlaylistM35350n;
                }
            }
        } catch (Throwable th) {
            Util.m33011m(bufferedReader);
            throw th;
        }
    }
}
