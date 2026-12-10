package com.google.android.gms.internal.ads;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Objects;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
public final class zzsq {
    public final String zza;
    public final String zzb;
    public final String zzc;

    @Nullable
    public final MediaCodecInfo.CodecCapabilities zzd;
    public final boolean zze;
    public final boolean zzf;
    public final boolean zzg;
    public final boolean zzh;
    private final boolean zzi;

    @VisibleForTesting
    zzsq(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        str.getClass();
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = codecCapabilities;
        this.zzg = z2;
        this.zze = z5;
        this.zzf = z7;
        this.zzh = z8;
        this.zzi = zzbg.zzi(str2);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    public static zzsq zzc(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        boolean z7;
        if (codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback")) {
            if (zzen.zza <= 22) {
                String str4 = zzen.zzd;
                z7 = (("ODROID-XU3".equals(str4) || "Nexus 10".equals(str4)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) ? false : true;
            }
        }
        return new zzsq(str, str2, str3, codecCapabilities, z2, z3, z4, z7, codecCapabilities != null && codecCapabilities.isFeatureSupported("tunneled-playback"), z6 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback")), zzen.zza >= 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface"));
    }

    private static Point zzi(MediaCodecInfo.VideoCapabilities videoCapabilities, int i3, int i4) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int i5 = zzen.zza;
        return new Point((((i3 + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i4 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    private final void zzj(String str) {
        zzdt.zzb(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "NoSupport [" + str + "] [" + this.zza + ", " + this.zzb + "] [" + zzen.zze + C14170v8.i.f104248e);
    }

    private static boolean zzk(MediaCodecInfo.VideoCapabilities videoCapabilities, int i3, int i4, double d3) {
        Point pointZzi = zzi(videoCapabilities, i3, i4);
        int i5 = pointZzi.x;
        int i6 = pointZzi.y;
        return (d3 == -1.0d || d3 < 1.0d) ? videoCapabilities.isSizeSupported(i5, i6) : videoCapabilities.areSizeAndRateSupported(i5, i6, Math.floor(d3));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00df  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x010e  */
    private final boolean zzl(zzad zzadVar, boolean z2) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrZzh;
        int i3;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        int iIntValue;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int i4 = zztl.zza;
        Pair pairZza = zzdd.zza(zzadVar);
        String str = zzadVar.zzo;
        if (str != null && str.equals("video/mv-hevc") && this.zzc.equals("video/hevc")) {
            String strZzg = zzfp.zzg(zzadVar.zzr);
            if (strZzg == null) {
                pairZza = null;
            } else {
                String strTrim = strZzg.trim();
                int i5 = zzen.zza;
                pairZza = zzdd.zzb(strZzg, strTrim.split("\\.", -1), zzadVar.zzB);
            }
        }
        if (pairZza != null) {
            int iIntValue2 = ((Integer) pairZza.first).intValue();
            int iIntValue3 = ((Integer) pairZza.second).intValue();
            int i6 = 8;
            if ("video/dolby-vision".equals(zzadVar.zzo)) {
                if ("video/avc".equals(this.zzb)) {
                    iIntValue3 = 0;
                    iIntValue2 = 8;
                } else if ("video/hevc".equals(this.zzb)) {
                    iIntValue3 = 0;
                    iIntValue2 = 2;
                }
            }
            if (this.zzi) {
                codecProfileLevelArrZzh = zzh();
                if (zzen.zza <= 23 && MimeTypes.VIDEO_VP9.equals(this.zzb) && codecProfileLevelArrZzh.length == 0) {
                    codecCapabilities = this.zzd;
                    if (codecCapabilities != null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
                    }
                    if (iIntValue >= 180000000) {
                        i6 = 1024;
                    } else if (iIntValue >= 120000000) {
                        i6 = 512;
                    } else if (iIntValue >= 60000000) {
                        i6 = 256;
                    } else if (iIntValue >= 30000000) {
                        i6 = 128;
                    } else if (iIntValue >= 18000000) {
                        i6 = 64;
                    } else if (iIntValue >= 12000000) {
                        i6 = 32;
                    } else if (iIntValue >= 7200000) {
                        i6 = 16;
                    } else if (iIntValue < 3600000) {
                        if (iIntValue >= 1800000) {
                            i6 = 4;
                        } else if (iIntValue >= 800000) {
                            i6 = 2;
                        } else {
                            i6 = 1;
                        }
                    }
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
                    codecProfileLevel.profile = 1;
                    codecProfileLevel.level = i6;
                    codecProfileLevelArrZzh = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
                }
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : codecProfileLevelArrZzh) {
                    if (codecProfileLevel2.profile != iIntValue2 && (codecProfileLevel2.level >= iIntValue3 || !z2)) {
                        if ("video/hevc".equals(this.zzb) && iIntValue2 == 2) {
                            String str2 = zzen.zzb;
                            if ("sailfish".equals(str2) || "marlin".equals(str2)) {
                            }
                        }
                    }
                }
                zzj("codec.profileLevel, " + zzadVar.zzk + ", " + this.zzc);
                return false;
            }
            if (iIntValue2 == 42) {
                iIntValue2 = 42;
                codecProfileLevelArrZzh = zzh();
                if (zzen.zza <= 23) {
                    codecCapabilities = this.zzd;
                    if (codecCapabilities != null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = 0;
                    }
                    if (iIntValue >= 180000000) {
                        i6 = 1024;
                    } else if (iIntValue >= 120000000) {
                        i6 = 512;
                    } else if (iIntValue >= 60000000) {
                        i6 = 256;
                    } else if (iIntValue >= 30000000) {
                        i6 = 128;
                    } else if (iIntValue >= 18000000) {
                        i6 = 64;
                    } else if (iIntValue >= 12000000) {
                        i6 = 32;
                    } else if (iIntValue >= 7200000) {
                        i6 = 16;
                    } else if (iIntValue < 3600000) {
                        if (iIntValue >= 1800000) {
                            i6 = 4;
                        } else if (iIntValue >= 800000) {
                            i6 = 2;
                        } else {
                            i6 = 1;
                        }
                    }
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel3 = new MediaCodecInfo.CodecProfileLevel();
                    codecProfileLevel3.profile = 1;
                    codecProfileLevel3.level = i6;
                    codecProfileLevelArrZzh = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel3};
                }
                while (i3 < r5) {
                    if (codecProfileLevel2.profile != iIntValue2) {
                    }
                }
                zzj("codec.profileLevel, " + zzadVar.zzk + ", " + this.zzc);
                return false;
            }
        }
        return true;
    }

    private final boolean zzm(zzad zzadVar) {
        return this.zzb.equals(zzadVar.zzo) || this.zzb.equals(zztl.zzb(zzadVar));
    }

    public final String toString() {
        return this.zza;
    }

    @Nullable
    public final Point zza(int i3, int i4) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return zzi(videoCapabilities, i3, i4);
    }

    public final zzhy zzb(zzad zzadVar, zzad zzadVar2) {
        int i3 = true != Objects.equals(zzadVar.zzo, zzadVar2.zzo) ? 8 : 0;
        if (this.zzi) {
            if (zzadVar.zzx != zzadVar2.zzx) {
                i3 |= 1024;
            }
            if (!this.zze && (zzadVar.zzu != zzadVar2.zzu || zzadVar.zzv != zzadVar2.zzv)) {
                i3 |= 512;
            }
            if ((!zzm.zzg(zzadVar.zzB) || !zzm.zzg(zzadVar2.zzB)) && !Objects.equals(zzadVar.zzB, zzadVar2.zzB)) {
                i3 |= C13781a.f101803n;
            }
            String str = this.zza;
            if (zzen.zzd.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str) && !zzadVar.zzd(zzadVar2)) {
                i3 |= 2;
            }
            if (i3 == 0) {
                return new zzhy(this.zza, zzadVar, zzadVar2, true != zzadVar.zzd(zzadVar2) ? 2 : 3, 0);
            }
        } else {
            if (zzadVar.zzC != zzadVar2.zzC) {
                i3 |= 4096;
            }
            if (zzadVar.zzD != zzadVar2.zzD) {
                i3 |= Segment.SIZE;
            }
            if (zzadVar.zzE != zzadVar2.zzE) {
                i3 |= Http2.INITIAL_MAX_FRAME_SIZE;
            }
            if (i3 == 0 && MimeTypes.AUDIO_AAC.equals(this.zzb)) {
                int i4 = zztl.zza;
                Pair pairZza = zzdd.zza(zzadVar);
                Pair pairZza2 = zzdd.zza(zzadVar2);
                if (pairZza != null && pairZza2 != null) {
                    int iIntValue = ((Integer) pairZza.first).intValue();
                    int iIntValue2 = ((Integer) pairZza2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new zzhy(this.zza, zzadVar, zzadVar2, 3, 0);
                    }
                }
            }
            if (!zzadVar.zzd(zzadVar2)) {
                i3 |= 32;
            }
            if (MimeTypes.AUDIO_OPUS.equals(this.zzb)) {
                i3 |= 2;
            }
            if (i3 == 0) {
                return new zzhy(this.zza, zzadVar, zzadVar2, 1, 0);
            }
        }
        return new zzhy(this.zza, zzadVar, zzadVar2, 0, i3);
    }

    public final boolean zzd(zzad zzadVar) {
        return zzm(zzadVar) && zzl(zzadVar, false);
    }

    public final boolean zze(zzad zzadVar) throws zztf {
        int i3;
        int i4;
        if (!zzm(zzadVar) || !zzl(zzadVar, true)) {
            return false;
        }
        if (this.zzi) {
            int i5 = zzadVar.zzu;
            if (i5 <= 0 || (i4 = zzadVar.zzv) <= 0) {
                return true;
            }
            return zzg(i5, i4, zzadVar.zzw);
        }
        int i6 = zzadVar.zzD;
        if (i6 != -1) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
            if (codecCapabilities == null) {
                zzj("sampleRate.caps");
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                zzj("sampleRate.aCaps");
                return false;
            }
            if (!audioCapabilities.isSampleRateSupported(i6)) {
                zzj("sampleRate.support, " + i6);
                return false;
            }
        }
        int i7 = zzadVar.zzC;
        if (i7 == -1) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.zzd;
        if (codecCapabilities2 == null) {
            zzj("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities2.getAudioCapabilities();
        if (audioCapabilities2 == null) {
            zzj("channelCount.aCaps");
            return false;
        }
        String str = this.zza;
        String str2 = this.zzb;
        int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
        if (maxInputChannelCount <= 1 && ((zzen.zza < 26 || maxInputChannelCount <= 0) && !MimeTypes.AUDIO_MPEG.equals(str2) && !MimeTypes.AUDIO_AMR_NB.equals(str2) && !MimeTypes.AUDIO_AMR_WB.equals(str2) && !MimeTypes.AUDIO_AAC.equals(str2) && !MimeTypes.AUDIO_VORBIS.equals(str2) && !MimeTypes.AUDIO_OPUS.equals(str2) && !MimeTypes.AUDIO_RAW.equals(str2) && !MimeTypes.AUDIO_FLAC.equals(str2) && !MimeTypes.AUDIO_ALAW.equals(str2) && !MimeTypes.AUDIO_MLAW.equals(str2) && !MimeTypes.AUDIO_MSGSM.equals(str2))) {
            if (MimeTypes.AUDIO_AC3.equals(str2)) {
                i3 = 6;
            } else {
                i3 = MimeTypes.AUDIO_E_AC3.equals(str2) ? 16 : 30;
            }
            zzdt.zzf(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedMaxChannelAdjustment: " + str + ", [" + maxInputChannelCount + " to " + i3 + C14170v8.i.f104248e);
            maxInputChannelCount = i3;
        }
        if (maxInputChannelCount >= i7) {
            return true;
        }
        zzj("channelCount.support, " + i7);
        return false;
    }

    public final boolean zzf(zzad zzadVar) {
        if (this.zzi) {
            return this.zze;
        }
        int i3 = zztl.zza;
        Pair pairZza = zzdd.zza(zzadVar);
        return pairZza != null && ((Integer) pairZza.first).intValue() == 42;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    public final boolean zzg(int i3, int i4, double d3) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null) {
            zzj("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            zzj("sizeAndRate.vCaps");
            return false;
        }
        if (zzen.zza >= 29) {
            int iZza = zzss.zza(videoCapabilities, i3, i4, d3);
            if (iZza != 2) {
                if (iZza == 1) {
                    zzj("sizeAndRate.cover, " + i3 + "x" + i4 + "@" + d3);
                    return false;
                }
                if (!zzk(videoCapabilities, i3, i4, d3)) {
                    if (i3 < i4) {
                    }
                    zzj("sizeAndRate.support, " + i3 + "x" + i4 + "@" + d3);
                    return false;
                }
            }
        } else if (!zzk(videoCapabilities, i3, i4, d3)) {
            if (i3 < i4 || (("OMX.MTK.VIDEO.DECODER.HEVC".equals(this.zza) && "mcv5a".equals(zzen.zzb)) || !zzk(videoCapabilities, i4, i3, d3))) {
                zzj("sizeAndRate.support, " + i3 + "x" + i4 + "@" + d3);
                return false;
            }
            zzdt.zzb(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedSupport [" + ("sizeAndRate.rotated, " + i3 + "x" + i4 + "@" + d3) + "] [" + this.zza + ", " + this.zzb + "] [" + zzen.zze + C14170v8.i.f104248e);
        }
        return true;
    }

    public final MediaCodecInfo.CodecProfileLevel[] zzh() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }
}
