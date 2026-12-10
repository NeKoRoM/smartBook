package androidx.compose.p005ui.input.pointer;

import androidx.compose.p005ui.node.HitTestResult;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006#"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PointerInputEventProcessor;", "", "Landroidx/compose/ui/node/LayoutNode;", "root", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "Landroidx/compose/ui/input/pointer/PointerInputEvent;", "pointerEvent", "Landroidx/compose/ui/input/pointer/PositionCalculator;", "positionCalculator", "", "isInBounds", "Landroidx/compose/ui/input/pointer/ProcessResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/input/pointer/PointerInputEvent;Landroidx/compose/ui/input/pointer/PositionCalculator;Z)I", "", "c", "()V", "a", "Landroidx/compose/ui/node/LayoutNode;", "getRoot", "()Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/input/pointer/HitPathTracker;", "Landroidx/compose/ui/input/pointer/HitPathTracker;", "hitPathTracker", "Landroidx/compose/ui/input/pointer/PointerInputChangeEventProducer;", "Landroidx/compose/ui/input/pointer/PointerInputChangeEventProducer;", "pointerInputChangeEventProducer", "Landroidx/compose/ui/node/HitTestResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/node/HitTestResult;", "hitResult", "e", "Z", "isProcessing", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PointerInputEventProcessor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LayoutNode root;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HitPathTracker hitPathTracker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final PointerInputChangeEventProducer pointerInputChangeEventProducer = new PointerInputChangeEventProducer();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final HitTestResult hitResult = new HitTestResult();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean isProcessing;

    public PointerInputEventProcessor(LayoutNode layoutNode) {
        this.root = layoutNode;
        this.hitPathTracker = new HitPathTracker(layoutNode.mo19671q());
    }

    /* JADX INFO: renamed from: a */
    public final void m19429a() {
        this.hitPathTracker.m19278b();
    }

    /* JADX INFO: renamed from: b */
    public final int m19430b(PointerInputEvent pointerEvent, PositionCalculator positionCalculator, boolean isInBounds) {
        int i3;
        boolean z2;
        if (this.isProcessing) {
            return PointerInputEventProcessorKt.m19432a(false, false);
        }
        boolean z3 = true;
        try {
            this.isProcessing = true;
            InternalPointerEvent internalPointerEventM19412b = this.pointerInputChangeEventProducer.m19412b(pointerEvent, positionCalculator);
            int iM2339p = internalPointerEventM19412b.getChanges().m2339p();
            while (true) {
                if (i3 >= iM2339p) {
                    z2 = true;
                    break;
                }
                PointerInputChange pointerInputChange = (PointerInputChange) internalPointerEventM19412b.getChanges().m2340q(i3);
                i3 = (pointerInputChange.getPressed() || pointerInputChange.getPreviousPressed()) ? 0 : i3 + 1;
                z2 = false;
                break;
            }
            int iM2339p2 = internalPointerEventM19412b.getChanges().m2339p();
            for (int i4 = 0; i4 < iM2339p2; i4++) {
                PointerInputChange pointerInputChange2 = (PointerInputChange) internalPointerEventM19412b.getChanges().m2340q(i4);
                if (z2 || PointerEventKt.m19323b(pointerInputChange2)) {
                    this.root.m20239y0(pointerInputChange2.getPosition(), this.hitResult, (8 & 4) != 0 ? false : PointerType.m19475h(pointerInputChange2.getType(), PointerType.INSTANCE.m19482d()), (8 & 8) != 0);
                    if (!this.hitResult.isEmpty()) {
                        this.hitPathTracker.m19277a(pointerInputChange2.getId(), this.hitResult, PointerEventKt.m19323b(pointerInputChange2));
                        this.hitResult.clear();
                    }
                }
            }
            this.hitPathTracker.m19281e();
            boolean zM19279c = this.hitPathTracker.m19279c(internalPointerEventM19412b, isInBounds);
            if (internalPointerEventM19412b.getSuppressMovementConsumption()) {
                z3 = false;
                break;
            }
            int iM2339p3 = internalPointerEventM19412b.getChanges().m2339p();
            int i5 = 0;
            while (true) {
                if (i5 >= iM2339p3) {
                    z3 = false;
                    break;
                }
                PointerInputChange pointerInputChange3 = (PointerInputChange) internalPointerEventM19412b.getChanges().m2340q(i5);
                if (PointerEventKt.m19332k(pointerInputChange3) && pointerInputChange3.m19410p()) {
                    break;
                }
                i5++;
            }
            return PointerInputEventProcessorKt.m19432a(zM19279c, z3);
        } finally {
            this.isProcessing = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m19431c() {
        if (this.isProcessing) {
            return;
        }
        this.pointerInputChangeEventProducer.m19411a();
        this.hitPathTracker.m19280d();
    }
}
