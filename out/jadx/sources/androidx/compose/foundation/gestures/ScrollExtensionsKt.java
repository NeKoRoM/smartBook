package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.MutatePriority;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a,\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0007\u0010\b\u001a\u001e\u0010\f\u001a\u00020\u000b*\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Landroidx/compose/foundation/gestures/ScrollableState;", "", "value", "Landroidx/compose/animation/core/AnimationSpec;", "animationSpec", "a", "(Landroidx/compose/foundation/gestures/ScrollableState;FLandroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/gestures/ScrollableState;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/MutatePriority;", "scrollPriority", "", "c", "(Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/MutatePriority;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ScrollExtensionsKt {
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: a */
    public static final Object m4712a(ScrollableState scrollableState, float f3, AnimationSpec animationSpec, Continuation continuation) {
        ScrollExtensionsKt$animateScrollBy$1 scrollExtensionsKt$animateScrollBy$1;
        Ref.FloatRef floatRef;
        if (continuation instanceof ScrollExtensionsKt$animateScrollBy$1) {
            scrollExtensionsKt$animateScrollBy$1 = (ScrollExtensionsKt$animateScrollBy$1) continuation;
            int i3 = scrollExtensionsKt$animateScrollBy$1.f6760n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                scrollExtensionsKt$animateScrollBy$1.f6760n = i3 - Integer.MIN_VALUE;
            } else {
                scrollExtensionsKt$animateScrollBy$1 = new ScrollExtensionsKt$animateScrollBy$1(continuation);
            }
        } else {
            scrollExtensionsKt$animateScrollBy$1 = new ScrollExtensionsKt$animateScrollBy$1(continuation);
        }
        ScrollExtensionsKt$animateScrollBy$1 scrollExtensionsKt$animateScrollBy$2 = scrollExtensionsKt$animateScrollBy$1;
        Object obj = scrollExtensionsKt$animateScrollBy$2.f6759m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = scrollExtensionsKt$animateScrollBy$2.f6760n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            ScrollExtensionsKt$animateScrollBy$2 scrollExtensionsKt$animateScrollBy$3 = new ScrollExtensionsKt$animateScrollBy$2(f3, animationSpec, floatRef2, null);
            scrollExtensionsKt$animateScrollBy$2.f6758l = floatRef2;
            scrollExtensionsKt$animateScrollBy$2.f6760n = 1;
            if (AbstractC0651d.m4880c(scrollableState, null, scrollExtensionsKt$animateScrollBy$3, scrollExtensionsKt$animateScrollBy$2, 1, null) == objF) {
                return objF;
            }
            floatRef = floatRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatRef = (Ref.FloatRef) scrollExtensionsKt$animateScrollBy$2.f6758l;
            ResultKt.m150695b(obj);
        }
        return Boxing.m151436d(floatRef.f175966b);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: b */
    public static final Object m4713b(ScrollableState scrollableState, float f3, Continuation continuation) {
        ScrollExtensionsKt$scrollBy$1 scrollExtensionsKt$scrollBy$1;
        Ref.FloatRef floatRef;
        if (continuation instanceof ScrollExtensionsKt$scrollBy$1) {
            scrollExtensionsKt$scrollBy$1 = (ScrollExtensionsKt$scrollBy$1) continuation;
            int i3 = scrollExtensionsKt$scrollBy$1.f6770n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                scrollExtensionsKt$scrollBy$1.f6770n = i3 - Integer.MIN_VALUE;
            } else {
                scrollExtensionsKt$scrollBy$1 = new ScrollExtensionsKt$scrollBy$1(continuation);
            }
        } else {
            scrollExtensionsKt$scrollBy$1 = new ScrollExtensionsKt$scrollBy$1(continuation);
        }
        ScrollExtensionsKt$scrollBy$1 scrollExtensionsKt$scrollBy$2 = scrollExtensionsKt$scrollBy$1;
        Object obj = scrollExtensionsKt$scrollBy$2.f6769m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = scrollExtensionsKt$scrollBy$2.f6770n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            ScrollExtensionsKt$scrollBy$2 scrollExtensionsKt$scrollBy$3 = new ScrollExtensionsKt$scrollBy$2(floatRef2, f3, null);
            scrollExtensionsKt$scrollBy$2.f6768l = floatRef2;
            scrollExtensionsKt$scrollBy$2.f6770n = 1;
            if (AbstractC0651d.m4880c(scrollableState, null, scrollExtensionsKt$scrollBy$3, scrollExtensionsKt$scrollBy$2, 1, null) == objF) {
                return objF;
            }
            floatRef = floatRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatRef = (Ref.FloatRef) scrollExtensionsKt$scrollBy$2.f6768l;
            ResultKt.m150695b(obj);
        }
        return Boxing.m151436d(floatRef.f175966b);
    }

    /* JADX INFO: renamed from: c */
    public static final Object m4714c(ScrollableState scrollableState, MutatePriority mutatePriority, Continuation continuation) {
        Object objMo4235e = scrollableState.mo4235e(mutatePriority, new ScrollExtensionsKt$stopScroll$2(null), continuation);
        return objMo4235e == IntrinsicsKt.m151432f() ? objMo4235e : Unit.f175455a;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Object m4715d(ScrollableState scrollableState, MutatePriority mutatePriority, Continuation continuation, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            mutatePriority = MutatePriority.Default;
        }
        return m4714c(scrollableState, mutatePriority, continuation);
    }
}
