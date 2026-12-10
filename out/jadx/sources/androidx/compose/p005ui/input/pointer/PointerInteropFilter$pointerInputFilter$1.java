package androidx.compose.p005ui.input.pointer;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0004R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m150671d2 = {"androidx/compose/ui/input/pointer/PointerInteropFilter$pointerInputFilter$1", "Landroidx/compose/ui/input/pointer/PointerInputFilter;", "", "i", "()V", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pointerEvent", "h", "(Landroidx/compose/ui/input/pointer/PointerEvent;)V", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "pass", "Landroidx/compose/ui/unit/IntSize;", "bounds", "e", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/input/pointer/PointerInteropFilter$DispatchToViewState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/input/pointer/PointerInteropFilter$DispatchToViewState;", "state", "", "c", "()Z", "shareWithSiblings", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PointerInteropFilter$pointerInputFilter$1 extends PointerInputFilter {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private PointerInteropFilter.DispatchToViewState state = PointerInteropFilter.DispatchToViewState.Unknown;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ PointerInteropFilter f27890c;

    PointerInteropFilter$pointerInputFilter$1(PointerInteropFilter pointerInteropFilter) {
        this.f27890c = pointerInteropFilter;
    }

    /* JADX INFO: renamed from: h */
    private final void m19447h(PointerEvent pointerEvent) {
        List changes = pointerEvent.getChanges();
        int size = changes.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((PointerInputChange) changes.get(i3)).m19410p()) {
                if (this.state == PointerInteropFilter.DispatchToViewState.Dispatching) {
                    LayoutCoordinates layoutCoordinates = getLayoutCoordinates();
                    if (layoutCoordinates == null) {
                        throw new IllegalStateException("layoutCoordinates not set");
                    }
                    long jMo19644C = layoutCoordinates.mo19644C(Offset.INSTANCE.m17474c());
                    final PointerInteropFilter pointerInteropFilter = this.f27890c;
                    PointerInteropUtils_androidKt.m19459b(pointerEvent, jMo19644C, new Function1<MotionEvent, Unit>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$2
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m19449b(MotionEvent motionEvent) {
                            pointerInteropFilter.m19441b().invoke(motionEvent);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m19449b((MotionEvent) obj);
                            return Unit.f175455a;
                        }
                    });
                }
                this.state = PointerInteropFilter.DispatchToViewState.NotDispatching;
                return;
            }
        }
        LayoutCoordinates layoutCoordinates2 = getLayoutCoordinates();
        if (layoutCoordinates2 == null) {
            throw new IllegalStateException("layoutCoordinates not set");
        }
        long jMo19644C2 = layoutCoordinates2.mo19644C(Offset.INSTANCE.m17474c());
        final PointerInteropFilter pointerInteropFilter2 = this.f27890c;
        PointerInteropUtils_androidKt.m19460c(pointerEvent, jMo19644C2, new Function1<MotionEvent, Unit>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m19450b(MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() != 0) {
                    pointerInteropFilter2.m19441b().invoke(motionEvent);
                } else {
                    this.f27892g.state = ((Boolean) pointerInteropFilter2.m19441b().invoke(motionEvent)).booleanValue() ? PointerInteropFilter.DispatchToViewState.Dispatching : PointerInteropFilter.DispatchToViewState.NotDispatching;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m19450b((MotionEvent) obj);
                return Unit.f175455a;
            }
        });
        if (this.state == PointerInteropFilter.DispatchToViewState.Dispatching) {
            int size2 = changes.size();
            for (int i4 = 0; i4 < size2; i4++) {
                ((PointerInputChange) changes.get(i4)).m19396a();
            }
            InternalPointerEvent internalPointerEvent = pointerEvent.getInternalPointerEvent();
            if (internalPointerEvent == null) {
                return;
            }
            internalPointerEvent.m19286e(!this.f27890c.getDisallowIntercept());
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m19448i() {
        this.state = PointerInteropFilter.DispatchToViewState.Unknown;
        this.f27890c.m19442c(false);
    }

    @Override // androidx.compose.p005ui.input.pointer.PointerInputFilter
    /* JADX INFO: renamed from: c */
    public boolean mo19435c() {
        return true;
    }

    @Override // androidx.compose.p005ui.input.pointer.PointerInputFilter
    /* JADX INFO: renamed from: d */
    public void mo19436d() {
        if (this.state == PointerInteropFilter.DispatchToViewState.Dispatching) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            final PointerInteropFilter pointerInteropFilter = this.f27890c;
            PointerInteropUtils_androidKt.m19458a(jUptimeMillis, new Function1<MotionEvent, Unit>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$onCancel$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m19451b(MotionEvent motionEvent) {
                    pointerInteropFilter.m19441b().invoke(motionEvent);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m19451b((MotionEvent) obj);
                    return Unit.f175455a;
                }
            });
            m19448i();
        }
    }

    @Override // androidx.compose.p005ui.input.pointer.PointerInputFilter
    /* JADX INFO: renamed from: e */
    public void mo19437e(PointerEvent pointerEvent, PointerEventPass pass, long bounds) {
        boolean z2;
        List changes = pointerEvent.getChanges();
        if (this.f27890c.getDisallowIntercept()) {
            z2 = true;
            break;
        }
        int size = changes.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                z2 = false;
                break;
            }
            PointerInputChange pointerInputChange = (PointerInputChange) changes.get(i3);
            if (PointerEventKt.m19323b(pointerInputChange) || PointerEventKt.m19325d(pointerInputChange)) {
                z2 = true;
                break;
            }
            i3++;
        }
        if (this.state != PointerInteropFilter.DispatchToViewState.NotDispatching) {
            if (pass == PointerEventPass.Initial && z2) {
                m19447h(pointerEvent);
            }
            if (pass == PointerEventPass.Final && !z2) {
                m19447h(pointerEvent);
            }
        }
        if (pass == PointerEventPass.Final) {
            int size2 = changes.size();
            for (int i4 = 0; i4 < size2; i4++) {
                if (!PointerEventKt.m19325d((PointerInputChange) changes.get(i4))) {
                    return;
                }
            }
            m19448i();
        }
    }
}
