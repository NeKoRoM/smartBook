package com.kursx.smartbook.shared;

import android.content.Context;
import android.content.res.Configuration;
import android.widget.Spinner;
import com.json.C12918ad;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.strings.LanguageString;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 ,2\u00020\u0001:\u0001-B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0017\u0010\u000bJ\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u000bJ\u0017\u0010\u001a\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u000bJ\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR*\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\b0\u001fj\b\u0012\u0004\u0012\u00020\b` 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R'\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\b0\u001fj\b\u0012\u0004\u0012\u00020\b` 8\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010$R\u0011\u0010+\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006."}, m150671d2 = {"Lcom/kursx/smartbook/shared/LanguageStorage;", "Lcom/kursx/smartbook/strings/LanguageString;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "", "language", "o", "(Ljava/lang/String;)Ljava/lang/String;", "r", TtmlNode.TAG_P, "m", "Landroid/widget/Spinner;", "spinner", CampaignEx.JSON_KEY_AD_Q, "(Landroid/widget/Spinner;)Ljava/lang/String;", C12918ad.f95477p, "", "l", "(Ljava/lang/String;)I", C13832nb.f102296q, C14170v8.h.f104159W, "a", "h", "i", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "getKeys", "()Ljava/util/ArrayList;", "keys", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, CampaignEx.JSON_KEY_AD_K, "values", "j", "()Ljava/lang/String;", "interfaceLanguage", "e", "Companion", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LanguageStorage implements LanguageString {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    private static final String[] f117346f = {DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "fr", "es", "ja", "zh", "it", "pl", "cs", "pt", "el", "sv", "la", "bg", "nl", "fi", "ro", "hu", "no", DownloadCommon.DOWNLOAD_REPORT_CANCEL, "da", "sr", "is", "te", "af", "eo", "gl"};

    /* JADX INFO: renamed from: g */
    private static final Map f117347g;

    /* JADX INFO: renamed from: h */
    private static final Set f117348h;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ArrayList keys;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ArrayList values;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/shared/LanguageStorage$Companion;", "", "<init>", "()V", "", "", "GUTENBERG_LANG", "[Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()[Ljava/lang/String;", "", "allKeys", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "", "", "langsMap", "Ljava/util/Map;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Set m108350a() {
            return LanguageStorage.f117348h;
        }

        /* JADX INFO: renamed from: b */
        public final String[] m108351b() {
            return LanguageStorage.f117346f;
        }
    }

    static {
        Map mapO = MapsKt.m151210o(TuplesKt.m150704a("to", Integer.valueOf(R.string.f117688Z3)), TuplesKt.m150704a("ba", Integer.valueOf(R.string.f117479C1)), TuplesKt.m150704a("kr", Integer.valueOf(R.string.f117552K2)), TuplesKt.m150704a("jv", Integer.valueOf(R.string.f117489D2)), TuplesKt.m150704a("yua", Integer.valueOf(R.string.f117810m4)), TuplesKt.m150704a("ty", Integer.valueOf(R.string.f117728d4)), TuplesKt.m150704a("pt_br", Integer.valueOf(R.string.f117899w3)), TuplesKt.m150704a("sr_latn", Integer.valueOf(R.string.f117562L3)), TuplesKt.m150704a("otq", Integer.valueOf(R.string.f117845q3)), TuplesKt.m150704a("or", Integer.valueOf(R.string.f117836p3)), TuplesKt.m150704a("kmr", Integer.valueOf(R.string.f117525H2)), TuplesKt.m150704a("tlh_latn", Integer.valueOf(R.string.f117670X3)), TuplesKt.m150704a("tlh_piqd", Integer.valueOf(R.string.f117679Y3)), TuplesKt.m150704a("prs", Integer.valueOf(R.string.f117872t3)), TuplesKt.m150704a("yue", Integer.valueOf(R.string.f117819n4)), TuplesKt.m150704a("mrj", Integer.valueOf(R.string.f117746f3)), TuplesKt.m150704a("mhr", Integer.valueOf(R.string.f117678Y2)), TuplesKt.m150704a("en", Integer.valueOf(R.string.f117659W1)), TuplesKt.m150704a("ru", Integer.valueOf(R.string.f117926z3)), TuplesKt.m150704a("be", Integer.valueOf(R.string.f117488D1)), TuplesKt.m150704a("bg", Integer.valueOf(R.string.f117497E1)), TuplesKt.m150704a("cs", Integer.valueOf(R.string.f117578N1)), TuplesKt.m150704a("da", Integer.valueOf(R.string.f117605Q1)), TuplesKt.m150704a(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, Integer.valueOf(R.string.f117614R1)), TuplesKt.m150704a("el", Integer.valueOf(R.string.f117650V1)), TuplesKt.m150704a("es", Integer.valueOf(R.string.f117677Y1)), TuplesKt.m150704a("et", Integer.valueOf(R.string.f117686Z1)), TuplesKt.m150704a("fi", Integer.valueOf(R.string.f117716c2)), TuplesKt.m150704a("fr", Integer.valueOf(R.string.f117726d2)), TuplesKt.m150704a("it", Integer.valueOf(R.string.f117462A2)), TuplesKt.m150704a("lt", Integer.valueOf(R.string.f117633T2)), TuplesKt.m150704a("lv", Integer.valueOf(R.string.f117651V2)), TuplesKt.m150704a("nl", Integer.valueOf(R.string.f117791k3)), TuplesKt.m150704a("no", Integer.valueOf(R.string.f117800l3)), TuplesKt.m150704a("pl", Integer.valueOf(R.string.f117863s3)), TuplesKt.m150704a("pt", Integer.valueOf(R.string.f117890v3)), TuplesKt.m150704a("sk", Integer.valueOf(R.string.f117499E3)), TuplesKt.m150704a("sv", Integer.valueOf(R.string.f117589O3)), TuplesKt.m150704a("tr", Integer.valueOf(R.string.f117698a4)), TuplesKt.m150704a(TtmlNode.TAG_TT, Integer.valueOf(R.string.f117718c4)), TuplesKt.m150704a("uk", Integer.valueOf(R.string.f117747f4)), TuplesKt.m150704a("az", Integer.valueOf(R.string.f117470B1)), TuplesKt.m150704a("sq", Integer.valueOf(R.string.f117544J3)), TuplesKt.m150704a("am", Integer.valueOf(R.string.f117906x1)), TuplesKt.m150704a("ar", Integer.valueOf(R.string.f117915y1)), TuplesKt.m150704a("hy", Integer.valueOf(R.string.f117862s2)), TuplesKt.m150704a("af", Integer.valueOf(R.string.f117888v1)), TuplesKt.m150704a("eu", Integer.valueOf(R.string.f117696a2)), TuplesKt.m150704a(ScarConstants.BN_SIGNAL_KEY, Integer.valueOf(R.string.f117524H1)), TuplesKt.m150704a("my", Integer.valueOf(R.string.f117773i3)), TuplesKt.m150704a("bs", Integer.valueOf(R.string.f117533I1)), TuplesKt.m150704a("cy", Integer.valueOf(R.string.f117596P1)), TuplesKt.m150704a("hu", Integer.valueOf(R.string.f117853r2)), TuplesKt.m150704a("vi", Integer.valueOf(R.string.f117774i4)), TuplesKt.m150704a("haw", Integer.valueOf(R.string.f117808m2)), TuplesKt.m150704a("gl", Integer.valueOf(R.string.f117763h2)), TuplesKt.m150704a("ka", Integer.valueOf(R.string.f117498E2)), TuplesKt.m150704a("gu", Integer.valueOf(R.string.f117790k2)), TuplesKt.m150704a("zu", Integer.valueOf(R.string.f117855r4)), TuplesKt.m150704a("iw", Integer.valueOf(R.string.f117471B2)), TuplesKt.m150704a("ig", Integer.valueOf(R.string.f117889v2)), TuplesKt.m150704a("yi", Integer.valueOf(R.string.f117792k4)), TuplesKt.m150704a("id", Integer.valueOf(R.string.f117880u2)), TuplesKt.m150704a("ga", Integer.valueOf(R.string.f117745f2)), TuplesKt.m150704a("is", Integer.valueOf(R.string.f117916y2)), TuplesKt.m150704a("yo", Integer.valueOf(R.string.f117801l4)), TuplesKt.m150704a("kk", Integer.valueOf(R.string.f117507F2)), TuplesKt.m150704a("kn", Integer.valueOf(R.string.f117534I2)), TuplesKt.m150704a(DownloadCommon.DOWNLOAD_REPORT_CANCEL, Integer.valueOf(R.string.f117542J1)), TuplesKt.m150704a("ky", Integer.valueOf(R.string.f117579N2)), TuplesKt.m150704a("zhTW", Integer.valueOf(R.string.f117846q4)), TuplesKt.m150704a("zhtw", Integer.valueOf(R.string.f117846q4)), TuplesKt.m150704a("zh", Integer.valueOf(R.string.f117837p4)), TuplesKt.m150704a("ko", Integer.valueOf(R.string.f117543J2)), TuplesKt.m150704a("co", Integer.valueOf(R.string.f117569M1)), TuplesKt.m150704a(DownloadCommon.DOWNLOAD_REPORT_HOST, Integer.valueOf(R.string.f117844q2)), TuplesKt.m150704a("ku", Integer.valueOf(R.string.f117570M2)), TuplesKt.m150704a("km", Integer.valueOf(R.string.f117516G2)), TuplesKt.m150704a("xh", Integer.valueOf(R.string.f117783j4)), TuplesKt.m150704a("lo", Integer.valueOf(R.string.f117624S2)), TuplesKt.m150704a("la", Integer.valueOf(R.string.f117588O2)), TuplesKt.m150704a("lb", Integer.valueOf(R.string.f117597P2)), TuplesKt.m150704a("mk", Integer.valueOf(R.string.f117697a3)), TuplesKt.m150704a("mg", Integer.valueOf(R.string.f117669X2)), TuplesKt.m150704a("ms", Integer.valueOf(R.string.f117755g3)), TuplesKt.m150704a("ml", Integer.valueOf(R.string.f117707b3)), TuplesKt.m150704a(C12918ad.f95402I0, Integer.valueOf(R.string.f117764h3)), TuplesKt.m150704a("mi", Integer.valueOf(R.string.f117687Z2)), TuplesKt.m150704a("mr", Integer.valueOf(R.string.f117737e3)), TuplesKt.m150704a("mn", Integer.valueOf(R.string.f117717c3)), TuplesKt.m150704a("ne", Integer.valueOf(R.string.f117782j3)), TuplesKt.m150704a("pa", Integer.valueOf(R.string.f117854r3)), TuplesKt.m150704a("fa", Integer.valueOf(R.string.f117706b2)), TuplesKt.m150704a("ps", Integer.valueOf(R.string.f117881u3)), TuplesKt.m150704a("ro", Integer.valueOf(R.string.f117917y3)), TuplesKt.m150704a("sm", Integer.valueOf(R.string.f117517G3)), TuplesKt.m150704a("ceb", Integer.valueOf(R.string.f117551K1)), TuplesKt.m150704a("sr", Integer.valueOf(R.string.f117553K3)), TuplesKt.m150704a("st", Integer.valueOf(R.string.f117571M3)), TuplesKt.m150704a("si", Integer.valueOf(R.string.f117490D3)), TuplesKt.m150704a("sl", Integer.valueOf(R.string.f117508F3)), TuplesKt.m150704a("so", Integer.valueOf(R.string.f117535I3)), TuplesKt.m150704a("sw", Integer.valueOf(R.string.f117598P3)), TuplesKt.m150704a("su", Integer.valueOf(R.string.f117580N3)), TuplesKt.m150704a("tg", Integer.valueOf(R.string.f117625S3)), TuplesKt.m150704a("th", Integer.valueOf(R.string.f117634T3)), TuplesKt.m150704a("ta", Integer.valueOf(R.string.f117607Q3)), TuplesKt.m150704a("te", Integer.valueOf(R.string.f117616R3)), TuplesKt.m150704a("uz", Integer.valueOf(R.string.f117765h4)), TuplesKt.m150704a("ur", Integer.valueOf(R.string.f117756g4)), TuplesKt.m150704a("fil", Integer.valueOf(R.string.f117661W3)), TuplesKt.m150704a("tl", Integer.valueOf(R.string.f117661W3)), TuplesKt.m150704a("fy", Integer.valueOf(R.string.f117736e2)), TuplesKt.m150704a("ha", Integer.valueOf(R.string.f117799l2)), TuplesKt.m150704a("hi", Integer.valueOf(R.string.f117817n2)), TuplesKt.m150704a("hmn", Integer.valueOf(R.string.f117826o2)), TuplesKt.m150704a("hr", Integer.valueOf(R.string.f117835p2)), TuplesKt.m150704a("ny", Integer.valueOf(R.string.f117818n3)), TuplesKt.m150704a("sn", Integer.valueOf(R.string.f117526H3)), TuplesKt.m150704a("gd", Integer.valueOf(R.string.f117754g2)), TuplesKt.m150704a("eo", Integer.valueOf(R.string.f117668X1)), TuplesKt.m150704a(C12918ad.f95476o0, Integer.valueOf(R.string.f117481C3)), TuplesKt.m150704a("ja", Integer.valueOf(R.string.f117480C2)), TuplesKt.m150704a("ay", Integer.valueOf(R.string.f117461A1)), TuplesKt.m150704a("as", Integer.valueOf(R.string.f117924z1)), TuplesKt.m150704a("bm", Integer.valueOf(R.string.f117515G1)), TuplesKt.m150704a("bho", Integer.valueOf(R.string.f117506F1)), TuplesKt.m150704a("gn", Integer.valueOf(R.string.f117772i2)), TuplesKt.m150704a("doi", Integer.valueOf(R.string.f117623S1)), TuplesKt.m150704a("ilo", Integer.valueOf(R.string.f117898w2)), TuplesKt.m150704a("qu", Integer.valueOf(R.string.f117908x3)), TuplesKt.m150704a("gom", Integer.valueOf(R.string.f117781j2)), TuplesKt.m150704a("kri", Integer.valueOf(R.string.f117561L2)), TuplesKt.m150704a("ckb", Integer.valueOf(R.string.f117560L1)), TuplesKt.m150704a(BidResponsed.KEY_LN, Integer.valueOf(R.string.f117615R2)), TuplesKt.m150704a("lg", Integer.valueOf(R.string.f117606Q2)), TuplesKt.m150704a("mai", Integer.valueOf(R.string.f117660W2)), TuplesKt.m150704a("dv", Integer.valueOf(R.string.f117632T1)), TuplesKt.m150704a("mni_mtei", Integer.valueOf(R.string.f117727d3)), TuplesKt.m150704a("lus", Integer.valueOf(R.string.f117642U2)), TuplesKt.m150704a("om", Integer.valueOf(R.string.f117827o3)), TuplesKt.m150704a("rw", Integer.valueOf(R.string.f117463A3)), TuplesKt.m150704a("sa", Integer.valueOf(R.string.f117472B3)), TuplesKt.m150704a("nso", Integer.valueOf(R.string.f117809m3)), TuplesKt.m150704a("ti", Integer.valueOf(R.string.f117643U3)), TuplesKt.m150704a("ts", Integer.valueOf(R.string.f117708b4)), TuplesKt.m150704a("tk", Integer.valueOf(R.string.f117652V3)), TuplesKt.m150704a("ug", Integer.valueOf(R.string.f117738e4)), TuplesKt.m150704a("ak", Integer.valueOf(R.string.f117897w1)), TuplesKt.m150704a("ee", Integer.valueOf(R.string.f117641U1)), TuplesKt.m150704a("ia", Integer.valueOf(R.string.f117871t2)), TuplesKt.m150704a("isv", Integer.valueOf(R.string.f117925z2)), TuplesKt.m150704a("cv", Integer.valueOf(R.string.f117587O1)));
        f117347g = mapO;
        f117348h = SetsKt.m151248k(SetsKt.m151248k(mapO.keySet(), "zhTW"), "fil");
    }

    public LanguageStorage(Context context, AnalyticsImpl analytics) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(analytics, "analytics");
        this.context = context;
        this.analytics = analytics;
        this.keys = new ArrayList();
        this.values = new ArrayList();
        Set<String> set = f117348h;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(set, 10));
        for (String str : set) {
            arrayList.add(TuplesKt.m150704a(str, mo104507a(str)));
        }
        Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        ArrayList arrayList2 = (ArrayList) CollectionsKt.m151129k1(MapsKt.m151210o((Pair[]) Arrays.copyOf(pairArr, pairArr.length)).entrySet(), new ArrayList());
        final Function2 function2 = new Function2() { // from class: com.kursx.smartbook.shared.z
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(LanguageStorage.m108335d((Map.Entry) obj, (Map.Entry) obj2));
            }
        };
        CollectionsKt.m151059D(arrayList2, new Comparator() { // from class: com.kursx.smartbook.shared.a0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return LanguageStorage.m108336e(function2, obj, obj2);
            }
        });
        Iterator it = arrayList2.iterator();
        Intrinsics.m151743i(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.m151743i(next, "next(...)");
            Map.Entry entry = (Map.Entry) next;
            getKeys().add(entry.getKey());
            this.values.add(entry.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final int m108335d(Map.Entry entry, Map.Entry entry2) {
        return ((String) entry.getValue()).compareTo((String) entry2.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final int m108336e(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:191:0x0293 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x02f1 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:0x0494 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:0x04b0 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x04da A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:501:0x06ca A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:574:0x07c8 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x07fc A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x0826 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x0884 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x08a0 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x08bc A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x08e2 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:0x0936 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:687:0x0952 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:695:0x096e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:0x09a6 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:731:0x09ec A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:759:0x0a4e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:775:0x0a7f A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: m */
    private final String m108339m(String language) {
        switch (language.hashCode()) {
            case 96338:
                return !language.equals("aar") ? language : "aa";
            case 96362:
                return !language.equals("abk") ? language : ImpressionData.IMPRESSION_DATA_KEY_ABTEST;
            case 96493:
                return !language.equals("afr") ? language : "af";
            case 96631:
                return !language.equals("aka") ? language : "ak";
            case 96663:
                if (language.equals("alb")) {
                    return "sq";
                }
                return language;
            case 96700:
                return !language.equals("amh") ? language : "am";
            case 96848:
                return !language.equals("ara") ? language : "ar";
            case 96854:
                return !language.equals("arg") ? language : "an";
            case 96860:
                if (language.equals("arm")) {
                    return "hy";
                }
                return language;
            case 96891:
                return !language.equals("asm") ? language : "as";
            case 96972:
                return !language.equals("ava") ? language : "av";
            case 96976:
                return !language.equals("ave") ? language : "ae";
            case 97077:
                return !language.equals("aym") ? language : "ay";
            case 97100:
                return !language.equals("aze") ? language : "az";
            case 97294:
                return !language.equals("bam") ? language : "bm";
            case 97298:
                if (language.equals("baq")) {
                    return "eu";
                }
                return language;
            case 97417:
                return !language.equals("bel") ? language : "be";
            case 97419:
                return !language.equals("ben") ? language : ScarConstants.BN_SIGNAL_KEY;
            case 97537:
                return !language.equals("bih") ? language : "bh";
            case 97548:
                return !language.equals("bis") ? language : "bi";
            case 97719:
                if (language.equals("bod")) {
                    return "bo";
                }
                return language;
            case 97734:
                return !language.equals("bos") ? language : "bs";
            case 97813:
                return !language.equals("bre") ? language : TtmlNode.TAG_BR;
            case 97913:
                return !language.equals("bul") ? language : "bg";
            case 97919:
                if (language.equals("bur")) {
                    return "my";
                }
                return language;
            case 98262:
                return !language.equals("cat") ? language : DownloadCommon.DOWNLOAD_REPORT_CANCEL;
            case 98385:
                if (language.equals("ces")) {
                    return "cs";
                }
                return language;
            case 98464:
                return !language.equals("che") ? language : "ce";
            case 98468:
                if (language.equals("chi")) {
                    return "zh";
                }
                return language;
            case 98480:
                return !language.equals("chu") ? language : "cu";
            case 98481:
                return !language.equals("chv") ? language : "cv";
            case 98694:
                return !language.equals("cor") ? language : "kw";
            case 98695:
                return !language.equals("cos") ? language : "co";
            case 98774:
                return !language.equals("cre") ? language : "cr";
            case 98999:
                if (language.equals("cym")) {
                    return "cy";
                }
                return language;
            case 99022:
                if (language.equals("cze")) {
                    return "cs";
                }
                return language;
            case 99217:
                return !language.equals("dan") ? language : "da";
            case 99348:
                if (language.equals("deu")) {
                    return DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR;
                }
                return language;
            case 99473:
                return !language.equals(TtmlNode.TAG_DIV) ? language : "dv";
            case 99843:
                if (language.equals("dut")) {
                    return "nl";
                }
                return language;
            case 99993:
                return !language.equals("dzo") ? language : "dz";
            case 100517:
                if (language.equals("ell")) {
                    return "el";
                }
                return language;
            case 100574:
                return !language.equals("eng") ? language : "en";
            case 100644:
                return !language.equals("epo") ? language : "eo";
            case 100742:
                return !language.equals("est") ? language : "et";
            case 100803:
                if (language.equals("eus")) {
                    return "eu";
                }
                return language;
            case 100851:
                return !language.equals("ewe") ? language : "ee";
            case 101140:
                return !language.equals("fao") ? language : "fo";
            case 101144:
                if (language.equals("fas")) {
                    return "fa";
                }
                return language;
            case 101383:
                return !language.equals("fij") ? language : "fj";
            case 101387:
                return !language.equals("fin") ? language : "fi";
            case 101653:
                if (language.equals("fra")) {
                    return "fr";
                }
                return language;
            case 101657:
                if (language.equals("fre")) {
                    return "fr";
                }
                return language;
            case 101677:
                return !language.equals("fry") ? language : "fy";
            case 101757:
                return !language.equals("ful") ? language : "ff";
            case 102225:
                if (language.equals("geo")) {
                    return "ka";
                }
                return language;
            case 102228:
                if (language.equals("ger")) {
                    return DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR;
                }
                return language;
            case 102428:
                return !language.equals("gla") ? language : "gd";
            case 102432:
                return !language.equals("gle") ? language : "ga";
            case 102434:
                return !language.equals("glg") ? language : "gl";
            case 102449:
                return !language.equals("glv") ? language : "gv";
            case 102618:
                if (language.equals("gre")) {
                    return "el";
                }
                return language;
            case 102627:
                return !language.equals("grn") ? language : "gn";
            case 102716:
                return !language.equals("guj") ? language : "gu";
            case 103067:
                return !language.equals("hat") ? language : DownloadCommon.DOWNLOAD_REPORT_HOST;
            case 103068:
                return !language.equals("hau") ? language : "ha";
            case 103173:
                return !language.equals("heb") ? language : "iw";
            case 103189:
                return !language.equals("her") ? language : "hz";
            case 103309:
                return !language.equals("hin") ? language : "hi";
            case 103434:
                return !language.equals("hmo") ? language : "ho";
            case 103596:
                return !language.equals("hrv") ? language : "hr";
            case 103681:
                return !language.equals("hun") ? language : "hu";
            case 103796:
                if (language.equals("hye")) {
                    return "hy";
                }
                return language;
            case 104054:
                return !language.equals("ibo") ? language : "ig";
            case 104075:
                if (language.equals("ice")) {
                    return "is";
                }
                return language;
            case 104116:
                return !language.equals("ido") ? language : "io";
            case 104265:
                return !language.equals("iii") ? language : "ii";
            case 104339:
                return !language.equals("iku") ? language : "iu";
            case 104354:
                return !language.equals("ile") ? language : "ie";
            case 104412:
                return !language.equals("ina") ? language : "ia";
            case 104415:
                return !language.equals("ind") ? language : "id";
            case 104484:
                return !language.equals("ipk") ? language : "ik";
            case 104578:
                if (language.equals("isl")) {
                    return "is";
                }
                return language;
            case 104598:
                return !language.equals("ita") ? language : "it";
            case 104991:
                return !language.equals("jav") ? language : "jv";
            case 105448:
                return !language.equals("jpn") ? language : "ja";
            case 105942:
                return !language.equals("kal") ? language : "kl";
            case 105944:
                return !language.equals("kan") ? language : "kn";
            case 105949:
                return !language.equals("kas") ? language : "ks";
            case 105950:
                if (language.equals("kat")) {
                    return "ka";
                }
                return language;
            case 105951:
                return !language.equals("kau") ? language : "kr";
            case 105956:
                return !language.equals("kaz") ? language : "kk";
            case 106160:
                return !language.equals("khm") ? language : "km";
            case 106189:
                return !language.equals("kik") ? language : "ki";
            case 106192:
                return !language.equals("kin") ? language : "rw";
            case 106196:
                return !language.equals("kir") ? language : "ky";
            case 106377:
                return !language.equals("kom") ? language : "kv";
            case 106378:
                return !language.equals("kon") ? language : "kg";
            case 106382:
                return !language.equals("kor") ? language : "ko";
            case 106551:
                return !language.equals("kua") ? language : "kj";
            case 106568:
                return !language.equals("kur") ? language : "ku";
            case 106906:
                return !language.equals("lao") ? language : "lo";
            case 106911:
                return !language.equals(C12918ad.f95479q) ? language : "la";
            case 106913:
                return !language.equals("lav") ? language : "lv";
            case 107152:
                return !language.equals("lim") ? language : "li";
            case 107153:
                return !language.equals("lin") ? language : BidResponsed.KEY_LN;
            case 107159:
                return !language.equals("lit") ? language : "lt";
            case 107506:
                return !language.equals("ltz") ? language : "lb";
            case 107513:
                return !language.equals("lub") ? language : "lu";
            case 107518:
                return !language.equals("lug") ? language : "lg";
            case 107855:
                if (language.equals("mac")) {
                    return "mk";
                }
                return language;
            case 107860:
                return !language.equals("mah") ? language : "mh";
            case 107864:
                return !language.equals("mal") ? language : "ml";
            case 107867:
                if (language.equals("mao")) {
                    return "mi";
                }
                return language;
            case 107870:
                return !language.equals("mar") ? language : "mr";
            case 107877:
                if (language.equals("may")) {
                    return "ms";
                }
                return language;
            case 108166:
                if (language.equals("mkd")) {
                    return "mk";
                }
                return language;
            case 108200:
                return !language.equals("mlg") ? language : "mg";
            case 108213:
                return !language.equals("mlt") ? language : C12918ad.f95402I0;
            case 108300:
                return !language.equals("mon") ? language : "mn";
            case 108388:
                if (language.equals("mri")) {
                    return "mi";
                }
                return language;
            case 108411:
                if (language.equals("msa")) {
                    return "ms";
                }
                return language;
            case 108597:
                if (language.equals("mya")) {
                    return "my";
                }
                return language;
            case 108834:
                return !language.equals("nau") ? language : "na";
            case 108835:
                return !language.equals("nav") ? language : "nv";
            case 108856:
                return !language.equals("nbl") ? language : "nr";
            case 108911:
                return !language.equals("nde") ? language : "nd";
            case 108921:
                return !language.equals("ndo") ? language : "ng";
            case 108953:
                return !language.equals("nep") ? language : "ne";
            case 109158:
                if (language.equals("nld")) {
                    return "nl";
                }
                return language;
            case 109231:
                return !language.equals("nno") ? language : "nn";
            case 109249:
                if (!language.equals("nob")) {
                    return language;
                }
                return "no";
            case 109265:
                if (!language.equals("nor")) {
                    return language;
                }
                return "no";
            case 109558:
                return !language.equals("nya") ? language : "ny";
            case 109845:
                return !language.equals("oci") ? language : "oc";
            case 110062:
                return !language.equals("oji") ? language : "oj";
            case 110310:
                return !language.equals("ori") ? language : "or";
            case 110314:
                return !language.equals("orm") ? language : "om";
            case 110351:
                return !language.equals("oss") ? language : C12918ad.f95495y;
            case 110749:
                return !language.equals("pan") ? language : "pa";
            case 110877:
                if (language.equals("per")) {
                    return "fa";
                }
                return language;
            case 111085:
                return !language.equals("pli") ? language : "pi";
            case 111181:
                return !language.equals("pol") ? language : "pl";
            case 111187:
                return !language.equals("por") ? language : "pt";
            case 111374:
                return !language.equals("pus") ? language : "ps";
            case 112321:
                return !language.equals("que") ? language : "qu";
            case 113099:
                return !language.equals("roh") ? language : "rm";
            case 113105:
                if (language.equals("ron")) {
                    return "ro";
                }
                return language;
            case 113290:
                if (language.equals("rum")) {
                    return "ro";
                }
                return language;
            case 113291:
                return !language.equals("run") ? language : "rn";
            case 113296:
                return !language.equals("rus") ? language : "ru";
            case 113625:
                return !language.equals("sag") ? language : C12918ad.f95420R0;
            case 113632:
                return !language.equals("san") ? language : "sa";
            case 113880:
                return !language.equals("sin") ? language : "si";
            case 113970:
                if (language.equals("slk")) {
                    return "sk";
                }
                return language;
            case 113974:
                if (language.equals("slo")) {
                    return "sk";
                }
                return language;
            case 113981:
                return !language.equals("slv") ? language : "sl";
            case 113995:
                return !language.equals("sme") ? language : "se";
            case 114005:
                return !language.equals("smo") ? language : "sm";
            case 114022:
                return !language.equals("sna") ? language : "sn";
            case 114025:
                return !language.equals("snd") ? language : C12918ad.f95476o0;
            case 114065:
                return !language.equals("som") ? language : "so";
            case 114072:
                return !language.equals("sot") ? language : "st";
            case 114084:
                return !language.equals("spa") ? language : "es";
            case 114123:
                if (language.equals("sqi")) {
                    return "sq";
                }
                return language;
            case 114149:
                return !language.equals("srd") ? language : "sc";
            case 114161:
                return !language.equals("srp") ? language : "sr";
            case 114199:
                return !language.equals("ssw") ? language : "ss";
            case 114252:
                return !language.equals("sun") ? language : "su";
            case 114301:
                return !language.equals("swa") ? language : "sw";
            case 114305:
                return !language.equals("swe") ? language : "sv";
            case 114587:
                return !language.equals("tah") ? language : "ty";
            case 114592:
                return !language.equals("tam") ? language : "ta";
            case 114599:
                return !language.equals("tat") ? language : TtmlNode.TAG_TT;
            case 114715:
                return !language.equals("tel") ? language : "te";
            case 114776:
                return !language.equals("tgk") ? language : "tg";
            case 114777:
                return !language.equals("tgl") ? language : "tl";
            case 114797:
                return !language.equals("tha") ? language : "th";
            case 114829:
                if (language.equals("tib")) {
                    return "bo";
                }
                return language;
            case 114845:
                return !language.equals("tir") ? language : "ti";
            case 115027:
                return !language.equals("ton") ? language : "to";
            case 115151:
                return !language.equals("tsn") ? language : "tn";
            case 115152:
                return !language.equals("tso") ? language : "ts";
            case 115210:
                return !language.equals("tuk") ? language : "tk";
            case 115217:
                return !language.equals("tur") ? language : "tr";
            case 115270:
                return !language.equals("twi") ? language : "tw";
            case 115795:
                return !language.equals("uig") ? language : "ug";
            case 115868:
                return !language.equals("ukr") ? language : "uk";
            case 116071:
                return !language.equals("urd") ? language : "ur";
            case 116317:
                return !language.equals("uzb") ? language : "uz";
            case 116639:
                return !language.equals("ven") ? language : "ve";
            case 116754:
                return !language.equals("vie") ? language : "vi";
            case 116947:
                return !language.equals(C12918ad.f95431X) ? language : "vo";
            case 117598:
                if (language.equals("wel")) {
                    return "cy";
                }
                return language;
            case 117817:
                return !language.equals("wln") ? language : "wa";
            case 117908:
                return !language.equals("wol") ? language : "wo";
            case 118655:
                return !language.equals("xho") ? language : "xh";
            case 119636:
                return !language.equals("yid") ? language : "yi";
            case 119836:
                return !language.equals("yor") ? language : "yo";
            case 120563:
                return !language.equals("zha") ? language : "za";
            case 120577:
                if (language.equals("zho")) {
                    return "zh";
                }
                return language;
            case 120977:
                return !language.equals("zul") ? language : "zu";
            default:
                return language;
        }
    }

    /* JADX INFO: renamed from: o */
    private final String m108340o(String language) {
        if (!StringsKt.m158007W(language, "_", false, 2, null) || !Intrinsics.m151739e(StringsKt.m157995O0(language, new String[]{"_"}, false, 0, 6, null).get(0), StringsKt.m157995O0(language, new String[]{"_"}, false, 0, 6, null).get(1))) {
            return language;
        }
        List listO0 = StringsKt.m157995O0(language, new String[]{"_"}, false, 0, 6, null);
        return Intrinsics.m151739e(listO0.get(0), listO0.get(1)) ? (String) listO0.get(0) : language;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x01de A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x02b9 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x034c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x038c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x03a1 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x03bf A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: p */
    private final String m108341p(String language) {
        switch (language.hashCode()) {
            case -325339409:
                if (!language.equals("zh_hans")) {
                    return language;
                }
                return "zh";
            case -325339408:
                if (language.equals("zh_hant")) {
                    return "zhtw";
                }
                return language;
            case -284840886:
                if (!language.equals("unknown")) {
                    return language;
                }
                return "en";
            case 0:
                if (!language.equals("")) {
                    return language;
                }
                return "en";
            case 3173:
                if (language.equals("ch")) {
                    return "cs";
                }
                return language;
            case 3179:
                if (!language.equals("cn")) {
                    return language;
                }
                return "zh";
            case 3325:
                if (language.equals("he")) {
                    return "iw";
                }
                return language;
            case 3365:
                return !language.equals(ScarConstants.IN_SIGNAL_KEY) ? language : "id";
            case 3398:
                if (!language.equals("jp")) {
                    return language;
                }
                return "ja";
            case 3439:
                if (!language.equals("kz")) {
                    return language;
                }
                return "kk";
            case 3508:
                if (!language.equals("nb")) {
                    return language;
                }
                return "no";
            case 3677:
                if (!language.equals("sp")) {
                    return language;
                }
                return "es";
            case 3724:
                if (language.equals(C12918ad.f95425U)) {
                    return "uk";
                }
                return language;
            case 3742:
                if (!language.equals("us")) {
                    return language;
                }
                return "en";
            case 101385:
                return !language.equals("fil") ? language : "fi";
            case 101671:
                if (!language.equals("frs")) {
                    return language;
                }
                return "fr";
            case 115947:
                if (!language.equals(C16907C.LANGUAGE_UNDETERMINED)) {
                    return language;
                }
                return "en";
            case 116099:
                if (!language.equals("usa")) {
                    return language;
                }
                return "en";
            case 3392903:
                if (!language.equals("null")) {
                    return language;
                }
                return "en";
            case 3451220:
                return !language.equals("ptbr") ? language : "pt_br";
            case 93072668:
                return !language.equals("ar_sa") ? language : "ar";
            case 93876501:
                return !language.equals("bn_bd") ? language : ScarConstants.BN_SIGNAL_KEY;
            case 94949030:
                if (language.equals("cs_cz")) {
                    return "cs";
                }
                return language;
            case 95336329:
                return !language.equals("da_dk") ? language : "da";
            case 95455459:
                if (language.equals("de_ch")) {
                    return DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR;
                }
                return language;
            case 95455751:
                if (language.equals("de_lu")) {
                    return DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR;
                }
                return language;
            case 96587651:
                return !language.equals("el_gr") ? language : "el";
            case 96647050:
                if (!language.equals("en_au")) {
                    return language;
                }
                return "en";
            case 96647092:
                if (!language.equals("en_ca")) {
                    return language;
                }
                return "en";
            case 96647217:
                if (!language.equals("en_gb")) {
                    return language;
                }
                return "en";
            case 96647282:
                if (!language.equals("en_ie")) {
                    return language;
                }
                return "en";
            case 96647297:
                if (!language.equals("en_it")) {
                    return language;
                }
                return "en";
            case 96647313:
                if (!language.equals("en_je")) {
                    return language;
                }
                return "en";
            case 96647594:
                if (!language.equals("en_sg")) {
                    return language;
                }
                return "en";
            case 96647660:
                if (!language.equals("en_uk")) {
                    return language;
                }
                return "en";
            case 96647668:
                if (!language.equals("en_us")) {
                    return language;
                }
                return "en";
            case 96647805:
                if (!language.equals("en_za")) {
                    return language;
                }
                return "en";
            case 96796002:
                if (!language.equals("es_ar")) {
                    return language;
                }
                return "es";
            case 96796030:
                if (!language.equals("es_bo")) {
                    return language;
                }
                return "es";
            case 96796122:
                if (!language.equals("es_en")) {
                    return language;
                }
                return "es";
            case 96796380:
                if (!language.equals("es_mx")) {
                    return language;
                }
                return "es";
            case 96796564:
                if (!language.equals("es_sv")) {
                    return language;
                }
                return "es";
            case 96825904:
                return !language.equals("et_ee") ? language : "et";
            case 96855709:
                return !language.equals("eu_es") ? language : "eu";
            case 97183272:
                if (language.equals("fa_ae")) {
                    return "fa";
                }
                return language;
            case 97183273:
                if (language.equals("fa_af")) {
                    return "fa";
                }
                return language;
            case 97183533:
                if (language.equals("fa_ir")) {
                    return "fa";
                }
                return language;
            case 97689777:
                if (!language.equals("fr_ca")) {
                    return language;
                }
                return "fr";
            case 97689784:
                if (!language.equals("fr_ch")) {
                    return language;
                }
                return "fr";
            case 98434632:
                return !language.equals("gl_es") ? language : "gl";
            case 99149733:
                if (language.equals("he_il")) {
                    return "iw";
                }
                return language;
            case 99268899:
                return !language.equals("hi_in") ? language : "hi";
            case 99745306:
                return !language.equals("hy_am") ? language : "hy";
            case 100609492:
                if (language.equals("iw_il")) {
                    return "iw";
                }
                return language;
            case 100877646:
                if (!language.equals("ja_jp")) {
                    return language;
                }
                return "ja";
            case 100877648:
                if (!language.equals("ja_jr")) {
                    return language;
                }
                return "ja";
            case 101801063:
                return !language.equals("ka_ge") ? language : "ka";
            case 102158682:
                return !language.equals("km_kh") ? language : "km";
            case 102188417:
                return !language.equals("kn_in") ? language : "kn";
            case 102218274:
                return !language.equals("ko_kr") ? language : "ko";
            case 102516173:
                return !language.equals("ky_kg") ? language : "ky";
            case 102545983:
                if (!language.equals("kz_kz")) {
                    return language;
                }
                return "kk";
            case 103141809:
                return !language.equals("lo_la") ? language : "lo";
            case 103975877:
                return !language.equals("ml_in") ? language : "ml";
            case 104154623:
                return !language.equals("mr_in") ? language : "mr";
            case 104601644:
                if (!language.equals("nb_no")) {
                    return language;
                }
                return "no";
            case 104691018:
                return !language.equals("ne_np") ? language : "ne";
            case 108682980:
                return !language.equals("ro_mo") ? language : "ro";
            case 108861960:
                return !language.equals("ru_ua") ? language : "ru";
            case 109427720:
                return !language.equals("si_lk") ? language : "si";
            case 109695568:
                return !language.equals("sr_cs") ? language : "sr";
            case 109815214:
                return !language.equals("sv_se") ? language : "sv";
            case 110112823:
                return !language.equals("ta_in") ? language : "ta";
            case 110231987:
                return !language.equals("te_in") ? language : "te";
            case 111334613:
                if (language.equals("uk_ua")) {
                    return "uk";
                }
                return language;
            case 111526330:
                if (!language.equals("us/en")) {
                    return language;
                }
                return "en";
            case 112198596:
                return !language.equals("vi_vn") ? language : "vi";
            case 115862300:
                if (!language.equals("zh_cn")) {
                    return language;
                }
                return "zh";
            case 115862452:
                if (language.equals("zh_hk")) {
                    return "zhtw";
                }
                return language;
            case 115862836:
                if (language.equals("zh_tw")) {
                    return "zhtw";
                }
                return language;
            default:
                return language;
        }
    }

    /* JADX INFO: renamed from: r */
    private final String m108342r(String language) {
        String str = "en";
        if (!StringsKt.m158007W(language, "english", false, 2, null) && !StringsKt.m158007W(language, "inglês", false, 2, null)) {
            if (StringsKt.m158007W(language, "arabic", false, 2, null)) {
                return "ar";
            }
            if (StringsKt.m158007W(language, "hebrew", false, 2, null)) {
                return "iw";
            }
            if (StringsKt.m158007W(language, "deutsch", false, 2, null)) {
                return DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR;
            }
            if (StringsKt.m158007W(language, "español", false, 2, null)) {
                return "es";
            }
            if (StringsKt.m158007W(language, "italiano", false, 2, null)) {
                return "it";
            }
            str = "ro";
            if (!StringsKt.m158007W(language, "romanian", false, 2, null)) {
                if (StringsKt.m158007W(language, "português", false, 2, null)) {
                    return "pt";
                }
                String str2 = "el";
                if (!StringsKt.m158007W(language, "ελληνικά", false, 2, null) && !StringsKt.m158007W(language, "ελληνικα", false, 2, null)) {
                    if (StringsKt.m158007W(language, "hindi", false, 2, null)) {
                        return "hi";
                    }
                    if (!StringsKt.m158007W(language, "greek", false, 2, null)) {
                        if (StringsKt.m158007W(language, "български", false, 2, null)) {
                            return "bg";
                        }
                        if (StringsKt.m158007W(language, "korean", false, 2, null)) {
                            return "ko";
                        }
                        str2 = "zh";
                        if (!StringsKt.m158007W(language, "chinese", false, 2, null) && !StringsKt.m158007W(language, "简体中文", false, 2, null)) {
                            if (StringsKt.m158007W(language, "russian", false, 2, null)) {
                                return "ru";
                            }
                            if (!StringsKt.m158007W(language, "roman", false, 2, null)) {
                                return language;
                            }
                        }
                    }
                }
                return str2;
            }
        }
        return str;
    }

    @Override // com.kursx.smartbook.strings.LanguageString
    /* JADX INFO: renamed from: a */
    public String mo104507a(String key) {
        Intrinsics.m151744j(key, "key");
        String strM108343h = m108343h(key);
        return strM108343h == null ? key : strM108343h;
    }

    @Override // com.kursx.smartbook.strings.LanguageString
    public ArrayList getKeys() {
        return this.keys;
    }

    /* JADX INFO: renamed from: h */
    public final String m108343h(String key) {
        Intrinsics.m151744j(key, "key");
        Integer num = (Integer) f117347g.get(key);
        if (num == null) {
            return null;
        }
        return this.context.getString(num.intValue());
    }

    /* JADX INFO: renamed from: i */
    public final String m108344i(String key) {
        String string;
        Intrinsics.m151744j(key, "key");
        Configuration configuration = new Configuration();
        configuration.setLocale(new Locale("en"));
        Context contextCreateConfigurationContext = this.context.createConfigurationContext(configuration);
        Integer num = (Integer) f117347g.get(key);
        return (num == null || (string = contextCreateConfigurationContext.getString(num.intValue())) == null) ? key : string;
    }

    /* JADX INFO: renamed from: j */
    public final String m108345j() {
        String string = this.context.getString(R.string.f117907x2);
        Intrinsics.m151743i(string, "getString(...)");
        return string;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final ArrayList getValues() {
        return this.values;
    }

    /* JADX INFO: renamed from: l */
    public final int m108347l(String lang) {
        int iIndexOf = getKeys().indexOf(m108348n(lang));
        return iIndexOf == -1 ? getKeys().indexOf("en") : iIndexOf;
    }

    /* JADX INFO: renamed from: n */
    public final String m108348n(String lang) {
        String strM108765d;
        String strM108339m;
        String strJ;
        String strM108341p;
        String strM108340o;
        String strM108342r;
        String str = null;
        if (lang != null && (strM108765d = StringExtensionsKt.m108765d(lang)) != null && (strM108339m = m108339m(strM108765d)) != null && (strJ = StringsKt.m157963J(strM108339m, "-", "_", false, 4, null)) != null && (strM108341p = m108341p(strJ)) != null && (strM108340o = m108340o(strM108341p)) != null && (strM108342r = m108342r(strM108340o)) != null) {
            if (StringsKt.m158007W(strM108342r, "_", false, 2, null)) {
                Set set = f117348h;
                if (!set.contains(strM108342r) && set.contains(StringsKt.m157995O0(strM108342r, new String[]{"_"}, false, 0, 6, null).get(0))) {
                    strM108342r = (String) StringsKt.m157995O0(strM108342r, new String[]{"_"}, false, 0, 6, null).get(0);
                }
            }
            str = strM108342r;
        }
        if (str != null && f117348h.contains(str)) {
            return str;
        }
        this.analytics.mo101014a("UNSUPPORTED_LANGUAGE", TuplesKt.m150704a("language", str));
        return "en";
    }

    /* JADX INFO: renamed from: q */
    public final String m108349q(Spinner spinner) {
        Intrinsics.m151744j(spinner, "spinner");
        Object obj = getKeys().get(spinner.getSelectedItemPosition());
        Intrinsics.m151743i(obj, "get(...)");
        return (String) obj;
    }
}
