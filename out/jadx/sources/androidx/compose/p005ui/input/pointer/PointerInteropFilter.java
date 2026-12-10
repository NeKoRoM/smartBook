package androidx.compose.p005ui.input.pointer;

import androidx.compose.p005ui.AbstractC1435a;
import androidx.compose.p005ui.AbstractC1436b;
import androidx.compose.p005ui.ExperimentalComposeUiApi;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@ExperimentalComposeUiApi
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR.\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001a\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u000f\u0010\u0019R\u001a\u0010 \u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PointerInteropFilter;", "Landroidx/compose/ui/input/pointer/PointerInputModifier;", "<init>", "()V", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function1;)V", "onTouchEvent", "Landroidx/compose/ui/input/pointer/RequestDisallowInterceptTouchEvent;", "value", "c", "Landroidx/compose/ui/input/pointer/RequestDisallowInterceptTouchEvent;", "getRequestDisallowInterceptTouchEvent", "()Landroidx/compose/ui/input/pointer/RequestDisallowInterceptTouchEvent;", "e", "(Landroidx/compose/ui/input/pointer/RequestDisallowInterceptTouchEvent;)V", "requestDisallowInterceptTouchEvent", "Z", "a", "()Z", "(Z)V", "disallowIntercept", "Landroidx/compose/ui/input/pointer/PointerInputFilter;", "f", "Landroidx/compose/ui/input/pointer/PointerInputFilter;", "y1", "()Landroidx/compose/ui/input/pointer/PointerInputFilter;", "pointerInputFilter", "DispatchToViewState", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PointerInteropFilter implements PointerInputModifier {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Function1 onTouchEvent;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private RequestDisallowInterceptTouchEvent requestDisallowInterceptTouchEvent;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean disallowIntercept;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final PointerInputFilter pointerInputFilter = new PointerInteropFilter$pointerInputFilter$1(this);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PointerInteropFilter$DispatchToViewState;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    enum DispatchToViewState {
        Unknown,
        Dispatching,
        NotDispatching
    }

    @Override // androidx.compose.p005ui.Modifier
    /* JADX INFO: renamed from: X */
    public /* synthetic */ Object mo2728X(Object obj, Function2 function2) {
        return AbstractC1436b.m17024b(this, obj, function2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getDisallowIntercept() {
        return this.disallowIntercept;
    }

    /* JADX INFO: renamed from: b */
    public final Function1 m19441b() {
        Function1 function1 = this.onTouchEvent;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.m151734B("onTouchEvent");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m19442c(boolean z2) {
        this.disallowIntercept = z2;
    }

    @Override // androidx.compose.p005ui.Modifier
    /* JADX INFO: renamed from: c0 */
    public /* synthetic */ boolean mo2731c0(Function1 function1) {
        return AbstractC1436b.m17023a(this, function1);
    }

    /* JADX INFO: renamed from: d */
    public final void m19443d(Function1 function1) {
        this.onTouchEvent = function1;
    }

    /* JADX INFO: renamed from: e */
    public final void m19444e(RequestDisallowInterceptTouchEvent requestDisallowInterceptTouchEvent) {
        RequestDisallowInterceptTouchEvent requestDisallowInterceptTouchEvent2 = this.requestDisallowInterceptTouchEvent;
        if (requestDisallowInterceptTouchEvent2 != null) {
            requestDisallowInterceptTouchEvent2.m19495c(null);
        }
        this.requestDisallowInterceptTouchEvent = requestDisallowInterceptTouchEvent;
        if (requestDisallowInterceptTouchEvent == null) {
            return;
        }
        requestDisallowInterceptTouchEvent.m19495c(this);
    }

    @Override // androidx.compose.p005ui.Modifier
    /* JADX INFO: renamed from: j0 */
    public /* synthetic */ Modifier mo2732j0(Modifier modifier) {
        return AbstractC1435a.m16988a(this, modifier);
    }

    @Override // androidx.compose.p005ui.input.pointer.PointerInputModifier
    /* JADX INFO: renamed from: y1, reason: from getter */
    public PointerInputFilter getPointerInputFilter() {
        return this.pointerInputFilter;
    }
}
