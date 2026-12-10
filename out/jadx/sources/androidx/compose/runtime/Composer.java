package androidx.compose.runtime;

import androidx.compose.runtime.tooling.CompositionData;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u001e2\u00020\u0001:\u0001}J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\bJ!\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H'¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0004H'¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0004H'¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u00020\u00042\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H'¢\u0006\u0004\b\u001b\u0010\bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH'¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H'¢\u0006\u0004\b \u0010\bJ\u000f\u0010!\u001a\u00020\u0004H'¢\u0006\u0004\b!\u0010\bJ#\u0010%\u001a\u00020\u0004\"\u0004\b\u0000\u0010\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#H'¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H'¢\u0006\u0004\b'\u0010\bJ\u000f\u0010(\u001a\u00020\u0004H'¢\u0006\u0004\b(\u0010\bJ!\u0010)\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b)\u0010\rJ\u000f\u0010*\u001a\u00020\u0004H'¢\u0006\u0004\b*\u0010\bJB\u0010.\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0007\"\u0004\b\u0001\u0010\"2\u0006\u0010\u0017\u001a\u00028\u00002\u001d\u0010-\u001a\u0019\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040+¢\u0006\u0002\b,H'¢\u0006\u0004\b.\u0010/J\u0011\u00100\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u001cH\u0017¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u000208H\u0017¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0002H\u0017¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020=H\u0017¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020@H\u0017¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u00020\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0017¢\u0006\u0004\bC\u00105J\u0017\u0010F\u001a\u00020\u00042\u0006\u0010E\u001a\u00020DH'¢\u0006\u0004\bF\u0010GJ\u001d\u0010I\u001a\u00020\u00042\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00040#H'¢\u0006\u0004\bI\u0010&J#\u0010K\u001a\u00028\u0000\"\u0004\b\u0000\u0010\"2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000JH'¢\u0006\u0004\bK\u0010LJ#\u0010P\u001a\u00020\u00042\u0012\u0010O\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030N0MH'¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u0004H'¢\u0006\u0004\bR\u0010\bJ\u001b\u0010S\u001a\u00020\u00042\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030NH'¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0004H'¢\u0006\u0004\bU\u0010\bJ\u000f\u0010V\u001a\u00020\u0004H&¢\u0006\u0004\bV\u0010\bJ\u000f\u0010X\u001a\u00020WH'¢\u0006\u0004\bX\u0010YR\u001e\u0010^\u001a\u0006\u0012\u0002\b\u00030Z8&X§\u0004¢\u0006\f\u0012\u0004\b]\u0010\b\u001a\u0004\b[\u0010\\R\u001a\u0010b\u001a\u00020\u001c8&X§\u0004¢\u0006\f\u0012\u0004\ba\u0010\b\u001a\u0004\b_\u0010`R\u001a\u0010e\u001a\u00020\u001c8&X§\u0004¢\u0006\f\u0012\u0004\bd\u0010\b\u001a\u0004\bc\u0010`R\u001a\u0010h\u001a\u00020\u001c8&X§\u0004¢\u0006\f\u0012\u0004\bg\u0010\b\u001a\u0004\bf\u0010`R\u001c\u0010l\u001a\u0004\u0018\u00010D8&X§\u0004¢\u0006\f\u0012\u0004\bk\u0010\b\u001a\u0004\bi\u0010jR\u001a\u0010o\u001a\u00020\u00028&X§\u0004¢\u0006\f\u0012\u0004\bn\u0010\b\u001a\u0004\b\"\u0010mR\u0014\u0010s\u001a\u00020p8&X¦\u0004¢\u0006\u0006\u001a\u0004\bq\u0010rR\u0014\u0010w\u001a\u00020t8&X¦\u0004¢\u0006\u0006\u001a\u0004\bu\u0010vR\u001a\u0010|\u001a\u00020x8gX§\u0004¢\u0006\f\u0012\u0004\b{\u0010\b\u001a\u0004\by\u0010z\u0082\u0001\u0001~ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u007fÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/runtime/Composer;", "", "", C14170v8.h.f104159W, "", "K", "(I)V", "V", "()V", CampaignEx.JSON_KEY_AD_Q, C13832nb.f102296q, "dataKey", "P", "(ILjava/lang/Object;)V", "U", "O", "F", "y", "(I)Landroidx/compose/runtime/Composer;", "Landroidx/compose/runtime/ScopeUpdateScope;", "A", "()Landroidx/compose/runtime/ScopeUpdateScope;", "Landroidx/compose/runtime/MovableContent;", "value", MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD, RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Landroidx/compose/runtime/MovableContent;Ljava/lang/Object;)V", CampaignEx.JSON_KEY_AD_K, "", "changed", "a", "(Z)V", "B", "i", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function0;", "factory", "R", "(Lkotlin/jvm/functions/Function0;)V", "e", "g", "j", "J", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "L", "()Ljava/lang/Object;", "E", "(Ljava/lang/Object;)V", TtmlNode.TAG_P, "(Ljava/lang/Object;)Z", "s", "(Z)Z", "", "w", "(C)Z", "u", "(I)Z", "", "t", "(F)Z", "", "v", "(J)Z", "N", "Landroidx/compose/runtime/RecomposeScope;", "scope", "m", "(Landroidx/compose/runtime/RecomposeScope;)V", "effect", "h", "Landroidx/compose/runtime/CompositionLocal;", "C", "(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;", "", "Landroidx/compose/runtime/ProvidedValue;", "values", "r", "([Landroidx/compose/runtime/ProvidedValue;)V", "S", "Q", "(Landroidx/compose/runtime/ProvidedValue;)V", "f", "H", "Landroidx/compose/runtime/CompositionContext;", "o", "()Landroidx/compose/runtime/CompositionContext;", "Landroidx/compose/runtime/Applier;", "z", "()Landroidx/compose/runtime/Applier;", "getApplier$annotations", "applier", "x", "()Z", "getInserting$annotations", "inserting", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getSkipping$annotations", "skipping", "l", "getDefaultsInvalid$annotations", "defaultsInvalid", "I", "()Landroidx/compose/runtime/RecomposeScope;", "getRecomposeScope$annotations", "recomposeScope", "()I", "getCompoundKeyHash$annotations", "compoundKeyHash", "Landroidx/compose/runtime/CompositionLocalMap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/runtime/CompositionLocalMap;", "currentCompositionLocalMap", "Landroidx/compose/runtime/tooling/CompositionData;", "M", "()Landroidx/compose/runtime/tooling/CompositionData;", "compositionData", "Lkotlin/coroutines/CoroutineContext;", "D", "()Lkotlin/coroutines/CoroutineContext;", "getApplyCoroutineContext$annotations", "applyCoroutineContext", "Companion", "Landroidx/compose/runtime/ComposerImpl;", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface Composer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f24603a;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m150671d2 = {"Landroidx/compose/runtime/Composer$Companion;", "", "<init>", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "Empty", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f24603a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final Object Empty = new Object() { // from class: androidx.compose.runtime.Composer$Companion$Empty$1
            public String toString() {
                return "Empty";
            }
        };

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Object m14946a() {
            return Empty;
        }
    }

    /* JADX INFO: renamed from: A */
    ScopeUpdateScope mo14898A();

    /* JADX INFO: renamed from: B */
    void mo14899B();

    /* JADX INFO: renamed from: C */
    Object mo14900C(CompositionLocal key);

    /* JADX INFO: renamed from: D */
    CoroutineContext mo14901D();

    /* JADX INFO: renamed from: E */
    void mo14902E(Object value);

    /* JADX INFO: renamed from: F */
    void mo14903F();

    /* JADX INFO: renamed from: G */
    void mo14904G(MovableContent value, Object parameter);

    /* JADX INFO: renamed from: H */
    void mo14905H();

    /* JADX INFO: renamed from: I */
    RecomposeScope mo14906I();

    /* JADX INFO: renamed from: J */
    void mo14907J();

    /* JADX INFO: renamed from: K */
    void mo14908K(int key);

    /* JADX INFO: renamed from: L */
    Object mo14909L();

    /* JADX INFO: renamed from: M */
    CompositionData mo14910M();

    /* JADX INFO: renamed from: N */
    boolean mo14911N(Object value);

    /* JADX INFO: renamed from: O */
    void mo14912O();

    /* JADX INFO: renamed from: P */
    void mo14913P(int key, Object dataKey);

    /* JADX INFO: renamed from: Q */
    void mo14914Q(ProvidedValue value);

    /* JADX INFO: renamed from: R */
    void mo14915R(Function0 factory);

    /* JADX INFO: renamed from: S */
    void mo14916S();

    /* JADX INFO: renamed from: T */
    int mo14917T();

    /* JADX INFO: renamed from: U */
    void mo14918U();

    /* JADX INFO: renamed from: V */
    void mo14919V();

    /* JADX INFO: renamed from: a */
    void mo14920a(boolean changed);

    /* JADX INFO: renamed from: b */
    boolean mo14921b();

    /* JADX INFO: renamed from: c */
    void mo14922c(Object value, Function2 block);

    /* JADX INFO: renamed from: d */
    CompositionLocalMap mo14923d();

    /* JADX INFO: renamed from: e */
    void mo14924e();

    /* JADX INFO: renamed from: f */
    void mo14925f();

    /* JADX INFO: renamed from: g */
    void mo14926g();

    /* JADX INFO: renamed from: h */
    void mo14927h(Function0 effect);

    /* JADX INFO: renamed from: i */
    void mo14928i();

    /* JADX INFO: renamed from: j */
    void mo14929j(int key, Object dataKey);

    /* JADX INFO: renamed from: k */
    void mo14930k();

    /* JADX INFO: renamed from: l */
    boolean mo14931l();

    /* JADX INFO: renamed from: m */
    void mo14932m(RecomposeScope scope);

    /* JADX INFO: renamed from: n */
    void mo14933n();

    /* JADX INFO: renamed from: o */
    CompositionContext mo14934o();

    /* JADX INFO: renamed from: p */
    boolean mo14935p(Object value);

    /* JADX INFO: renamed from: q */
    void mo14936q(int key);

    /* JADX INFO: renamed from: r */
    void mo14937r(ProvidedValue[] values);

    /* JADX INFO: renamed from: s */
    boolean mo14938s(boolean value);

    /* JADX INFO: renamed from: t */
    boolean mo14939t(float value);

    /* JADX INFO: renamed from: u */
    boolean mo14940u(int value);

    /* JADX INFO: renamed from: v */
    boolean mo14941v(long value);

    /* JADX INFO: renamed from: w */
    boolean mo14942w(char value);

    /* JADX INFO: renamed from: x */
    boolean mo14943x();

    /* JADX INFO: renamed from: y */
    Composer mo14944y(int key);

    /* JADX INFO: renamed from: z */
    Applier mo14945z();
}
