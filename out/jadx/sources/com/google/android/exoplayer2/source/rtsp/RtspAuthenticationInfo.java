package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.foundation.tools.SameMD5;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
final class RtspAuthenticationInfo {

    /* JADX INFO: renamed from: a */
    public final int f78318a;

    /* JADX INFO: renamed from: b */
    public final String f78319b;

    /* JADX INFO: renamed from: c */
    public final String f78320c;

    /* JADX INFO: renamed from: d */
    public final String f78321d;

    public RtspAuthenticationInfo(int i3, String str, String str2, String str3) {
        this.f78318a = i3;
        this.f78319b = str;
        this.f78320c = str2;
        this.f78321d = str3;
    }

    /* JADX INFO: renamed from: b */
    private String m71871b(RtspMessageUtil.RtspAuthUserInfo rtspAuthUserInfo) {
        return Util.m73963D("Basic %s", Base64.encodeToString(RtspMessageUtil.m72065d(rtspAuthUserInfo.f78437a + StringUtils.PROCESS_POSTFIX_DELIMITER + rtspAuthUserInfo.f78438b), 0));
    }

    /* JADX INFO: renamed from: c */
    private String m71872c(RtspMessageUtil.RtspAuthUserInfo rtspAuthUserInfo, Uri uri, int i3) throws ParserException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            String strM72081t = RtspMessageUtil.m72081t(i3);
            String strM74017c1 = Util.m74017c1(messageDigest.digest(RtspMessageUtil.m72065d(rtspAuthUserInfo.f78437a + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f78319b + StringUtils.PROCESS_POSTFIX_DELIMITER + rtspAuthUserInfo.f78438b)));
            StringBuilder sb = new StringBuilder();
            sb.append(strM72081t);
            sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb.append(uri);
            String strM74017c2 = Util.m74017c1(messageDigest.digest(RtspMessageUtil.m72065d(strM74017c1 + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f78320c + StringUtils.PROCESS_POSTFIX_DELIMITER + Util.m74017c1(messageDigest.digest(RtspMessageUtil.m72065d(sb.toString()))))));
            return this.f78321d.isEmpty() ? Util.m73963D("Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\"", rtspAuthUserInfo.f78437a, this.f78319b, this.f78320c, uri, strM74017c2) : Util.m73963D("Digest username=\"%s\", realm=\"%s\", nonce=\"%s\", uri=\"%s\", response=\"%s\", opaque=\"%s\"", rtspAuthUserInfo.f78437a, this.f78319b, this.f78320c, uri, strM74017c2, this.f78321d);
        } catch (NoSuchAlgorithmException e3) {
            throw ParserException.m67977d(null, e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m71873a(RtspMessageUtil.RtspAuthUserInfo rtspAuthUserInfo, Uri uri, int i3) throws ParserException {
        int i4 = this.f78318a;
        if (i4 == 1) {
            return m71871b(rtspAuthUserInfo);
        }
        if (i4 == 2) {
            return m71872c(rtspAuthUserInfo, uri, i3);
        }
        throw ParserException.m67977d(null, new UnsupportedOperationException());
    }
}
