package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Joiner;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.UnmodifiableIterator;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
final class RtspMessageUtil {

    /* JADX INFO: renamed from: a */
    private static final Pattern f78429a = Pattern.compile("([A-Z_]+) (.*) RTSP/1\\.0");

    /* JADX INFO: renamed from: b */
    private static final Pattern f78430b = Pattern.compile("RTSP/1\\.0 (\\d+) (.+)");

    /* JADX INFO: renamed from: c */
    private static final Pattern f78431c = Pattern.compile("Content-Length:\\s?(\\d+)", 2);

    /* JADX INFO: renamed from: d */
    private static final Pattern f78432d = Pattern.compile("([\\w$\\-_.+]+)(?:;\\s?timeout=(\\d+))?");

    /* JADX INFO: renamed from: e */
    private static final Pattern f78433e = Pattern.compile("Digest realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\",\\s?(?:domain=\"(.+)\",\\s?)?nonce=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"(?:,\\s?opaque=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\")?");

    /* JADX INFO: renamed from: f */
    private static final Pattern f78434f = Pattern.compile("Basic realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"");

    /* JADX INFO: renamed from: g */
    private static final String f78435g = new String(new byte[]{10});

    /* JADX INFO: renamed from: h */
    private static final String f78436h = new String(new byte[]{Ascii.f52480CR, 10});

    /* JADX INFO: loaded from: classes12.dex */
    public static final class RtspAuthUserInfo {

        /* JADX INFO: renamed from: a */
        public final String f78437a;

        /* JADX INFO: renamed from: b */
        public final String f78438b;

        public RtspAuthUserInfo(String str, String str2) {
            this.f78437a = str;
            this.f78438b = str2;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static final class RtspSessionHeader {

        /* JADX INFO: renamed from: a */
        public final String f78439a;

        /* JADX INFO: renamed from: b */
        public final long f78440b;

        public RtspSessionHeader(String str, long j3) {
            this.f78439a = str;
            this.f78440b = j3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72062a(boolean z2, String str) throws ParserException {
        if (!z2) {
            throw ParserException.m67976c(str, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m72063b(List list) {
        return Joiner.m79244i(f78436h).m79248e(list).getBytes(RtspMessageChannel.f78410i);
    }

    /* JADX INFO: renamed from: c */
    private static String m72064c(int i3) {
        if (i3 == 200) {
            return "OK";
        }
        if (i3 == 461) {
            return "Unsupported Transport";
        }
        if (i3 == 500) {
            return "Internal Server Error";
        }
        if (i3 == 505) {
            return "RTSP Version Not Supported";
        }
        if (i3 == 301) {
            return "Move Permanently";
        }
        if (i3 == 302) {
            return "Move Temporarily";
        }
        if (i3 == 400) {
            return "Bad Request";
        }
        if (i3 == 401) {
            return "Unauthorized";
        }
        if (i3 == 404) {
            return "Not Found";
        }
        if (i3 == 405) {
            return "Method Not Allowed";
        }
        switch (i3) {
            case 454:
                return "Session Not Found";
            case 455:
                return "Method Not Valid In This State";
            case 456:
                return "Header Field Not Valid";
            case 457:
                return "Invalid Range";
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m72065d(String str) {
        return str.getBytes(RtspMessageChannel.f78410i);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m72066e(List list) {
        return f78430b.matcher((CharSequence) list.get(0)).matches();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m72067f(String str) {
        return f78429a.matcher(str).matches() || f78430b.matcher(str).matches();
    }

    /* JADX INFO: renamed from: g */
    public static long m72068g(String str) {
        try {
            Matcher matcher = f78431c.matcher(str);
            if (matcher.find()) {
                return Long.parseLong((String) Assertions.m73586e(matcher.group(1)));
            }
            return -1L;
        } catch (NumberFormatException e3) {
            throw ParserException.m67976c(str, e3);
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m72069h(String str) throws ParserException {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e3) {
            throw ParserException.m67976c(str, e3);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: i */
    private static int m72070i(String str) {
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case -1881579439:
                if (str.equals("RECORD")) {
                    b3 = 0;
                }
                break;
            case -880847356:
                if (str.equals("TEARDOWN")) {
                    b3 = 1;
                }
                break;
            case -702888512:
                if (str.equals("GET_PARAMETER")) {
                    b3 = 2;
                }
                break;
            case -531492226:
                if (str.equals("OPTIONS")) {
                    b3 = 3;
                }
                break;
            case -84360524:
                if (str.equals("PLAY_NOTIFY")) {
                    b3 = 4;
                }
                break;
            case 2458420:
                if (str.equals("PLAY")) {
                    b3 = 5;
                }
                break;
            case 6481884:
                if (str.equals("REDIRECT")) {
                    b3 = 6;
                }
                break;
            case 71242700:
                if (str.equals("SET_PARAMETER")) {
                    b3 = 7;
                }
                break;
            case 75902422:
                if (str.equals("PAUSE")) {
                    b3 = 8;
                }
                break;
            case 78791261:
                if (str.equals("SETUP")) {
                    b3 = 9;
                }
                break;
            case 133006441:
                if (str.equals("ANNOUNCE")) {
                    b3 = 10;
                }
                break;
            case 1800840907:
                if (str.equals("DESCRIBE")) {
                    b3 = Ascii.f52493VT;
                }
                break;
        }
        switch (b3) {
            case 0:
                return 8;
            case 1:
                return 12;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 7;
            case 5:
                return 6;
            case 6:
                return 9;
            case 7:
                return 11;
            case 8:
                return 5;
            case 9:
                return 10;
            case 10:
                return 1;
            case 11:
                return 2;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: j */
    public static ImmutableList m72071j(String str) {
        if (str == null) {
            return ImmutableList.m80208z();
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (String str2 : Util.m73998U0(str, ",\\s?")) {
            builder.mo80186a(Integer.valueOf(m72070i(str2)));
        }
        return builder.m80218m();
    }

    /* JADX INFO: renamed from: k */
    public static RtspRequest m72072k(List list) {
        Matcher matcher = f78429a.matcher((CharSequence) list.get(0));
        Assertions.m73582a(matcher.matches());
        int iM72070i = m72070i((String) Assertions.m73586e(matcher.group(1)));
        Uri uri = Uri.parse((String) Assertions.m73586e(matcher.group(2)));
        int iIndexOf = list.indexOf("");
        Assertions.m73582a(iIndexOf > 0);
        return new RtspRequest(uri, iM72070i, new RtspHeaders.Builder().m71954c(list.subList(1, iIndexOf)).m71956e(), Joiner.m79244i(f78436h).m79248e(list.subList(iIndexOf + 1, list.size())));
    }

    /* JADX INFO: renamed from: l */
    public static RtspResponse m72073l(List list) {
        Matcher matcher = f78430b.matcher((CharSequence) list.get(0));
        Assertions.m73582a(matcher.matches());
        int i3 = Integer.parseInt((String) Assertions.m73586e(matcher.group(1)));
        int iIndexOf = list.indexOf("");
        Assertions.m73582a(iIndexOf > 0);
        return new RtspResponse(i3, new RtspHeaders.Builder().m71954c(list.subList(1, iIndexOf)).m71956e(), Joiner.m79244i(f78436h).m79248e(list.subList(iIndexOf + 1, list.size())));
    }

    /* JADX INFO: renamed from: m */
    public static RtspSessionHeader m72074m(String str) throws ParserException {
        long j3;
        Matcher matcher = f78432d.matcher(str);
        if (!matcher.matches()) {
            throw ParserException.m67976c(str, null);
        }
        String str2 = (String) Assertions.m73586e(matcher.group(1));
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            try {
                j3 = ((long) Integer.parseInt(strGroup)) * 1000;
            } catch (NumberFormatException e3) {
                throw ParserException.m67976c(str, e3);
            }
        } else {
            j3 = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        }
        return new RtspSessionHeader(str2, j3);
    }

    /* JADX INFO: renamed from: n */
    public static RtspAuthUserInfo m72075n(Uri uri) {
        String userInfo = uri.getUserInfo();
        if (userInfo == null || !userInfo.contains(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
            return null;
        }
        String[] strArrM74000V0 = Util.m74000V0(userInfo, StringUtils.PROCESS_POSTFIX_DELIMITER);
        return new RtspAuthUserInfo(strArrM74000V0[0], strArrM74000V0[1]);
    }

    /* JADX INFO: renamed from: o */
    public static RtspAuthenticationInfo m72076o(String str) throws ParserException {
        Matcher matcher = f78433e.matcher(str);
        if (matcher.find()) {
            return new RtspAuthenticationInfo(2, (String) Assertions.m73586e(matcher.group(1)), (String) Assertions.m73586e(matcher.group(3)), Strings.m79368d(matcher.group(4)));
        }
        Matcher matcher2 = f78434f.matcher(str);
        if (matcher2.matches()) {
            return new RtspAuthenticationInfo(1, (String) Assertions.m73586e(matcher2.group(1)), "", "");
        }
        throw ParserException.m67976c("Invalid WWW-Authenticate header " + str, null);
    }

    /* JADX INFO: renamed from: p */
    public static Uri m72077p(Uri uri) {
        if (uri.getUserInfo() == null) {
            return uri;
        }
        String str = (String) Assertions.m73586e(uri.getAuthority());
        Assertions.m73582a(str.contains("@"));
        return uri.buildUpon().encodedAuthority(Util.m73998U0(str, "@")[1]).build();
    }

    /* JADX INFO: renamed from: q */
    public static ImmutableList m72078q(RtspRequest rtspRequest) {
        Assertions.m73582a(rtspRequest.f78448c.m71950d("CSeq") != null);
        ImmutableList.Builder builder = new ImmutableList.Builder();
        builder.mo80186a(Util.m73963D("%s %s %s", m72081t(rtspRequest.f78447b), rtspRequest.f78446a, "RTSP/1.0"));
        ImmutableListMultimap immutableListMultimapM71949b = rtspRequest.f78448c.m71949b();
        UnmodifiableIterator it = immutableListMultimapM71949b.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ImmutableList immutableList = immutableListMultimapM71949b.get(str);
            for (int i3 = 0; i3 < immutableList.size(); i3++) {
                builder.mo80186a(Util.m73963D("%s: %s", str, immutableList.get(i3)));
            }
        }
        builder.mo80186a("");
        builder.mo80186a(rtspRequest.f78449d);
        return builder.m80218m();
    }

    /* JADX INFO: renamed from: r */
    public static ImmutableList m72079r(RtspResponse rtspResponse) {
        Assertions.m73582a(rtspResponse.f78451b.m71950d("CSeq") != null);
        ImmutableList.Builder builder = new ImmutableList.Builder();
        builder.mo80186a(Util.m73963D("%s %s %s", "RTSP/1.0", Integer.valueOf(rtspResponse.f78450a), m72064c(rtspResponse.f78450a)));
        ImmutableListMultimap immutableListMultimapM71949b = rtspResponse.f78451b.m71949b();
        UnmodifiableIterator it = immutableListMultimapM71949b.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ImmutableList immutableList = immutableListMultimapM71949b.get(str);
            for (int i3 = 0; i3 < immutableList.size(); i3++) {
                builder.mo80186a(Util.m73963D("%s: %s", str, immutableList.get(i3)));
            }
        }
        builder.mo80186a("");
        builder.mo80186a(rtspResponse.f78452c);
        return builder.m80218m();
    }

    /* JADX INFO: renamed from: s */
    public static String[] m72080s(String str) {
        String str2 = f78436h;
        if (!str.contains(str2)) {
            str2 = f78435g;
        }
        return Util.m73998U0(str, str2);
    }

    /* JADX INFO: renamed from: t */
    public static String m72081t(int i3) {
        switch (i3) {
            case 1:
                return "ANNOUNCE";
            case 2:
                return "DESCRIBE";
            case 3:
                return "GET_PARAMETER";
            case 4:
                return "OPTIONS";
            case 5:
                return "PAUSE";
            case 6:
                return "PLAY";
            case 7:
                return "PLAY_NOTIFY";
            case 8:
                return "RECORD";
            case 9:
                return "REDIRECT";
            case 10:
                return "SETUP";
            case 11:
                return "SET_PARAMETER";
            case 12:
                return "TEARDOWN";
            default:
                throw new IllegalStateException();
        }
    }
}
