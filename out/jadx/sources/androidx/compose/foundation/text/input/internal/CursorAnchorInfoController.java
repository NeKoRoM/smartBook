package androidx.compose.foundation.text.input.internal;

import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.AndroidMatrixConversions_androidKt;
import androidx.compose.p005ui.graphics.Matrix;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ?\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010$R\u0016\u0010&\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010%R\u0016\u0010'\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010%R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010%R\u0016\u0010\u0010\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010%R\u0016\u0010\u0011\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010%R\u0016\u0010\u0012\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010%R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00107\u001a\u0002048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006<"}, m150671d2 = {"Landroidx/compose/foundation/text/input/internal/CursorAnchorInfoController;", "", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManager;", "composeImm", "Lkotlinx/coroutines/CoroutineScope;", "monitorScope", "<init>", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManager;Lkotlinx/coroutines/CoroutineScope;)V", "", "immediate", "monitor", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "", "e", "(ZZZZZZ)V", "f", "()V", "Landroid/view/inputmethod/CursorAnchorInfo;", "c", "()Landroid/view/inputmethod/CursorAnchorInfo;", "", "cursorUpdateMode", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)V", "a", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManager;", "Lkotlinx/coroutines/CoroutineScope;", "Z", "monitorEnabled", "hasPendingImmediateRequest", "Lkotlinx/coroutines/Job;", "g", "Lkotlinx/coroutines/Job;", "monitorJob", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "l", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "builder", "Landroidx/compose/ui/graphics/Matrix;", "m", "[F", "matrix", "Landroid/graphics/Matrix;", C13832nb.f102296q, "Landroid/graphics/Matrix;", "androidMatrix", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CursorAnchorInfoController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TransformedTextFieldState textFieldState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TextLayoutState textLayoutState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ComposeInputMethodManager composeImm;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CoroutineScope monitorScope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean monitorEnabled;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean hasPendingImmediateRequest;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Job monitorJob;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean includeInsertionMarker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean includeCharacterBounds;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean includeEditorBounds;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean includeLineBounds;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final CursorAnchorInfo.Builder builder = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final float[] matrix = Matrix.m17995c(null, 1, null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final android.graphics.Matrix androidMatrix = new android.graphics.Matrix();

    public CursorAnchorInfoController(TransformedTextFieldState transformedTextFieldState, TextLayoutState textLayoutState, ComposeInputMethodManager composeInputMethodManager, CoroutineScope coroutineScope) {
        this.textFieldState = transformedTextFieldState;
        this.textLayoutState = textLayoutState;
        this.composeImm = composeInputMethodManager;
        this.monitorScope = coroutineScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final CursorAnchorInfo m7631c() {
        LayoutCoordinates layoutCoordinatesM8025d;
        LayoutCoordinates layoutCoordinatesM8026e;
        TextLayoutResult textLayoutResultM8027f;
        LayoutCoordinates layoutCoordinatesM8030j = this.textLayoutState.m8030j();
        if (layoutCoordinatesM8030j != null) {
            if (!layoutCoordinatesM8030j.mo19647P()) {
                layoutCoordinatesM8030j = null;
            }
            if (layoutCoordinatesM8030j != null && (layoutCoordinatesM8025d = this.textLayoutState.m8025d()) != null) {
                if (!layoutCoordinatesM8025d.mo19647P()) {
                    layoutCoordinatesM8025d = null;
                }
                if (layoutCoordinatesM8025d != null && (layoutCoordinatesM8026e = this.textLayoutState.m8026e()) != null) {
                    if (!layoutCoordinatesM8026e.mo19647P()) {
                        layoutCoordinatesM8026e = null;
                    }
                    if (layoutCoordinatesM8026e == null || (textLayoutResultM8027f = this.textLayoutState.m8027f()) == null) {
                        return null;
                    }
                    TextFieldCharSequence textFieldCharSequenceM8061l = this.textFieldState.m8061l();
                    Matrix.m18000h(this.matrix);
                    layoutCoordinatesM8030j.mo19650Z(this.matrix);
                    AndroidMatrixConversions_androidKt.m17607a(this.androidMatrix, this.matrix);
                    Rect rectM8877i = SelectionManagerKt.m8877i(layoutCoordinatesM8025d);
                    Offset.Companion companion = Offset.INSTANCE;
                    return CursorAnchorInfoBuilder_androidKt.m7627b(this.builder, textFieldCharSequenceM8061l, textFieldCharSequenceM8061l.getSelection(), textFieldCharSequenceM8061l.getComposition(), textLayoutResultM8027f, this.androidMatrix, rectM8877i.m17483B(layoutCoordinatesM8030j.mo19645K(layoutCoordinatesM8025d, companion.m17474c())), SelectionManagerKt.m8877i(layoutCoordinatesM8026e).m17483B(layoutCoordinatesM8030j.mo19645K(layoutCoordinatesM8026e, companion.m17474c())), this.includeInsertionMarker, this.includeCharacterBounds, this.includeEditorBounds, this.includeLineBounds);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private final void m7632e(boolean immediate, boolean monitor, boolean includeInsertionMarker, boolean includeCharacterBounds, boolean includeEditorBounds, boolean includeLineBounds) {
        this.includeInsertionMarker = includeInsertionMarker;
        this.includeCharacterBounds = includeCharacterBounds;
        this.includeEditorBounds = includeEditorBounds;
        this.includeLineBounds = includeLineBounds;
        if (immediate) {
            this.hasPendingImmediateRequest = true;
            CursorAnchorInfo cursorAnchorInfoM7631c = m7631c();
            if (cursorAnchorInfoM7631c != null) {
                this.composeImm.mo7615c(cursorAnchorInfoM7631c);
            }
        }
        this.monitorEnabled = monitor;
        m7633f();
    }

    /* JADX INFO: renamed from: f */
    private final void m7633f() {
        if (!this.monitorEnabled) {
            Job job = this.monitorJob;
            if (job != null) {
                Job.DefaultImpls.m158513a(job, null, 1, null);
            }
            this.monitorJob = null;
            return;
        }
        Job job2 = this.monitorJob;
        if (job2 == null || !job2.isActive()) {
            this.monitorJob = BuildersKt__Builders_commonKt.m158294d(this.monitorScope, null, CoroutineStart.UNDISPATCHED, new CursorAnchorInfoController$startOrStopMonitoring$1(this, null), 1, null);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7634d(int cursorUpdateMode) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        boolean z7 = (cursorUpdateMode & 1) != 0;
        boolean z8 = (cursorUpdateMode & 2) != 0;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            boolean z9 = (cursorUpdateMode & 16) != 0;
            boolean z10 = (cursorUpdateMode & 8) != 0;
            boolean z11 = (cursorUpdateMode & 4) != 0;
            if (i3 >= 34 && (cursorUpdateMode & 32) != 0) {
                z6 = true;
            }
            if (z9 || z10 || z11 || z6) {
                z5 = z6;
                z4 = z11;
                z3 = z10;
                z2 = z9;
            } else if (i3 >= 34) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            } else {
                z5 = z6;
                z2 = true;
                z3 = true;
                z4 = true;
            }
        } else {
            z2 = true;
            z3 = true;
            z4 = false;
            z5 = false;
        }
        m7632e(z7, z8, z2, z3, z4, z5);
    }
}
