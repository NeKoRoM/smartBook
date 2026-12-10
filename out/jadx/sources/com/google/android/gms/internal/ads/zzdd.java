package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"InlinedApi"})
public final class zzdd {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = {0, 0, 0, 1};
    private static final String[] zzc = {"", "A", "B", "C"};
    private static final Pattern zzd = Pattern.compile("^\\D?(\\d+)$");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:128:0x0247  */
    /* JADX WARN: Code duplicated, block: B:15:0x0064  */
    /* JADX WARN: Code duplicated, block: B:57:0x0119  */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v20 int, still in use, count: 1, list:
      (r3v20 int) from 0x006d: IF  (r3v20 int) != (1567 int)  -> B:18:0x006f A[HIDDEN]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
    	at jadx.core.utils.InsnRemover.removeAllMarked(InsnRemover.java:276)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:354)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v20 int, still in use, count: 1, list:
      (r3v20 int) from 0x006d: IF  (r3v20 int) != (1567 int)  -> B:18:0x006f A[HIDDEN]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public static Pair zza(zzad zzadVar) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Integer num;
        Integer numValueOf;
        String str = zzadVar.zzk;
        if (str != null) {
            String[] strArrSplit = str.split("\\.");
            int i8 = 3;
            int i9 = 2;
            int i10 = 1;
            if (!"video/dolby-vision".equals(zzadVar.zzo)) {
                switch (strArrSplit[0]) {
                    case "avc1":
                    case "avc2":
                        String str2 = zzadVar.zzk;
                        int length = strArrSplit.length;
                        if (length < 2) {
                            zzdt.zzf("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: ".concat(String.valueOf(str2)));
                            break;
                        } else {
                            try {
                                if (strArrSplit[1].length() == 6) {
                                    i3 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                                    i4 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                                } else if (length < 3) {
                                    zzdt.zzf("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str2);
                                } else {
                                    i3 = Integer.parseInt(strArrSplit[1]);
                                    i4 = Integer.parseInt(strArrSplit[2]);
                                }
                                if (i3 == 66) {
                                    i9 = 1;
                                } else if (i3 != 77) {
                                    if (i3 == 88) {
                                        i9 = 4;
                                    } else if (i3 == 100) {
                                        i9 = 8;
                                    } else if (i3 == 110) {
                                        i9 = 16;
                                    } else if (i3 != 122) {
                                        i9 = i3 != 244 ? -1 : 64;
                                    } else {
                                        i9 = 32;
                                    }
                                }
                                if (i9 == -1) {
                                    zzdt.zzf("CodecSpecificDataUtil", "Unknown AVC profile: " + i3);
                                } else {
                                    switch (i4) {
                                        case 10:
                                            break;
                                        case 11:
                                            i10 = 4;
                                            break;
                                        case 12:
                                            i10 = 8;
                                            break;
                                        case 13:
                                            i10 = 16;
                                            break;
                                        default:
                                            switch (i4) {
                                                case 20:
                                                    i10 = 32;
                                                    break;
                                                case 21:
                                                    i10 = 64;
                                                    break;
                                                case 22:
                                                    i10 = 128;
                                                    break;
                                                default:
                                                    switch (i4) {
                                                        case 30:
                                                            i10 = 256;
                                                            break;
                                                        case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                                            i10 = 512;
                                                            break;
                                                        case 32:
                                                            i10 = 1024;
                                                            break;
                                                        default:
                                                            switch (i4) {
                                                                case 40:
                                                                    i10 = C13781a.f101803n;
                                                                    break;
                                                                case 41:
                                                                    i10 = 4096;
                                                                    break;
                                                                case 42:
                                                                    i10 = Segment.SIZE;
                                                                    break;
                                                                default:
                                                                    switch (i4) {
                                                                        case 50:
                                                                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                                                                            break;
                                                                        case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                                                            i10 = 32768;
                                                                            break;
                                                                        case IronSourceConstants.SET_USER_ID /* 52 */:
                                                                            i10 = 65536;
                                                                            break;
                                                                        default:
                                                                            i10 = -1;
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    if (i10 != -1) {
                                        return new Pair(Integer.valueOf(i9), Integer.valueOf(i10));
                                    }
                                    zzdt.zzf("CodecSpecificDataUtil", "Unknown AVC level: " + i4);
                                }
                            } catch (NumberFormatException unused) {
                                zzdt.zzf("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: ".concat(String.valueOf(str2)));
                            }
                            break;
                        }
                        break;
                    case "vp09":
                        String str3 = zzadVar.zzk;
                        if (strArrSplit.length < 3) {
                            zzdt.zzf("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: ".concat(String.valueOf(str3)));
                            break;
                        } else {
                            try {
                                int i11 = Integer.parseInt(strArrSplit[1]);
                                int i12 = Integer.parseInt(strArrSplit[2]);
                                if (i11 == 0) {
                                    i5 = 1;
                                } else if (i11 == 1) {
                                    i5 = 2;
                                } else if (i11 != 2) {
                                    i5 = i11 != 3 ? -1 : 8;
                                } else {
                                    i5 = 4;
                                }
                                if (i5 == -1) {
                                    zzdt.zzf("CodecSpecificDataUtil", "Unknown VP9 profile: " + i11);
                                } else {
                                    if (i12 != 10) {
                                        if (i12 == 11) {
                                            i10 = 2;
                                        } else if (i12 == 20) {
                                            i10 = 4;
                                        } else if (i12 == 21) {
                                            i10 = 8;
                                        } else if (i12 == 30) {
                                            i10 = 16;
                                        } else if (i12 == 31) {
                                            i10 = 32;
                                        } else if (i12 == 40) {
                                            i10 = 64;
                                        } else if (i12 == 41) {
                                            i10 = 128;
                                        } else if (i12 == 50) {
                                            i10 = 256;
                                        } else if (i12 != 51) {
                                            switch (i12) {
                                                case C13864o6.f102389f /* 60 */:
                                                    i10 = C13781a.f101803n;
                                                    break;
                                                case 61:
                                                    i10 = 4096;
                                                    break;
                                                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                                    i10 = Segment.SIZE;
                                                    break;
                                                default:
                                                    i10 = -1;
                                                    break;
                                            }
                                        } else {
                                            i10 = 512;
                                        }
                                    }
                                    if (i10 != -1) {
                                        return new Pair(Integer.valueOf(i5), Integer.valueOf(i10));
                                    }
                                    zzdt.zzf("CodecSpecificDataUtil", "Unknown VP9 level: " + i12);
                                }
                            } catch (NumberFormatException unused2) {
                                zzdt.zzf("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: ".concat(String.valueOf(str3)));
                            }
                            break;
                        }
                        break;
                    case "hev1":
                    case "hvc1":
                        return zzb(zzadVar.zzk, strArrSplit, zzadVar.zzB);
                    case "av01":
                        String str4 = zzadVar.zzk;
                        zzm zzmVar = zzadVar.zzB;
                        if (strArrSplit.length < 4) {
                            zzdt.zzf("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: ".concat(String.valueOf(str4)));
                            break;
                        } else {
                            try {
                                int i13 = Integer.parseInt(strArrSplit[1]);
                                int i14 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                                int i15 = Integer.parseInt(strArrSplit[3]);
                                if (i13 != 0) {
                                    zzdt.zzf("CodecSpecificDataUtil", "Unknown AV1 profile: " + i13);
                                } else {
                                    if (i15 == 8) {
                                        i6 = 1;
                                    } else if (i15 != 10) {
                                        zzdt.zzf("CodecSpecificDataUtil", "Unknown AV1 bit depth: " + i15);
                                    } else {
                                        i6 = (zzmVar == null || !(zzmVar.zze != null || (i7 = zzmVar.zzd) == 7 || i7 == 6)) ? 2 : 4096;
                                    }
                                    switch (i14) {
                                        case 0:
                                            break;
                                        case 1:
                                            i10 = 2;
                                            break;
                                        case 2:
                                            i10 = 4;
                                            break;
                                        case 3:
                                            i10 = 8;
                                            break;
                                        case 4:
                                            i10 = 16;
                                            break;
                                        case 5:
                                            i10 = 32;
                                            break;
                                        case 6:
                                            i10 = 64;
                                            break;
                                        case 7:
                                            i10 = 128;
                                            break;
                                        case 8:
                                            i10 = 256;
                                            break;
                                        case 9:
                                            i10 = 512;
                                            break;
                                        case 10:
                                            i10 = 1024;
                                            break;
                                        case 11:
                                            i10 = C13781a.f101803n;
                                            break;
                                        case 12:
                                            i10 = 4096;
                                            break;
                                        case 13:
                                            i10 = Segment.SIZE;
                                            break;
                                        case 14:
                                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                                            break;
                                        case 15:
                                            i10 = 32768;
                                            break;
                                        case 16:
                                            i10 = 65536;
                                            break;
                                        case 17:
                                            i10 = 131072;
                                            break;
                                        case 18:
                                            i10 = 262144;
                                            break;
                                        case 19:
                                            i10 = 524288;
                                            break;
                                        case 20:
                                            i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                                            break;
                                        case 21:
                                            i10 = 2097152;
                                            break;
                                        case 22:
                                            i10 = 4194304;
                                            break;
                                        case 23:
                                            i10 = 8388608;
                                            break;
                                        default:
                                            i10 = -1;
                                            break;
                                    }
                                    if (i10 != -1) {
                                        return new Pair(Integer.valueOf(i6), Integer.valueOf(i10));
                                    }
                                    zzdt.zzf("CodecSpecificDataUtil", "Unknown AV1 level: " + i14);
                                }
                            } catch (NumberFormatException unused3) {
                                zzdt.zzf("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: ".concat(String.valueOf(str4)));
                            }
                            break;
                        }
                        break;
                    case "mp4a":
                        String str5 = zzadVar.zzk;
                        if (strArrSplit.length != 3) {
                            zzdt.zzf("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: ".concat(String.valueOf(str5)));
                            break;
                        } else {
                            try {
                                if (MimeTypes.AUDIO_AAC.equals(zzbg.zzd(Integer.parseInt(strArrSplit[1], 16)))) {
                                    int i16 = Integer.parseInt(strArrSplit[2]);
                                    if (i16 == 17) {
                                        i8 = 17;
                                    } else if (i16 == 20) {
                                        i8 = 20;
                                    } else if (i16 == 23) {
                                        i8 = 23;
                                    } else if (i16 == 29) {
                                        i8 = 29;
                                    } else if (i16 == 39) {
                                        i8 = 39;
                                    } else if (i16 != 42) {
                                        switch (i16) {
                                            case 1:
                                                i8 = 1;
                                                break;
                                            case 2:
                                                i8 = 2;
                                                break;
                                            case 3:
                                                break;
                                            case 4:
                                                i8 = 4;
                                                break;
                                            case 5:
                                                i8 = 5;
                                                break;
                                            case 6:
                                                i8 = 6;
                                                break;
                                            default:
                                                i8 = -1;
                                                break;
                                        }
                                    } else {
                                        i8 = 42;
                                    }
                                    if (i8 != -1) {
                                        return new Pair(Integer.valueOf(i8), 0);
                                    }
                                }
                            } catch (NumberFormatException unused4) {
                                zzdt.zzf("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: ".concat(String.valueOf(str5)));
                            }
                            break;
                        }
                        break;
                }
            } else {
                String str6 = zzadVar.zzk;
                if (strArrSplit.length < 3) {
                    zzdt.zzf("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: ".concat(String.valueOf(str6)));
                } else {
                    Matcher matcher = zzd.matcher(strArrSplit[1]);
                    if (matcher.matches()) {
                        String strGroup = matcher.group(1);
                        if (strGroup != null) {
                            if (strGroup.hashCode() != 1567) {
                                switch (strGroup) {
                                    case "00":
                                        num = 1;
                                        break;
                                    case "01":
                                        num = 2;
                                        break;
                                    case "02":
                                        num = 4;
                                        break;
                                    case "03":
                                        num = 8;
                                        break;
                                    case "04":
                                        num = 16;
                                        break;
                                    case "05":
                                        num = 32;
                                        break;
                                    case "06":
                                        num = 64;
                                        break;
                                    case "07":
                                        num = 128;
                                        break;
                                    case "08":
                                        num = 256;
                                        break;
                                    case "09":
                                        num = 512;
                                        break;
                                    default:
                                        num = null;
                                        break;
                                }
                            } else if (strGroup.equals("10")) {
                                num = 1024;
                            } else {
                                num = null;
                            }
                        } else {
                            num = null;
                        }
                        if (num == null) {
                            zzdt.zzf("CodecSpecificDataUtil", "Unknown Dolby Vision profile string: ".concat(String.valueOf(strGroup)));
                        } else {
                            String str7 = strArrSplit[2];
                            if (str7 != null) {
                                str7.hashCode();
                                switch (str7) {
                                    case "01":
                                        numValueOf = 1;
                                        break;
                                    case "02":
                                        numValueOf = 2;
                                        break;
                                    case "03":
                                        numValueOf = 4;
                                        break;
                                    case "04":
                                        numValueOf = 8;
                                        break;
                                    case "05":
                                        numValueOf = 16;
                                        break;
                                    case "06":
                                        numValueOf = 32;
                                        break;
                                    case "07":
                                        numValueOf = 64;
                                        break;
                                    case "08":
                                        numValueOf = 128;
                                        break;
                                    case "09":
                                        numValueOf = 256;
                                        break;
                                    default:
                                        switch (str7) {
                                            case 1567:
                                                if (!str7.equals("10")) {
                                                    numValueOf = null;
                                                } else {
                                                    numValueOf = 512;
                                                }
                                                break;
                                            case 1568:
                                                if (!str7.equals("11")) {
                                                    numValueOf = null;
                                                } else {
                                                    numValueOf = 1024;
                                                }
                                                break;
                                            case 1569:
                                                if (!str7.equals("12")) {
                                                    numValueOf = null;
                                                } else {
                                                    numValueOf = Integer.valueOf(C13781a.f101803n);
                                                }
                                                break;
                                            case 1570:
                                                if (!str7.equals("13")) {
                                                    numValueOf = null;
                                                } else {
                                                    numValueOf = 4096;
                                                }
                                                break;
                                            default:
                                                numValueOf = null;
                                                break;
                                        }
                                }
                            } else {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                return new Pair(num, numValueOf);
                            }
                            zzdt.zzf("CodecSpecificDataUtil", "Unknown Dolby Vision level string: ".concat(String.valueOf(str7)));
                        }
                    } else {
                        zzdt.zzf("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: ".concat(String.valueOf(str6)));
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:107:0x0198  */
    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public static Pair zzb(String str, String[] strArr, @Nullable zzm zzmVar) {
        int i3;
        Integer numValueOf;
        if (strArr.length < 4) {
            zzdt.zzf("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        Matcher matcher = zzd.matcher(strArr[1]);
        if (!matcher.matches()) {
            zzdt.zzf("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        String strGroup = matcher.group(1);
        byte b3 = 6;
        if ("1".equals(strGroup)) {
            i3 = 1;
        } else if ("2".equals(strGroup)) {
            i3 = (zzmVar == null || zzmVar.zzd != 6) ? 2 : 4096;
        } else {
            if (!"6".equals(strGroup)) {
                zzdt.zzf("CodecSpecificDataUtil", "Unknown HEVC profile string: ".concat(String.valueOf(strGroup)));
                return null;
            }
            i3 = 6;
        }
        String str2 = strArr[3];
        if (str2 != null) {
            switch (str2.hashCode()) {
                case 70821:
                    if (!str2.equals("H30")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52480CR;
                    }
                    break;
                case 70914:
                    if (!str2.equals("H60")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52490SO;
                    }
                    break;
                case 70917:
                    if (!str2.equals("H63")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52489SI;
                    }
                    break;
                case 71007:
                    if (!str2.equals("H90")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.DLE;
                    }
                    break;
                case 71010:
                    if (!str2.equals("H93")) {
                        b3 = -1;
                    } else {
                        b3 = 17;
                    }
                    break;
                case 74665:
                    if (!str2.equals("L30")) {
                        b3 = -1;
                    } else {
                        b3 = 0;
                    }
                    break;
                case 74758:
                    if (!str2.equals("L60")) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                case 74761:
                    if (!str2.equals("L63")) {
                        b3 = -1;
                    } else {
                        b3 = 2;
                    }
                    break;
                case 74851:
                    if (!str2.equals("L90")) {
                        b3 = -1;
                    } else {
                        b3 = 3;
                    }
                    break;
                case 74854:
                    if (!str2.equals("L93")) {
                        b3 = -1;
                    } else {
                        b3 = 4;
                    }
                    break;
                case 2193639:
                    if (!str2.equals("H120")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.DC2;
                    }
                    break;
                case 2193642:
                    if (!str2.equals("H123")) {
                        b3 = -1;
                    } else {
                        b3 = 19;
                    }
                    break;
                case 2193732:
                    if (!str2.equals("H150")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.DC4;
                    }
                    break;
                case 2193735:
                    if (!str2.equals("H153")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.NAK;
                    }
                    break;
                case 2193738:
                    if (!str2.equals("H156")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.SYN;
                    }
                    break;
                case 2193825:
                    if (!str2.equals("H180")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.ETB;
                    }
                    break;
                case 2193828:
                    if (!str2.equals("H183")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.CAN;
                    }
                    break;
                case 2193831:
                    if (!str2.equals("H186")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52481EM;
                    }
                    break;
                case 2312803:
                    if (!str2.equals("L120")) {
                        b3 = -1;
                    } else {
                        b3 = 5;
                    }
                    break;
                case 2312806:
                    if (!str2.equals("L123")) {
                        b3 = -1;
                    }
                    break;
                case 2312896:
                    if (!str2.equals("L150")) {
                        b3 = -1;
                    } else {
                        b3 = 7;
                    }
                    break;
                case 2312899:
                    if (!str2.equals("L153")) {
                        b3 = -1;
                    } else {
                        b3 = 8;
                    }
                    break;
                case 2312902:
                    if (!str2.equals("L156")) {
                        b3 = -1;
                    } else {
                        b3 = 9;
                    }
                    break;
                case 2312989:
                    if (!str2.equals("L180")) {
                        b3 = -1;
                    } else {
                        b3 = 10;
                    }
                    break;
                case 2312992:
                    if (!str2.equals("L183")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52493VT;
                    }
                    break;
                case 2312995:
                    if (!str2.equals("L186")) {
                        b3 = -1;
                    } else {
                        b3 = Ascii.f52482FF;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            switch (b3) {
                case 0:
                    numValueOf = 1;
                    break;
                case 1:
                    numValueOf = 4;
                    break;
                case 2:
                    numValueOf = 16;
                    break;
                case 3:
                    numValueOf = 64;
                    break;
                case 4:
                    numValueOf = 256;
                    break;
                case 5:
                    numValueOf = 1024;
                    break;
                case 6:
                    numValueOf = 4096;
                    break;
                case 7:
                    numValueOf = Integer.valueOf(Http2.INITIAL_MAX_FRAME_SIZE);
                    break;
                case 8:
                    numValueOf = 65536;
                    break;
                case 9:
                    numValueOf = 262144;
                    break;
                case 10:
                    numValueOf = Integer.valueOf(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
                    break;
                case 11:
                    numValueOf = 4194304;
                    break;
                case 12:
                    numValueOf = 16777216;
                    break;
                case 13:
                    numValueOf = 2;
                    break;
                case 14:
                    numValueOf = 8;
                    break;
                case 15:
                    numValueOf = 32;
                    break;
                case 16:
                    numValueOf = 128;
                    break;
                case 17:
                    numValueOf = 512;
                    break;
                case 18:
                    numValueOf = Integer.valueOf(C13781a.f101803n);
                    break;
                case 19:
                    numValueOf = Integer.valueOf(Segment.SIZE);
                    break;
                case 20:
                    numValueOf = 32768;
                    break;
                case 21:
                    numValueOf = 131072;
                    break;
                case 22:
                    numValueOf = 524288;
                    break;
                case 23:
                    numValueOf = 2097152;
                    break;
                case 24:
                    numValueOf = 8388608;
                    break;
                case 25:
                    numValueOf = 33554432;
                    break;
                default:
                    numValueOf = null;
                    break;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return new Pair(Integer.valueOf(i3), numValueOf);
        }
        zzdt.zzf("CodecSpecificDataUtil", "Unknown HEVC level string: ".concat(String.valueOf(str2)));
        return null;
    }

    public static String zzc(int i3, int i4, int i5) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static String zzd(int i3, boolean z2, int i4, int i5, int[] iArr, int i6) {
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", zzc[i3], Integer.valueOf(i4), Integer.valueOf(i5), Character.valueOf(true != z2 ? 'L' : 'H'), Integer.valueOf(i6)));
        int i7 = 6;
        while (i7 > 0) {
            int i8 = i7 - 1;
            if (iArr[i8] != 0) {
                break;
            }
            i7 = i8;
        }
        for (int i9 = 0; i9 < i7; i9++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i9])));
        }
        return sb.toString();
    }

    public static byte[] zze(byte[] bArr, int i3, int i4) {
        byte[] bArr2 = new byte[i4 + 4];
        System.arraycopy(zzb, 0, bArr2, 0, 4);
        System.arraycopy(bArr, i3, bArr2, 4, i4);
        return bArr2;
    }
}
