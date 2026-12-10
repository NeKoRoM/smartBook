package androidx.media3.common.util;

import android.app.Notification;
import android.app.Service;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.DrawableRes;
import androidx.annotation.RequiresApi;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.Player;
import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.android.gms.games.GamesStatusCodes;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import com.google.common.math.DoubleMath;
import com.google.common.math.LongMath;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes10.dex */
public final class Util {

    /* JADX INFO: renamed from: a */
    public static final int f39943a;

    /* JADX INFO: renamed from: b */
    public static final String f39944b;

    /* JADX INFO: renamed from: c */
    public static final String f39945c;

    /* JADX INFO: renamed from: d */
    public static final String f39946d;

    /* JADX INFO: renamed from: e */
    public static final String f39947e;

    /* JADX INFO: renamed from: f */
    public static final byte[] f39948f;

    /* JADX INFO: renamed from: g */
    public static final long[] f39949g;

    /* JADX INFO: renamed from: h */
    private static final Pattern f39950h;

    /* JADX INFO: renamed from: i */
    private static final Pattern f39951i;

    /* JADX INFO: renamed from: j */
    private static final Pattern f39952j;

    /* JADX INFO: renamed from: k */
    private static final Pattern f39953k;

    /* JADX INFO: renamed from: l */
    private static HashMap f39954l;

    /* JADX INFO: renamed from: m */
    private static final String[] f39955m;

    /* JADX INFO: renamed from: n */
    private static final String[] f39956n;

    /* JADX INFO: renamed from: o */
    private static final int[] f39957o;

    /* JADX INFO: renamed from: p */
    private static final int[] f39958p;

    @RequiresApi
    private static final class Api21 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static Drawable m33042a(Context context, Resources resources, @DrawableRes int i3) {
            return resources.getDrawable(i3, context.getTheme());
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    private static class Api29 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m33043a(Service service, int i3, Notification notification, int i4, String str) {
            try {
                service.startForeground(i3, notification, i4);
            } catch (RuntimeException e3) {
                Log.m32761c("Util", "The service must be declared with a foregroundServiceType that includes " + str);
                throw e3;
            }
        }
    }

    static {
        int i3 = Build.VERSION.SDK_INT;
        f39943a = i3;
        String str = Build.DEVICE;
        f39944b = str;
        String str2 = Build.MANUFACTURER;
        f39945c = str2;
        String str3 = Build.MODEL;
        f39946d = str3;
        f39947e = str + ", " + str3 + ", " + str2 + ", " + i3;
        f39948f = new byte[0];
        f39949g = new long[0];
        f39950h = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        f39951i = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f39952j = Pattern.compile("%([A-Fa-f0-9]{2})");
        f39953k = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f39955m = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", ScarConstants.IN_SIGNAL_KEY, "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f39956n = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f39957o = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f39958p = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, InterfaceC13347c3.d.b.f99519j, 119, WebSocketProtocol.PAYLOAD_SHORT, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, InterfaceC13347c3.c.b.f99504c, InterfaceC13347c3.c.b.f99507f, 144, 151, 158, 153, IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 139, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 133, 168, 175, 166, 161, 180, 179, 186, PsExtractor.PRIVATE_STREAM_1, 199, PsExtractor.AUDIO_STREAM, InterfaceC13347c3.c.b.f99503b, InterfaceC13347c3.c.b.f99508g, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, TsExtractor.TS_STREAM_TYPE_AC3, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, InterfaceC13347c3.d.b.f99518i, 104, 97, 102, BuildConfig.API_LEVEL, 116, 125, 122, 137, 142, TsExtractor.TS_STREAM_TYPE_E_AC3, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, PsExtractor.VIDEO_STREAM_MASK, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, InterfaceC13347c3.d.b.f99517h, InterfaceC13347c3.d.b.f99513d, 96, 117, IronSourceConstants.FIRST_INSTANCE_RESULT, 123, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, InterfaceC13347c3.d.b.f99516g, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 145, 152, 159, TsExtractor.TS_STREAM_TYPE_DTS, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, InterfaceC13347c3.c.b.f99505d, 230, 225, 232, 239, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 253, 244, 243};
    }

    /* JADX INFO: renamed from: A */
    public static ByteBuffer m32923A(ByteBuffer byteBuffer) {
        return byteBuffer.asReadOnlyBuffer().order(byteBuffer.order());
    }

    /* JADX INFO: renamed from: A0 */
    public static boolean m32924A0(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    /* JADX INFO: renamed from: B */
    public static long m32925B(long j3, int i3) {
        return m32964U0(j3, i3, 1000000L, RoundingMode.CEILING);
    }

    /* JADX INFO: renamed from: B0 */
    public static boolean m32926B0(Context context) {
        return f39943a >= 20 && context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }

    /* JADX INFO: renamed from: C */
    public static String m32927C(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public static /* synthetic */ Thread m32928C0(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    /* JADX INFO: renamed from: D */
    public static String m32929D(byte[] bArr) {
        return new String(bArr, Charsets.f85968c);
    }

    /* JADX INFO: renamed from: D0 */
    public static int m32930D0(int[] iArr, int i3) {
        for (int i4 = 0; i4 < iArr.length; i4++) {
            if (iArr[i4] == i3) {
                return i4;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: E */
    public static String m32931E(byte[] bArr, int i3, int i4) {
        return new String(bArr, i3, i4, Charsets.f85968c);
    }

    /* JADX INFO: renamed from: E0 */
    private static String m32932E0(String str) {
        int i3 = 0;
        while (true) {
            String[] strArr = f39956n;
            if (i3 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i3])) {
                return strArr[i3 + 1] + str.substring(strArr[i3].length());
            }
            i3 += 2;
        }
    }

    /* JADX INFO: renamed from: F */
    public static int m32933F(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return -1;
        }
        return audioManager.generateAudioSessionId();
    }

    /* JADX INFO: renamed from: F0 */
    public static void m32934F0(List list, int i3, int i4, int i5) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i6 = (i4 - i3) - 1; i6 >= 0; i6--) {
            arrayDeque.addFirst(list.remove(i3 + i6));
        }
        list.addAll(Math.min(i5, list.size()), arrayDeque);
    }

    /* JADX INFO: renamed from: G */
    public static int m32935G(int i3) {
        if (i3 == 20) {
            return 30;
        }
        if (i3 == 30) {
            return 34;
        }
        if (i3 == 805306368) {
            return 31;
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

    /* JADX INFO: renamed from: G0 */
    public static long m32936G0(long j3) {
        return (j3 == C16907C.TIME_UNSET || j3 == Long.MIN_VALUE) ? j3 : j3 * 1000;
    }

    /* JADX INFO: renamed from: H */
    public static AudioFormat m32937H(int i3, int i4, int i5) {
        return new AudioFormat.Builder().setSampleRate(i3).setChannelMask(i4).setEncoding(i5).build();
    }

    /* JADX INFO: renamed from: H0 */
    public static ExecutorService m32938H0(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: androidx.media3.common.util.n
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return Util.m32928C0(str, runnable);
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x0015 A[RETURN] */
    /* JADX INFO: renamed from: I */
    public static int m32939I(int i3) {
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
                if (f39943a >= 32) {
                    return 737532;
                }
                return 6396;
            case 12:
                return 743676;
        }
    }

    /* JADX INFO: renamed from: I0 */
    public static String m32940I0(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals(C16907C.LANGUAGE_UNDETERMINED)) {
            str = strReplace;
        }
        String strM79169e = Ascii.m79169e(str);
        String str2 = m32980b1(strM79169e, "-")[0];
        if (f39954l == null) {
            f39954l = m33040z();
        }
        String str3 = (String) f39954l.get(str2);
        if (str3 != null) {
            strM79169e = str3 + strM79169e.substring(str2.length());
            str2 = str3;
        }
        return ("no".equals(str2) || "i".equals(str2) || "zh".equals(str2)) ? m32932E0(strM79169e) : strM79169e;
    }

    /* JADX INFO: renamed from: J */
    public static Player.Commands m32941J(Player player, Player.Commands commands) {
        boolean zIsPlayingAd = player.isPlayingAd();
        boolean zIsCurrentMediaItemSeekable = player.isCurrentMediaItemSeekable();
        boolean zHasPreviousMediaItem = player.hasPreviousMediaItem();
        boolean zHasNextMediaItem = player.hasNextMediaItem();
        boolean zIsCurrentMediaItemLive = player.isCurrentMediaItemLive();
        boolean zIsCurrentMediaItemDynamic = player.isCurrentMediaItemDynamic();
        boolean zM32362u = player.getCurrentTimeline().m32362u();
        boolean z2 = false;
        Player.Commands.Builder builderM32156d = new Player.Commands.Builder().m32154b(commands).m32156d(4, !zIsPlayingAd).m32156d(5, zIsCurrentMediaItemSeekable && !zIsPlayingAd).m32156d(6, zHasPreviousMediaItem && !zIsPlayingAd).m32156d(7, !zM32362u && (zHasPreviousMediaItem || !zIsCurrentMediaItemLive || zIsCurrentMediaItemSeekable) && !zIsPlayingAd).m32156d(8, zHasNextMediaItem && !zIsPlayingAd).m32156d(9, !zM32362u && (zHasNextMediaItem || (zIsCurrentMediaItemLive && zIsCurrentMediaItemDynamic)) && !zIsPlayingAd).m32156d(10, !zIsPlayingAd).m32156d(11, zIsCurrentMediaItemSeekable && !zIsPlayingAd);
        if (zIsCurrentMediaItemSeekable && !zIsPlayingAd) {
            z2 = true;
        }
        return builderM32156d.m32156d(12, z2).m32157e();
    }

    /* JADX INFO: renamed from: J0 */
    public static Object[] m32942J0(Object[] objArr, Object obj) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        objArrCopyOf[objArr.length] = obj;
        return m33002j(objArrCopyOf);
    }

    /* JADX INFO: renamed from: K */
    public static int m32943K(ByteBuffer byteBuffer, int i3) {
        int i4 = byteBuffer.getInt(i3);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i4 : Integer.reverseBytes(i4);
    }

    /* JADX INFO: renamed from: K0 */
    public static Object[] m32944K0(Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + objArr2.length);
        System.arraycopy(objArr2, 0, objArrCopyOf, objArr.length, objArr2.length);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: L */
    public static int m32945L(String str, int i3) {
        int i4 = 0;
        for (String str2 : m32983c1(str)) {
            if (i3 == MimeTypes.m32125m(str2)) {
                i4++;
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: L0 */
    public static Object[] m32946L0(Object[] objArr, int i3) {
        Assertions.m32640a(i3 <= objArr.length);
        return Arrays.copyOf(objArr, i3);
    }

    /* JADX INFO: renamed from: M */
    public static String m32947M(String str, int i3) {
        String[] strArrM32983c1 = m32983c1(str);
        if (strArrM32983c1.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrM32983c1) {
            if (i3 == MimeTypes.m32125m(str2)) {
                if (sb.length() > 0) {
                    sb.append(StringUtils.COMMA);
                }
                sb.append(str2);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: M0 */
    public static Object[] m32948M0(Object[] objArr, int i3, int i4) {
        Assertions.m32640a(i3 >= 0);
        Assertions.m32640a(i4 <= objArr.length);
        return Arrays.copyOfRange(objArr, i3, i4);
    }

    /* JADX INFO: renamed from: N */
    public static String m32949N(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < objArr.length; i3++) {
            sb.append(objArr[i3].getClass().getSimpleName());
            if (i3 < objArr.length - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: N0 */
    public static long m32950N0(String str) throws ParserException {
        Matcher matcher = f39950h.matcher(str);
        if (!matcher.matches()) {
            throw ParserException.m32133a("Invalid date/time format: " + str, null);
        }
        int i3 = 0;
        if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
            i3 = (Integer.parseInt(matcher.group(12)) * 60) + Integer.parseInt(matcher.group(13));
            if ("-".equals(matcher.group(11))) {
                i3 *= -1;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
        gregorianCalendar.clear();
        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
        if (!TextUtils.isEmpty(matcher.group(8))) {
            gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        return i3 != 0 ? timeInMillis - (((long) i3) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) : timeInMillis;
    }

    /* JADX INFO: renamed from: O */
    public static String m32951O(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return Ascii.m79171g(networkCountryIso);
            }
        }
        return Ascii.m79171g(Locale.getDefault().getCountry());
    }

    /* JADX INFO: renamed from: O0 */
    public static boolean m32952O0(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    /* JADX INFO: renamed from: P */
    public static Point m32953P(Context context) {
        DisplayManager displayManager;
        Display display = (f39943a < 17 || (displayManager = (DisplayManager) context.getSystemService(C14170v8.h.f104168d)) == null) ? null : displayManager.getDisplay(0);
        if (display == null) {
            display = ((WindowManager) Assertions.m32644e((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return m32955Q(context, display);
    }

    /* JADX INFO: renamed from: P0 */
    public static boolean m32954P0(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    /* JADX INFO: renamed from: Q */
    public static Point m32955Q(Context context, Display display) {
        if (display.getDisplayId() == 0 && m32924A0(context)) {
            String strM33009l0 = f39943a < 28 ? m33009l0("sys.display-size") : m33009l0("vendor.display-size");
            if (!TextUtils.isEmpty(strM33009l0)) {
                try {
                    String[] strArrM32977a1 = m32977a1(strM33009l0.trim(), "x");
                    if (strArrM32977a1.length == 2) {
                        int i3 = Integer.parseInt(strArrM32977a1[0]);
                        int i4 = Integer.parseInt(strArrM32977a1[1]);
                        if (i3 > 0 && i4 > 0) {
                            return new Point(i3, i4);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                Log.m32761c("Util", "Invalid display size: " + strM33009l0);
            }
            if ("Sony".equals(f39945c) && f39946d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        int i5 = f39943a;
        if (i5 >= 23) {
            m32963U(display, point);
        } else if (i5 >= 17) {
            m32961T(display, point);
        } else {
            m32959S(display, point);
        }
        return point;
    }

    /* JADX INFO: renamed from: Q0 */
    public static void m32956Q0(List list, int i3, int i4) {
        if (i3 < 0 || i4 > list.size() || i3 > i4) {
            throw new IllegalArgumentException();
        }
        if (i3 != i4) {
            list.subList(i3, i4).clear();
        }
    }

    /* JADX INFO: renamed from: R */
    public static Looper m32957R() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: R0 */
    public static long m32958R0(long j3, int i3) {
        return m32964U0(j3, 1000000L, i3, RoundingMode.FLOOR);
    }

    /* JADX INFO: renamed from: S */
    private static void m32959S(Display display, Point point) {
        display.getSize(point);
    }

    /* JADX INFO: renamed from: S0 */
    public static long m32960S0(long j3, long j4, long j5) {
        return m32964U0(j3, j4, j5, RoundingMode.FLOOR);
    }

    /* JADX INFO: renamed from: T */
    private static void m32961T(Display display, Point point) {
        display.getRealSize(point);
    }

    /* JADX INFO: renamed from: T0 */
    public static void m32962T0(long[] jArr, long j3, long j4) {
        m32968W0(jArr, j3, j4, RoundingMode.FLOOR);
    }

    /* JADX INFO: renamed from: U */
    private static void m32963U(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    /* JADX INFO: renamed from: U0 */
    public static long m32964U0(long j3, long j4, long j5, RoundingMode roundingMode) {
        if (j3 == 0 || j4 == 0) {
            return 0L;
        }
        if (j5 >= j4 && j5 % j4 == 0) {
            return LongMath.m81584a(j3, LongMath.m81584a(j5, j4, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (j5 < j4 && j4 % j5 == 0) {
            return LongMath.m81586c(j3, LongMath.m81584a(j4, j5, RoundingMode.UNNECESSARY));
        }
        if (j5 < j3 || j5 % j3 != 0) {
            return (j5 >= j3 || j3 % j5 != 0) ? m32966V0(j3, j4, j5, roundingMode) : LongMath.m81586c(j4, LongMath.m81584a(j3, j5, RoundingMode.UNNECESSARY));
        }
        return LongMath.m81584a(j4, LongMath.m81584a(j5, j3, RoundingMode.UNNECESSARY), roundingMode);
    }

    /* JADX INFO: renamed from: V */
    public static int m32965V(int i3) {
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
                    case com.google.api.Service.MONITORING_FIELD_NUMBER /* 28 */:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    /* JADX INFO: renamed from: V0 */
    private static long m32966V0(long j3, long j4, long j5, RoundingMode roundingMode) {
        long jM81586c = LongMath.m81586c(j3, j4);
        if (jM81586c != Long.MAX_VALUE && jM81586c != Long.MIN_VALUE) {
            return LongMath.m81584a(jM81586c, j5, roundingMode);
        }
        long jM81585b = LongMath.m81585b(Math.abs(j4), Math.abs(j5));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long jM81584a = LongMath.m81584a(j4, jM81585b, roundingMode2);
        long jM81584a2 = LongMath.m81584a(j5, jM81585b, roundingMode2);
        long jM81585b2 = LongMath.m81585b(Math.abs(j3), Math.abs(jM81584a2));
        long jM81584a3 = LongMath.m81584a(j3, jM81585b2, roundingMode2);
        long jM81584a4 = LongMath.m81584a(jM81584a2, jM81585b2, roundingMode2);
        long jM81586c2 = LongMath.m81586c(jM81584a3, jM81584a);
        if (jM81586c2 != Long.MAX_VALUE && jM81586c2 != Long.MIN_VALUE) {
            return LongMath.m81584a(jM81586c2, jM81584a4, roundingMode);
        }
        double d3 = jM81584a3 * (jM81584a / jM81584a4);
        if (d3 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d3 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        return DoubleMath.m81570c(d3, roundingMode);
    }

    /* JADX INFO: renamed from: W */
    public static int m32967W(String str) {
        String[] strArrM32977a1;
        int length;
        if (str == null || (length = (strArrM32977a1 = m32977a1(str, "_")).length) < 2) {
            return 0;
        }
        String str2 = strArrM32977a1[length - 1];
        boolean z2 = length >= 3 && "neg".equals(strArrM32977a1[length - 2]);
        try {
            int i3 = Integer.parseInt((String) Assertions.m32644e(str2));
            return z2 ? -i3 : i3;
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: W0 */
    public static void m32968W0(long[] jArr, long j3, long j4, RoundingMode roundingMode) {
        if (j3 == 0) {
            Arrays.fill(jArr, 0L);
            return;
        }
        int i3 = 0;
        if (j4 >= j3 && j4 % j3 == 0) {
            long jM81584a = LongMath.m81584a(j4, j3, RoundingMode.UNNECESSARY);
            while (i3 < jArr.length) {
                jArr[i3] = LongMath.m81584a(jArr[i3], jM81584a, roundingMode);
                i3++;
            }
            return;
        }
        if (j4 < j3 && j3 % j4 == 0) {
            long jM81584a2 = LongMath.m81584a(j3, j4, RoundingMode.UNNECESSARY);
            while (i3 < jArr.length) {
                jArr[i3] = LongMath.m81586c(jArr[i3], jM81584a2);
                i3++;
            }
            return;
        }
        for (int i4 = 0; i4 < jArr.length; i4++) {
            long j5 = jArr[i4];
            if (j5 != 0) {
                if (j4 >= j5 && j4 % j5 == 0) {
                    jArr[i4] = LongMath.m81584a(j3, LongMath.m81584a(j4, j5, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j4 >= j5 || j5 % j4 != 0) {
                    jArr[i4] = m32966V0(j5, j3, j4, roundingMode);
                } else {
                    jArr[i4] = LongMath.m81586c(j3, LongMath.m81584a(j5, j4, RoundingMode.UNNECESSARY));
                }
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public static String m32969X(int i3) {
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

    /* JADX INFO: renamed from: X0 */
    public static void m32970X0(Service service, int i3, Notification notification, int i4, String str) {
        if (f39943a >= 29) {
            Api29.m33043a(service, i3, notification, i4, str);
        } else {
            service.startForeground(i3, notification);
        }
    }

    /* JADX INFO: renamed from: Y */
    public static String m32971Y(Locale locale) {
        return f39943a >= 21 ? m32973Z(locale) : locale.toString();
    }

    /* JADX INFO: renamed from: Y0 */
    public static void m32972Y0(Throwable th) throws Throwable {
        m32974Z0(th);
    }

    /* JADX INFO: renamed from: Z */
    private static String m32973Z(Locale locale) {
        return locale.toLanguageTag();
    }

    /* JADX INFO: renamed from: Z0 */
    private static void m32974Z0(Throwable th) throws Throwable {
        throw th;
    }

    /* JADX INFO: renamed from: a0 */
    public static int m32976a0(Context context) {
        return m33037x0(context) ? 1 : 5;
    }

    /* JADX INFO: renamed from: a1 */
    public static String[] m32977a1(String str, String str2) {
        return str.split(str2, -1);
    }

    /* JADX INFO: renamed from: b */
    public static long m32978b(long j3, long j4, long j5) {
        long j6 = j3 + j4;
        return ((j3 ^ j6) & (j4 ^ j6)) < 0 ? j5 : j6;
    }

    /* JADX INFO: renamed from: b0 */
    public static long m32979b0(long j3, float f3) {
        return f3 == 1.0f ? j3 : Math.round(j3 * ((double) f3));
    }

    /* JADX INFO: renamed from: b1 */
    public static String[] m32980b1(String str, String str2) {
        return str.split(str2, 2);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m32981c(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: c0 */
    public static long m32982c0(long j3) {
        return j3 == C16907C.TIME_UNSET ? System.currentTimeMillis() : j3 + android.os.SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: c1 */
    public static String[] m32983c1(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : m32977a1(str.trim(), "(\\s*,\\s*)");
    }

    /* JADX INFO: renamed from: d */
    public static int m32984d(long[] jArr, long j3, boolean z2, boolean z3) {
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

    /* JADX INFO: renamed from: d0 */
    public static int m32985d0(int i3) {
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

    /* JADX INFO: renamed from: d1 */
    public static ComponentName m32986d1(Context context, Intent intent) {
        return f39943a >= 26 ? context.startForegroundService(intent) : context.startService(intent);
    }

    /* JADX INFO: renamed from: e */
    public static int m32987e(LongArray longArray, long j3, boolean z2, boolean z3) {
        int i3;
        int iM32775c = longArray.m32775c() - 1;
        int i4 = 0;
        while (i4 <= iM32775c) {
            int i5 = (i4 + iM32775c) >>> 1;
            if (longArray.m32774b(i5) < j3) {
                i4 = i5 + 1;
            } else {
                iM32775c = i5 - 1;
            }
        }
        if (z2 && (i3 = iM32775c + 1) < longArray.m32775c() && longArray.m32774b(i3) == j3) {
            return i3;
        }
        if (z3 && iM32775c == -1) {
            return 0;
        }
        return iM32775c;
    }

    /* JADX INFO: renamed from: e0 */
    public static Format m32988e0(int i3, int i4, int i5) {
        return new Format.Builder().m31909i0(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_RAW).m31885K(i4).m31910j0(i5).m31903c0(i3).m31882H();
    }

    /* JADX INFO: renamed from: e1 */
    public static long m32989e1(long j3, long j4, long j5) {
        long j6 = j3 - j4;
        return ((j3 ^ j6) & (j4 ^ j3)) < 0 ? j5 : j6;
    }

    /* JADX INFO: renamed from: f */
    public static int m32990f(List list, Comparable comparable, boolean z2, boolean z3) {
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

    /* JADX INFO: renamed from: f0 */
    public static int m32991f0(int i3, int i4) {
        if (i3 != 2) {
            if (i3 == 3) {
                return i4;
            }
            if (i3 != 4) {
                if (i3 != 268435456) {
                    if (i3 != 536870912) {
                        if (i3 != 805306368) {
                            if (i3 != 1342177280) {
                                if (i3 != 1610612736) {
                                    throw new IllegalArgumentException();
                                }
                            }
                        }
                    }
                    return i4 * 3;
                }
            }
            return i4 * 4;
        }
        return i4 * 2;
    }

    /* JADX INFO: renamed from: f1 */
    public static boolean m32992f1(SQLiteDatabase sQLiteDatabase, String str) {
        return DatabaseUtils.queryNumEntries(sQLiteDatabase, "sqlite_master", "tbl_name = ?", new String[]{str}) > 0;
    }

    /* JADX INFO: renamed from: g */
    public static int m32993g(int[] iArr, int i3, boolean z2, boolean z3) {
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

    /* JADX INFO: renamed from: g0 */
    public static long m32994g0(long j3, float f3) {
        return f3 == 1.0f ? j3 : Math.round(j3 / ((double) f3));
    }

    /* JADX INFO: renamed from: g1 */
    public static byte[] m32995g1(InputStream inputStream) throws IOException {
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

    /* JADX INFO: renamed from: h */
    public static int m32996h(long[] jArr, long j3, boolean z2, boolean z3) {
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

    /* JADX INFO: renamed from: h0 */
    public static int m32997h0(int i3) {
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

    /* JADX INFO: renamed from: h1 */
    public static float m32998h1(byte[] bArr) {
        Assertions.m32640a(bArr.length == 4);
        return Float.intBitsToFloat((bArr[3] & 255) | (bArr[0] << com.applovin.exoplayer2.common.base.Ascii.CAN) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8));
    }

    /* JADX INFO: renamed from: i */
    public static Object m32999i(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: i0 */
    public static String[] m33000i0() {
        String[] strArrM33003j0 = m33003j0();
        for (int i3 = 0; i3 < strArrM33003j0.length; i3++) {
            strArrM33003j0[i3] = m32940I0(strArrM33003j0[i3]);
        }
        return strArrM33003j0;
    }

    /* JADX INFO: renamed from: i1 */
    public static String m33001i1(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i3 = 0; i3 < bArr.length; i3++) {
            sb.append(Character.forDigit((bArr[i3] >> 4) & 15, 16));
            sb.append(Character.forDigit(bArr[i3] & com.applovin.exoplayer2.common.base.Ascii.f52489SI, 16));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: j */
    public static Object[] m33002j(Object[] objArr) {
        return objArr;
    }

    /* JADX INFO: renamed from: j0 */
    private static String[] m33003j0() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        return f39943a >= 24 ? m33006k0(configuration) : new String[]{m32971Y(configuration.locale)};
    }

    /* JADX INFO: renamed from: j1 */
    public static int m33004j1(byte[] bArr) {
        Assertions.m32640a(bArr.length == 4);
        return bArr[3] | (bArr[0] << com.applovin.exoplayer2.common.base.Ascii.CAN) | (bArr[1] << com.applovin.exoplayer2.common.base.Ascii.DLE) | (bArr[2] << 8);
    }

    /* JADX INFO: renamed from: k */
    public static int m33005k(int i3, int i4) {
        return ((i3 + i4) - 1) / i4;
    }

    /* JADX INFO: renamed from: k0 */
    private static String[] m33006k0(Configuration configuration) {
        return m32977a1(configuration.getLocales().toLanguageTags(), StringUtils.COMMA);
    }

    /* JADX INFO: renamed from: k1 */
    public static long m33007k1(int i3, int i4) {
        return m33010l1(i4) | (m33010l1(i3) << 32);
    }

    /* JADX INFO: renamed from: l */
    public static long m33008l(long j3, long j4) {
        return ((j3 + j4) - 1) / j4;
    }

    /* JADX INFO: renamed from: l0 */
    private static String m33009l0(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e3) {
            Log.m32762d("Util", "Failed to read system property " + str, e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: l1 */
    public static long m33010l1(int i3) {
        return ((long) i3) & 4294967295L;
    }

    /* JADX INFO: renamed from: m */
    public static void m33011m(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: m0 */
    public static String m33012m0(int i3) {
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
            case 6:
                return "camera motion";
            default:
                if (i3 < 10000) {
                    return "?";
                }
                return "custom (" + i3 + ")";
        }
    }

    /* JADX INFO: renamed from: m1 */
    public static String m33013m1(String str) {
        int length = str.length();
        int iEnd = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (str.charAt(i4) == '%') {
                i3++;
            }
        }
        if (i3 == 0) {
            return str;
        }
        int i5 = length - (i3 * 2);
        StringBuilder sb = new StringBuilder(i5);
        Matcher matcher = f39952j.matcher(str);
        while (i3 > 0 && matcher.find()) {
            char c3 = (char) Integer.parseInt((String) Assertions.m32644e(matcher.group(1)), 16);
            sb.append((CharSequence) str, iEnd, matcher.start());
            sb.append(c3);
            iEnd = matcher.end();
            i3--;
        }
        if (iEnd < length) {
            sb.append((CharSequence) str, iEnd, length);
        }
        if (sb.length() != i5) {
            return null;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: n */
    public static int m33014n(long j3, long j4) {
        if (j3 < j4) {
            return -1;
        }
        return j3 == j4 ? 0 : 1;
    }

    /* JADX INFO: renamed from: n0 */
    public static String m33015n0(Context context, String str) {
        String str2;
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "?";
        }
        return str + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + str2 + " (Linux;Android " + Build.VERSION.RELEASE + ") AndroidXMedia3/1.2.1";
    }

    /* JADX INFO: renamed from: n1 */
    public static long m33016n1(long j3) {
        return (j3 == C16907C.TIME_UNSET || j3 == Long.MIN_VALUE) ? j3 : j3 / 1000;
    }

    /* JADX INFO: renamed from: o */
    public static float m33017o(float f3, float f4, float f5) {
        return Math.max(f4, Math.min(f3, f5));
    }

    /* JADX INFO: renamed from: o0 */
    public static byte[] m33018o0(String str) {
        return str.getBytes(Charsets.f85968c);
    }

    /* JADX INFO: renamed from: o1 */
    public static void m33019o1(Parcel parcel, boolean z2) {
        parcel.writeInt(z2 ? 1 : 0);
    }

    /* JADX INFO: renamed from: p */
    public static int m33020p(int i3, int i4, int i5) {
        return Math.max(i4, Math.min(i3, i5));
    }

    /* JADX INFO: renamed from: p0 */
    public static int m33021p0(Uri uri) {
        int iM33023q0;
        String scheme = uri.getScheme();
        if (scheme != null && Ascii.m79165a("rtsp", scheme)) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return 4;
        }
        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
        if (iLastIndexOf >= 0 && (iM33023q0 = m33023q0(lastPathSegment.substring(iLastIndexOf + 1))) != 4) {
            return iM33023q0;
        }
        Matcher matcher = f39953k.matcher((CharSequence) Assertions.m32644e(uri.getPath()));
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

    /* JADX INFO: renamed from: q */
    public static long m33022q(long j3, long j4, long j5) {
        return Math.max(j4, Math.min(j3, j5));
    }

    /* JADX INFO: renamed from: q0 */
    public static int m33023q0(String str) {
        String strM79169e = Ascii.m79169e(str);
        strM79169e.hashCode();
        switch (strM79169e) {
            case "ism":
            case "isml":
                return 1;
            case "mpd":
                return 0;
            case "m3u8":
                return 2;
            default:
                return 4;
        }
    }

    /* JADX INFO: renamed from: r */
    public static boolean m33024r(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (m32981c(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r0 */
    public static int m33025r0(Uri uri, String str) {
        if (str == null) {
            return m33021p0(uri);
        }
        switch (str) {
            case "application/x-mpegURL":
                return 2;
            case "application/vnd.ms-sstr+xml":
                return 1;
            case "application/dash+xml":
                return 0;
            case "application/x-rtsp":
                return 3;
            default:
                return 4;
        }
    }

    /* JADX INFO: renamed from: s */
    public static int m33026s(byte[] bArr, int i3, int i4, int i5) {
        while (i3 < i4) {
            i5 = f39957o[((i5 >>> 24) ^ (bArr[i3] & 255)) & 255] ^ (i5 << 8);
            i3++;
        }
        return i5;
    }

    /* JADX INFO: renamed from: s0 */
    public static boolean m33027s0(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, Inflater inflater) {
        if (parsableByteArray.m32854a() <= 0) {
            return false;
        }
        if (parsableByteArray2.m32855b() < parsableByteArray.m32854a()) {
            parsableByteArray2.m32856c(parsableByteArray.m32854a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(parsableByteArray.m32857e(), parsableByteArray.m32858f(), parsableByteArray.m32854a());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(parsableByteArray2.m32857e(), iInflate, parsableByteArray2.m32855b() - iInflate);
                if (inflater.finished()) {
                    parsableByteArray2.m32851T(iInflate);
                    inflater.reset();
                    return true;
                }
                if (!inflater.needsDictionary() && !inflater.needsInput()) {
                    if (iInflate == parsableByteArray2.m32855b()) {
                        parsableByteArray2.m32856c(parsableByteArray2.m32855b() * 2);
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

    /* JADX INFO: renamed from: t */
    public static int m33028t(byte[] bArr, int i3, int i4, int i5) {
        while (i3 < i4) {
            i5 = f39958p[i5 ^ (bArr[i3] & 255)];
            i3++;
        }
        return i5;
    }

    /* JADX INFO: renamed from: t0 */
    public static String m33029t0(int i3) {
        return Integer.toString(i3, 36);
    }

    /* JADX INFO: renamed from: u */
    public static Handler m33030u(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    /* JADX INFO: renamed from: u0 */
    public static boolean m33031u0(Context context) {
        return f39943a >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    /* JADX INFO: renamed from: v */
    public static Handler m33032v() {
        return m33034w(null);
    }

    /* JADX INFO: renamed from: v0 */
    public static boolean m33033v0(int i3) {
        return i3 == 536870912 || i3 == 1342177280 || i3 == 805306368 || i3 == 1610612736 || i3 == 4;
    }

    /* JADX INFO: renamed from: w */
    public static Handler m33034w(Handler.Callback callback) {
        return m33030u((Looper) Assertions.m32648i(Looper.myLooper()), callback);
    }

    /* JADX INFO: renamed from: w0 */
    public static boolean m33035w0(int i3) {
        return i3 == 3 || i3 == 2 || i3 == 268435456 || i3 == 536870912 || i3 == 1342177280 || i3 == 805306368 || i3 == 1610612736 || i3 == 4;
    }

    /* JADX INFO: renamed from: x */
    public static Handler m33036x() {
        return m33038y(null);
    }

    /* JADX INFO: renamed from: x0 */
    public static boolean m33037x0(Context context) {
        int i3 = f39943a;
        if (i3 >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            if (i3 == 30) {
                String str = f39946d;
                if (Ascii.m79165a(str, "moto g(20)") || Ascii.m79165a(str, "rmx3231")) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: y */
    public static Handler m33038y(Handler.Callback callback) {
        return m33030u(m32957R(), callback);
    }

    /* JADX INFO: renamed from: y0 */
    public static boolean m33039y0(int i3) {
        return i3 == 10 || i3 == 13;
    }

    /* JADX INFO: renamed from: z */
    private static HashMap m33040z() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap map = new HashMap(iSOLanguages.length + f39955m.length);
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
            String[] strArr = f39955m;
            if (i3 >= strArr.length) {
                return map;
            }
            map.put(strArr[i3], strArr[i3 + 1]);
            i3 += 2;
        }
    }

    /* JADX INFO: renamed from: z0 */
    public static boolean m33041z0(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || C14170v8.h.f104164b.equals(scheme);
    }
}
