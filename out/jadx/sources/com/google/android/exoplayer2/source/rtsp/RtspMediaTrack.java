package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
final class RtspMediaTrack {

    /* JADX INFO: renamed from: a */
    public final RtpPayloadFormat f78408a;

    /* JADX INFO: renamed from: b */
    public final Uri f78409b;

    public RtspMediaTrack(RtspHeaders rtspHeaders, MediaDescription mediaDescription, Uri uri) {
        Assertions.m73583b(mediaDescription.f78241i.containsKey("control"), "missing attribute control");
        this.f78408a = m72034b(mediaDescription);
        this.f78409b = m72033a(rtspHeaders, uri, (String) Util.m74036j((String) mediaDescription.f78241i.get("control")));
    }

    /* JADX INFO: renamed from: a */
    private static Uri m72033a(RtspHeaders rtspHeaders, Uri uri, String str) {
        Uri uri2 = Uri.parse(str);
        if (uri2.isAbsolute()) {
            return uri2;
        }
        if (!TextUtils.isEmpty(rtspHeaders.m71950d("Content-Base"))) {
            uri = Uri.parse(rtspHeaders.m71950d("Content-Base"));
        } else if (!TextUtils.isEmpty(rtspHeaders.m71950d("Content-Location"))) {
            uri = Uri.parse(rtspHeaders.m71950d("Content-Location"));
        }
        return str.equals("*") ? uri : uri.buildUpon().appendEncodedPath(str).build();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:54:0x00df  */
    /* JADX WARN: switch over string: strings are not added: [[audio/ac3, audio/g711-alaw, audio/g711-mlaw]] */
    /* JADX INFO: renamed from: b */
    static RtpPayloadFormat m72034b(MediaDescription mediaDescription) {
        int iM72036d;
        Format.Builder builder = new Format.Builder();
        int i3 = mediaDescription.f78237e;
        if (i3 > 0) {
            builder.m67610I(i3);
        }
        MediaDescription.RtpMapAttribute rtpMapAttribute = mediaDescription.f78242j;
        int i4 = rtpMapAttribute.f78252a;
        String str = rtpMapAttribute.f78253b;
        String strM71867a = RtpPayloadFormat.m71867a(str);
        builder.m67634g0(strM71867a);
        int i5 = mediaDescription.f78242j.f78254c;
        if ("audio".equals(mediaDescription.f78233a)) {
            iM72036d = m72036d(mediaDescription.f78242j.f78255d, strM71867a);
            builder.m67635h0(i5).m67611J(iM72036d);
        } else {
            iM72036d = -1;
        }
        ImmutableMap immutableMapM71803a = mediaDescription.m71803a();
        switch (strM71867a) {
            case "audio/mp4a-latm":
                Assertions.m73582a(iM72036d != -1);
                Assertions.m73583b(!immutableMapM71803a.isEmpty(), "missing attribute fmtp");
                if (str.equals("MP4A-LATM")) {
                    Assertions.m73583b(immutableMapM71803a.containsKey("cpresent") && ((String) immutableMapM71803a.get("cpresent")).equals("0"), "Only supports cpresent=0 in AAC audio.");
                    String str2 = (String) immutableMapM71803a.get("config");
                    Assertions.m73587f(str2, "AAC audio stream must include config fmtp parameter");
                    Assertions.m73583b(str2.length() % 2 == 0, "Malformat MPEG4 config: " + str2);
                    AacUtil.Config configM72037e = m72037e(str2);
                    builder.m67635h0(configM72037e.f74579a).m67611J(configM72037e.f74580b).m67612K(configM72037e.f74581c);
                }
                m72038f(builder, immutableMapM71803a, str, iM72036d, i5);
                break;
            case "audio/3gpp":
            case "audio/amr-wb":
                Assertions.m73583b(iM72036d == 1, "Multi channel AMR is not currently supported.");
                Assertions.m73583b(!immutableMapM71803a.isEmpty(), "fmtp parameters must include octet-align.");
                Assertions.m73583b(immutableMapM71803a.containsKey("octet-align"), "Only octet aligned mode is currently supported.");
                Assertions.m73583b(!immutableMapM71803a.containsKey("interleaving"), "Interleaving mode is not currently supported.");
                break;
            case "audio/opus":
                Assertions.m73582a(iM72036d != -1);
                Assertions.m73583b(i5 == 48000, "Invalid OPUS clock rate.");
                break;
            case "video/mp4v-es":
                Assertions.m73582a(!immutableMapM71803a.isEmpty());
                m72041i(builder, immutableMapM71803a);
                break;
            case "video/3gpp":
                builder.m67641n0(352).m67620S(288);
                break;
            case "video/avc":
                Assertions.m73583b(!immutableMapM71803a.isEmpty(), "missing attribute fmtp");
                m72039g(builder, immutableMapM71803a);
                break;
            case "video/hevc":
                Assertions.m73583b(!immutableMapM71803a.isEmpty(), "missing attribute fmtp");
                m72040h(builder, immutableMapM71803a);
                break;
            case "video/x-vnd.on2.vp8":
                builder.m67641n0(320).m67620S(PsExtractor.VIDEO_STREAM_MASK);
                break;
            case "video/x-vnd.on2.vp9":
                builder.m67641n0(320).m67620S(PsExtractor.VIDEO_STREAM_MASK);
                break;
            case "audio/raw":
                builder.m67628a0(RtpPayloadFormat.m71868b(str));
                break;
        }
        Assertions.m73582a(i5 > 0);
        return new RtpPayloadFormat(builder.m67608G(), i4, i5, immutableMapM71803a, str);
    }

    /* JADX INFO: renamed from: c */
    private static byte[] m72035c(String str) {
        byte[] bArrDecode = Base64.decode(str, 0);
        int length = bArrDecode.length;
        byte[] bArr = NalUnitUtil.f80517a;
        byte[] bArr2 = new byte[length + bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        System.arraycopy(bArrDecode, 0, bArr2, bArr.length, bArrDecode.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: d */
    private static int m72036d(int i3, String str) {
        if (i3 != -1) {
            return i3;
        }
        return str.equals(MimeTypes.AUDIO_AC3) ? 6 : 1;
    }

    /* JADX INFO: renamed from: e */
    private static AacUtil.Config m72037e(String str) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(Util.m73975J(str));
        Assertions.m73583b(parsableBitArray.m73817h(1) == 0, "Only supports audio mux version 0.");
        Assertions.m73583b(parsableBitArray.m73817h(1) == 1, "Only supports allStreamsSameTimeFraming.");
        parsableBitArray.m73827r(6);
        Assertions.m73583b(parsableBitArray.m73817h(4) == 0, "Only supports one program.");
        Assertions.m73583b(parsableBitArray.m73817h(3) == 0, "Only supports one numLayer.");
        try {
            return AacUtil.m68646e(parsableBitArray, false);
        } catch (ParserException e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m72038f(Format.Builder builder, ImmutableMap immutableMap, String str, int i3, int i4) {
        String str2 = (String) immutableMap.get("profile-level-id");
        if (str2 == null && str.equals("MP4A-LATM")) {
            str2 = "30";
        }
        Assertions.m73583b((str2 == null || str2.isEmpty()) ? false : true, "missing profile-level-id param");
        builder.m67612K("mp4a.40." + str2);
        builder.m67623V(ImmutableList.m80194A(AacUtil.m68642a(i4, i3)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    private static void m72039g(Format.Builder builder, ImmutableMap immutableMap) {
        Assertions.m73583b(immutableMap.containsKey("sprop-parameter-sets"), "missing sprop parameter");
        String[] strArrM73998U0 = Util.m73998U0((String) Assertions.m73586e((String) immutableMap.get("sprop-parameter-sets")), StringUtils.COMMA);
        Assertions.m73583b(strArrM73998U0.length == 2, "empty sprop value");
        ImmutableList immutableListM80195B = ImmutableList.m80195B(m72035c(strArrM73998U0[0]), m72035c(strArrM73998U0[1]));
        builder.m67623V(immutableListM80195B);
        byte[] bArr = (byte[]) immutableListM80195B.get(0);
        NalUnitUtil.SpsData spsDataM73796l = NalUnitUtil.m73796l(bArr, NalUnitUtil.f80517a.length, bArr.length);
        builder.m67630c0(spsDataM73796l.f80547h);
        builder.m67620S(spsDataM73796l.f80546g);
        builder.m67641n0(spsDataM73796l.f80545f);
        String str = (String) immutableMap.get("profile-level-id");
        if (str == null) {
            builder.m67612K(CodecSpecificDataUtil.m73613a(spsDataM73796l.f80540a, spsDataM73796l.f80541b, spsDataM73796l.f80542c));
            return;
        }
        builder.m67612K("avc1." + str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    private static void m72040h(Format.Builder builder, ImmutableMap immutableMap) {
        if (immutableMap.containsKey("sprop-max-don-diff")) {
            int i3 = Integer.parseInt((String) Assertions.m73586e((String) immutableMap.get("sprop-max-don-diff")));
            Assertions.m73583b(i3 == 0, "non-zero sprop-max-don-diff " + i3 + " is not supported");
        }
        Assertions.m73583b(immutableMap.containsKey("sprop-vps"), "missing sprop-vps parameter");
        String str = (String) Assertions.m73586e((String) immutableMap.get("sprop-vps"));
        Assertions.m73583b(immutableMap.containsKey("sprop-sps"), "missing sprop-sps parameter");
        String str2 = (String) Assertions.m73586e((String) immutableMap.get("sprop-sps"));
        Assertions.m73583b(immutableMap.containsKey("sprop-pps"), "missing sprop-pps parameter");
        ImmutableList immutableListM80196C = ImmutableList.m80196C(m72035c(str), m72035c(str2), m72035c((String) Assertions.m73586e((String) immutableMap.get("sprop-pps"))));
        builder.m67623V(immutableListM80196C);
        byte[] bArr = (byte[]) immutableListM80196C.get(1);
        NalUnitUtil.H265SpsData h265SpsDataM73792h = NalUnitUtil.m73792h(bArr, NalUnitUtil.f80517a.length, bArr.length);
        builder.m67630c0(h265SpsDataM73792h.f80533m);
        builder.m67620S(h265SpsDataM73792h.f80532l).m67641n0(h265SpsDataM73792h.f80531k);
        builder.m67612K(CodecSpecificDataUtil.m73615c(h265SpsDataM73792h.f80521a, h265SpsDataM73792h.f80522b, h265SpsDataM73792h.f80523c, h265SpsDataM73792h.f80524d, h265SpsDataM73792h.f80528h, h265SpsDataM73792h.f80529i));
    }

    /* JADX INFO: renamed from: i */
    private static void m72041i(Format.Builder builder, ImmutableMap immutableMap) {
        String str = (String) immutableMap.get("config");
        if (str != null) {
            byte[] bArrM73975J = Util.m73975J(str);
            builder.m67623V(ImmutableList.m80194A(bArrM73975J));
            Pair pairM73618f = CodecSpecificDataUtil.m73618f(bArrM73975J);
            builder.m67641n0(((Integer) pairM73618f.first).intValue()).m67620S(((Integer) pairM73618f.second).intValue());
        } else {
            builder.m67641n0(352).m67620S(288);
        }
        String str2 = (String) immutableMap.get("profile-level-id");
        StringBuilder sb = new StringBuilder();
        sb.append("mp4v.");
        if (str2 == null) {
            str2 = "1";
        }
        sb.append(str2);
        builder.m67612K(sb.toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RtspMediaTrack.class != obj.getClass()) {
            return false;
        }
        RtspMediaTrack rtspMediaTrack = (RtspMediaTrack) obj;
        return this.f78408a.equals(rtspMediaTrack.f78408a) && this.f78409b.equals(rtspMediaTrack.f78409b);
    }

    public int hashCode() {
        return ((217 + this.f78408a.hashCode()) * 31) + this.f78409b.hashCode();
    }
}
