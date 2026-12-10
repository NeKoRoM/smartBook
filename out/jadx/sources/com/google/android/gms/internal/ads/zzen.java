package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.android.gms.games.GamesStatusCodes;
import com.google.api.Service;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import io.appmetrica.analytics.BuildConfig;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes10.dex */
public final class zzen {
    public static final int zza;
    public static final String zzb;
    public static final String zzc;
    public static final String zzd;
    public static final String zze;
    public static final byte[] zzf;
    private static final Pattern zzg;

    @Nullable
    private static HashMap zzh;
    private static final String[] zzi;
    private static final String[] zzj;
    private static final int[] zzk;
    private static final int[] zzl;
    private static final int[] zzm;

    static {
        int i3 = Build.VERSION.SDK_INT;
        zza = i3;
        String str = Build.DEVICE;
        zzb = str;
        String str2 = Build.MANUFACTURER;
        zzc = str2;
        String str3 = Build.MODEL;
        zzd = str3;
        zze = str + ", " + str3 + ", " + str2 + ", " + i3;
        zzf = new byte[0];
        zzg = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        zzi = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", ScarConstants.IN_SIGNAL_KEY, "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        zzj = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        zzk = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        zzl = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        zzm = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, InterfaceC13347c3.d.b.f99519j, 119, WebSocketProtocol.PAYLOAD_SHORT, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, InterfaceC13347c3.c.b.f99504c, InterfaceC13347c3.c.b.f99507f, 144, 151, 158, 153, IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 139, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 133, 168, 175, 166, 161, 180, 179, 186, PsExtractor.PRIVATE_STREAM_1, 199, PsExtractor.AUDIO_STREAM, InterfaceC13347c3.c.b.f99503b, InterfaceC13347c3.c.b.f99508g, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, TsExtractor.TS_STREAM_TYPE_AC3, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, InterfaceC13347c3.d.b.f99518i, 104, 97, 102, BuildConfig.API_LEVEL, 116, 125, 122, 137, 142, TsExtractor.TS_STREAM_TYPE_E_AC3, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, PsExtractor.VIDEO_STREAM_MASK, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, InterfaceC13347c3.d.b.f99517h, InterfaceC13347c3.d.b.f99513d, 96, 117, IronSourceConstants.FIRST_INSTANCE_RESULT, 123, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, InterfaceC13347c3.d.b.f99516g, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 145, 152, 159, TsExtractor.TS_STREAM_TYPE_DTS, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, InterfaceC13347c3.c.b.f99505d, 230, 225, 232, 239, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 253, 244, 243};
    }

    public static zzad zzA(int i3, int i4, int i5) {
        zzab zzabVar = new zzab();
        zzabVar.zzZ(MimeTypes.AUDIO_RAW);
        zzabVar.zzz(i4);
        zzabVar.zzaa(i5);
        zzabVar.zzT(i3);
        return zzabVar.zzaf();
    }

    public static String zzB(byte[] bArr) {
        return new String(bArr, StandardCharsets.UTF_8);
    }

    public static String zzC(byte[] bArr, int i3, int i4) {
        return new String(bArr, i3, i4, StandardCharsets.UTF_8);
    }

    public static String zzD(int i3) {
        switch (i3) {
            case -2:
                return "none";
            case -1:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case 5:
                return TtmlNode.TAG_METADATA;
            default:
                return "camera motion";
        }
    }

    public static String zzE(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals(C16907C.LANGUAGE_UNDETERMINED)) {
            str = strReplace;
        }
        String strZza = zzfwa.zza(str);
        int i3 = 0;
        String str2 = strZza.split("-", 2)[0];
        if (zzh == null) {
            zzh = zzS();
        }
        String str3 = (String) zzh.get(str2);
        if (str3 != null) {
            strZza = str3.concat(String.valueOf(strZza.substring(str2.length())));
            str2 = str3;
        }
        if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
            return strZza;
        }
        while (true) {
            String[] strArr = zzj;
            int length = strArr.length;
            if (i3 >= 18) {
                return strZza;
            }
            if (strZza.startsWith(strArr[i3])) {
                return String.valueOf(strArr[i3 + 1]).concat(String.valueOf(strZza.substring(strArr[i3].length())));
            }
            i3 += 2;
        }
    }

    public static void zzF(long[] jArr, long j3, long j4) {
        int i3 = 0;
        RoundingMode roundingMode = RoundingMode.FLOOR;
        if (j4 >= 1000000 && j4 % 1000000 == 0) {
            long jZzb = zzgcm.zzb(j4, 1000000L, RoundingMode.UNNECESSARY);
            while (i3 < jArr.length) {
                jArr[i3] = zzgcm.zzb(jArr[i3], jZzb, roundingMode);
                i3++;
            }
            return;
        }
        if (j4 < 1000000 && 1000000 % j4 == 0) {
            long jZzb2 = zzgcm.zzb(1000000L, j4, RoundingMode.UNNECESSARY);
            while (i3 < jArr.length) {
                jArr[i3] = zzgcm.zzd(jArr[i3], jZzb2);
                i3++;
            }
            return;
        }
        for (int i4 = 0; i4 < jArr.length; i4++) {
            long j5 = jArr[i4];
            if (j5 != 0) {
                if (j4 >= j5 && j4 % j5 == 0) {
                    jArr[i4] = zzgcm.zzb(1000000L, zzgcm.zzb(j4, j5, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j4 >= j5 || j5 % j4 != 0) {
                    jArr[i4] = zzQ(j5, 1000000L, j4, roundingMode);
                } else {
                    jArr[i4] = zzgcm.zzd(1000000L, zzgcm.zzb(j5, j4, RoundingMode.UNNECESSARY));
                }
            }
        }
    }

    public static boolean zzG(SparseArray sparseArray, int i3) {
        return sparseArray.indexOfKey(i3) >= 0;
    }

    public static boolean zzH(zzed zzedVar, zzed zzedVar2, @Nullable Inflater inflater) {
        boolean z2 = false;
        if (zzedVar.zzb() <= 0) {
            return false;
        }
        if (zzedVar2.zzc() < zzedVar.zzb()) {
            int iZzb = zzedVar.zzb();
            zzedVar2.zzF(iZzb + iZzb);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(zzedVar.zzN(), zzedVar.zzd(), zzedVar.zzb());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(zzedVar2.zzN(), iInflate, zzedVar2.zzc() - iInflate);
                if (!inflater.finished()) {
                    if (inflater.needsDictionary() || inflater.needsInput()) {
                        break;
                        break;
                    }
                    if (iInflate == zzedVar2.zzc()) {
                        int iZzc = zzedVar2.zzc();
                        zzedVar2.zzF(iZzc + iZzc);
                    }
                } else {
                    zzedVar2.zzK(iInflate);
                    z2 = true;
                    break;
                }
            } catch (DataFormatException unused) {
            } catch (Throwable th) {
                inflater.reset();
                throw th;
            }
        }
        inflater.reset();
        return z2;
    }

    public static boolean zzI(Context context) {
        return zza >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    public static boolean zzJ(int i3) {
        return i3 == 3 || i3 == 2 || i3 == 268435456 || i3 == 21 || i3 == 1342177280 || i3 == 22 || i3 == 1610612736 || i3 == 4;
    }

    public static boolean zzK(Context context) {
        int i3 = zza;
        if (i3 < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
            return true;
        }
        if (i3 == 30) {
            String str = zzd;
            if (zzfwa.zzc(str, "moto g(20)") || zzfwa.zzc(str, "rmx3231")) {
                return true;
            }
        }
        return i3 == 34 && zzfwa.zzc(zzd, "sm-x200");
    }

    public static boolean zzL(int i3) {
        return i3 == 10 || i3 == 13;
    }

    public static boolean zzM(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static boolean zzN(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    public static Object[] zzO(Object[] objArr, int i3) {
        zzdb.zzd(i3 <= objArr.length);
        return Arrays.copyOf(objArr, i3);
    }

    private static int zzP(int i3, int i4) {
        return (char) (zzl[i3 ^ (i4 >> 12)] ^ ((char) (i4 << 4)));
    }

    private static long zzQ(long j3, long j4, long j5, RoundingMode roundingMode) {
        long jZzd = zzgcm.zzd(j3, j4);
        if (jZzd != Long.MAX_VALUE && jZzd != Long.MIN_VALUE) {
            return zzgcm.zzb(jZzd, j5, roundingMode);
        }
        long jZzc = zzgcm.zzc(Math.abs(j4), Math.abs(j5));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long jZzb = zzgcm.zzb(j4, jZzc, roundingMode2);
        long jZzb2 = zzgcm.zzb(j5, jZzc, roundingMode2);
        long jZzc2 = zzgcm.zzc(Math.abs(j3), Math.abs(jZzb2));
        long jZzb3 = zzgcm.zzb(j3, jZzc2, roundingMode2);
        long jZzb4 = zzgcm.zzb(jZzb2, jZzc2, roundingMode2);
        long jZzd2 = zzgcm.zzd(jZzb3, jZzb);
        if (jZzd2 != Long.MAX_VALUE && jZzd2 != Long.MIN_VALUE) {
            return zzgcm.zzb(jZzd2, jZzb4, roundingMode);
        }
        double d3 = jZzb3 * (jZzb / jZzb4);
        if (d3 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d3 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        return zzgch.zzb(d3, roundingMode);
    }

    @Nullable
    private static String zzR(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e3) {
            zzdt.zzd("Util", "Failed to read system property ".concat(str), e3);
            return null;
        }
    }

    private static HashMap zzS() {
        String[] iSOLanguages = Locale.getISOLanguages();
        int length = iSOLanguages.length;
        int length2 = zzi.length;
        HashMap map = new HashMap(length + 88);
        int i3 = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    map.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = zzi;
            int length3 = strArr.length;
            if (i3 >= 88) {
                return map;
            }
            map.put(strArr[i3], strArr[i3 + 1]);
            i3 += 2;
        }
    }

    public static int zza(long[] jArr, long j3, boolean z2, boolean z3) {
        int i3;
        int iBinarySearch = Arrays.binarySearch(jArr, j3);
        if (iBinarySearch < 0) {
            return ~iBinarySearch;
        }
        while (true) {
            i3 = iBinarySearch + 1;
            if (i3 >= jArr.length || jArr[i3] != j3) {
                break;
            }
            iBinarySearch = i3;
        }
        return !z2 ? i3 : iBinarySearch;
    }

    public static int zzb(zzdu zzduVar, long j3, boolean z2, boolean z3) {
        int iZza = zzduVar.zza() - 1;
        int i3 = 0;
        while (i3 <= iZza) {
            int i4 = (i3 + iZza) >>> 1;
            if (zzduVar.zzb(i4) < j3) {
                i3 = i4 + 1;
            } else {
                iZza = i4 - 1;
            }
        }
        int i5 = iZza + 1;
        if (i5 < zzduVar.zza() && zzduVar.zzb(i5) == j3) {
            return i5;
        }
        if (iZza == -1) {
            return 0;
        }
        return iZza;
    }

    public static int zzc(int[] iArr, int i3, boolean z2, boolean z3) {
        int i4;
        int i5;
        int iBinarySearch = Arrays.binarySearch(iArr, i3);
        if (iBinarySearch < 0) {
            i5 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i4 = iBinarySearch - 1;
                if (i4 < 0 || iArr[i4] != i3) {
                    break;
                }
                iBinarySearch = i4;
            }
            i5 = z2 ? iBinarySearch : i4;
        }
        return z3 ? Math.max(0, i5) : i5;
    }

    public static int zzd(long[] jArr, long j3, boolean z2, boolean z3) {
        int i3;
        int iBinarySearch = Arrays.binarySearch(jArr, j3);
        if (iBinarySearch < 0) {
            i3 = -(iBinarySearch + 2);
        } else {
            while (true) {
                int i4 = iBinarySearch - 1;
                if (i4 < 0 || jArr[i4] != j3) {
                    break;
                }
                iBinarySearch = i4;
            }
            i3 = iBinarySearch;
        }
        return z3 ? Math.max(0, i3) : i3;
    }

    public static int zze(byte[] bArr, int i3, int i4, int i5) {
        int iZzP = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        for (int i6 = 0; i6 < i4; i6++) {
            byte b3 = bArr[i6];
            iZzP = zzP(b3 & Ascii.f52489SI, zzP((b3 & 255) >> 4, iZzP));
        }
        return iZzP;
    }

    public static int zzf(byte[] bArr, int i3, int i4, int i5) {
        while (i3 < i4) {
            i5 = zzk[(i5 >>> 24) ^ (bArr[i3] & 255)] ^ (i5 << 8);
            i3++;
        }
        return i5;
    }

    public static int zzg(byte[] bArr, int i3, int i4, int i5) {
        int i6 = 0;
        while (i3 < i4) {
            i6 = zzm[i6 ^ (bArr[i3] & 255)];
            i3++;
        }
        return i6;
    }

    public static int zzh(int i3) {
        if (i3 == 20) {
            return 30;
        }
        if (i3 == 22) {
            return 31;
        }
        if (i3 == 30) {
            return 34;
        }
        switch (i3) {
            case 2:
            case 3:
                return 3;
            case 4:
            case 5:
            case 6:
                return 21;
            case 7:
            case 8:
                return 23;
            case 9:
            case 10:
            case 11:
            case 12:
                return 28;
            default:
                switch (i3) {
                    case 14:
                        return 25;
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        return 28;
                    default:
                        return Integer.MAX_VALUE;
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x0015 A[RETURN] */
    @SuppressLint({"InlinedApi"})
    public static int zzi(int i3) {
        switch (i3) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                return 6396;
            case 9:
            case 11:
            default:
                return 0;
            case 10:
                if (zza >= 32) {
                    return 737532;
                }
                return 6396;
            case 12:
                return 743676;
        }
    }

    public static int zzj(ByteBuffer byteBuffer, int i3) {
        int i4 = byteBuffer.getInt(i3);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i4 : Integer.reverseBytes(i4);
    }

    public static int zzk(int i3) {
        if (i3 != 2) {
            if (i3 == 3) {
                return 1;
            }
            if (i3 != 4) {
                if (i3 != 21) {
                    if (i3 != 22) {
                        if (i3 != 268435456) {
                            if (i3 != 1342177280) {
                                if (i3 != 1610612736) {
                                    throw new IllegalArgumentException();
                                }
                            }
                        }
                    }
                }
                return 3;
            }
            return 4;
        }
        return 2;
    }

    public static int zzl(int i3) {
        if (i3 == 2 || i3 == 4) {
            return 6005;
        }
        if (i3 == 10) {
            return GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION;
        }
        if (i3 == 7) {
            return 6005;
        }
        if (i3 == 8) {
            return 6003;
        }
        switch (i3) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION;
            default:
                switch (i3) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    public static int zzm(@Nullable String str) {
        String[] strArrSplit;
        int length;
        if (str == null || (length = (strArrSplit = str.split("_", -1)).length) < 2) {
            return 0;
        }
        String str2 = strArrSplit[length - 1];
        boolean z2 = length >= 3 && "neg".equals(strArrSplit[length + (-2)]);
        try {
            if (str2 == null) {
                throw null;
            }
            int i3 = Integer.parseInt(str2);
            return z2 ? -i3 : i3;
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static int zzn(int i3) {
        if (i3 == 8) {
            return 3;
        }
        if (i3 == 16) {
            return 2;
        }
        if (i3 != 24) {
            return i3 != 32 ? 0 : 22;
        }
        return 21;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    public static int zzo(Uri uri) {
        byte b3;
        int i3;
        String scheme = uri.getScheme();
        if (scheme != null && zzfwa.zzc("rtsp", scheme)) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return 4;
        }
        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            switch (zzfwa.zza(lastPathSegment.substring(iLastIndexOf + 1))) {
                case "ism":
                    b3 = 2;
                    break;
                case "mpd":
                    b3 = 0;
                    break;
                case "isml":
                    b3 = 3;
                    break;
                case "m3u8":
                    b3 = 1;
                    break;
                default:
                    b3 = -1;
                    break;
            }
            if (b3 == 0) {
                i3 = 0;
            } else if (b3 != 1) {
                i3 = (b3 == 2 || b3 == 3) ? 1 : 4;
            } else {
                i3 = 2;
            }
            if (i3 != 4) {
                return i3;
            }
        }
        Pattern pattern = zzg;
        String path = uri.getPath();
        path.getClass();
        Matcher matcher = pattern.matcher(path);
        if (!matcher.matches()) {
            return 4;
        }
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            if (strGroup.contains("format=mpd-time-csf")) {
                return 0;
            }
            if (strGroup.contains("format=m3u8-aapl")) {
                return 2;
            }
        }
        return 1;
    }

    public static long zzp(long j3, int i3) {
        return zzu(j3, i3, 1000000L, RoundingMode.CEILING);
    }

    public static long zzq(long j3, float f3) {
        return f3 == 1.0f ? j3 : Math.round(j3 * ((double) f3));
    }

    public static long zzr(long j3, float f3) {
        return f3 == 1.0f ? j3 : Math.round(j3 / ((double) f3));
    }

    public static long zzs(long j3) {
        return (j3 == C16907C.TIME_UNSET || j3 == Long.MIN_VALUE) ? j3 : j3 * 1000;
    }

    public static long zzt(long j3, int i3) {
        return zzu(j3, 1000000L, i3, RoundingMode.FLOOR);
    }

    public static long zzu(long j3, long j4, long j5, RoundingMode roundingMode) {
        if (j3 == 0 || j4 == 0) {
            return 0L;
        }
        if (j5 >= j4 && j5 % j4 == 0) {
            return zzgcm.zzb(j3, zzgcm.zzb(j5, j4, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (j5 < j4 && j4 % j5 == 0) {
            return zzgcm.zzd(j3, zzgcm.zzb(j4, j5, RoundingMode.UNNECESSARY));
        }
        if (j5 < j3 || j5 % j3 != 0) {
            return (j5 >= j3 || j3 % j5 != 0) ? zzQ(j3, j4, j5, roundingMode) : zzgcm.zzd(j4, zzgcm.zzb(j3, j5, RoundingMode.UNNECESSARY));
        }
        return zzgcm.zzb(j4, zzgcm.zzb(j5, j3, RoundingMode.UNNECESSARY), roundingMode);
    }

    public static long zzv(long j3) {
        return (j3 == C16907C.TIME_UNSET || j3 == Long.MIN_VALUE) ? j3 : j3 / 1000;
    }

    public static Point zzw(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService(C14170v8.h.f104168d);
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            windowManager.getClass();
            display = windowManager.getDefaultDisplay();
        }
        if (display.getDisplayId() == 0 && zzM(context)) {
            String strZzR = zza < 28 ? zzR("sys.display-size") : zzR("vendor.display-size");
            if (!TextUtils.isEmpty(strZzR)) {
                try {
                    String[] strArrSplit = strZzR.trim().split("x", -1);
                    if (strArrSplit.length == 2) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        if (i3 > 0 && i4 > 0) {
                            return new Point(i3, i4);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                zzdt.zzc("Util", "Invalid display size: ".concat(String.valueOf(strZzR)));
            }
            if ("Sony".equals(zzc) && zzd.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        if (zza < 23) {
            display.getRealSize(point);
            return point;
        }
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
        return point;
    }

    public static AudioFormat zzx(int i3, int i4, int i5) {
        return new AudioFormat.Builder().setSampleRate(i3).setChannelMask(i4).setEncoding(i5).build();
    }

    public static Handler zzy(@Nullable Handler.Callback callback) {
        Looper looperMyLooper = Looper.myLooper();
        zzdb.zzb(looperMyLooper);
        return new Handler(looperMyLooper, null);
    }

    public static Looper zzz() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }
}
