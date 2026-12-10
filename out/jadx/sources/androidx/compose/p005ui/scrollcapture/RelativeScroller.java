package androidx.compose.p005ui.scrollcapture;

import com.applovin.sdk.AppLovinMediationProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0017\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R0\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u001d\u001a\u0004\b\u001a\u0010\u001e¨\u0006 "}, m150671d2 = {"Landroidx/compose/ui/scrollcapture/RelativeScroller;", "", "", "viewportSize", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "scrollBy", "<init>", "(ILkotlin/jvm/functions/Function2;)V", "delta", "", "e", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "min", AppLovinMediationProvider.MAX, "f", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offset", "c", "(I)I", "g", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function2;", "<set-?>", "F", "()F", "scrollAmount", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class RelativeScroller {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int viewportSize;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function2 scrollBy;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private float scrollAmount;

    public RelativeScroller(int i3, Function2 function2) {
        this.viewportSize = i3;
        this.scrollBy = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m21617e(float f3, Continuation continuation) {
        RelativeScroller$scrollBy$1 relativeScroller$scrollBy$1;
        RelativeScroller relativeScroller;
        if (continuation instanceof RelativeScroller$scrollBy$1) {
            relativeScroller$scrollBy$1 = (RelativeScroller$scrollBy$1) continuation;
            int i3 = relativeScroller$scrollBy$1.f29473o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                relativeScroller$scrollBy$1.f29473o = i3 - Integer.MIN_VALUE;
            } else {
                relativeScroller$scrollBy$1 = new RelativeScroller$scrollBy$1(this, continuation);
            }
        } else {
            relativeScroller$scrollBy$1 = new RelativeScroller$scrollBy$1(this, continuation);
        }
        Object objInvoke = relativeScroller$scrollBy$1.f29471m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = relativeScroller$scrollBy$1.f29473o;
        if (i4 == 0) {
            ResultKt.m150695b(objInvoke);
            Function2 function2 = this.scrollBy;
            Float fM151436d = Boxing.m151436d(f3);
            relativeScroller$scrollBy$1.f29470l = this;
            relativeScroller$scrollBy$1.f29473o = 1;
            objInvoke = function2.invoke(fM151436d, relativeScroller$scrollBy$1);
            if (objInvoke == objF) {
                return objF;
            }
            relativeScroller = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            relativeScroller = (RelativeScroller) relativeScroller$scrollBy$1.f29470l;
            ResultKt.m150695b(objInvoke);
        }
        relativeScroller.scrollAmount += ((Number) objInvoke).floatValue();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getScrollAmount() {
        return this.scrollAmount;
    }

    /* JADX INFO: renamed from: c */
    public final int m21619c(int offset) {
        return RangesKt.m151912m(offset - MathKt.m151831d(this.scrollAmount), 0, this.viewportSize);
    }

    /* JADX INFO: renamed from: d */
    public final void m21620d() {
        this.scrollAmount = 0.0f;
    }

    /* JADX INFO: renamed from: f */
    public final Object m21621f(int i3, int i4, Continuation continuation) {
        if (i3 > i4) {
            throw new IllegalArgumentException(("Expected min=" + i3 + " ≤ max=" + i4).toString());
        }
        int i5 = i4 - i3;
        int i6 = this.viewportSize;
        if (i5 > i6) {
            throw new IllegalArgumentException(("Expected range (" + i5 + ") to be ≤ viewportSize=" + this.viewportSize).toString());
        }
        float f3 = i3;
        float f4 = this.scrollAmount;
        if (f3 >= f4 && i4 <= i6 + f4) {
            return Unit.f175455a;
        }
        if (f3 >= f4) {
            i3 = i4 - i6;
        }
        Object objM21622g = m21622g(i3, continuation);
        return objM21622g == IntrinsicsKt.m151432f() ? objM21622g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: g */
    public final Object m21622g(float f3, Continuation continuation) {
        Object objM21617e = m21617e(f3 - this.scrollAmount, continuation);
        return objM21617e == IntrinsicsKt.m151432f() ? objM21617e : Unit.f175455a;
    }
}
