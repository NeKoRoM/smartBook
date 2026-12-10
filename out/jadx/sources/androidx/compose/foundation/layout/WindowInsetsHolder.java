package androidx.compose.foundation.layout;

import android.view.View;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.core.graphics.Insets;
import androidx.core.view.DisplayCutoutCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.json.C13832nb;
import com.json.mediationsdk.C13748d;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 T2\u00020\u0001:\u0001UB\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u001d\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010 \u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\"\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b!\u0010\u0018R\u0017\u0010$\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b#\u0010\u0018R\u0017\u0010&\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b%\u0010\u0018R\u0017\u0010(\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b'\u0010\u0018R\u0017\u0010+\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b)\u0010\u0016\u001a\u0004\b*\u0010\u0018R\u0017\u00101\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u00106\u001a\u0002028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b-\u00105R\u0017\u00107\u001a\u0002028\u0006¢\u0006\f\n\u0004\b#\u00104\u001a\u0004\b3\u00105R\u0017\u00108\u001a\u0002028\u0006¢\u0006\f\n\u0004\b%\u00104\u001a\u0004\b)\u00105R\u0017\u0010:\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b'\u0010.\u001a\u0004\b9\u00100R\u0017\u0010<\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\b;\u00100R\u0017\u0010>\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b=\u00100R\u0017\u0010@\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b?\u00100R\u0017\u0010C\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bA\u0010.\u001a\u0004\bB\u00100R\u0017\u0010E\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b\u0011\u0010.\u001a\u0004\bD\u00100R\u0017\u0010G\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b\u0013\u0010.\u001a\u0004\bF\u00100R\u0017\u0010L\u001a\u00020H8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\b\u001e\u0010KR\u0016\u0010O\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006V"}, m150671d2 = {"Landroidx/compose/foundation/layout/WindowInsetsHolder;", "", "Landroidx/core/view/WindowInsetsCompat;", "insets", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Landroidx/core/view/WindowInsetsCompat;Landroid/view/View;)V", "", TtmlNode.TAG_P, "(Landroid/view/View;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "windowInsets", "", "types", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/core/view/WindowInsetsCompat;I)V", "s", "(Landroidx/core/view/WindowInsetsCompat;)V", "t", "Landroidx/compose/foundation/layout/AndroidWindowInsets;", "a", "Landroidx/compose/foundation/layout/AndroidWindowInsets;", "c", "()Landroidx/compose/foundation/layout/AndroidWindowInsets;", "captionBar", "e", "displayCutout", "f", "ime", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "g", "mandatorySystemGestures", "h", "navigationBars", "l", "statusBars", "m", "systemBars", C13832nb.f102296q, "systemGestures", "i", "getTappableElement", "tappableElement", "Landroidx/compose/foundation/layout/ValueInsets;", "j", "Landroidx/compose/foundation/layout/ValueInsets;", "o", "()Landroidx/compose/foundation/layout/ValueInsets;", C13748d.f101434g, "Landroidx/compose/foundation/layout/WindowInsets;", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/foundation/layout/WindowInsets;", "()Landroidx/compose/foundation/layout/WindowInsets;", "safeDrawing", "safeGestures", "safeContent", "getCaptionBarIgnoringVisibility", "captionBarIgnoringVisibility", "getNavigationBarsIgnoringVisibility", "navigationBarsIgnoringVisibility", "getStatusBarsIgnoringVisibility", "statusBarsIgnoringVisibility", "getSystemBarsIgnoringVisibility", "systemBarsIgnoringVisibility", "r", "getTappableElementIgnoringVisibility", "tappableElementIgnoringVisibility", "getImeAnimationTarget", "imeAnimationTarget", "getImeAnimationSource", "imeAnimationSource", "", "u", "Z", "()Z", "consumes", "v", "I", "accessCount", "Landroidx/compose/foundation/layout/InsetsListener;", "w", "Landroidx/compose/foundation/layout/InsetsListener;", "insetsListener", "x", "Companion", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class WindowInsetsHolder {

    /* JADX INFO: renamed from: A */
    private static boolean f7800A;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: y */
    public static final int f7802y = 8;

    /* JADX INFO: renamed from: z */
    private static final WeakHashMap f7803z = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AndroidWindowInsets captionBar;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AndroidWindowInsets displayCutout;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AndroidWindowInsets ime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AndroidWindowInsets mandatorySystemGestures;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final AndroidWindowInsets navigationBars;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final AndroidWindowInsets statusBars;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final AndroidWindowInsets systemBars;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final AndroidWindowInsets systemGestures;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final AndroidWindowInsets tappableElement;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ValueInsets waterfall;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final WindowInsets safeDrawing;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final WindowInsets safeGestures;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final WindowInsets safeContent;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final ValueInsets captionBarIgnoringVisibility;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ValueInsets navigationBarsIgnoringVisibility;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final ValueInsets statusBarsIgnoringVisibility;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final ValueInsets systemBarsIgnoringVisibility;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final ValueInsets tappableElementIgnoringVisibility;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final ValueInsets imeAnimationTarget;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final ValueInsets imeAnimationSource;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final boolean consumes;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private int accessCount;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final InsetsListener insetsListener;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0013\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m150671d2 = {"Landroidx/compose/foundation/layout/WindowInsetsHolder$Companion;", "", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroidx/compose/foundation/layout/WindowInsetsHolder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/View;)Landroidx/compose/foundation/layout/WindowInsetsHolder;", "Landroidx/core/view/WindowInsetsCompat;", "windowInsets", "", "type", "", "name", "Landroidx/compose/foundation/layout/AndroidWindowInsets;", "e", "(Landroidx/core/view/WindowInsetsCompat;ILjava/lang/String;)Landroidx/compose/foundation/layout/AndroidWindowInsets;", "Landroidx/compose/foundation/layout/ValueInsets;", "f", "(Landroidx/core/view/WindowInsetsCompat;ILjava/lang/String;)Landroidx/compose/foundation/layout/ValueInsets;", "c", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsetsHolder;", "", "testInsets", "Z", "Ljava/util/WeakHashMap;", "viewMap", "Ljava/util/WeakHashMap;", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: d */
        private final WindowInsetsHolder m5546d(View view) {
            WindowInsetsHolder windowInsetsHolder;
            synchronized (WindowInsetsHolder.f7803z) {
                try {
                    WeakHashMap weakHashMap = WindowInsetsHolder.f7803z;
                    Object obj = weakHashMap.get(view);
                    Object obj2 = obj;
                    if (obj == null) {
                        WindowInsetsHolder windowInsetsHolder2 = new WindowInsetsHolder(null, view, false ? 1 : 0);
                        weakHashMap.put(view, windowInsetsHolder2);
                        obj2 = windowInsetsHolder2;
                    }
                    windowInsetsHolder = (WindowInsetsHolder) obj2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return windowInsetsHolder;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public final AndroidWindowInsets m5547e(WindowInsetsCompat windowInsets, int type, String name) {
            AndroidWindowInsets androidWindowInsets = new AndroidWindowInsets(type, name);
            if (windowInsets != null) {
                androidWindowInsets.m5019j(windowInsets, type);
            }
            return androidWindowInsets;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public final ValueInsets m5548f(WindowInsetsCompat windowInsets, int type, String name) {
            Insets insetsM28191g;
            if (windowInsets == null || (insetsM28191g = windowInsets.m28191g(type)) == null) {
                insetsM28191g = Insets.f35483e;
            }
            return WindowInsets_androidKt.m5657a(insetsM28191g, name);
        }

        /* JADX INFO: renamed from: c */
        public final WindowInsetsHolder m5549c(Composer composer, int i3) {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1366542614, i3, -1, "androidx.compose.foundation.layout.WindowInsetsHolder.Companion.current (WindowInsets.android.kt:626)");
            }
            final View view = (View) composer.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
            final WindowInsetsHolder windowInsetsHolderM5546d = m5546d(view);
            boolean zMo14911N = composer.mo14911N(windowInsetsHolderM5546d) | composer.mo14911N(view);
            Object objMo14909L = composer.mo14909L();
            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.layout.WindowInsetsHolder$Companion$current$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        windowInsetsHolderM5546d.m5540p(view);
                        final WindowInsetsHolder windowInsetsHolder = windowInsetsHolderM5546d;
                        final View view2 = view;
                        return new DisposableEffectResult() { // from class: androidx.compose.foundation.layout.WindowInsetsHolder$Companion$current$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                windowInsetsHolder.m5526b(view2);
                            }
                        };
                    }
                };
                composer.mo14902E(objMo14909L);
            }
            EffectsKt.m15217b(windowInsetsHolderM5546d, (Function1) objMo14909L, composer, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            return windowInsetsHolderM5546d;
        }
    }

    private WindowInsetsHolder(WindowInsetsCompat windowInsetsCompat, View view) {
        DisplayCutoutCompat displayCutoutCompatM28189e;
        Insets insetsM27737e;
        Companion companion = INSTANCE;
        this.captionBar = companion.m5547e(windowInsetsCompat, WindowInsetsCompat.Type.m28249a(), "captionBar");
        AndroidWindowInsets androidWindowInsetsM5547e = companion.m5547e(windowInsetsCompat, WindowInsetsCompat.Type.m28250b(), "displayCutout");
        this.displayCutout = androidWindowInsetsM5547e;
        AndroidWindowInsets androidWindowInsetsM5547e2 = companion.m5547e(windowInsetsCompat, WindowInsetsCompat.Type.m28251c(), "ime");
        this.ime = androidWindowInsetsM5547e2;
        AndroidWindowInsets androidWindowInsetsM5547e3 = companion.m5547e(windowInsetsCompat, WindowInsetsCompat.Type.m28253e(), "mandatorySystemGestures");
        this.mandatorySystemGestures = androidWindowInsetsM5547e3;
        this.navigationBars = companion.m5547e(windowInsetsCompat, WindowInsetsCompat.Type.m28254f(), "navigationBars");
        this.statusBars = companion.m5547e(windowInsetsCompat, WindowInsetsCompat.Type.m28255g(), "statusBars");
        AndroidWindowInsets androidWindowInsetsM5547e4 = companion.m5547e(windowInsetsCompat, WindowInsetsCompat.Type.m28256h(), "systemBars");
        this.systemBars = androidWindowInsetsM5547e4;
        AndroidWindowInsets androidWindowInsetsM5547e5 = companion.m5547e(windowInsetsCompat, WindowInsetsCompat.Type.m28257i(), "systemGestures");
        this.systemGestures = androidWindowInsetsM5547e5;
        AndroidWindowInsets androidWindowInsetsM5547e6 = companion.m5547e(windowInsetsCompat, WindowInsetsCompat.Type.m28258j(), "tappableElement");
        this.tappableElement = androidWindowInsetsM5547e6;
        ValueInsets valueInsetsM5657a = WindowInsets_androidKt.m5657a((windowInsetsCompat == null || (displayCutoutCompatM28189e = windowInsetsCompat.m28189e()) == null || (insetsM27737e = displayCutoutCompatM28189e.m27737e()) == null) ? Insets.f35483e : insetsM27737e, C13748d.f101434g);
        this.waterfall = valueInsetsM5657a;
        WindowInsets windowInsetsM5559i = WindowInsetsKt.m5559i(WindowInsetsKt.m5559i(androidWindowInsetsM5547e4, androidWindowInsetsM5547e2), androidWindowInsetsM5547e);
        this.safeDrawing = windowInsetsM5559i;
        WindowInsets windowInsetsM5559i2 = WindowInsetsKt.m5559i(WindowInsetsKt.m5559i(WindowInsetsKt.m5559i(androidWindowInsetsM5547e6, androidWindowInsetsM5547e3), androidWindowInsetsM5547e5), valueInsetsM5657a);
        this.safeGestures = windowInsetsM5559i2;
        this.safeContent = WindowInsetsKt.m5559i(windowInsetsM5559i, windowInsetsM5559i2);
        this.captionBarIgnoringVisibility = companion.m5548f(windowInsetsCompat, WindowInsetsCompat.Type.m28249a(), "captionBarIgnoringVisibility");
        this.navigationBarsIgnoringVisibility = companion.m5548f(windowInsetsCompat, WindowInsetsCompat.Type.m28254f(), "navigationBarsIgnoringVisibility");
        this.statusBarsIgnoringVisibility = companion.m5548f(windowInsetsCompat, WindowInsetsCompat.Type.m28255g(), "statusBarsIgnoringVisibility");
        this.systemBarsIgnoringVisibility = companion.m5548f(windowInsetsCompat, WindowInsetsCompat.Type.m28256h(), "systemBarsIgnoringVisibility");
        this.tappableElementIgnoringVisibility = companion.m5548f(windowInsetsCompat, WindowInsetsCompat.Type.m28258j(), "tappableElementIgnoringVisibility");
        this.imeAnimationTarget = companion.m5548f(windowInsetsCompat, WindowInsetsCompat.Type.m28251c(), "imeAnimationTarget");
        this.imeAnimationSource = companion.m5548f(windowInsetsCompat, WindowInsetsCompat.Type.m28251c(), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(androidx.compose.p005ui.R.id.f25963I) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.consumes = bool != null ? bool.booleanValue() : true;
        this.insetsListener = new InsetsListener(this);
    }

    public /* synthetic */ WindowInsetsHolder(WindowInsetsCompat windowInsetsCompat, View view, DefaultConstructorMarker defaultConstructorMarker) {
        this(windowInsetsCompat, view);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m5525r(WindowInsetsHolder windowInsetsHolder, WindowInsetsCompat windowInsetsCompat, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        windowInsetsHolder.m5541q(windowInsetsCompat, i3);
    }

    /* JADX INFO: renamed from: b */
    public final void m5526b(View view) {
        int i3 = this.accessCount - 1;
        this.accessCount = i3;
        if (i3 == 0) {
            ViewCompat.m27887N0(view, null);
            ViewCompat.m27903V0(view, null);
            view.removeOnAttachStateChangeListener(this.insetsListener);
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final AndroidWindowInsets getCaptionBar() {
        return this.captionBar;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getConsumes() {
        return this.consumes;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final AndroidWindowInsets getDisplayCutout() {
        return this.displayCutout;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final AndroidWindowInsets getIme() {
        return this.ime;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final AndroidWindowInsets getMandatorySystemGestures() {
        return this.mandatorySystemGestures;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final AndroidWindowInsets getNavigationBars() {
        return this.navigationBars;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final WindowInsets getSafeContent() {
        return this.safeContent;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final WindowInsets getSafeDrawing() {
        return this.safeDrawing;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final WindowInsets getSafeGestures() {
        return this.safeGestures;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final AndroidWindowInsets getStatusBars() {
        return this.statusBars;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final AndroidWindowInsets getSystemBars() {
        return this.systemBars;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final AndroidWindowInsets getSystemGestures() {
        return this.systemGestures;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final ValueInsets getWaterfall() {
        return this.waterfall;
    }

    /* JADX INFO: renamed from: p */
    public final void m5540p(View view) {
        if (this.accessCount == 0) {
            ViewCompat.m27887N0(view, this.insetsListener);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(this.insetsListener);
            ViewCompat.m27903V0(view, this.insetsListener);
        }
        this.accessCount++;
    }

    /* JADX INFO: renamed from: q */
    public final void m5541q(WindowInsetsCompat windowInsets, int types) {
        if (f7800A) {
            android.view.WindowInsets windowInsetsM28207x = windowInsets.m28207x();
            Intrinsics.m151741g(windowInsetsM28207x);
            windowInsets = WindowInsetsCompat.m28183y(windowInsetsM28207x);
        }
        this.captionBar.m5019j(windowInsets, types);
        this.ime.m5019j(windowInsets, types);
        this.displayCutout.m5019j(windowInsets, types);
        this.navigationBars.m5019j(windowInsets, types);
        this.statusBars.m5019j(windowInsets, types);
        this.systemBars.m5019j(windowInsets, types);
        this.systemGestures.m5019j(windowInsets, types);
        this.tappableElement.m5019j(windowInsets, types);
        this.mandatorySystemGestures.m5019j(windowInsets, types);
        if (types == 0) {
            this.captionBarIgnoringVisibility.m5512f(WindowInsets_androidKt.m5661e(windowInsets.m28191g(WindowInsetsCompat.Type.m28249a())));
            this.navigationBarsIgnoringVisibility.m5512f(WindowInsets_androidKt.m5661e(windowInsets.m28191g(WindowInsetsCompat.Type.m28254f())));
            this.statusBarsIgnoringVisibility.m5512f(WindowInsets_androidKt.m5661e(windowInsets.m28191g(WindowInsetsCompat.Type.m28255g())));
            this.systemBarsIgnoringVisibility.m5512f(WindowInsets_androidKt.m5661e(windowInsets.m28191g(WindowInsetsCompat.Type.m28256h())));
            this.tappableElementIgnoringVisibility.m5512f(WindowInsets_androidKt.m5661e(windowInsets.m28191g(WindowInsetsCompat.Type.m28258j())));
            DisplayCutoutCompat displayCutoutCompatM28189e = windowInsets.m28189e();
            if (displayCutoutCompatM28189e != null) {
                this.waterfall.m5512f(WindowInsets_androidKt.m5661e(displayCutoutCompatM28189e.m27737e()));
            }
        }
        Snapshot.INSTANCE.m16676o();
    }

    /* JADX INFO: renamed from: s */
    public final void m5542s(WindowInsetsCompat windowInsets) {
        this.imeAnimationSource.m5512f(WindowInsets_androidKt.m5661e(windowInsets.m28190f(WindowInsetsCompat.Type.m28251c())));
    }

    /* JADX INFO: renamed from: t */
    public final void m5543t(WindowInsetsCompat windowInsets) {
        this.imeAnimationTarget.m5512f(WindowInsets_androidKt.m5661e(windowInsets.m28190f(WindowInsetsCompat.Type.m28251c())));
    }
}
