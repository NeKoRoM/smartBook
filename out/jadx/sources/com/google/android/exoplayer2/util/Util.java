package com.google.android.exoplayer2.util;

import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.DrawableRes;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.Player;
import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.android.gms.games.GamesStatusCodes;
import com.google.api.Service;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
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
@Deprecated
public final class Util {

    /* JADX INFO: renamed from: a */
    public static final int f80617a;

    /* JADX INFO: renamed from: b */
    public static final String f80618b;

    /* JADX INFO: renamed from: c */
    public static final String f80619c;

    /* JADX INFO: renamed from: d */
    public static final String f80620d;

    /* JADX INFO: renamed from: e */
    public static final String f80621e;

    /* JADX INFO: renamed from: f */
    public static final byte[] f80622f;

    /* JADX INFO: renamed from: g */
    private static final Pattern f80623g;

    /* JADX INFO: renamed from: h */
    private static final Pattern f80624h;

    /* JADX INFO: renamed from: i */
    private static final Pattern f80625i;

    /* JADX INFO: renamed from: j */
    private static final Pattern f80626j;

    /* JADX INFO: renamed from: k */
    private static HashMap f80627k;

    /* JADX INFO: renamed from: l */
    private static final String[] f80628l;

    /* JADX INFO: renamed from: m */
    private static final String[] f80629m;

    /* JADX INFO: renamed from: n */
    private static final int[] f80630n;

    /* JADX INFO: renamed from: o */
    private static final int[] f80631o;

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    private static final class Api21 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static Drawable m74070a(Context context, Resources resources, @DrawableRes int i3) {
            return resources.getDrawable(i3, context.getTheme());
        }
    }

    static {
        int i3 = Build.VERSION.SDK_INT;
        f80617a = i3;
        String str = Build.DEVICE;
        f80618b = str;
        String str2 = Build.MANUFACTURER;
        f80619c = str2;
        String str3 = Build.MODEL;
        f80620d = str3;
        f80621e = str + ", " + str3 + ", " + str2 + ", " + i3;
        f80622f = new byte[0];
        f80623g = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        f80624h = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f80625i = Pattern.compile("%([A-Fa-f0-9]{2})");
        f80626j = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f80628l = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", ScarConstants.IN_SIGNAL_KEY, "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f80629m = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f80630n = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f80631o = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, InterfaceC13347c3.d.b.f99519j, 119, WebSocketProtocol.PAYLOAD_SHORT, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, InterfaceC13347c3.c.b.f99504c, InterfaceC13347c3.c.b.f99507f, 144, 151, 158, 153, IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 139, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 133, 168, 175, 166, 161, 180, 179, 186, PsExtractor.PRIVATE_STREAM_1, 199, PsExtractor.AUDIO_STREAM, InterfaceC13347c3.c.b.f99503b, InterfaceC13347c3.c.b.f99508g, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, TsExtractor.TS_STREAM_TYPE_AC3, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, InterfaceC13347c3.d.b.f99518i, 104, 97, 102, BuildConfig.API_LEVEL, 116, 125, 122, 137, 142, TsExtractor.TS_STREAM_TYPE_E_AC3, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, PsExtractor.VIDEO_STREAM_MASK, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, InterfaceC13347c3.d.b.f99517h, InterfaceC13347c3.d.b.f99513d, 96, 117, IronSourceConstants.FIRST_INSTANCE_RESULT, 123, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, InterfaceC13347c3.d.b.f99516g, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 145, 152, 159, TsExtractor.TS_STREAM_TYPE_DTS, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, InterfaceC13347c3.c.b.f99505d, 230, 225, 232, 239, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 253, 244, 243};
    }

    /* JADX INFO: renamed from: A */
    private static HashMap m73957A() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap map = new HashMap(iSOLanguages.length + f80628l.length);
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
            String[] strArr = f80628l;
            if (i3 >= strArr.length) {
                return map;
            }
            map.put(strArr[i3], strArr[i3 + 1]);
            i3 += 2;
        }
    }

    /* JADX INFO: renamed from: A0 */
    public static void m73958A0(List list, int i3, int i4, int i5) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i6 = (i4 - i3) - 1; i6 >= 0; i6--) {
            arrayDeque.addFirst(list.remove(i3 + i6));
        }
        list.addAll(Math.min(i5, list.size()), arrayDeque);
    }

    /* JADX INFO: renamed from: B */
    public static long m73959B(long j3, int i3) {
        return m74042m(j3 * ((long) i3), 1000000L);
    }

    /* JADX INFO: renamed from: B0 */
    public static long m73960B0(long j3) {
        return (j3 == C16907C.TIME_UNSET || j3 == Long.MIN_VALUE) ? j3 : j3 * 1000;
    }

    /* JADX INFO: renamed from: C */
    public static Uri m73961C(Uri uri) {
        String path = uri.getPath();
        if (path == null) {
            return uri;
        }
        Matcher matcher = f80626j.matcher(path);
        return (matcher.matches() && matcher.group(1) == null) ? Uri.withAppendedPath(uri, "Manifest") : uri;
    }

    /* JADX INFO: renamed from: C0 */
    public static ExecutorService m73962C0(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.google.android.exoplayer2.util.e
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return Util.m74065x0(str, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: D */
    public static String m73963D(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* JADX INFO: renamed from: D0 */
    public static String m73964D0(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals(C16907C.LANGUAGE_UNDETERMINED)) {
            str = strReplace;
        }
        String strM79169e = Ascii.m79169e(str);
        String str2 = m74000V0(strM79169e, "-")[0];
        if (f80627k == null) {
            f80627k = m73957A();
        }
        String str3 = (String) f80627k.get(str2);
        if (str3 != null) {
            strM79169e = str3 + strM79169e.substring(str2.length());
            str2 = str3;
        }
        return ("no".equals(str2) || "i".equals(str2) || "zh".equals(str2)) ? m74069z0(strM79169e) : strM79169e;
    }

    /* JADX INFO: renamed from: E */
    public static String m73965E(byte[] bArr) {
        return new String(bArr, Charsets.f85968c);
    }

    /* JADX INFO: renamed from: E0 */
    public static Object[] m73966E0(Object[] objArr, Object obj) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        objArrCopyOf[objArr.length] = obj;
        return m74038k(objArrCopyOf);
    }

    /* JADX INFO: renamed from: F */
    public static String m73967F(byte[] bArr, int i3, int i4) {
        return new String(bArr, i3, i4, Charsets.f85968c);
    }

    /* JADX INFO: renamed from: F0 */
    public static Object[] m73968F0(Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + objArr2.length);
        System.arraycopy(objArr2, 0, objArrCopyOf, objArr.length, objArr2.length);
        return objArrCopyOf;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x0015 A[RETURN] */
    /* JADX INFO: renamed from: G */
    public static int m73969G(int i3) {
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
                if (f80617a >= 32) {
                    return 737532;
                }
                return 6396;
            case 12:
                return 743676;
        }
    }

    /* JADX INFO: renamed from: G0 */
    public static Object[] m73970G0(Object[] objArr, int i3) {
        Assertions.m73582a(i3 <= objArr.length);
        return Arrays.copyOf(objArr, i3);
    }

    /* JADX INFO: renamed from: H */
    public static Player.Commands m73971H(Player player, Player.Commands commands) {
        boolean zIsPlayingAd = player.isPlayingAd();
        boolean zIsCurrentMediaItemSeekable = player.isCurrentMediaItemSeekable();
        boolean zHasPreviousMediaItem = player.hasPreviousMediaItem();
        boolean zHasNextMediaItem = player.hasNextMediaItem();
        boolean zIsCurrentMediaItemLive = player.isCurrentMediaItemLive();
        boolean zIsCurrentMediaItemDynamic = player.isCurrentMediaItemDynamic();
        boolean zM68261u = player.getCurrentTimeline().m68261u();
        boolean z2 = false;
        Player.Commands.Builder builderM68010c = new Player.Commands.Builder().m68009b(commands).m68010c(4, !zIsPlayingAd).m68010c(5, zIsCurrentMediaItemSeekable && !zIsPlayingAd).m68010c(6, zHasPreviousMediaItem && !zIsPlayingAd).m68010c(7, !zM68261u && (zHasPreviousMediaItem || !zIsCurrentMediaItemLive || zIsCurrentMediaItemSeekable) && !zIsPlayingAd).m68010c(8, zHasNextMediaItem && !zIsPlayingAd).m68010c(9, !zM68261u && (zHasNextMediaItem || (zIsCurrentMediaItemLive && zIsCurrentMediaItemDynamic)) && !zIsPlayingAd).m68010c(10, !zIsPlayingAd).m68010c(11, zIsCurrentMediaItemSeekable && !zIsPlayingAd);
        if (zIsCurrentMediaItemSeekable && !zIsPlayingAd) {
            z2 = true;
        }
        return builderM68010c.m68010c(12, z2).m68011d();
    }

    /* JADX INFO: renamed from: H0 */
    public static Object[] m73972H0(Object[] objArr, int i3, int i4) {
        Assertions.m73582a(i3 >= 0);
        Assertions.m73582a(i4 <= objArr.length);
        return Arrays.copyOfRange(objArr, i3, i4);
    }

    /* JADX INFO: renamed from: I */
    public static int m73973I(ByteBuffer byteBuffer, int i3) {
        int i4 = byteBuffer.getInt(i3);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i4 : Integer.reverseBytes(i4);
    }

    /* JADX INFO: renamed from: I0 */
    public static long m73974I0(String str) throws ParserException {
        Matcher matcher = f80623g.matcher(str);
        if (!matcher.matches()) {
            throw ParserException.m67974a("Invalid date/time format: " + str, null);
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

    /* JADX INFO: renamed from: J */
    public static byte[] m73975J(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i3 * 2;
            bArr[i3] = (byte) ((Character.digit(str.charAt(i4), 16) << 4) + Character.digit(str.charAt(i4 + 1), 16));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: J0 */
    public static long m73976J0(String str) {
        Matcher matcher = f80624h.matcher(str);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(str) * 3600.0d * 1000.0d);
        }
        boolean zIsEmpty = TextUtils.isEmpty(matcher.group(1));
        String strGroup = matcher.group(3);
        double d3 = strGroup != null ? Double.parseDouble(strGroup) * 3.1556908E7d : 0.0d;
        String strGroup2 = matcher.group(5);
        double d4 = d3 + (strGroup2 != null ? Double.parseDouble(strGroup2) * 2629739.0d : 0.0d);
        String strGroup3 = matcher.group(7);
        double d5 = d4 + (strGroup3 != null ? Double.parseDouble(strGroup3) * 86400.0d : 0.0d);
        String strGroup4 = matcher.group(10);
        double d6 = d5 + (strGroup4 != null ? Double.parseDouble(strGroup4) * 3600.0d : 0.0d);
        String strGroup5 = matcher.group(12);
        double d7 = d6 + (strGroup5 != null ? Double.parseDouble(strGroup5) * 60.0d : 0.0d);
        String strGroup6 = matcher.group(14);
        long j3 = (long) ((d7 + (strGroup6 != null ? Double.parseDouble(strGroup6) : 0.0d)) * 1000.0d);
        return !zIsEmpty ? -j3 : j3;
    }

    /* JADX INFO: renamed from: K */
    public static int m73977K(String str, int i3) {
        int i4 = 0;
        for (String str2 : m74002W0(str)) {
            if (i3 == MimeTypes.m73776m(str2)) {
                i4++;
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: K0 */
    public static boolean m73978K0(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    /* JADX INFO: renamed from: L */
    public static String m73979L(String str, int i3) {
        String[] strArrM74002W0 = m74002W0(str);
        if (strArrM74002W0.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrM74002W0) {
            if (i3 == MimeTypes.m73776m(str2)) {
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

    /* JADX INFO: renamed from: L0 */
    public static boolean m73980L0(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    /* JADX INFO: renamed from: M */
    public static String m73981M(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < objArr.length; i3++) {
            sb.append(objArr[i3].getClass().getSimpleName());
            if (i3 < objArr.length - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: M0 */
    public static void m73982M0(List list, int i3, int i4) {
        if (i3 < 0 || i4 > list.size() || i3 > i4) {
            throw new IllegalArgumentException();
        }
        if (i3 != i4) {
            list.subList(i3, i4).clear();
        }
    }

    /* JADX INFO: renamed from: N */
    public static Looper m73983N() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: N0 */
    public static long m73984N0(long j3, int i3) {
        return (j3 * 1000000) / ((long) i3);
    }

    /* JADX INFO: renamed from: O */
    public static Locale m73985O() {
        return f80617a >= 24 ? Locale.getDefault(Locale.Category.DISPLAY) : Locale.getDefault();
    }

    /* JADX INFO: renamed from: O0 */
    public static long m73986O0(long j3, long j4, long j5) {
        if (j5 >= j4 && j5 % j4 == 0) {
            return j3 / (j5 / j4);
        }
        if (j5 < j4 && j4 % j5 == 0) {
            return j3 * (j4 / j5);
        }
        return (long) (j3 * (j4 / j5));
    }

    /* JADX INFO: renamed from: P */
    public static Drawable m73987P(Context context, Resources resources, int i3) {
        return f80617a >= 21 ? Api21.m74070a(context, resources, i3) : resources.getDrawable(i3);
    }

    /* JADX INFO: renamed from: P0 */
    public static long[] m73988P0(List list, long j3, long j4) {
        int size = list.size();
        long[] jArr = new long[size];
        int i3 = 0;
        if (j4 >= j3 && j4 % j3 == 0) {
            long j5 = j4 / j3;
            while (i3 < size) {
                jArr[i3] = ((Long) list.get(i3)).longValue() / j5;
                i3++;
            }
        } else if (j4 >= j3 || j3 % j4 != 0) {
            double d3 = j3 / j4;
            while (i3 < size) {
                jArr[i3] = (long) (((Long) list.get(i3)).longValue() * d3);
                i3++;
            }
        } else {
            long j6 = j3 / j4;
            while (i3 < size) {
                jArr[i3] = ((Long) list.get(i3)).longValue() * j6;
                i3++;
            }
        }
        return jArr;
    }

    /* JADX INFO: renamed from: Q */
    public static int m73989Q(int i3) {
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

    /* JADX INFO: renamed from: Q0 */
    public static void m73990Q0(long[] jArr, long j3, long j4) {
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

    /* JADX INFO: renamed from: R */
    public static int m73991R(String str) {
        String[] strArrM73998U0;
        int length;
        if (str == null || (length = (strArrM73998U0 = m73998U0(str, "_")).length) < 2) {
            return 0;
        }
        String str2 = strArrM73998U0[length - 1];
        boolean z2 = length >= 3 && "neg".equals(strArrM73998U0[length - 2]);
        try {
            int i3 = Integer.parseInt((String) Assertions.m73586e(str2));
            return z2 ? -i3 : i3;
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: R0 */
    public static boolean m73992R0(Player player) {
        return player == null || !player.getPlayWhenReady() || player.getPlaybackState() == 1 || player.getPlaybackState() == 4;
    }

    /* JADX INFO: renamed from: S */
    public static String m73993S(int i3) {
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

    /* JADX INFO: renamed from: S0 */
    public static void m73994S0(Throwable th) throws Throwable {
        m73996T0(th);
    }

    /* JADX INFO: renamed from: T */
    public static String m73995T(Locale locale) {
        return f80617a >= 21 ? m73997U(locale) : locale.toString();
    }

    /* JADX INFO: renamed from: T0 */
    private static void m73996T0(Throwable th) throws Throwable {
        throw th;
    }

    /* JADX INFO: renamed from: U */
    private static String m73997U(Locale locale) {
        return locale.toLanguageTag();
    }

    /* JADX INFO: renamed from: U0 */
    public static String[] m73998U0(String str, String str2) {
        return str.split(str2, -1);
    }

    /* JADX INFO: renamed from: V */
    public static int m73999V(Context context, String str, boolean z2) {
        return (f80617a < 29 || context.getApplicationContext().getApplicationInfo().targetSdkVersion < 29) ? 1 : 5;
    }

    /* JADX INFO: renamed from: V0 */
    public static String[] m74000V0(String str, String str2) {
        return str.split(str2, 2);
    }

    /* JADX INFO: renamed from: W */
    public static long m74001W(long j3, float f3) {
        return f3 == 1.0f ? j3 : Math.round(j3 * ((double) f3));
    }

    /* JADX INFO: renamed from: W0 */
    public static String[] m74002W0(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : m73998U0(str.trim(), "(\\s*,\\s*)");
    }

    /* JADX INFO: renamed from: X */
    public static long m74003X(long j3) {
        return j3 == C16907C.TIME_UNSET ? System.currentTimeMillis() : j3 + android.os.SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: X0 */
    public static ComponentName m74004X0(Context context, Intent intent) {
        return f80617a >= 26 ? context.startForegroundService(intent) : context.startService(intent);
    }

    /* JADX INFO: renamed from: Y */
    public static int m74005Y(int i3) {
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

    /* JADX INFO: renamed from: Y0 */
    public static long m74006Y0(long j3, long j4, long j5) {
        long j6 = j3 - j4;
        return ((j3 ^ j6) & (j4 ^ j3)) < 0 ? j5 : j6;
    }

    /* JADX INFO: renamed from: Z */
    public static Format m74007Z(int i3, int i4, int i5) {
        return new Format.Builder().m67634g0(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_RAW).m67611J(i4).m67635h0(i5).m67628a0(i3).m67608G();
    }

    /* JADX INFO: renamed from: Z0 */
    public static boolean m74008Z0(SQLiteDatabase sQLiteDatabase, String str) {
        return DatabaseUtils.queryNumEntries(sQLiteDatabase, "sqlite_master", "tbl_name = ?", new String[]{str}) > 0;
    }

    /* JADX INFO: renamed from: a0 */
    public static int m74010a0(int i3, int i4) {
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

    /* JADX INFO: renamed from: a1 */
    public static byte[] m74011a1(InputStream inputStream) throws IOException {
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

    /* JADX INFO: renamed from: b */
    public static long m74012b(long j3, long j4, long j5) {
        long j6 = j3 + j4;
        return ((j3 ^ j6) & (j4 ^ j6)) < 0 ? j5 : j6;
    }

    /* JADX INFO: renamed from: b0 */
    public static long m74013b0(long j3, float f3) {
        return f3 == 1.0f ? j3 : Math.round(j3 / ((double) f3));
    }

    /* JADX INFO: renamed from: b1 */
    public static float m74014b1(byte[] bArr) {
        Assertions.m73582a(bArr.length == 4);
        return Float.intBitsToFloat((bArr[3] & 255) | (bArr[0] << com.applovin.exoplayer2.common.base.Ascii.CAN) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8));
    }

    /* JADX INFO: renamed from: c */
    public static boolean m74015c(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: c0 */
    public static int m74016c0(int i3) {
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

    /* JADX INFO: renamed from: c1 */
    public static String m74017c1(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i3 = 0; i3 < bArr.length; i3++) {
            sb.append(Character.forDigit((bArr[i3] >> 4) & 15, 16));
            sb.append(Character.forDigit(bArr[i3] & com.applovin.exoplayer2.common.base.Ascii.f52489SI, 16));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static int m74018d(List list, Comparable comparable, boolean z2, boolean z3) {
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

    /* JADX INFO: renamed from: d0 */
    public static String m74019d0(StringBuilder sb, Formatter formatter, long j3) {
        long j4 = j3 == C16907C.TIME_UNSET ? 0L : j3;
        String str = j4 < 0 ? "-" : "";
        long jAbs = (Math.abs(j4) + 500) / 1000;
        long j5 = jAbs % 60;
        long j6 = (jAbs / 60) % 60;
        long j7 = jAbs / 3600;
        sb.setLength(0);
        return j7 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j7), Long.valueOf(j6), Long.valueOf(j5)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j6), Long.valueOf(j5)).toString();
    }

    /* JADX INFO: renamed from: d1 */
    public static int m74020d1(byte[] bArr) {
        Assertions.m73582a(bArr.length == 4);
        return bArr[3] | (bArr[0] << com.applovin.exoplayer2.common.base.Ascii.CAN) | (bArr[1] << com.applovin.exoplayer2.common.base.Ascii.DLE) | (bArr[2] << 8);
    }

    /* JADX INFO: renamed from: e */
    public static int m74021e(long[] jArr, long j3, boolean z2, boolean z3) {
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

    /* JADX INFO: renamed from: e0 */
    public static String[] m74022e0() {
        String[] strArrM74025f0 = m74025f0();
        for (int i3 = 0; i3 < strArrM74025f0.length; i3++) {
            strArrM74025f0[i3] = m73964D0(strArrM74025f0[i3]);
        }
        return strArrM74025f0;
    }

    /* JADX INFO: renamed from: e1 */
    public static long m74023e1(int i3, int i4) {
        return m74026f1(i4) | (m74026f1(i3) << 32);
    }

    /* JADX INFO: renamed from: f */
    public static int m74024f(LongArray longArray, long j3, boolean z2, boolean z3) {
        int i3;
        int iM73750c = longArray.m73750c() - 1;
        int i4 = 0;
        while (i4 <= iM73750c) {
            int i5 = (i4 + iM73750c) >>> 1;
            if (longArray.m73749b(i5) < j3) {
                i4 = i5 + 1;
            } else {
                iM73750c = i5 - 1;
            }
        }
        if (z2 && (i3 = iM73750c + 1) < longArray.m73750c() && longArray.m73749b(i3) == j3) {
            return i3;
        }
        if (z3 && iM73750c == -1) {
            return 0;
        }
        return iM73750c;
    }

    /* JADX INFO: renamed from: f0 */
    private static String[] m74025f0() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        return f80617a >= 24 ? m74028g0(configuration) : new String[]{m73995T(configuration.locale)};
    }

    /* JADX INFO: renamed from: f1 */
    public static long m74026f1(int i3) {
        return ((long) i3) & 4294967295L;
    }

    /* JADX INFO: renamed from: g */
    public static int m74027g(List list, Comparable comparable, boolean z2, boolean z3) {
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

    /* JADX INFO: renamed from: g0 */
    private static String[] m74028g0(Configuration configuration) {
        return m73998U0(configuration.getLocales().toLanguageTags(), StringUtils.COMMA);
    }

    /* JADX INFO: renamed from: g1 */
    public static String m74029g1(String str) {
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
        Matcher matcher = f80625i.matcher(str);
        while (i3 > 0 && matcher.find()) {
            char c3 = (char) Integer.parseInt((String) Assertions.m73586e(matcher.group(1)), 16);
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

    /* JADX INFO: renamed from: h */
    public static int m74030h(int[] iArr, int i3, boolean z2, boolean z3) {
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

    /* JADX INFO: renamed from: h0 */
    public static String m74031h0(int i3) {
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

    /* JADX INFO: renamed from: h1 */
    public static long m74032h1(long j3) {
        return (j3 == C16907C.TIME_UNSET || j3 == Long.MIN_VALUE) ? j3 : j3 / 1000;
    }

    /* JADX INFO: renamed from: i */
    public static int m74033i(long[] jArr, long j3, boolean z2, boolean z3) {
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

    /* JADX INFO: renamed from: i0 */
    public static byte[] m74034i0(String str) {
        return str.getBytes(Charsets.f85968c);
    }

    /* JADX INFO: renamed from: i1 */
    public static void m74035i1(Parcel parcel, boolean z2) {
        parcel.writeInt(z2 ? 1 : 0);
    }

    /* JADX INFO: renamed from: j */
    public static Object m74036j(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: j0 */
    public static boolean m74037j0(Player player) {
        if (player == null || !player.mo67199k(1)) {
            return false;
        }
        player.pause();
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static Object[] m74038k(Object[] objArr) {
        return objArr;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    /* JADX INFO: renamed from: k0 */
    public static boolean m74039k0(Player player) {
        boolean z2 = false;
        if (player == null) {
            return false;
        }
        int playbackState = player.getPlaybackState();
        if (playbackState != 1 || !player.mo67199k(2)) {
            if (playbackState == 4 && player.mo67199k(4)) {
                player.seekToDefaultPosition();
            }
            if (player.mo67199k(1)) {
                return z2;
            }
            player.play();
            return true;
        }
        player.prepare();
        z2 = true;
        if (player.mo67199k(1)) {
            return z2;
        }
        player.play();
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static int m74040l(int i3, int i4) {
        return ((i3 + i4) - 1) / i4;
    }

    /* JADX INFO: renamed from: l0 */
    public static boolean m74041l0(Player player) {
        return m73992R0(player) ? m74039k0(player) : m74037j0(player);
    }

    /* JADX INFO: renamed from: m */
    public static long m74042m(long j3, long j4) {
        return ((j3 + j4) - 1) / j4;
    }

    /* JADX INFO: renamed from: m0 */
    public static int m74043m0(Uri uri) {
        int iM74045n0;
        String scheme = uri.getScheme();
        if (scheme != null && Ascii.m79165a("rtsp", scheme)) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return 4;
        }
        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
        if (iLastIndexOf >= 0 && (iM74045n0 = m74045n0(lastPathSegment.substring(iLastIndexOf + 1))) != 4) {
            return iM74045n0;
        }
        Matcher matcher = f80626j.matcher((CharSequence) Assertions.m73586e(uri.getPath()));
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

    /* JADX INFO: renamed from: n */
    public static void m74044n(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: n0 */
    public static int m74045n0(String str) {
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

    /* JADX INFO: renamed from: o */
    public static int m74046o(long j3, long j4) {
        if (j3 < j4) {
            return -1;
        }
        return j3 == j4 ? 0 : 1;
    }

    /* JADX INFO: renamed from: o0 */
    public static int m74047o0(Uri uri, String str) {
        if (str == null) {
            return m74043m0(uri);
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

    /* JADX INFO: renamed from: p */
    public static float m74048p(float f3, float f4, float f5) {
        return Math.max(f4, Math.min(f3, f5));
    }

    /* JADX INFO: renamed from: p0 */
    public static boolean m74049p0(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, Inflater inflater) {
        if (parsableByteArray.m73855a() <= 0) {
            return false;
        }
        if (parsableByteArray2.m73856b() < parsableByteArray.m73855a()) {
            parsableByteArray2.m73857c(parsableByteArray.m73855a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(parsableByteArray.m73858e(), parsableByteArray.m73859f(), parsableByteArray.m73855a());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(parsableByteArray2.m73858e(), iInflate, parsableByteArray2.m73856b() - iInflate);
                if (inflater.finished()) {
                    parsableByteArray2.m73852T(iInflate);
                    inflater.reset();
                    return true;
                }
                if (!inflater.needsDictionary() && !inflater.needsInput()) {
                    if (iInflate == parsableByteArray2.m73856b()) {
                        parsableByteArray2.m73857c(parsableByteArray2.m73856b() * 2);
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

    /* JADX INFO: renamed from: q */
    public static int m74050q(int i3, int i4, int i5) {
        return Math.max(i4, Math.min(i3, i5));
    }

    /* JADX INFO: renamed from: q0 */
    public static String m74051q0(int i3) {
        return Integer.toString(i3, 36);
    }

    /* JADX INFO: renamed from: r */
    public static long m74052r(long j3, long j4, long j5) {
        return Math.max(j4, Math.min(j3, j5));
    }

    /* JADX INFO: renamed from: r0 */
    public static boolean m74053r0(Context context) {
        return f80617a >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    /* JADX INFO: renamed from: s */
    public static boolean m74054s(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (m74015c(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s0 */
    public static boolean m74055s0(int i3) {
        return i3 == 536870912 || i3 == 805306368 || i3 == 4;
    }

    /* JADX INFO: renamed from: t */
    public static int m74056t(byte[] bArr, int i3, int i4, int i5) {
        while (i3 < i4) {
            i5 = f80630n[((i5 >>> 24) ^ (bArr[i3] & 255)) & 255] ^ (i5 << 8);
            i3++;
        }
        return i5;
    }

    /* JADX INFO: renamed from: t0 */
    public static boolean m74057t0(int i3) {
        return i3 == 3 || i3 == 2 || i3 == 268435456 || i3 == 536870912 || i3 == 805306368 || i3 == 4;
    }

    /* JADX INFO: renamed from: u */
    public static int m74058u(byte[] bArr, int i3, int i4, int i5) {
        while (i3 < i4) {
            i5 = f80631o[i5 ^ (bArr[i3] & 255)];
            i3++;
        }
        return i5;
    }

    /* JADX INFO: renamed from: u0 */
    public static boolean m74059u0(int i3) {
        return i3 == 10 || i3 == 13;
    }

    /* JADX INFO: renamed from: v */
    public static Handler m74060v(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    /* JADX INFO: renamed from: v0 */
    public static boolean m74061v0(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || C14170v8.h.f104164b.equals(scheme);
    }

    /* JADX INFO: renamed from: w */
    public static Handler m74062w() {
        return m74064x(null);
    }

    /* JADX INFO: renamed from: w0 */
    public static boolean m74063w0(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    /* JADX INFO: renamed from: x */
    public static Handler m74064x(Handler.Callback callback) {
        return m74060v((Looper) Assertions.m73590i(Looper.myLooper()), callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public static /* synthetic */ Thread m74065x0(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    /* JADX INFO: renamed from: y */
    public static Handler m74066y() {
        return m74068z(null);
    }

    /* JADX INFO: renamed from: y0 */
    public static int m74067y0(int[] iArr, int i3) {
        for (int i4 = 0; i4 < iArr.length; i4++) {
            if (iArr[i4] == i3) {
                return i4;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: z */
    public static Handler m74068z(Handler.Callback callback) {
        return m74060v(m73983N(), callback);
    }

    /* JADX INFO: renamed from: z0 */
    private static String m74069z0(String str) {
        int i3 = 0;
        while (true) {
            String[] strArr = f80629m;
            if (i3 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i3])) {
                return strArr[i3 + 1] + str.substring(strArr[i3].length());
            }
            i3 += 2;
        }
    }
}
