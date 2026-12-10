package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
final class RtspSessionTiming {

    /* JADX INFO: renamed from: c */
    public static final RtspSessionTiming f78453c = new RtspSessionTiming(0, C16907C.TIME_UNSET);

    /* JADX INFO: renamed from: d */
    private static final Pattern f78454d = Pattern.compile("npt[:=]([.\\d]+|now)\\s?-\\s?([.\\d]+)?");

    /* JADX INFO: renamed from: a */
    public final long f78455a;

    /* JADX INFO: renamed from: b */
    public final long f78456b;

    private RtspSessionTiming(long j3, long j4) {
        this.f78455a = j3;
        this.f78456b = j4;
    }

    /* JADX INFO: renamed from: b */
    public static String m72082b(long j3) {
        return Util.m73963D("npt=%.3f-", Double.valueOf(j3 / 1000.0d));
    }

    /* JADX INFO: renamed from: d */
    public static RtspSessionTiming m72083d(String str) throws ParserException {
        long j3;
        Matcher matcher = f78454d.matcher(str);
        RtspMessageUtil.m72062a(matcher.matches(), str);
        String strGroup = matcher.group(1);
        RtspMessageUtil.m72062a(strGroup != null, str);
        long j4 = ((String) Util.m74036j(strGroup)).equals("now") ? 0L : (long) (Float.parseFloat(strGroup) * 1000.0f);
        String strGroup2 = matcher.group(2);
        if (strGroup2 != null) {
            try {
                j3 = (long) (Float.parseFloat(strGroup2) * 1000.0f);
                RtspMessageUtil.m72062a(j3 >= j4, str);
            } catch (NumberFormatException e3) {
                throw ParserException.m67976c(strGroup2, e3);
            }
        } else {
            j3 = C16907C.TIME_UNSET;
        }
        return new RtspSessionTiming(j4, j3);
    }

    /* JADX INFO: renamed from: a */
    public long m72084a() {
        return this.f78456b - this.f78455a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m72085c() {
        return this.f78456b == C16907C.TIME_UNSET;
    }
}
