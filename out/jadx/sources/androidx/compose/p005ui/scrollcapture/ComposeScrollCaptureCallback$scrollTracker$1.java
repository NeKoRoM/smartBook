package androidx.compose.p005ui.scrollcapture;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.semantics.ScrollAxisRange;
import androidx.compose.p005ui.semantics.SemanticsProperties;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0007\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", "", "delta"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1", m151441f = "ComposeScrollCaptureCallback.android.kt", m151442l = {85}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ComposeScrollCaptureCallback$scrollTracker$1 extends SuspendLambda implements Function2<Float, Continuation<? super Float>, Object> {

    /* JADX INFO: renamed from: l */
    boolean f29461l;

    /* JADX INFO: renamed from: m */
    int f29462m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ float f29463n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ComposeScrollCaptureCallback f29464o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComposeScrollCaptureCallback$scrollTracker$1(ComposeScrollCaptureCallback composeScrollCaptureCallback, Continuation continuation) {
        super(2, continuation);
        this.f29464o = composeScrollCaptureCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ComposeScrollCaptureCallback$scrollTracker$1 composeScrollCaptureCallback$scrollTracker$1 = new ComposeScrollCaptureCallback$scrollTracker$1(this.f29464o, continuation);
        composeScrollCaptureCallback$scrollTracker$1.f29463n = ((Number) obj).floatValue();
        return composeScrollCaptureCallback$scrollTracker$1;
    }

    /* JADX INFO: renamed from: g */
    public final Object m21611g(float f3, Continuation continuation) {
        return ((ComposeScrollCaptureCallback$scrollTracker$1) create(Float.valueOf(f3), continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m21611g(((Number) obj).floatValue(), (Continuation) obj2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f29462m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            float f3 = this.f29463n;
            Function2 function2M21635c = ScrollCapture_androidKt.m21635c(this.f29464o.node);
            if (function2M21635c == null) {
                InlineClassHelperKt.m19570c("Required value was null.");
                throw new KotlinNothingValueException();
            }
            boolean reverseScrolling = ((ScrollAxisRange) this.f29464o.node.getUnmergedConfig().m21736h(SemanticsProperties.f29582a.m21802I())).getReverseScrolling();
            if (reverseScrolling) {
                f3 = -f3;
            }
            Offset offsetM17453d = Offset.m17453d(OffsetKt.m17475a(0.0f, f3));
            this.f29461l = reverseScrolling;
            this.f29462m = 1;
            obj = function2M21635c.invoke(offsetM17453d, this);
            if (obj == objF) {
                return objF;
            }
            z2 = reverseScrolling;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = this.f29461l;
            ResultKt.m150695b(obj);
        }
        float fM17463n = Offset.m17463n(((Offset) obj).getPackedValue());
        if (z2) {
            fM17463n = -fM17463n;
        }
        return Boxing.m151436d(fM17463n);
    }
}
