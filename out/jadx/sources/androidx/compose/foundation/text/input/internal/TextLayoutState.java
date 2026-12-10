package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.layout.AbstractC1623a;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ0\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0019ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u001a\u0010\"\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0019H\u0000ø\u0001\u0000¢\u0006\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&RC\u00100\u001a#\u0012\u0004\u0012\u00020\u000e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160)\u0012\u0004\u0012\u00020\u000b\u0018\u00010(¢\u0006\u0002\b*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001d\u00104\u001a\u0004\u0018\u00010\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010&\u001a\u0004\b2\u00103R/\u0010=\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R/\u0010@\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b>\u00108\u001a\u0004\b7\u0010:\"\u0004\b?\u0010<R/\u0010B\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u00108\u001a\u0004\b>\u0010:\"\u0004\bA\u0010<R1\u0010H\u001a\u00020C2\u0006\u00106\u001a\u00020C8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bD\u00108\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0017\u0010L\u001a\u00020I8\u0006¢\u0006\f\n\u0004\b\u001d\u0010J\u001a\u0004\b1\u0010K\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006M"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "", "<init>", "()V", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/ui/text/TextStyle;", "textStyle", "", "singleLine", "softWrap", "", "r", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/ui/text/TextStyle;ZZ)V", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontFamilyResolver", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/text/TextLayoutResult;", "l", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/font/FontFamily$Resolver;J)Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/ui/geometry/Offset;", C14170v8.h.f104147L, "coerceInVisibleBounds", "", "h", "(JZ)I", "offset", CampaignEx.JSON_KEY_AD_K, "(J)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)J", "Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache;", "a", "Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache;", "layoutCache", "Lkotlin/Function2;", "Lkotlin/Function0;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function2;", "getOnTextLayout", "()Lkotlin/jvm/functions/Function2;", TtmlNode.TAG_P, "(Lkotlin/jvm/functions/Function2;)V", "onTextLayout", "c", "f", "()Landroidx/compose/ui/text/TextLayoutResult;", "layoutResult", "Landroidx/compose/ui/layout/LayoutCoordinates;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/MutableState;", "j", "()Landroidx/compose/ui/layout/LayoutCoordinates;", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "textLayoutNodeCoordinates", "e", "m", "coreNodeCoordinates", C13832nb.f102296q, "decoratorNodeCoordinates", "Landroidx/compose/ui/unit/Dp;", "g", "()F", "o", "(F)V", "minHeightForSingleLineField", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "()Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "bringIntoViewRequester", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextLayoutState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private TextFieldLayoutStateCache layoutCache;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Function2 onTextLayout;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TextFieldLayoutStateCache layoutResult;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState textLayoutNodeCoordinates;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableState coreNodeCoordinates;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutableState decoratorNodeCoordinates;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableState minHeightForSingleLineField;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final BringIntoViewRequester bringIntoViewRequester;

    public TextLayoutState() {
        TextFieldLayoutStateCache textFieldLayoutStateCache = new TextFieldLayoutStateCache();
        this.layoutCache = textFieldLayoutStateCache;
        this.layoutResult = textFieldLayoutStateCache;
        this.textLayoutNodeCoordinates = SnapshotStateKt.m15826i(null, SnapshotStateKt.m15828k());
        this.coreNodeCoordinates = SnapshotStateKt.m15826i(null, SnapshotStateKt.m15828k());
        this.decoratorNodeCoordinates = SnapshotStateKt.m15826i(null, SnapshotStateKt.m15828k());
        this.minHeightForSingleLineField = SnapshotStateKt__SnapshotStateKt.m15856e(C1840Dp.m23551d(C1840Dp.m23553h(0)), null, 2, null);
        this.bringIntoViewRequester = BringIntoViewRequesterKt.m6805a();
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ int m8022i(TextLayoutState textLayoutState, long j3, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        return textLayoutState.m8029h(j3, z2);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    /* JADX INFO: renamed from: b */
    public final long m8023b(long offset) {
        Rect rectM17508a;
        LayoutCoordinates layoutCoordinatesM8030j = m8030j();
        if (layoutCoordinatesM8030j == null) {
            rectM17508a = Rect.INSTANCE.m17508a();
        } else {
            if (layoutCoordinatesM8030j.mo19647P()) {
                LayoutCoordinates layoutCoordinatesM8026e = m8026e();
                rectM17508a = null;
                if (layoutCoordinatesM8026e != null) {
                    rectM17508a = AbstractC1623a.m19861a(layoutCoordinatesM8026e, layoutCoordinatesM8030j, false, 2, null);
                }
            } else {
                rectM17508a = Rect.INSTANCE.m17508a();
            }
            if (rectM17508a == null) {
                rectM17508a = Rect.INSTANCE.m17508a();
            }
        }
        return TextLayoutStateKt.m8040a(offset, rectM17508a);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final BringIntoViewRequester getBringIntoViewRequester() {
        return this.bringIntoViewRequester;
    }

    /* JADX INFO: renamed from: d */
    public final LayoutCoordinates m8025d() {
        return (LayoutCoordinates) this.coreNodeCoordinates.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final LayoutCoordinates m8026e() {
        return (LayoutCoordinates) this.decoratorNodeCoordinates.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final TextLayoutResult m8027f() {
        return (TextLayoutResult) this.layoutResult.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final float m8028g() {
        return ((C1840Dp) this.minHeightForSingleLineField.getValue()).getValue();
    }

    /* JADX INFO: renamed from: h */
    public final int m8029h(long position, boolean coerceInVisibleBounds) {
        TextLayoutResult textLayoutResultM8027f = m8027f();
        if (textLayoutResultM8027f == null) {
            return -1;
        }
        if (coerceInVisibleBounds) {
            position = m8023b(position);
        }
        return textLayoutResultM8027f.m22370x(TextLayoutStateKt.m8041b(this, position));
    }

    /* JADX INFO: renamed from: j */
    public final LayoutCoordinates m8030j() {
        return (LayoutCoordinates) this.textLayoutNodeCoordinates.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m8031k(long offset) {
        TextLayoutResult textLayoutResultM8027f = m8027f();
        if (textLayoutResultM8027f == null) {
            return false;
        }
        long jM8041b = TextLayoutStateKt.m8041b(this, m8023b(offset));
        int iM22364r = textLayoutResultM8027f.m22364r(Offset.m17463n(jM8041b));
        return Offset.m17462m(jM8041b) >= textLayoutResultM8027f.m22365s(iM22364r) && Offset.m17462m(jM8041b) <= textLayoutResultM8027f.m22366t(iM22364r);
    }

    /* JADX INFO: renamed from: l */
    public final TextLayoutResult m8032l(Density density, LayoutDirection layoutDirection, FontFamily.Resolver fontFamilyResolver, long constraints) {
        TextLayoutResult textLayoutResultM7973v = this.layoutCache.m7973v(density, layoutDirection, fontFamilyResolver, constraints);
        Function2 function2 = this.onTextLayout;
        if (function2 != null) {
            function2.invoke(density, new Function0<TextLayoutResult>() { // from class: androidx.compose.foundation.text.input.internal.TextLayoutState$layoutWithNewMeasureInputs$1$textLayoutProvider$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final TextLayoutResult invoke() {
                    return this.f11035g.layoutCache.getValue();
                }
            });
        }
        return textLayoutResultM7973v;
    }

    /* JADX INFO: renamed from: m */
    public final void m8033m(LayoutCoordinates layoutCoordinates) {
        this.coreNodeCoordinates.setValue(layoutCoordinates);
    }

    /* JADX INFO: renamed from: n */
    public final void m8034n(LayoutCoordinates layoutCoordinates) {
        this.decoratorNodeCoordinates.setValue(layoutCoordinates);
    }

    /* JADX INFO: renamed from: o */
    public final void m8035o(float f3) {
        this.minHeightForSingleLineField.setValue(C1840Dp.m23551d(f3));
    }

    /* JADX INFO: renamed from: p */
    public final void m8036p(Function2 function2) {
        this.onTextLayout = function2;
    }

    /* JADX INFO: renamed from: q */
    public final void m8037q(LayoutCoordinates layoutCoordinates) {
        this.textLayoutNodeCoordinates.setValue(layoutCoordinates);
    }

    /* JADX INFO: renamed from: r */
    public final void m8038r(TransformedTextFieldState textFieldState, TextStyle textStyle, boolean singleLine, boolean softWrap) {
        this.layoutCache.m7974z(textFieldState, textStyle, singleLine, softWrap);
    }
}
