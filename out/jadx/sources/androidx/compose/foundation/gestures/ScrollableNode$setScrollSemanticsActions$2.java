package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.geometry.Offset;
import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", "Landroidx/compose/ui/geometry/Offset;", "offset"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2", m151441f = "Scrollable.kt", m151442l = {IronSourceError.ERROR_NON_EXISTENT_INSTANCE}, m151443m = "invokeSuspend")
final class ScrollableNode$setScrollSemanticsActions$2 extends SuspendLambda implements Function2<Offset, Continuation<? super Offset>, Object> {

    /* JADX INFO: renamed from: l */
    int f6851l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ long f6852m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ScrollableNode f6853n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollableNode$setScrollSemanticsActions$2(ScrollableNode scrollableNode, Continuation continuation) {
        super(2, continuation);
        this.f6853n = scrollableNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScrollableNode$setScrollSemanticsActions$2 scrollableNode$setScrollSemanticsActions$2 = new ScrollableNode$setScrollSemanticsActions$2(this.f6853n, continuation);
        scrollableNode$setScrollSemanticsActions$2.f6852m = ((Offset) obj).getPackedValue();
        return scrollableNode$setScrollSemanticsActions$2;
    }

    /* JADX INFO: renamed from: g */
    public final Object m4759g(long j3, Continuation continuation) {
        return ((ScrollableNode$setScrollSemanticsActions$2) create(Offset.m17453d(j3), continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m4759g(((Offset) obj).getPackedValue(), (Continuation) obj2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6851l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            long j3 = this.f6852m;
            ScrollingLogic scrollingLogic = this.f6853n.scrollingLogic;
            this.f6851l = 1;
            obj = ScrollableKt.m4736j(scrollingLogic, j3, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
