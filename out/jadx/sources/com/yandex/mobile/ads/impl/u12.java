package com.yandex.mobile.ads.impl;

import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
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
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okhttp3.internal.p420ws.WebSocketProtocol;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes10.dex */
public final class u12 {

    /* JADX INFO: renamed from: a */
    public static final int f159069a;

    /* JADX INFO: renamed from: b */
    public static final String f159070b;

    /* JADX INFO: renamed from: c */
    public static final String f159071c;

    /* JADX INFO: renamed from: d */
    public static final String f159072d;

    /* JADX INFO: renamed from: e */
    public static final String f159073e;

    /* JADX INFO: renamed from: f */
    public static final byte[] f159074f;

    /* JADX INFO: renamed from: g */
    private static final Pattern f159075g;

    /* JADX INFO: renamed from: h */
    private static final Pattern f159076h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private static HashMap<String, String> f159077i;

    /* JADX INFO: renamed from: j */
    private static final String[] f159078j;

    /* JADX INFO: renamed from: k */
    private static final String[] f159079k;

    /* JADX INFO: renamed from: l */
    private static final int[] f159080l;

    /* JADX INFO: renamed from: m */
    private static final int[] f159081m;

    static {
        int i3 = Build.VERSION.SDK_INT;
        f159069a = i3;
        String str = Build.DEVICE;
        f159070b = str;
        String str2 = Build.MANUFACTURER;
        f159071c = str2;
        String str3 = Build.MODEL;
        f159072d = str3;
        f159073e = str + ", " + str3 + ", " + str2 + ", " + i3;
        f159074f = new byte[0];
        Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f159075g = Pattern.compile("%([A-Fa-f0-9]{2})");
        f159076h = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f159078j = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", ScarConstants.IN_SIGNAL_KEY, "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f159079k = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f159080l = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f159081m = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, InterfaceC13347c3.d.b.f99519j, 119, WebSocketProtocol.PAYLOAD_SHORT, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, InterfaceC13347c3.c.b.f99504c, InterfaceC13347c3.c.b.f99507f, 144, 151, 158, 153, IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 139, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 133, 168, 175, 166, 161, 180, 179, 186, PsExtractor.PRIVATE_STREAM_1, 199, PsExtractor.AUDIO_STREAM, InterfaceC13347c3.c.b.f99503b, InterfaceC13347c3.c.b.f99508g, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, TsExtractor.TS_STREAM_TYPE_AC3, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, InterfaceC13347c3.d.b.f99518i, 104, 97, 102, BuildConfig.API_LEVEL, 116, 125, 122, 137, 142, TsExtractor.TS_STREAM_TYPE_E_AC3, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, PsExtractor.VIDEO_STREAM_MASK, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, InterfaceC13347c3.d.b.f99517h, InterfaceC13347c3.d.b.f99513d, 96, 117, IronSourceConstants.FIRST_INSTANCE_RESULT, 123, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, InterfaceC13347c3.d.b.f99516g, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 145, 152, 159, TsExtractor.TS_STREAM_TYPE_DTS, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, InterfaceC13347c3.c.b.f99505d, 230, 225, 232, 239, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 253, 244, 243};
    }

    /* JADX INFO: renamed from: a */
    public static float m141274a(float f3) {
        return Math.max(0.0f, Math.min(f3, 0.95f));
    }

    /* JADX INFO: renamed from: a */
    public static int m141275a(int i3) {
        if (i3 == 12) {
            return f159069a >= 32 ? 743676 : 0;
        }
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
                int i4 = f159069a;
                return (i4 < 23 && i4 < 21) ? 0 : 6396;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m141276a(int i3, int i4) {
        return ((i3 + i4) - 1) / i4;
    }

    /* JADX INFO: renamed from: a */
    public static int m141277a(int i3, int i4, byte[] bArr) {
        int i5 = 0;
        while (i3 < i4) {
            i5 = f159081m[i5 ^ (bArr[i3] & 255)];
            i3++;
        }
        return i5;
    }

    /* JADX INFO: renamed from: a */
    public static int m141278a(int i3, byte[] bArr) {
        int i4 = -1;
        for (int i5 = 0; i5 < i3; i5++) {
            i4 = f159080l[((i4 >>> 24) ^ (bArr[i5] & 255)) & 255] ^ (i4 << 8);
        }
        return i4;
    }

    @RequiresApi
    /* JADX INFO: renamed from: a */
    public static int m141279a(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return -1;
        }
        return audioManager.generateAudioSessionId();
    }

    /* JADX INFO: renamed from: a */
    public static int m141280a(Uri uri, @Nullable String str) {
        int i3;
        if (str != null) {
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
        String scheme = uri.getScheme();
        if (scheme != null && C21863je.m137754a(scheme)) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment != null) {
            int iLastIndexOf = lastPathSegment.lastIndexOf(46);
            if (iLastIndexOf >= 0) {
                String strM137755b = C21863je.m137755b(lastPathSegment.substring(iLastIndexOf + 1));
                strM137755b.getClass();
                switch (strM137755b.hashCode()) {
                    case 104579:
                        if (strM137755b.equals("ism")) {
                        }
                        break;
                    case 108321:
                        if (strM137755b.equals("mpd")) {
                        }
                        break;
                    case 3242057:
                        if (strM137755b.equals("isml")) {
                        }
                        break;
                    case 3299913:
                        if (strM137755b.equals("m3u8")) {
                        }
                        break;
                }
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Switch insn not found in header
                    	at java.base/java.util.Objects.requireNonNull(Objects.java:246)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                    	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                    */
                /*
                    Method dump skipped, instruction units count: 282
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.yandex.mobile.ads.impl.u12.m141280a(android.net.Uri, java.lang.String):int");
            }

            /* JADX INFO: renamed from: a */
            public static int m141281a(qo0 qo0Var, long j3) {
                int iM140104a = qo0Var.m140104a() - 1;
                int i3 = 0;
                while (i3 <= iM140104a) {
                    int i4 = (i3 + iM140104a) >>> 1;
                    if (qo0Var.m140105a(i4) < j3) {
                        i3 = i4 + 1;
                    } else {
                        iM140104a = i4 - 1;
                    }
                }
                int i5 = iM140104a + 1;
                if (i5 < qo0Var.m140104a() && qo0Var.m140105a(i5) == j3) {
                    return i5;
                }
                if (iM140104a == -1) {
                    return 0;
                }
                return iM140104a;
            }

            /* JADX INFO: renamed from: a */
            public static int m141282a(@Nullable String str) {
                String[] strArrSplit;
                int length;
                if (str == null || (length = (strArrSplit = str.split("_", -1)).length) < 2) {
                    return 0;
                }
                String str2 = strArrSplit[length - 1];
                boolean z2 = length >= 3 && "neg".equals(strArrSplit[length - 2]);
                try {
                    str2.getClass();
                    int i3 = Integer.parseInt(str2);
                    return z2 ? -i3 : i3;
                } catch (NumberFormatException unused) {
                    return 0;
                }
            }

            /* JADX INFO: renamed from: a */
            public static int m141283a(List list, Long l2, boolean z2) {
                int i3;
                int iBinarySearch = Collections.binarySearch(list, l2);
                if (iBinarySearch < 0) {
                    i3 = -(iBinarySearch + 2);
                } else {
                    while (true) {
                        int i4 = iBinarySearch - 1;
                        if (i4 < 0 || ((Comparable) list.get(i4)).compareTo(l2) != 0) {
                            break;
                        }
                        iBinarySearch = i4;
                    }
                    i3 = iBinarySearch;
                }
                return z2 ? Math.max(0, i3) : i3;
            }

            /* JADX INFO: renamed from: a */
            public static int m141284a(int[] iArr, int i3, boolean z2, boolean z3) {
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
            public static int m141285a(long[] jArr, long j3, boolean z2) {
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
                return z2 ? iBinarySearch : i3;
            }

            /* JADX INFO: renamed from: a */
            public static long m141286a(long j3) {
                return (j3 == C16907C.TIME_UNSET || j3 == Long.MIN_VALUE) ? j3 : j3 * 1000;
            }

            /* JADX INFO: renamed from: a */
            public static long m141287a(long j3, long j4, long j5) {
                if (j5 >= j4 && j5 % j4 == 0) {
                    return j3 / (j5 / j4);
                }
                if (j5 < j4 && j4 % j5 == 0) {
                    return (j4 / j5) * j3;
                }
                return (long) (j3 * (j4 / j5));
            }

            /* JADX INFO: renamed from: a */
            public static Handler m141288a() {
                return m141289a((Handler.Callback) null);
            }

            /* JADX INFO: renamed from: a */
            public static Handler m141289a(@Nullable Handler.Callback callback) {
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null) {
                    return new Handler(looperMyLooper, callback);
                }
                throw new IllegalStateException();
            }

            /* JADX INFO: renamed from: a */
            public static Handler m141290a(Looper looper, @Nullable Handler.Callback callback) {
                return new Handler(looper, callback);
            }

            @EnsuresNonNull
            /* JADX INFO: renamed from: a */
            public static <T> T m141291a(@Nullable T t2) {
                return t2;
            }

            /* JADX INFO: renamed from: a */
            public static String m141292a(Locale locale) {
                return f159069a >= 21 ? locale.toLanguageTag() : locale.toString();
            }

            /* JADX INFO: renamed from: a */
            public static String m141293a(byte[] bArr) {
                return new String(bArr, C21557em.f152019c);
            }

            /* JADX INFO: renamed from: a */
            public static String m141294a(byte[] bArr, int i3, int i4) {
                return new String(bArr, i3, i4, C21557em.f152019c);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: a */
            public static /* synthetic */ Thread m141295a(String str, Runnable runnable) {
                return new Thread(runnable, str);
            }

            /* JADX INFO: renamed from: a */
            public static void m141296a(Handler handler, Runnable runnable) {
                if (handler.getLooper().getThread().isAlive()) {
                    if (handler.getLooper() == Looper.myLooper()) {
                        runnable.run();
                    } else {
                        handler.post(runnable);
                    }
                }
            }

            /* JADX INFO: renamed from: a */
            public static void m141297a(@Nullable Closeable closeable) {
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (IOException unused) {
                    }
                }
            }

            /* JADX INFO: renamed from: a */
            public static void m141298a(long[] jArr, long j3) {
                int i3 = 0;
                if (j3 >= 1000000 && j3 % 1000000 == 0) {
                    long j4 = j3 / 1000000;
                    while (i3 < jArr.length) {
                        jArr[i3] = jArr[i3] / j4;
                        i3++;
                    }
                    return;
                }
                if (j3 >= 1000000 || 1000000 % j3 != 0) {
                    double d3 = 1000000 / j3;
                    while (i3 < jArr.length) {
                        jArr[i3] = (long) (jArr[i3] * d3);
                        i3++;
                    }
                    return;
                }
                long j5 = 1000000 / j3;
                while (i3 < jArr.length) {
                    jArr[i3] = jArr[i3] * j5;
                    i3++;
                }
            }

            /* JADX INFO: renamed from: a */
            public static boolean m141299a(SQLiteDatabase sQLiteDatabase, String str) {
                return DatabaseUtils.queryNumEntries(sQLiteDatabase, "sqlite_master", "tbl_name = ?", new String[]{str}) > 0;
            }

            /* JADX INFO: renamed from: a */
            public static boolean m141300a(Parcel parcel) {
                return parcel.readInt() != 0;
            }

            /* JADX INFO: renamed from: a */
            public static boolean m141301a(ca1 ca1Var, ca1 ca1Var2, @Nullable Inflater inflater) {
                if (ca1Var.m134753a() <= 0) {
                    return false;
                }
                if (ca1Var2.m134759b() < ca1Var.m134753a()) {
                    ca1Var2.m134755a(ca1Var.m134753a() * 2);
                }
                if (inflater == null) {
                    inflater = new Inflater();
                }
                inflater.setInput(ca1Var.m134762c(), ca1Var.m134763d(), ca1Var.m134753a());
                int iInflate = 0;
                while (true) {
                    try {
                        iInflate += inflater.inflate(ca1Var2.m134762c(), iInflate, ca1Var2.m134759b() - iInflate);
                        if (inflater.finished()) {
                            ca1Var2.m134764d(iInflate);
                            inflater.reset();
                            return true;
                        }
                        if (!inflater.needsDictionary() && !inflater.needsInput()) {
                            if (iInflate == ca1Var2.m134759b()) {
                                ca1Var2.m134755a(ca1Var2.m134759b() * 2);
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
            public static boolean m141302a(@Nullable Object obj, @Nullable Object obj2) {
                if (obj == null) {
                    return obj2 == null;
                }
                return obj.equals(obj2);
            }

            /* JADX INFO: renamed from: a */
            public static Object[] m141303a(int i3, Object[] objArr) {
                if (i3 <= objArr.length) {
                    return Arrays.copyOf(objArr, i3);
                }
                throw new IllegalArgumentException();
            }

            /* JADX INFO: renamed from: a */
            public static Object[] m141304a(Object[] objArr, int i3) {
                if (i3 <= objArr.length) {
                    return Arrays.copyOfRange(objArr, 1, i3);
                }
                throw new IllegalArgumentException();
            }

            /* JADX INFO: renamed from: a */
            public static <T> T[] m141305a(T[] tArr, T[] tArr2) {
                T[] tArr3 = (T[]) Arrays.copyOf(tArr, tArr.length + tArr2.length);
                System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
                return tArr3;
            }

            /* JADX INFO: renamed from: b */
            public static int m141306b(int i3) {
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

            /* JADX INFO: renamed from: b */
            public static int m141307b(int i3, int i4) {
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
            public static int m141308b(long[] jArr, long j3, boolean z2) {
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
                return z2 ? Math.max(0, i3) : i3;
            }

            /* JADX INFO: renamed from: b */
            public static long m141309b(long j3) {
                return (j3 == C16907C.TIME_UNSET || j3 == Long.MIN_VALUE) ? j3 : j3 / 1000;
            }

            /* JADX INFO: renamed from: b */
            public static Handler m141310b() {
                return m141311b((Handler.Callback) null);
            }

            /* JADX INFO: renamed from: b */
            public static Handler m141311b(@Nullable Handler.Callback callback) {
                return new Handler(m141317c(), callback);
            }

            /* JADX INFO: renamed from: b */
            public static String m141312b(@Nullable Context context) {
                TelephonyManager telephonyManager;
                if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                    String networkCountryIso = telephonyManager.getNetworkCountryIso();
                    if (!TextUtils.isEmpty(networkCountryIso)) {
                        return C21863je.m137756c(networkCountryIso);
                    }
                }
                return C21863je.m137756c(Locale.getDefault().getCountry());
            }

            @Nullable
            /* JADX INFO: renamed from: b */
            private static String m141313b(String str) {
                try {
                    Class<?> cls = Class.forName("android.os.SystemProperties");
                    return (String) cls.getMethod("get", String.class).invoke(cls, str);
                } catch (Exception e3) {
                    oo0.m139502a("Util", "Failed to read system property ".concat(str), e3);
                    return null;
                }
            }

            /* JADX INFO: renamed from: c */
            public static int m141315c(int i3) {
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

            /* JADX INFO: renamed from: c */
            public static Point m141316c(Context context) {
                DisplayManager displayManager;
                int i3 = f159069a;
                Display display = (i3 < 17 || (displayManager = (DisplayManager) context.getSystemService(C14170v8.h.f104168d)) == null) ? null : displayManager.getDisplay(0);
                if (display == null) {
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    windowManager.getClass();
                    display = windowManager.getDefaultDisplay();
                }
                if (display.getDisplayId() == 0 && m141321d(context)) {
                    String strM141313b = i3 < 28 ? m141313b("sys.display-size") : m141313b("vendor.display-size");
                    if (!TextUtils.isEmpty(strM141313b)) {
                        try {
                            String[] strArrSplit = strM141313b.trim().split("x", -1);
                            if (strArrSplit.length == 2) {
                                int i4 = Integer.parseInt(strArrSplit[0]);
                                int i5 = Integer.parseInt(strArrSplit[1]);
                                if (i4 > 0 && i5 > 0) {
                                    return new Point(i4, i5);
                                }
                            }
                        } catch (NumberFormatException unused) {
                        }
                        oo0.m139503b("Util", "Invalid display size: " + strM141313b);
                    }
                    if ("Sony".equals(f159071c) && f159072d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                        return new Point(3840, 2160);
                    }
                }
                Point point = new Point();
                int i6 = f159069a;
                if (i6 >= 23) {
                    Display.Mode mode = display.getMode();
                    point.x = mode.getPhysicalWidth();
                    point.y = mode.getPhysicalHeight();
                    return point;
                }
                if (i6 >= 17) {
                    display.getRealSize(point);
                    return point;
                }
                display.getSize(point);
                return point;
            }

            /* JADX INFO: renamed from: c */
            public static Looper m141317c() {
                Looper looperMyLooper = Looper.myLooper();
                return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
            }

            /* JADX INFO: renamed from: c */
            public static byte[] m141318c(String str) {
                return str.getBytes(C21557em.f152019c);
            }

            /* JADX INFO: renamed from: d */
            public static String m141319d(int i3) {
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

            /* JADX INFO: renamed from: d */
            public static ExecutorService m141320d(final String str) {
                return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.yandex.mobile.ads.impl.bu2
                    @Override // java.util.concurrent.ThreadFactory
                    public final Thread newThread(Runnable runnable) {
                        return u12.m141295a(str, runnable);
                    }
                });
            }

            /* JADX INFO: renamed from: d */
            public static boolean m141321d(Context context) {
                UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
                return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
            }

            /* JADX INFO: renamed from: d */
            public static String[] m141322d() {
                Configuration configuration = Resources.getSystem().getConfiguration();
                String[] strArrSplit = f159069a >= 24 ? configuration.getLocales().toLanguageTags().split(StringUtils.COMMA, -1) : new String[]{m141292a(configuration.locale)};
                for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                    strArrSplit[i3] = m141323e(strArrSplit[i3]);
                }
                return strArrSplit;
            }

            /* JADX INFO: renamed from: e */
            public static String m141323e(String str) {
                if (str == null) {
                    return null;
                }
                String strReplace = str.replace('_', '-');
                if (!strReplace.isEmpty() && !strReplace.equals(C16907C.LANGUAGE_UNDETERMINED)) {
                    str = strReplace;
                }
                String strM137755b = C21863je.m137755b(str);
                int i3 = 0;
                String str2 = strM137755b.split("-", 2)[0];
                if (f159077i == null) {
                    String[] iSOLanguages = Locale.getISOLanguages();
                    HashMap<String, String> map = new HashMap<>(iSOLanguages.length + f159078j.length);
                    for (String str3 : iSOLanguages) {
                        try {
                            String iSO3Language = new Locale(str3).getISO3Language();
                            if (!TextUtils.isEmpty(iSO3Language)) {
                                map.put(iSO3Language, str3);
                            }
                        } catch (MissingResourceException unused) {
                        }
                    }
                    int i4 = 0;
                    while (true) {
                        String[] strArr = f159078j;
                        if (i4 >= strArr.length) {
                            break;
                        }
                        map.put(strArr[i4], strArr[i4 + 1]);
                        i4 += 2;
                    }
                    f159077i = map;
                }
                String str4 = f159077i.get(str2);
                if (str4 != null) {
                    strM137755b = str4 + strM137755b.substring(str2.length());
                    str2 = str4;
                }
                if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
                    return strM137755b;
                }
                while (true) {
                    String[] strArr2 = f159079k;
                    if (i3 >= strArr2.length) {
                        return strM137755b;
                    }
                    if (strM137755b.startsWith(strArr2[i3])) {
                        return strArr2[i3 + 1] + strM137755b.substring(strArr2[i3].length());
                    }
                    i3 += 2;
                }
            }

            /* JADX INFO: renamed from: e */
            public static boolean m141324e(int i3) {
                return i3 == 3 || i3 == 2 || i3 == 268435456 || i3 == 536870912 || i3 == 805306368 || i3 == 4;
            }

            @Nullable
            /* JADX INFO: renamed from: f */
            public static String m141325f(String str) {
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
                Matcher matcher = f159075g.matcher(str);
                while (i3 > 0 && matcher.find()) {
                    String strGroup = matcher.group(1);
                    strGroup.getClass();
                    char c3 = (char) Integer.parseInt(strGroup, 16);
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
        }
