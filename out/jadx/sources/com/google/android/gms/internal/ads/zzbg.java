package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbg {
    public static final /* synthetic */ int zza = 0;
    private static final ArrayList zzb = new ArrayList();
    private static final Pattern zzc = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int zza(String str, @Nullable String str2) {
        byte b3;
        zzbf zzbfVarZzc;
        switch (str.hashCode()) {
            case -2123537834:
                if (!str.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case -1365340241:
                if (!str.equals(MimeTypes.AUDIO_DTS_EXPRESS)) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case -1095064472:
                if (!str.equals(MimeTypes.AUDIO_DTS)) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -53558318:
                if (!str.equals(MimeTypes.AUDIO_AAC)) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 187078296:
                if (!str.equals(MimeTypes.AUDIO_AC3)) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 187078297:
                if (!str.equals("audio/ac4")) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 550520934:
                if (!str.equals("audio/vnd.dts.uhd;profile=p2")) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case 1504578661:
                if (!str.equals(MimeTypes.AUDIO_E_AC3)) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 1504831518:
                if (!str.equals(MimeTypes.AUDIO_MPEG)) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case 1504891608:
                if (!str.equals(MimeTypes.AUDIO_OPUS)) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1505942594:
                if (!str.equals(MimeTypes.AUDIO_DTS_HD)) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 1556697186:
                if (!str.equals(MimeTypes.AUDIO_TRUEHD)) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return 9;
            case 1:
                if (str2 == null || (zzbfVarZzc = zzc(str2)) == null) {
                    return 0;
                }
                return zzbfVarZzc.zza();
            case 2:
                return 5;
            case 3:
                return 6;
            case 4:
                return 18;
            case 5:
                return 17;
            case 6:
                return 7;
            case 7:
            case 8:
                return 8;
            case 9:
                return 30;
            case 10:
                return 14;
            case 11:
                return 20;
            default:
                return 0;
        }
    }

    public static int zzb(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (zzg(str)) {
            return 1;
        }
        if (zzi(str)) {
            return 2;
        }
        if ("text".equals(zzj(str)) || "application/x-media3-cues".equals(str) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_RAWCC.equals(str) || MimeTypes.APPLICATION_VOBSUB.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str)) {
            return 3;
        }
        if (zzh(str)) {
            return 4;
        }
        if (MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str)) {
            return 5;
        }
        if (MimeTypes.APPLICATION_CAMERA_MOTION.equals(str)) {
            return 6;
        }
        int size = zzb.size();
        for (int i3 = 0; i3 < size; i3++) {
            String str2 = ((zzbe) zzb.get(i3)).zza;
            if (str.equals(null)) {
                return 0;
            }
        }
        return -1;
    }

    @Nullable
    @VisibleForTesting
    static zzbf zzc(String str) {
        Matcher matcher = zzc.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        String strGroup2 = matcher.group(2);
        try {
            return new zzbf(Integer.parseInt(strGroup, 16), strGroup2 != null ? Integer.parseInt(strGroup2) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @Nullable
    public static String zzd(int i3) {
        if (i3 == 32) {
            return MimeTypes.VIDEO_MP4V;
        }
        if (i3 == 33) {
            return "video/avc";
        }
        if (i3 == 35) {
            return "video/hevc";
        }
        if (i3 == 64) {
            return MimeTypes.AUDIO_AAC;
        }
        if (i3 == 163) {
            return MimeTypes.VIDEO_VC1;
        }
        if (i3 == 177) {
            return MimeTypes.VIDEO_VP9;
        }
        if (i3 == 221) {
            return MimeTypes.AUDIO_VORBIS;
        }
        if (i3 == 165) {
            return MimeTypes.AUDIO_AC3;
        }
        if (i3 == 166) {
            return MimeTypes.AUDIO_E_AC3;
        }
        switch (i3) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return MimeTypes.VIDEO_MPEG2;
            case 102:
            case InterfaceC13347c3.d.b.f99513d /* 103 */:
            case 104:
                return MimeTypes.AUDIO_AAC;
            case 105:
            case 107:
                return MimeTypes.AUDIO_MPEG;
            case 106:
                return MimeTypes.VIDEO_MPEG;
            case 108:
                return "image/jpeg";
            default:
                switch (i3) {
                    case 169:
                    case 172:
                        return MimeTypes.AUDIO_DTS;
                    case 170:
                    case 171:
                        return MimeTypes.AUDIO_DTS_HD;
                    case 173:
                        return MimeTypes.AUDIO_OPUS;
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    public static String zze(String str) {
        byte b3;
        if (str == null) {
            return null;
        }
        String strZza = zzfwa.zza(str);
        switch (strZza) {
            case "audio/x-flac":
                b3 = 0;
                break;
            case "application/x-mpegurl":
                b3 = 3;
                break;
            case "audio/x-wav":
                b3 = 2;
                break;
            case "audio/mpeg-l1":
                b3 = 4;
                break;
            case "audio/mpeg-l2":
                b3 = 5;
                break;
            case "audio/mp3":
                b3 = 1;
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0) {
            return MimeTypes.AUDIO_FLAC;
        }
        if (b3 == 1) {
            return MimeTypes.AUDIO_MPEG;
        }
        if (b3 == 2) {
            return "audio/wav";
        }
        if (b3 == 3) {
            return MimeTypes.APPLICATION_M3U8;
        }
        if (b3 != 4) {
            return b3 != 5 ? strZza : MimeTypes.AUDIO_MPEG_L2;
        }
        return MimeTypes.AUDIO_MPEG_L1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x0080  */
    public static boolean zzf(@Nullable String str, @Nullable String str2) {
        zzbf zzbfVarZzc;
        int iZza;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/mpeg":
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "audio/raw":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
            case "audio/flac":
            case "audio/ac3":
            case "audio/eac3":
            case "audio/eac3-joc":
                return true;
            case "audio/mp4a-latm":
                return (str2 == null || (zzbfVarZzc = zzc(str2)) == null || (iZza = zzbfVarZzc.zza()) == 0 || iZza == 16) ? false : true;
            default:
                return false;
        }
    }

    public static boolean zzg(@Nullable String str) {
        return "audio".equals(zzj(str));
    }

    public static boolean zzh(@Nullable String str) {
        return "image".equals(zzj(str)) || "application/x-image-uri".equals(str);
    }

    public static boolean zzi(@Nullable String str) {
        return "video".equals(zzj(str));
    }

    @Nullable
    private static String zzj(@Nullable String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }
}
