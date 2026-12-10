package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes.dex */
public final class MpegAudioHeader {
    public static final int MAX_FRAME_SIZE_BYTES = 4096;
    public int bitrate;
    public int channels;
    public int frameSize;
    public String mimeType;
    public int sampleRate;
    public int samplesPerFrame;
    public int version;
    private static final String[] MIME_TYPE_BY_LAYER = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};
    private static final int[] SAMPLING_RATE_V1 = {44100, 48000, 32000};
    private static final int[] BITRATE_V1_L1 = {32, 64, 96, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 288, 320, 352, 384, TTAdConstant.PACKAGE_NAME_CODE, 448};
    private static final int[] BITRATE_V2_L1 = {32, 48, 56, 64, 80, 96, InterfaceC13347c3.d.b.f99519j, 128, 144, 160, 176, PsExtractor.AUDIO_STREAM, 224, 256};
    private static final int[] BITRATE_V1_L2 = {32, 48, 56, 64, 80, 96, InterfaceC13347c3.d.b.f99519j, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 320, 384};
    private static final int[] BITRATE_V1_L3 = {32, 40, 48, 56, 64, 80, 96, InterfaceC13347c3.d.b.f99519j, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 320};
    private static final int[] BITRATE_V2 = {8, 16, 24, 32, 40, 48, 56, 64, 80, 96, InterfaceC13347c3.d.b.f99519j, 128, 144, 160};

    public static int getFrameSize(int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if ((i3 & (-2097152)) != -2097152 || (i4 = (i3 >>> 19) & 3) == 1 || (i5 = (i3 >>> 17) & 3) == 0 || (i6 = (i3 >>> 12) & 15) == 0 || i6 == 15 || (i7 = (i3 >>> 10) & 3) == 3) {
            return -1;
        }
        int i9 = SAMPLING_RATE_V1[i7];
        if (i4 == 2) {
            i9 /= 2;
        } else if (i4 == 0) {
            i9 /= 4;
        }
        int i10 = (i3 >>> 9) & 1;
        if (i5 == 3) {
            return ((((i4 == 3 ? BITRATE_V1_L1[i6 - 1] : BITRATE_V2_L1[i6 - 1]) * SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES) / i9) + i10) * 4;
        }
        if (i4 == 3) {
            i8 = i5 == 2 ? BITRATE_V1_L2[i6 - 1] : BITRATE_V1_L3[i6 - 1];
        } else {
            i8 = BITRATE_V2[i6 - 1];
        }
        if (i4 == 3) {
            return ((i8 * 144000) / i9) + i10;
        }
        return (((i5 == 1 ? DefaultOggSeeker.MATCH_RANGE : 144000) * i8) / i9) + i10;
    }

    public static boolean populateHeader(int i3, MpegAudioHeader mpegAudioHeader) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        if ((i3 & (-2097152)) != -2097152 || (i4 = (i3 >>> 19) & 3) == 1 || (i5 = (i3 >>> 17) & 3) == 0 || (i6 = (i3 >>> 12) & 15) == 0 || i6 == 15 || (i7 = (i3 >>> 10) & 3) == 3) {
            return false;
        }
        int i11 = SAMPLING_RATE_V1[i7];
        if (i4 == 2) {
            i11 /= 2;
        } else if (i4 == 0) {
            i11 /= 4;
        }
        int i12 = i11;
        int i13 = (i3 >>> 9) & 1;
        if (i5 == 3) {
            i8 = i4 == 3 ? BITRATE_V1_L1[i6 - 1] : BITRATE_V2_L1[i6 - 1];
            i10 = (((i8 * SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES) / i12) + i13) * 4;
            i9 = 384;
        } else {
            int i14 = 1152;
            if (i4 == 3) {
                i8 = i5 == 2 ? BITRATE_V1_L2[i6 - 1] : BITRATE_V1_L3[i6 - 1];
            } else {
                i8 = BITRATE_V2[i6 - 1];
                i14 = i5 == 1 ? 576 : 1152;
                int i15 = i5 == 1 ? DefaultOggSeeker.MATCH_RANGE : 144000;
                i9 = i14;
                i10 = ((i15 * i8) / i12) + i13;
            }
            i9 = i14;
            i10 = ((i15 * i8) / i12) + i13;
        }
        mpegAudioHeader.setValues(i4, MIME_TYPE_BY_LAYER[3 - i5], i10, i12, ((i3 >> 6) & 3) == 3 ? 1 : 2, i8 * 1000, i9);
        return true;
    }

    private void setValues(int i3, String str, int i4, int i5, int i6, int i7, int i8) {
        this.version = i3;
        this.mimeType = str;
        this.frameSize = i4;
        this.sampleRate = i5;
        this.channels = i6;
        this.bitrate = i7;
        this.samplesPerFrame = i8;
    }
}
