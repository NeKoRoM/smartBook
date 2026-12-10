package androidx.compose.p005ui.platform;

import androidx.compose.p005ui.autofill.Autofill;
import androidx.compose.p005ui.autofill.AutofillTree;
import androidx.compose.p005ui.focus.FocusManager;
import androidx.compose.p005ui.graphics.GraphicsContext;
import androidx.compose.p005ui.hapticfeedback.HapticFeedback;
import androidx.compose.p005ui.input.InputModeManager;
import androidx.compose.p005ui.input.pointer.PointerIconService;
import androidx.compose.p005ui.node.Owner;
import androidx.compose.p005ui.text.font.Font;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.input.TextInputService;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a2\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"(\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u000f8GX\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u0013\"&\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000f8GX\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0011\u0012\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001c\u0010\u0013\"\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000f8\u0006¢\u0006\f\n\u0004\b \u0010\u0011\u001a\u0004\b \u0010\u0013\"\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u000f8\u0006¢\u0006\f\n\u0004\b#\u0010\u0011\u001a\u0004\b$\u0010\u0013\"\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020&0\u000f8\u0006¢\u0006\f\n\u0004\b'\u0010\u0011\u001a\u0004\b#\u0010\u0013\"\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020)0\u000f8\u0006¢\u0006\f\n\u0004\b*\u0010\u0011\u001a\u0004\b'\u0010\u0013\"&\u0010/\u001a\b\u0012\u0004\u0012\u00020,0\u000f8GX\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010\u0011\u0012\u0004\b.\u0010\u0019\u001a\u0004\b-\u0010\u0013\"\u001d\u00102\u001a\b\u0012\u0004\u0012\u0002000\u000f8\u0006¢\u0006\f\n\u0004\b1\u0010\u0011\u001a\u0004\b*\u0010\u0013\"\u001d\u00105\u001a\b\u0012\u0004\u0012\u0002030\u000f8\u0006¢\u0006\f\n\u0004\b4\u0010\u0011\u001a\u0004\b1\u0010\u0013\"\u001d\u00108\u001a\b\u0012\u0004\u0012\u0002060\u000f8\u0006¢\u0006\f\n\u0004\b7\u0010\u0011\u001a\u0004\b4\u0010\u0013\"\u001d\u0010;\u001a\b\u0012\u0004\u0012\u0002090\u000f8\u0006¢\u0006\f\n\u0004\b:\u0010\u0011\u001a\u0004\b7\u0010\u0013\"(\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u0010\u0011\u0012\u0004\b?\u0010\u0019\u001a\u0004\b>\u0010\u0013\"\u001f\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010A0\u000f8\u0006¢\u0006\f\n\u0004\bB\u0010\u0011\u001a\u0004\bC\u0010\u0013\"\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020E0\u000f8\u0006¢\u0006\f\n\u0004\bC\u0010\u0011\u001a\u0004\bF\u0010\u0013\"\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f8\u0006¢\u0006\f\n\u0004\bF\u0010\u0011\u001a\u0004\bH\u0010\u0013\"\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020J0\u000f8\u0006¢\u0006\f\n\u0004\bH\u0010\u0011\u001a\u0004\bK\u0010\u0013\"\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020M0\u000f8\u0006¢\u0006\f\n\u0004\bK\u0010\u0011\u001a\u0004\bN\u0010\u0013\"\"\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010P0\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bN\u0010\u0011\u001a\u0004\b:\u0010\u0013\" \u0010S\u001a\b\u0012\u0004\u0012\u00020R0\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b=\u0010\u0013\"\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020R0T8F¢\u0006\u0006\u001a\u0004\bB\u0010U¨\u0006W"}, m150671d2 = {"Landroidx/compose/ui/node/Owner;", "owner", "Landroidx/compose/ui/platform/UriHandler;", "uriHandler", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", "a", "(Landroidx/compose/ui/node/Owner;Landroidx/compose/ui/platform/UriHandler;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "", "name", "", "t", "(Ljava/lang/String;)Ljava/lang/Void;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/platform/AccessibilityManager;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "c", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalAccessibilityManager", "Landroidx/compose/ui/autofill/Autofill;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getLocalAutofill", "getLocalAutofill$annotations", "()V", "LocalAutofill", "Landroidx/compose/ui/autofill/AutofillTree;", "getLocalAutofillTree", "getLocalAutofillTree$annotations", "LocalAutofillTree", "Landroidx/compose/ui/platform/ClipboardManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "LocalClipboardManager", "Landroidx/compose/ui/graphics/GraphicsContext;", "e", "h", "LocalGraphicsContext", "Landroidx/compose/ui/unit/Density;", "f", "LocalDensity", "Landroidx/compose/ui/focus/FocusManager;", "g", "LocalFocusManager", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "getLocalFontLoader", "getLocalFontLoader$annotations", "LocalFontLoader", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "i", "LocalFontFamilyResolver", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "j", "LocalHapticFeedback", "Landroidx/compose/ui/input/InputModeManager;", CampaignEx.JSON_KEY_AD_K, "LocalInputModeManager", "Landroidx/compose/ui/unit/LayoutDirection;", "l", "LocalLayoutDirection", "Landroidx/compose/ui/text/input/TextInputService;", "m", "getLocalTextInputService", "getLocalTextInputService$annotations", "LocalTextInputService", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", C13832nb.f102296q, "o", "LocalSoftwareKeyboardController", "Landroidx/compose/ui/platform/TextToolbar;", TtmlNode.TAG_P, "LocalTextToolbar", CampaignEx.JSON_KEY_AD_Q, "LocalUriHandler", "Landroidx/compose/ui/platform/ViewConfiguration;", "r", "LocalViewConfiguration", "Landroidx/compose/ui/platform/WindowInfo;", "s", "LocalWindowInfo", "Landroidx/compose/ui/input/pointer/PointerIconService;", "LocalPointerIconService", "", "LocalProvidableScrollCaptureInProgress", "Landroidx/compose/runtime/CompositionLocal;", "()Landroidx/compose/runtime/CompositionLocal;", "LocalScrollCaptureInProgress", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CompositionLocalsKt {

    /* JADX INFO: renamed from: a */
    private static final ProvidableCompositionLocal f29029a = CompositionLocalKt.m15174g(new Function0<AccessibilityManager>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalAccessibilityManager$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AccessibilityManager invoke() {
            return null;
        }
    });

    /* JADX INFO: renamed from: b */
    private static final ProvidableCompositionLocal f29030b = CompositionLocalKt.m15174g(new Function0<Autofill>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalAutofill$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Autofill invoke() {
            return null;
        }
    });

    /* JADX INFO: renamed from: c */
    private static final ProvidableCompositionLocal f29031c = CompositionLocalKt.m15174g(new Function0<AutofillTree>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalAutofillTree$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AutofillTree invoke() {
            CompositionLocalsKt.m21174t("LocalAutofillTree");
            throw new KotlinNothingValueException();
        }
    });

    /* JADX INFO: renamed from: d */
    private static final ProvidableCompositionLocal f29032d = CompositionLocalKt.m15174g(new Function0<ClipboardManager>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalClipboardManager$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ClipboardManager invoke() {
            CompositionLocalsKt.m21174t("LocalClipboardManager");
            throw new KotlinNothingValueException();
        }
    });

    /* JADX INFO: renamed from: e */
    private static final ProvidableCompositionLocal f29033e = CompositionLocalKt.m15174g(new Function0<GraphicsContext>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalGraphicsContext$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final GraphicsContext invoke() {
            CompositionLocalsKt.m21174t("LocalGraphicsContext");
            throw new KotlinNothingValueException();
        }
    });

    /* JADX INFO: renamed from: f */
    private static final ProvidableCompositionLocal f29034f = CompositionLocalKt.m15174g(new Function0<Density>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalDensity$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Density invoke() {
            CompositionLocalsKt.m21174t("LocalDensity");
            throw new KotlinNothingValueException();
        }
    });

    /* JADX INFO: renamed from: g */
    private static final ProvidableCompositionLocal f29035g = CompositionLocalKt.m15174g(new Function0<FocusManager>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalFocusManager$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final FocusManager invoke() {
            CompositionLocalsKt.m21174t("LocalFocusManager");
            throw new KotlinNothingValueException();
        }
    });

    /* JADX INFO: renamed from: h */
    private static final ProvidableCompositionLocal f29036h = CompositionLocalKt.m15174g(new Function0<Font.ResourceLoader>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalFontLoader$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Font.ResourceLoader invoke() {
            CompositionLocalsKt.m21174t("LocalFontLoader");
            throw new KotlinNothingValueException();
        }
    });

    /* JADX INFO: renamed from: i */
    private static final ProvidableCompositionLocal f29037i = CompositionLocalKt.m15174g(new Function0<FontFamily.Resolver>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalFontFamilyResolver$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final FontFamily.Resolver invoke() {
            CompositionLocalsKt.m21174t("LocalFontFamilyResolver");
            throw new KotlinNothingValueException();
        }
    });

    /* JADX INFO: renamed from: j */
    private static final ProvidableCompositionLocal f29038j = CompositionLocalKt.m15174g(new Function0<HapticFeedback>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalHapticFeedback$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HapticFeedback invoke() {
            CompositionLocalsKt.m21174t("LocalHapticFeedback");
            throw new KotlinNothingValueException();
        }
    });

    /* JADX INFO: renamed from: k */
    private static final ProvidableCompositionLocal f29039k = CompositionLocalKt.m15174g(new Function0<InputModeManager>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalInputModeManager$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InputModeManager invoke() {
            CompositionLocalsKt.m21174t("LocalInputManager");
            throw new KotlinNothingValueException();
        }
    });

    /* JADX INFO: renamed from: l */
    private static final ProvidableCompositionLocal f29040l = CompositionLocalKt.m15174g(new Function0<LayoutDirection>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalLayoutDirection$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LayoutDirection invoke() {
            CompositionLocalsKt.m21174t("LocalLayoutDirection");
            throw new KotlinNothingValueException();
        }
    });

    /* JADX INFO: renamed from: m */
    private static final ProvidableCompositionLocal f29041m = CompositionLocalKt.m15174g(new Function0<TextInputService>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalTextInputService$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TextInputService invoke() {
            return null;
        }
    });

    /* JADX INFO: renamed from: n */
    private static final ProvidableCompositionLocal f29042n = CompositionLocalKt.m15174g(new Function0<SoftwareKeyboardController>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalSoftwareKeyboardController$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SoftwareKeyboardController invoke() {
            return null;
        }
    });

    /* JADX INFO: renamed from: o */
    private static final ProvidableCompositionLocal f29043o = CompositionLocalKt.m15174g(new Function0<TextToolbar>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalTextToolbar$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TextToolbar invoke() {
            CompositionLocalsKt.m21174t("LocalTextToolbar");
            throw new KotlinNothingValueException();
        }
    });

    /* JADX INFO: renamed from: p */
    private static final ProvidableCompositionLocal f29044p = CompositionLocalKt.m15174g(new Function0<UriHandler>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalUriHandler$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final UriHandler invoke() {
            CompositionLocalsKt.m21174t("LocalUriHandler");
            throw new KotlinNothingValueException();
        }
    });

    /* JADX INFO: renamed from: q */
    private static final ProvidableCompositionLocal f29045q = CompositionLocalKt.m15174g(new Function0<ViewConfiguration>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalViewConfiguration$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ViewConfiguration invoke() {
            CompositionLocalsKt.m21174t("LocalViewConfiguration");
            throw new KotlinNothingValueException();
        }
    });

    /* JADX INFO: renamed from: r */
    private static final ProvidableCompositionLocal f29046r = CompositionLocalKt.m15174g(new Function0<WindowInfo>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalWindowInfo$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final WindowInfo invoke() {
            CompositionLocalsKt.m21174t("LocalWindowInfo");
            throw new KotlinNothingValueException();
        }
    });

    /* JADX INFO: renamed from: s */
    private static final ProvidableCompositionLocal f29047s = CompositionLocalKt.m15174g(new Function0<PointerIconService>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalPointerIconService$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PointerIconService invoke() {
            return null;
        }
    });

    /* JADX INFO: renamed from: t */
    private static final ProvidableCompositionLocal f29048t = CompositionLocalKt.m15172e(null, new Function0<Boolean>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalProvidableScrollCaptureInProgress$1
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }, 1, null);

    /* JADX INFO: renamed from: a */
    public static final void m21155a(final Owner owner, final UriHandler uriHandler, Function2 function2, Composer composer, final int i3) {
        int i4;
        final Function2 function3;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(874662829);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? composerMo14944y.mo14935p(owner) : composerMo14944y.mo14911N(owner) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= (i3 & 64) == 0 ? composerMo14944y.mo14935p(uriHandler) : composerMo14944y.mo14911N(uriHandler) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            function3 = function2;
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(874662829, i4, -1, "androidx.compose.ui.platform.ProvideCommonCompositionLocals (CompositionLocals.kt:214)");
            }
            function3 = function2;
            composer2 = composerMo14944y;
            CompositionLocalKt.m15170c(new ProvidedValue[]{f29029a.m15383d(owner.getAccessibilityManager()), f29030b.m15383d(owner.getAutofill()), f29031c.m15383d(owner.getAutofillTree()), f29032d.m15383d(owner.getClipboardManager()), f29034f.m15383d(owner.getDensity()), f29035g.m15383d(owner.getFocusOwner()), f29036h.m15384e(owner.getFontLoader()), f29037i.m15384e(owner.getFontFamilyResolver()), f29038j.m15383d(owner.getHapticFeedBack()), f29039k.m15383d(owner.getInputModeManager()), f29040l.m15383d(owner.getLayoutDirection()), f29041m.m15383d(owner.getTextInputService()), f29042n.m15383d(owner.getSoftwareKeyboardController()), f29043o.m15383d(owner.getTextToolbar()), f29044p.m15383d(uriHandler), f29045q.m15383d(owner.getViewConfiguration()), f29046r.m15383d(owner.getWindowInfo()), f29047s.m15383d(owner.getPointerIconService()), f29033e.m15383d(owner.getGraphicsContext())}, function3, composer2, ProvidedValue.f24868i | ((i4 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$ProvideCommonCompositionLocals$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m21194b(Composer composer3, int i5) {
                    CompositionLocalsKt.m21155a(owner, uriHandler, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m21194b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public static final ProvidableCompositionLocal m21157c() {
        return f29029a;
    }

    /* JADX INFO: renamed from: d */
    public static final ProvidableCompositionLocal m21158d() {
        return f29032d;
    }

    /* JADX INFO: renamed from: e */
    public static final ProvidableCompositionLocal m21159e() {
        return f29034f;
    }

    /* JADX INFO: renamed from: f */
    public static final ProvidableCompositionLocal m21160f() {
        return f29035g;
    }

    /* JADX INFO: renamed from: g */
    public static final ProvidableCompositionLocal m21161g() {
        return f29037i;
    }

    /* JADX INFO: renamed from: h */
    public static final ProvidableCompositionLocal m21162h() {
        return f29033e;
    }

    /* JADX INFO: renamed from: i */
    public static final ProvidableCompositionLocal m21163i() {
        return f29038j;
    }

    /* JADX INFO: renamed from: j */
    public static final ProvidableCompositionLocal m21164j() {
        return f29039k;
    }

    /* JADX INFO: renamed from: k */
    public static final ProvidableCompositionLocal m21165k() {
        return f29040l;
    }

    /* JADX INFO: renamed from: l */
    public static final ProvidableCompositionLocal m21166l() {
        return f29047s;
    }

    /* JADX INFO: renamed from: m */
    public static final ProvidableCompositionLocal m21167m() {
        return f29048t;
    }

    /* JADX INFO: renamed from: n */
    public static final CompositionLocal m21168n() {
        return f29048t;
    }

    /* JADX INFO: renamed from: o */
    public static final ProvidableCompositionLocal m21169o() {
        return f29042n;
    }

    /* JADX INFO: renamed from: p */
    public static final ProvidableCompositionLocal m21170p() {
        return f29043o;
    }

    /* JADX INFO: renamed from: q */
    public static final ProvidableCompositionLocal m21171q() {
        return f29044p;
    }

    /* JADX INFO: renamed from: r */
    public static final ProvidableCompositionLocal m21172r() {
        return f29045q;
    }

    /* JADX INFO: renamed from: s */
    public static final ProvidableCompositionLocal m21173s() {
        return f29046r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final Void m21174t(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
