package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
final class RtspTrackTiming {

    /* JADX INFO: renamed from: a */
    public final long f78460a;

    /* JADX INFO: renamed from: b */
    public final int f78461b;

    /* JADX INFO: renamed from: c */
    public final Uri f78462c;

    private RtspTrackTiming(long j3, int i3, Uri uri) {
        this.f78460a = j3;
        this.f78461b = i3;
        this.f78462c = uri;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX INFO: renamed from: a */
    public static ImmutableList m72086a(String str, Uri uri) throws ParserException {
        byte b3;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        String[] strArrM73998U0 = Util.m73998U0(str, StringUtils.COMMA);
        int length = strArrM73998U0.length;
        char c3 = 0;
        int i3 = 0;
        while (i3 < length) {
            String str2 = strArrM73998U0[i3];
            String[] strArrM73998U1 = Util.m73998U0(str2, Word.TAGS_SPLITTER);
            int length2 = strArrM73998U1.length;
            int i4 = 0;
            Uri uriM72087b = null;
            int i5 = -1;
            long j3 = C16907C.TIME_UNSET;
            while (i4 < length2) {
                String str3 = strArrM73998U1[i4];
                try {
                    String[] strArrM74000V0 = Util.m74000V0(str3, C14170v8.i.f104242b);
                    String str4 = strArrM74000V0[c3];
                    String str5 = strArrM74000V0[1];
                    int iHashCode = str4.hashCode();
                    String[] strArr = strArrM73998U0;
                    if (iHashCode != 113759) {
                        if (iHashCode != 116079) {
                            if (iHashCode == 1524180539 && str4.equals("rtptime")) {
                                b3 = 2;
                            } else {
                                b3 = -1;
                            }
                        } else if (str4.equals("url")) {
                            b3 = 0;
                        } else {
                            b3 = -1;
                        }
                    } else if (str4.equals("seq")) {
                        b3 = 1;
                    } else {
                        b3 = -1;
                    }
                    if (b3 == 0) {
                        uriM72087b = m72087b(str5, uri);
                    } else if (b3 == 1) {
                        i5 = Integer.parseInt(str5);
                    } else {
                        if (b3 != 2) {
                            throw ParserException.m67976c(str4, null);
                        }
                        j3 = Long.parseLong(str5);
                    }
                    i4++;
                    strArrM73998U0 = strArr;
                    c3 = 0;
                } catch (Exception e3) {
                    throw ParserException.m67976c(str3, e3);
                }
            }
            String[] strArr2 = strArrM73998U0;
            if (uriM72087b != null && uriM72087b.getScheme() != null) {
                long j4 = j3;
                if (i5 != -1 || j4 != C16907C.TIME_UNSET) {
                    builder.mo80186a(new RtspTrackTiming(j4, i5, uriM72087b));
                    i3++;
                    strArrM73998U0 = strArr2;
                    c3 = 0;
                }
            }
            throw ParserException.m67976c(str2, null);
        }
        return builder.m80218m();
    }

    /* JADX INFO: renamed from: b */
    static Uri m72087b(String str, Uri uri) {
        Assertions.m73582a(((String) Assertions.m73586e(uri.getScheme())).equals("rtsp"));
        Uri uri2 = Uri.parse(str);
        if (uri2.isAbsolute()) {
            return uri2;
        }
        Uri uri3 = Uri.parse("rtsp://" + str);
        String string = uri.toString();
        if (((String) Assertions.m73586e(uri3.getHost())).equals(uri.getHost())) {
            return uri3;
        }
        if (string.endsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
            return UriUtil.m73956e(string, str);
        }
        return UriUtil.m73956e(string + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, str);
    }
}
