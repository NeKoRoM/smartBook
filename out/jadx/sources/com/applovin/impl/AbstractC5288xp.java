package com.applovin.impl;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.common.base.Charsets;
import com.google.android.gms.drive.DriveFile;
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
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.applovin.impl.xp */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC5288xp {

    /* JADX INFO: renamed from: a */
    public static final int f60487a;

    /* JADX INFO: renamed from: b */
    public static final String f60488b;

    /* JADX INFO: renamed from: c */
    public static final String f60489c;

    /* JADX INFO: renamed from: d */
    public static final String f60490d;

    /* JADX INFO: renamed from: e */
    public static final String f60491e;

    /* JADX INFO: renamed from: f */
    public static final byte[] f60492f;

    /* JADX INFO: renamed from: g */
    private static final Pattern f60493g;

    /* JADX INFO: renamed from: h */
    private static final Pattern f60494h;

    /* JADX INFO: renamed from: i */
    private static final Pattern f60495i;

    /* JADX INFO: renamed from: j */
    private static final Pattern f60496j;

    /* JADX INFO: renamed from: k */
    private static HashMap f60497k;

    /* JADX INFO: renamed from: l */
    private static final String[] f60498l;

    /* JADX INFO: renamed from: m */
    private static final String[] f60499m;

    /* JADX INFO: renamed from: n */
    private static final int[] f60500n;

    /* JADX INFO: renamed from: o */
    private static final int[] f60501o;

    static {
        int i3 = Build.VERSION.SDK_INT;
        f60487a = i3;
        String str = Build.DEVICE;
        f60488b = str;
        String str2 = Build.MANUFACTURER;
        f60489c = str2;
        String str3 = Build.MODEL;
        f60490d = str3;
        f60491e = str + ", " + str3 + ", " + str2 + ", " + i3;
        f60492f = new byte[0];
        f60493g = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        f60494h = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f60495i = Pattern.compile("%([A-Fa-f0-9]{2})");
        f60496j = Pattern.compile(".*\\.isml?(?:/(manifest(.*))?)?");
        f60498l = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", ScarConstants.IN_SIGNAL_KEY, "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f60499m = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f60500n = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f60501o = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, InterfaceC13347c3.d.b.f99519j, 119, WebSocketProtocol.PAYLOAD_SHORT, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, InterfaceC13347c3.c.b.f99504c, InterfaceC13347c3.c.b.f99507f, 144, 151, 158, 153, IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 139, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 133, 168, 175, 166, 161, 180, 179, 186, PsExtractor.PRIVATE_STREAM_1, 199, PsExtractor.AUDIO_STREAM, InterfaceC13347c3.c.b.f99503b, InterfaceC13347c3.c.b.f99508g, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, TsExtractor.TS_STREAM_TYPE_AC3, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, InterfaceC13347c3.d.b.f99518i, 104, 97, 102, BuildConfig.API_LEVEL, 116, 125, 122, 137, 142, TsExtractor.TS_STREAM_TYPE_E_AC3, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, PsExtractor.VIDEO_STREAM_MASK, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, InterfaceC13347c3.d.b.f99517h, InterfaceC13347c3.d.b.f99513d, 96, 117, IronSourceConstants.FIRST_INSTANCE_RESULT, 123, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, InterfaceC13347c3.d.b.f99516g, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 145, 152, 159, TsExtractor.TS_STREAM_TYPE_DTS, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, InterfaceC13347c3.c.b.f99505d, 230, 225, 232, 239, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 253, 244, 243};
    }

    /* JADX INFO: renamed from: a */
    public static float m53910a(float f3, float f4, float f5) {
        return Math.max(f4, Math.min(f3, f5));
    }

    /* JADX INFO: renamed from: a */
    public static int m53911a(int i3) {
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
                int i4 = f60487a;
                return (i4 < 23 && i4 < 21) ? 0 : 6396;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m53912a(int i3, int i4) {
        return ((i3 + i4) - 1) / i4;
    }

    /* JADX INFO: renamed from: a */
    public static int m53913a(int i3, int i4, int i5) {
        return Math.max(i4, Math.min(i3, i5));
    }

    /* JADX INFO: renamed from: a */
    public static int m53914a(long j3, long j4) {
        if (j3 < j4) {
            return -1;
        }
        return j3 == j4 ? 0 : 1;
    }

    /* JADX INFO: renamed from: a */
    public static int m53915a(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return -1;
        }
        return audioManager.generateAudioSessionId();
    }

    /* JADX INFO: renamed from: a */
    public static int m53916a(C4871qc c4871qc, long j3, boolean z2, boolean z3) {
        int i3;
        int iM50833a = c4871qc.m50833a() - 1;
        int i4 = 0;
        while (i4 <= iM50833a) {
            int i5 = (i4 + iM50833a) >>> 1;
            if (c4871qc.m50834a(i5) < j3) {
                i4 = i5 + 1;
            } else {
                iM50833a = i5 - 1;
            }
        }
        if (z2 && (i3 = iM50833a + 1) < c4871qc.m50833a() && c4871qc.m50834a(i3) == j3) {
            return i3;
        }
        if (z3 && iM50833a == -1) {
            return 0;
        }
        return iM50833a;
    }

    /* JADX INFO: renamed from: a */
    public static int m53917a(String str) {
        String[] strArrM53956a;
        int length;
        if (str == null || (length = (strArrM53956a = m53956a(str, "_")).length) < 2) {
            return 0;
        }
        String str2 = strArrM53956a[length - 1];
        boolean z2 = length >= 3 && "neg".equals(strArrM53956a[length - 2]);
        try {
            int i3 = Integer.parseInt((String) AbstractC4198b1.m46363a((Object) str2));
            return z2 ? -i3 : i3;
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m53918a(ByteBuffer byteBuffer, int i3) {
        int i4 = byteBuffer.getInt(i3);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i4 : Integer.reverseBytes(i4);
    }

    /* JADX INFO: renamed from: a */
    public static int m53919a(List list, Comparable comparable, boolean z2, boolean z3) {
        int i3;
        int i4;
        int iBinarySearch = Collections.binarySearch(list, comparable);
        if (iBinarySearch < 0) {
            i4 = ~iBinarySearch;
        } else {
            int size = list.size();
            while (true) {
                i3 = iBinarySearch + 1;
                if (i3 >= size || ((Comparable) list.get(i3)).compareTo(comparable) != 0) {
                    break;
                }
                iBinarySearch = i3;
            }
            i4 = z2 ? iBinarySearch : i3;
        }
        return z3 ? Math.min(list.size() - 1, i4) : i4;
    }

    /* JADX INFO: renamed from: a */
    public static int m53920a(byte[] bArr, int i3, int i4, int i5) {
        while (i3 < i4) {
            i5 = f60500n[((i5 >>> 24) ^ (bArr[i3] & 255)) & 255] ^ (i5 << 8);
            i3++;
        }
        return i5;
    }

    /* JADX INFO: renamed from: a */
    public static int m53921a(int[] iArr, int i3) {
        for (int i4 = 0; i4 < iArr.length; i4++) {
            if (iArr[i4] == i3) {
                return i4;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static int m53922a(int[] iArr, int i3, boolean z2, boolean z3) {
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

    /* JADX INFO: renamed from: a */
    public static int m53923a(long[] jArr, long j3, boolean z2, boolean z3) {
        int i3;
        int i4;
        int iBinarySearch = Arrays.binarySearch(jArr, j3);
        if (iBinarySearch < 0) {
            i4 = ~iBinarySearch;
        } else {
            while (true) {
                i3 = iBinarySearch + 1;
                if (i3 >= jArr.length || jArr[i3] != j3) {
                    break;
                }
                iBinarySearch = i3;
            }
            i4 = z2 ? iBinarySearch : i3;
        }
        return z3 ? Math.min(jArr.length - 1, i4) : i4;
    }

    /* JADX INFO: renamed from: a */
    public static long m53924a(long j3) {
        return j3 == C16907C.TIME_UNSET ? System.currentTimeMillis() : j3 + SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: a */
    public static long m53925a(long j3, float f3) {
        return f3 == 1.0f ? j3 : Math.round(j3 * ((double) f3));
    }

    /* JADX INFO: renamed from: a */
    public static long m53926a(long j3, long j4, long j5) {
        long j6 = j3 + j4;
        return ((j3 ^ j6) & (j4 ^ j6)) < 0 ? j5 : j6;
    }

    /* JADX INFO: renamed from: a */
    public static Point m53927a(Context context, Display display) {
        if (display.getDisplayId() == 0 && m53987d(context)) {
            String strM53969b = f60487a < 28 ? m53969b("sys.display-size") : m53969b("vendor.display-size");
            if (!TextUtils.isEmpty(strM53969b)) {
                try {
                    String[] strArrM53956a = m53956a(strM53969b.trim(), "x");
                    if (strArrM53956a.length == 2) {
                        int i3 = Integer.parseInt(strArrM53956a[0]);
                        int i4 = Integer.parseInt(strArrM53956a[1]);
                        if (i3 > 0 && i4 > 0) {
                            return new Point(i3, i4);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                AbstractC4791oc.m50447b("Util", "Invalid display size: " + strM53969b);
            }
            if ("Sony".equals(f60489c) && f60490d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        int i5 = f60487a;
        if (i5 >= 23) {
            m53981c(display, point);
        } else if (i5 >= 17) {
            m53973b(display, point);
        } else {
            m53941a(display, point);
        }
        return point;
    }

    /* JADX INFO: renamed from: a */
    public static Handler m53928a() {
        return m53929a((Handler.Callback) null);
    }

    /* JADX INFO: renamed from: a */
    public static Handler m53929a(Handler.Callback callback) {
        return m53930a((Looper) AbstractC4198b1.m46368b(Looper.myLooper()), callback);
    }

    /* JADX INFO: renamed from: a */
    public static Handler m53930a(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    /* JADX INFO: renamed from: a */
    public static CharSequence m53931a(CharSequence charSequence, int i3) {
        return charSequence.length() <= i3 ? charSequence : charSequence.subSequence(0, i3);
    }

    /* JADX INFO: renamed from: a */
    public static Object m53932a(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: a */
    public static String m53933a(Context context, String str) {
        String str2;
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "?";
        }
        return str + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + str2 + " (Linux;Android " + Build.VERSION.RELEASE + ") ExoPlayerLib/2.15.1";
    }

    /* JADX INFO: renamed from: a */
    public static String m53934a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* JADX INFO: renamed from: a */
    public static String m53935a(StringBuilder sb, Formatter formatter, long j3) {
        long j4 = j3 == C16907C.TIME_UNSET ? 0L : j3;
        String str = j4 < 0 ? "-" : "";
        long jAbs = (Math.abs(j4) + 500) / 1000;
        long j5 = jAbs % 60;
        long j6 = (jAbs / 60) % 60;
        long j7 = jAbs / 3600;
        sb.setLength(0);
        return j7 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j7), Long.valueOf(j6), Long.valueOf(j5)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j6), Long.valueOf(j5)).toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m53936a(Locale locale) {
        return f60487a >= 21 ? m53970b(locale) : locale.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m53937a(byte[] bArr) {
        return new String(bArr, Charsets.UTF_8);
    }

    /* JADX INFO: renamed from: a */
    public static String m53938a(byte[] bArr, int i3, int i4) {
        return new String(bArr, i3, i4, Charsets.UTF_8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Thread m53939a(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    /* JADX INFO: renamed from: a */
    public static void m53940a(Parcel parcel, boolean z2) {
        parcel.writeInt(z2 ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    private static void m53941a(Display display, Point point) {
        display.getSize(point);
    }

    /* JADX INFO: renamed from: a */
    public static void m53942a(InterfaceC4425h5 interfaceC4425h5) {
        if (interfaceC4425h5 != null) {
            try {
                interfaceC4425h5.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m53943a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m53944a(long[] jArr, long j3, long j4) {
        int i3 = 0;
        if (j4 >= j3 && j4 % j3 == 0) {
            long j5 = j4 / j3;
            while (i3 < jArr.length) {
                jArr[i3] = jArr[i3] / j5;
                i3++;
            }
            return;
        }
        if (j4 >= j3 || j3 % j4 != 0) {
            double d3 = j3 / j4;
            while (i3 < jArr.length) {
                jArr[i3] = (long) (jArr[i3] * d3);
                i3++;
            }
            return;
        }
        long j6 = j3 / j4;
        while (i3 < jArr.length) {
            jArr[i3] = jArr[i3] * j6;
            i3++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m53945a(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || C14170v8.h.f104164b.equals(scheme);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m53946a(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m53947a(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m53948a(C4177ah c4177ah, C4177ah c4177ah2, Inflater inflater) {
        if (c4177ah.m46076a() <= 0) {
            return false;
        }
        if (c4177ah2.m46084b() < c4177ah.m46076a()) {
            c4177ah2.m46079a(c4177ah.m46076a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(c4177ah.m46087c(), c4177ah.m46088d(), c4177ah.m46076a());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(c4177ah2.m46087c(), iInflate, c4177ah2.m46084b() - iInflate);
                if (inflater.finished()) {
                    c4177ah2.m46091e(iInflate);
                    inflater.reset();
                    return true;
                }
                if (!inflater.needsDictionary() && !inflater.needsInput()) {
                    if (iInflate == c4177ah2.m46084b()) {
                        c4177ah2.m46079a(c4177ah2.m46084b() * 2);
                    }
                }
                inflater.reset();
                return false;
            } catch (DataFormatException unused) {
                inflater.reset();
                return false;
            } catch (Throwable th) {
                inflater.reset();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m53949a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m53950a(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i3 = inputStream.read(bArr);
            if (i3 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object[] m53951a(Object[] objArr) {
        return objArr;
    }

    /* JADX INFO: renamed from: a */
    public static Object[] m53952a(Object[] objArr, int i3) {
        AbstractC4198b1.m46366a(i3 <= objArr.length);
        return Arrays.copyOf(objArr, i3);
    }

    /* JADX INFO: renamed from: a */
    public static Object[] m53953a(Object[] objArr, int i3, int i4) {
        AbstractC4198b1.m46366a(i3 >= 0);
        AbstractC4198b1.m46366a(i4 <= objArr.length);
        return Arrays.copyOfRange(objArr, i3, i4);
    }

    /* JADX INFO: renamed from: a */
    public static Object[] m53954a(Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + objArr2.length);
        System.arraycopy(objArr2, 0, objArrCopyOf, objArr.length, objArr2.length);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: a */
    private static String[] m53955a(Configuration configuration) {
        return m53956a(configuration.getLocales().toLanguageTags(), StringUtils.COMMA);
    }

    /* JADX INFO: renamed from: a */
    public static String[] m53956a(String str, String str2) {
        return str.split(str2, -1);
    }

    /* JADX INFO: renamed from: b */
    public static int m53957b(int i3) {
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

    /* JADX INFO: renamed from: b */
    public static int m53958b(int i3, int i4) {
        if (i3 != 2) {
            if (i3 == 3) {
                return i4;
            }
            if (i3 != 4) {
                if (i3 != 268435456) {
                    if (i3 == 536870912) {
                        return i4 * 3;
                    }
                    if (i3 != 805306368) {
                        throw new IllegalArgumentException();
                    }
                }
            }
            return i4 * 4;
        }
        return i4 * 2;
    }

    /* JADX INFO: renamed from: b */
    public static int m53959b(List list, Comparable comparable, boolean z2, boolean z3) {
        int i3;
        int i4;
        int iBinarySearch = Collections.binarySearch(list, comparable);
        if (iBinarySearch < 0) {
            i4 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i3 = iBinarySearch - 1;
                if (i3 < 0 || ((Comparable) list.get(i3)).compareTo(comparable) != 0) {
                    break;
                }
                iBinarySearch = i3;
            }
            i4 = z2 ? iBinarySearch : i3;
        }
        return z3 ? Math.max(0, i4) : i4;
    }

    /* JADX INFO: renamed from: b */
    public static int m53960b(byte[] bArr, int i3, int i4, int i5) {
        while (i3 < i4) {
            i5 = f60501o[i5 ^ (bArr[i3] & 255)];
            i3++;
        }
        return i5;
    }

    /* JADX INFO: renamed from: b */
    public static int m53961b(long[] jArr, long j3, boolean z2, boolean z3) {
        int i3;
        int i4;
        int iBinarySearch = Arrays.binarySearch(jArr, j3);
        if (iBinarySearch < 0) {
            i4 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i3 = iBinarySearch - 1;
                if (i3 < 0 || jArr[i3] != j3) {
                    break;
                }
                iBinarySearch = i3;
            }
            i4 = z2 ? iBinarySearch : i3;
        }
        return z3 ? Math.max(0, i4) : i4;
    }

    /* JADX INFO: renamed from: b */
    public static long m53962b(long j3) {
        return (j3 == C16907C.TIME_UNSET || j3 == Long.MIN_VALUE) ? j3 : j3 * 1000;
    }

    /* JADX INFO: renamed from: b */
    public static long m53963b(long j3, float f3) {
        return f3 == 1.0f ? j3 : Math.round(j3 / ((double) f3));
    }

    /* JADX INFO: renamed from: b */
    public static long m53964b(long j3, long j4, long j5) {
        return Math.max(j4, Math.min(j3, j5));
    }

    /* JADX INFO: renamed from: b */
    public static Handler m53965b() {
        return m53966b((Handler.Callback) null);
    }

    /* JADX INFO: renamed from: b */
    public static Handler m53966b(Handler.Callback callback) {
        return m53930a(m53985d(), callback);
    }

    /* JADX INFO: renamed from: b */
    public static C4318e9 m53967b(int i3, int i4, int i5) {
        return new C4318e9.b().m47560f(MimeTypes.AUDIO_RAW).m47553c(i4).m47568n(i5).m47564j(i3).m47549a();
    }

    /* JADX INFO: renamed from: b */
    public static String m53968b(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return Ascii.toUpperCase(networkCountryIso);
            }
        }
        return Ascii.toUpperCase(Locale.getDefault().getCountry());
    }

    /* JADX INFO: renamed from: b */
    private static String m53969b(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e3) {
            AbstractC4791oc.m50446a("Util", "Failed to read system property " + str, e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m53970b(Locale locale) {
        return locale.toLanguageTag();
    }

    /* JADX INFO: renamed from: b */
    public static String m53971b(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < objArr.length; i3++) {
            sb.append(objArr[i3].getClass().getSimpleName());
            if (i3 < objArr.length - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    private static void m53973b(Display display, Point point) {
        display.getRealSize(point);
    }

    /* JADX INFO: renamed from: b */
    public static String[] m53974b(String str, String str2) {
        return str.split(str2, 2);
    }

    /* JADX INFO: renamed from: c */
    public static long m53975c(int i3, int i4) {
        return m53996i(i4) | (m53996i(i3) << 32);
    }

    /* JADX INFO: renamed from: c */
    public static long m53976c(long j3) {
        return (j3 == C16907C.TIME_UNSET || j3 == Long.MIN_VALUE) ? j3 : j3 / 1000;
    }

    /* JADX INFO: renamed from: c */
    public static long m53977c(long j3, long j4, long j5) {
        if (j5 >= j4 && j5 % j4 == 0) {
            return j3 / (j5 / j4);
        }
        if (j5 < j4 && j4 % j5 == 0) {
            return j3 * (j4 / j5);
        }
        return (long) (j3 * (j4 / j5));
    }

    /* JADX INFO: renamed from: c */
    public static Point m53978c(Context context) {
        DisplayManager displayManager;
        Display display = (f60487a < 17 || (displayManager = (DisplayManager) context.getSystemService(C14170v8.h.f104168d)) == null) ? null : displayManager.getDisplay(0);
        if (display == null) {
            display = ((WindowManager) AbstractC4198b1.m46363a((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return m53927a(context, display);
    }

    /* JADX INFO: renamed from: c */
    public static String m53979c(int i3) {
        if (i3 == 0) {
            return "NO";
        }
        if (i3 == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i3 == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i3 == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i3 == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: c */
    private static HashMap m53980c() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap map = new HashMap(iSOLanguages.length + f60498l.length);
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
            String[] strArr = f60498l;
            if (i3 >= strArr.length) {
                return map;
            }
            map.put(strArr[i3], strArr[i3 + 1]);
            i3 += 2;
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m53981c(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m53982c(String str) {
        return str.getBytes(Charsets.UTF_8);
    }

    /* JADX INFO: renamed from: d */
    public static int m53983d(int i3) {
        if (i3 == 8) {
            return 3;
        }
        if (i3 == 16) {
            return 2;
        }
        if (i3 == 24) {
            return DriveFile.MODE_WRITE_ONLY;
        }
        if (i3 != 32) {
            return 0;
        }
        return DriveFile.MODE_READ_WRITE;
    }

    /* JADX INFO: renamed from: d */
    public static long m53984d(long j3, long j4, long j5) {
        long j6 = j3 - j4;
        return ((j3 ^ j6) & (j4 ^ j3)) < 0 ? j5 : j6;
    }

    /* JADX INFO: renamed from: d */
    public static Looper m53985d() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: d */
    private static String m53986d(String str) {
        int i3 = 0;
        while (true) {
            String[] strArr = f60499m;
            if (i3 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i3])) {
                return strArr[i3 + 1] + str.substring(strArr[i3].length());
            }
            i3 += 2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m53987d(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    /* JADX INFO: renamed from: e */
    public static int m53988e(int i3) {
        if (i3 == 13) {
            return 1;
        }
        switch (i3) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    /* JADX INFO: renamed from: e */
    public static ExecutorService m53989e(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.applovin.impl.o90
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return AbstractC5288xp.m53939a(str, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public static String[] m53990e() {
        String[] strArrM53993f = m53993f();
        for (int i3 = 0; i3 < strArrM53993f.length; i3++) {
            strArrM53993f[i3] = m53991f(strArrM53993f[i3]);
        }
        return strArrM53993f;
    }

    /* JADX INFO: renamed from: f */
    public static String m53991f(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals(C16907C.LANGUAGE_UNDETERMINED)) {
            str = strReplace;
        }
        String lowerCase = Ascii.toLowerCase(str);
        String str2 = m53974b(lowerCase, "-")[0];
        if (f60497k == null) {
            f60497k = m53980c();
        }
        String str3 = (String) f60497k.get(str2);
        if (str3 != null) {
            lowerCase = str3 + lowerCase.substring(str2.length());
            str2 = str3;
        }
        return ("no".equals(str2) || "i".equals(str2) || "zh".equals(str2)) ? m53986d(lowerCase) : lowerCase;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m53992f(int i3) {
        return i3 == 536870912 || i3 == 805306368 || i3 == 4;
    }

    /* JADX INFO: renamed from: f */
    private static String[] m53993f() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        return f60487a >= 24 ? m53955a(configuration) : new String[]{m53936a(configuration.locale)};
    }

    /* JADX INFO: renamed from: g */
    public static boolean m53994g(int i3) {
        return i3 == 3 || i3 == 2 || i3 == 268435456 || i3 == 536870912 || i3 == 805306368 || i3 == 4;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m53995h(int i3) {
        return i3 == 10 || i3 == 13;
    }

    /* JADX INFO: renamed from: i */
    public static long m53996i(int i3) {
        return ((long) i3) & 4294967295L;
    }
}
