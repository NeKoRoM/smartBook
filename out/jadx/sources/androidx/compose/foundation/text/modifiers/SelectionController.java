package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.TextPointerIcon_androidKt;
import androidx.compose.foundation.text.selection.MultiWidgetSelectionDelegate;
import androidx.compose.foundation.text.selection.Selectable;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.ClipOp;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.input.pointer.PointerIconKt;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14207w8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\"R\u0017\u0010'\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b\u001f\u0010&\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006("}, m150671d2 = {"Landroidx/compose/foundation/text/modifiers/SelectionController;", "Landroidx/compose/runtime/RememberObserver;", "", "selectableId", "Landroidx/compose/foundation/text/selection/SelectionRegistrar;", "selectionRegistrar", "Landroidx/compose/ui/graphics/Color;", "backgroundSelectionColor", "Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;", "params", "<init>", "(JLandroidx/compose/foundation/text/selection/SelectionRegistrar;JLandroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "Landroidx/compose/ui/text/TextLayoutResult;", "textLayoutResult", "h", "(Landroidx/compose/ui/text/TextLayoutResult;)V", "Landroidx/compose/ui/layout/LayoutCoordinates;", C14207w8.COORDINATES, "g", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "drawScope", "e", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "J", "Landroidx/compose/foundation/text/selection/SelectionRegistrar;", "f", "Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;", "Landroidx/compose/foundation/text/selection/Selectable;", "Landroidx/compose/foundation/text/selection/Selectable;", "selectable", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "modifier", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SelectionController implements RememberObserver {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long selectableId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SelectionRegistrar selectionRegistrar;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long backgroundSelectionColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private StaticTextSelectionParams params;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Selectable selectable;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Modifier modifier;

    private SelectionController(long j3, SelectionRegistrar selectionRegistrar, long j4, StaticTextSelectionParams staticTextSelectionParams) {
        this.selectableId = j3;
        this.selectionRegistrar = selectionRegistrar;
        this.backgroundSelectionColor = j4;
        this.params = staticTextSelectionParams;
        this.modifier = PointerIconKt.m19381b(SelectionControllerKt.m8444b(selectionRegistrar, j3, new Function0<LayoutCoordinates>() { // from class: androidx.compose.foundation.text.modifiers.SelectionController$modifier$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final LayoutCoordinates invoke() {
                return this.f11406g.params.getLayoutCoordinates();
            }
        }), TextPointerIcon_androidKt.m7385a(), false, 2, null);
    }

    public /* synthetic */ SelectionController(long j3, SelectionRegistrar selectionRegistrar, long j4, StaticTextSelectionParams staticTextSelectionParams, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, selectionRegistrar, j4, (i3 & 8) != 0 ? StaticTextSelectionParams.INSTANCE.m8452a() : staticTextSelectionParams, null);
    }

    public /* synthetic */ SelectionController(long j3, SelectionRegistrar selectionRegistrar, long j4, StaticTextSelectionParams staticTextSelectionParams, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, selectionRegistrar, j4, staticTextSelectionParams);
    }

    @Override // androidx.compose.runtime.RememberObserver
    /* JADX INFO: renamed from: b */
    public void mo3050b() {
        this.selectable = this.selectionRegistrar.mo8899h(new MultiWidgetSelectionDelegate(this.selectableId, new Function0<LayoutCoordinates>() { // from class: androidx.compose.foundation.text.modifiers.SelectionController$onRemembered$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final LayoutCoordinates invoke() {
                return this.f11407g.params.getLayoutCoordinates();
            }
        }, new Function0<TextLayoutResult>() { // from class: androidx.compose.foundation.text.modifiers.SelectionController$onRemembered$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextLayoutResult invoke() {
                return this.f11408g.params.getTextLayoutResult();
            }
        }));
    }

    @Override // androidx.compose.runtime.RememberObserver
    /* JADX INFO: renamed from: c */
    public void mo3051c() {
        Selectable selectable = this.selectable;
        if (selectable != null) {
            this.selectionRegistrar.mo8893b(selectable);
            this.selectable = null;
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    /* JADX INFO: renamed from: d */
    public void mo3052d() {
        Selectable selectable = this.selectable;
        if (selectable != null) {
            this.selectionRegistrar.mo8893b(selectable);
            this.selectable = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m8436e(DrawScope drawScope) {
        Selection selection = (Selection) this.selectionRegistrar.mo8897f().m2315c(this.selectableId);
        if (selection == null) {
            return;
        }
        int offset = !selection.getHandlesCrossed() ? selection.getStart().getOffset() : selection.getEnd().getOffset();
        int offset2 = !selection.getHandlesCrossed() ? selection.getEnd().getOffset() : selection.getStart().getOffset();
        if (offset == offset2) {
            return;
        }
        Selectable selectable = this.selectable;
        int iMo8622g = selectable != null ? selectable.mo8622g() : 0;
        Path pathM8449e = this.params.m8449e(RangesKt.m151907h(offset, iMo8622g), RangesKt.m151907h(offset2, iMo8622g));
        if (pathM8449e == null) {
            return;
        }
        if (!this.params.m8450f()) {
            DrawScope.CC.m18470l(drawScope, pathM8449e, this.backgroundSelectionColor, 0.0f, null, null, 0, 60, null);
            return;
        }
        float fM17537i = Size.m17537i(drawScope.mo18415b());
        float fM17535g = Size.m17535g(drawScope.mo18415b());
        int iM17814b = ClipOp.INSTANCE.m17814b();
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo18439b = drawContext.mo18439b();
        drawContext.mo18442e().mo17556e();
        try {
            drawContext.getTransform().mo18449a(0.0f, 0.0f, fM17537i, fM17535g, iM17814b);
            DrawScope.CC.m18470l(drawScope, pathM8449e, this.backgroundSelectionColor, 0.0f, null, null, 0, 60, null);
        } finally {
            drawContext.mo18442e().mo17567p();
            drawContext.mo18443f(jMo18439b);
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Modifier getModifier() {
        return this.modifier;
    }

    /* JADX INFO: renamed from: g */
    public final void m8438g(LayoutCoordinates coordinates) {
        this.params = StaticTextSelectionParams.m8446c(this.params, coordinates, null, 2, null);
        this.selectionRegistrar.mo8892a(this.selectableId);
    }

    /* JADX INFO: renamed from: h */
    public final void m8439h(TextLayoutResult textLayoutResult) {
        TextLayoutResult textLayoutResult2 = this.params.getTextLayoutResult();
        if (textLayoutResult2 != null && !Intrinsics.m151739e(textLayoutResult2.getLayoutInput().getText(), textLayoutResult.getLayoutInput().getText())) {
            this.selectionRegistrar.mo8898g(this.selectableId);
        }
        this.params = StaticTextSelectionParams.m8446c(this.params, null, textLayoutResult, 1, null);
    }
}
