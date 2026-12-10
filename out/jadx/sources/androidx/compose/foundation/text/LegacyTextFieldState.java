package androidx.compose.foundation.text;

import androidx.compose.p005ui.focus.FocusManager;
import androidx.compose.p005ui.graphics.AndroidPaint_androidKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Paint;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.platform.SoftwareKeyboardController;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.input.EditProcessor;
import androidx.compose.p005ui.text.input.ImeAction;
import androidx.compose.p005ui.text.input.TextFieldValue;
import androidx.compose.p005ui.text.input.TextInputSession;
import androidx.compose.p005ui.text.style.TextOverflow;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJl\u0010!\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fø\u0001\u0000¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u00106\u001a\u0002018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R+\u0010D\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\b8\u0010\f\"\u0004\bB\u0010CR1\u0010J\u001a\u00020E2\u0006\u0010?\u001a\u00020E8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b:\u0010A\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010LR\u001c\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010AR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR+\u0010\\\u001a\u00020X2\u0006\u0010?\u001a\u00020X8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010A\u001a\u0004\b2\u0010Y\"\u0004\bZ\u0010[R+\u0010`\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b]\u0010A\u001a\u0004\b^\u0010\f\"\u0004\b_\u0010CR+\u0010d\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\ba\u0010A\u001a\u0004\bb\u0010\f\"\u0004\bc\u0010CR+\u0010g\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010A\u001a\u0004\be\u0010\f\"\u0004\bf\u0010CR+\u0010j\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010A\u001a\u0004\bh\u0010\f\"\u0004\bi\u0010CR$\u0010n\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010\fR+\u0010r\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bo\u0010A\u001a\u0004\bp\u0010\f\"\u0004\bq\u0010CR\u0014\u0010u\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010tR\"\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010vR#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0006¢\u0006\f\n\u0004\be\u0010v\u001a\u0004\ba\u0010xR#\u0010z\u001a\u000e\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020\u00190\u00178\u0006¢\u0006\f\n\u0004\bb\u0010v\u001a\u0004\b]\u0010xR\u0017\u0010~\u001a\u00020{8\u0006¢\u0006\f\n\u0004\b%\u0010|\u001a\u0004\b@\u0010}R*\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0014\n\u0004\bT\u0010i\u001a\u0004\bk\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R6\u0010\u0084\u0001\u001a\u00030\u0082\u00012\u0007\u0010?\u001a\u00030\u0082\u00018F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0014\n\u0004\b\u000b\u0010A\u001a\u0004\bo\u0010\u007f\"\u0006\b\u0083\u0001\u0010\u0081\u0001R6\u0010\u0086\u0001\u001a\u00030\u0082\u00012\u0007\u0010?\u001a\u00030\u0082\u00018F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0014\n\u0004\bp\u0010A\u001a\u0004\b-\u0010\u007f\"\u0006\b\u0085\u0001\u0010\u0081\u0001R-\u0010\u008b\u0001\u001a\u0004\u0018\u00010K2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010K8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bP\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R-\u0010\u008f\u0001\u001a\u0004\u0018\u00010O2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010O8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bR\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0090\u0001"}, m150671d2 = {"Landroidx/compose/foundation/text/LegacyTextFieldState;", "", "Landroidx/compose/foundation/text/TextDelegate;", "textDelegate", "Landroidx/compose/runtime/RecomposeScope;", "recomposeScope", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "keyboardController", "<init>", "(Landroidx/compose/foundation/text/TextDelegate;Landroidx/compose/runtime/RecomposeScope;Landroidx/compose/ui/platform/SoftwareKeyboardController;)V", "", "x", "()Z", "Landroidx/compose/ui/text/AnnotatedString;", "untransformedText", "visualText", "Landroidx/compose/ui/text/TextStyle;", "textStyle", "softWrap", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontFamilyResolver", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/TextFieldValue;", "", "onValueChange", "Landroidx/compose/foundation/text/KeyboardActions;", "keyboardActions", "Landroidx/compose/ui/focus/FocusManager;", "focusManager", "Landroidx/compose/ui/graphics/Color;", "selectionBackgroundColor", "N", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/ui/focus/FocusManager;J)V", "a", "Landroidx/compose/foundation/text/TextDelegate;", "v", "()Landroidx/compose/foundation/text/TextDelegate;", "setTextDelegate", "(Landroidx/compose/foundation/text/TextDelegate;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/RecomposeScope;", "o", "()Landroidx/compose/runtime/RecomposeScope;", "c", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "h", "()Landroidx/compose/ui/platform/SoftwareKeyboardController;", "Landroidx/compose/ui/text/input/EditProcessor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/text/input/EditProcessor;", C13832nb.f102296q, "()Landroidx/compose/ui/text/input/EditProcessor;", "processor", "Landroidx/compose/ui/text/input/TextInputSession;", "e", "Landroidx/compose/ui/text/input/TextInputSession;", "g", "()Landroidx/compose/ui/text/input/TextInputSession;", "E", "(Landroidx/compose/ui/text/input/TextInputSession;)V", "inputSession", "<set-?>", "f", "Landroidx/compose/runtime/MutableState;", "C", "(Z)V", "hasFocus", "Landroidx/compose/ui/unit/Dp;", CampaignEx.JSON_KEY_AD_K, "()F", "H", "(F)V", "minHeightForSingleLineField", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "_layoutCoordinates", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/foundation/text/TextLayoutResultProxy;", "i", "layoutResultState", "j", "Landroidx/compose/ui/text/AnnotatedString;", "w", "()Landroidx/compose/ui/text/AnnotatedString;", "setUntransformedText", "(Landroidx/compose/ui/text/AnnotatedString;)V", "Landroidx/compose/foundation/text/HandleState;", "()Landroidx/compose/foundation/text/HandleState;", "B", "(Landroidx/compose/foundation/text/HandleState;)V", "handleState", "l", "s", "K", "showFloatingToolbar", "m", "u", "M", "showSelectionHandleStart", "t", "L", "showSelectionHandleEnd", "r", "J", "showCursorHandle", TtmlNode.TAG_P, "Z", "z", "isLayoutResultStale", CampaignEx.JSON_KEY_AD_Q, "y", "D", "isInTouchMode", "Landroidx/compose/foundation/text/KeyboardActionRunner;", "Landroidx/compose/foundation/text/KeyboardActionRunner;", "keyboardActionRunner", "Lkotlin/jvm/functions/Function1;", "onValueChangeOriginal", "()Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/text/input/ImeAction;", "onImeActionPerformed", "Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/graphics/Paint;", "()Landroidx/compose/ui/graphics/Paint;", "highlightPaint", "()J", "setSelectionBackgroundColor-8_81llA", "(J)V", "Landroidx/compose/ui/text/TextRange;", "I", "selectionPreviewHighlightRange", "A", "deletionPreviewHighlightRange", "value", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "F", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "layoutCoordinates", "()Landroidx/compose/foundation/text/TextLayoutResultProxy;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Landroidx/compose/foundation/text/TextLayoutResultProxy;)V", "layoutResult", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LegacyTextFieldState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private TextDelegate textDelegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final RecomposeScope recomposeScope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SoftwareKeyboardController keyboardController;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final EditProcessor processor = new EditProcessor();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private TextInputSession inputSession;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutableState hasFocus;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableState minHeightForSingleLineField;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private LayoutCoordinates _layoutCoordinates;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MutableState layoutResultState;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private AnnotatedString untransformedText;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableState handleState;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final MutableState showFloatingToolbar;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final MutableState showSelectionHandleStart;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final MutableState showSelectionHandleEnd;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final MutableState showCursorHandle;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean isLayoutResultStale;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final MutableState isInTouchMode;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final KeyboardActionRunner keyboardActionRunner;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Function1 onValueChangeOriginal;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Function1 onValueChange;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final Function1 onImeActionPerformed;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final Paint highlightPaint;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private long selectionBackgroundColor;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final MutableState selectionPreviewHighlightRange;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final MutableState deletionPreviewHighlightRange;

    public LegacyTextFieldState(TextDelegate textDelegate, RecomposeScope recomposeScope, SoftwareKeyboardController softwareKeyboardController) {
        this.textDelegate = textDelegate;
        this.recomposeScope = recomposeScope;
        this.keyboardController = softwareKeyboardController;
        Boolean bool = Boolean.FALSE;
        this.hasFocus = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this.minHeightForSingleLineField = SnapshotStateKt__SnapshotStateKt.m15856e(C1840Dp.m23551d(C1840Dp.m23553h(0)), null, 2, null);
        this.layoutResultState = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.handleState = SnapshotStateKt__SnapshotStateKt.m15856e(HandleState.None, null, 2, null);
        this.showFloatingToolbar = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this.showSelectionHandleStart = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this.showSelectionHandleEnd = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this.showCursorHandle = SnapshotStateKt__SnapshotStateKt.m15856e(bool, null, 2, null);
        this.isLayoutResultStale = true;
        this.isInTouchMode = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.TRUE, null, 2, null);
        this.keyboardActionRunner = new KeyboardActionRunner(softwareKeyboardController);
        this.onValueChangeOriginal = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.LegacyTextFieldState$onValueChangeOriginal$1
            /* JADX INFO: renamed from: b */
            public final void m7165b(TextFieldValue textFieldValue) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m7165b((TextFieldValue) obj);
                return Unit.f175455a;
            }
        };
        this.onValueChange = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.LegacyTextFieldState$onValueChange$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m7164b(TextFieldValue textFieldValue) {
                String strM23114i = textFieldValue.m23114i();
                AnnotatedString untransformedText = this.f10262g.getUntransformedText();
                if (!Intrinsics.m151739e(strM23114i, untransformedText != null ? untransformedText.getText() : null)) {
                    this.f10262g.m7126B(HandleState.None);
                }
                LegacyTextFieldState legacyTextFieldState = this.f10262g;
                TextRange.Companion companion = TextRange.INSTANCE;
                legacyTextFieldState.m7133I(companion.m22400a());
                this.f10262g.m7125A(companion.m22400a());
                this.f10262g.onValueChangeOriginal.invoke(textFieldValue);
                this.f10262g.getRecomposeScope().invalidate();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m7164b((TextFieldValue) obj);
                return Unit.f175455a;
            }
        };
        this.onImeActionPerformed = new Function1<ImeAction, Unit>() { // from class: androidx.compose.foundation.text.LegacyTextFieldState$onImeActionPerformed$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m7163b(int i3) {
                this.f10261g.keyboardActionRunner.m7098d(i3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m7163b(((ImeAction) obj).getValue());
                return Unit.f175455a;
            }
        };
        this.highlightPaint = AndroidPaint_androidKt.m17633a();
        this.selectionBackgroundColor = Color.INSTANCE.m17842f();
        TextRange.Companion companion = TextRange.INSTANCE;
        this.selectionPreviewHighlightRange = SnapshotStateKt__SnapshotStateKt.m15856e(TextRange.m22383b(companion.m22400a()), null, 2, null);
        this.deletionPreviewHighlightRange = SnapshotStateKt__SnapshotStateKt.m15856e(TextRange.m22383b(companion.m22400a()), null, 2, null);
    }

    /* JADX INFO: renamed from: A */
    public final void m7125A(long j3) {
        this.deletionPreviewHighlightRange.setValue(TextRange.m22383b(j3));
    }

    /* JADX INFO: renamed from: B */
    public final void m7126B(HandleState handleState) {
        this.handleState.setValue(handleState);
    }

    /* JADX INFO: renamed from: C */
    public final void m7127C(boolean z2) {
        this.hasFocus.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: D */
    public final void m7128D(boolean z2) {
        this.isInTouchMode.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: E */
    public final void m7129E(TextInputSession textInputSession) {
        this.inputSession = textInputSession;
    }

    /* JADX INFO: renamed from: F */
    public final void m7130F(LayoutCoordinates layoutCoordinates) {
        this._layoutCoordinates = layoutCoordinates;
    }

    /* JADX INFO: renamed from: G */
    public final void m7131G(TextLayoutResultProxy textLayoutResultProxy) {
        this.layoutResultState.setValue(textLayoutResultProxy);
        this.isLayoutResultStale = false;
    }

    /* JADX INFO: renamed from: H */
    public final void m7132H(float f3) {
        this.minHeightForSingleLineField.setValue(C1840Dp.m23551d(f3));
    }

    /* JADX INFO: renamed from: I */
    public final void m7133I(long j3) {
        this.selectionPreviewHighlightRange.setValue(TextRange.m22383b(j3));
    }

    /* JADX INFO: renamed from: J */
    public final void m7134J(boolean z2) {
        this.showCursorHandle.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: K */
    public final void m7135K(boolean z2) {
        this.showFloatingToolbar.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: L */
    public final void m7136L(boolean z2) {
        this.showSelectionHandleEnd.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: M */
    public final void m7137M(boolean z2) {
        this.showSelectionHandleStart.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: N */
    public final void m7138N(AnnotatedString untransformedText, AnnotatedString visualText, TextStyle textStyle, boolean softWrap, Density density, FontFamily.Resolver fontFamilyResolver, Function1 onValueChange, KeyboardActions keyboardActions, FocusManager focusManager, long selectionBackgroundColor) {
        this.onValueChangeOriginal = onValueChange;
        this.selectionBackgroundColor = selectionBackgroundColor;
        KeyboardActionRunner keyboardActionRunner = this.keyboardActionRunner;
        keyboardActionRunner.m7100f(keyboardActions);
        keyboardActionRunner.m7099e(focusManager);
        this.untransformedText = untransformedText;
        TextDelegate textDelegateM7246b = TextDelegateKt.m7246b(this.textDelegate, visualText, textStyle, density, fontFamilyResolver, (448 & 32) != 0 ? true : softWrap, (448 & 64) != 0 ? TextOverflow.INSTANCE.m23501a() : 0, (448 & 128) != 0 ? Integer.MAX_VALUE : 0, (448 & 256) != 0 ? 1 : 0, CollectionsKt.m151042n());
        if (this.textDelegate != textDelegateM7246b) {
            this.isLayoutResultStale = true;
        }
        this.textDelegate = textDelegateM7246b;
    }

    /* JADX INFO: renamed from: c */
    public final long m7139c() {
        return ((TextRange) this.deletionPreviewHighlightRange.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: d */
    public final HandleState m7140d() {
        return (HandleState) this.handleState.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m7141e() {
        return ((Boolean) this.hasFocus.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Paint getHighlightPaint() {
        return this.highlightPaint;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final TextInputSession getInputSession() {
        return this.inputSession;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final SoftwareKeyboardController getKeyboardController() {
        return this.keyboardController;
    }

    /* JADX INFO: renamed from: i */
    public final LayoutCoordinates m7145i() {
        LayoutCoordinates layoutCoordinates = this._layoutCoordinates;
        if (layoutCoordinates == null || !layoutCoordinates.mo19647P()) {
            return null;
        }
        return layoutCoordinates;
    }

    /* JADX INFO: renamed from: j */
    public final TextLayoutResultProxy m7146j() {
        return (TextLayoutResultProxy) this.layoutResultState.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final float m7147k() {
        return ((C1840Dp) this.minHeightForSingleLineField.getValue()).getValue();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Function1 getOnImeActionPerformed() {
        return this.onImeActionPerformed;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Function1 getOnValueChange() {
        return this.onValueChange;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final EditProcessor getProcessor() {
        return this.processor;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final RecomposeScope getRecomposeScope() {
        return this.recomposeScope;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final long getSelectionBackgroundColor() {
        return this.selectionBackgroundColor;
    }

    /* JADX INFO: renamed from: q */
    public final long m7153q() {
        return ((TextRange) this.selectionPreviewHighlightRange.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: r */
    public final boolean m7154r() {
        return ((Boolean) this.showCursorHandle.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: s */
    public final boolean m7155s() {
        return ((Boolean) this.showFloatingToolbar.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: t */
    public final boolean m7156t() {
        return ((Boolean) this.showSelectionHandleEnd.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: u */
    public final boolean m7157u() {
        return ((Boolean) this.showSelectionHandleStart.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final TextDelegate getTextDelegate() {
        return this.textDelegate;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final AnnotatedString getUntransformedText() {
        return this.untransformedText;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m7160x() {
        return (TextRange.m22389h(m7153q()) && TextRange.m22389h(m7139c())) ? false : true;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m7161y() {
        return ((Boolean) this.isInTouchMode.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final boolean getIsLayoutResultStale() {
        return this.isLayoutResultStale;
    }
}
