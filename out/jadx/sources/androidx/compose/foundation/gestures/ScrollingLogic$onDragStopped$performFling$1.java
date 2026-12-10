package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.p005ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", "Landroidx/compose/ui/unit/Velocity;", "velocity"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1", m151441f = "Scrollable.kt", m151442l = {745, 748, 751}, m151443m = "invokeSuspend")
final class ScrollingLogic$onDragStopped$performFling$1 extends SuspendLambda implements Function2<Velocity, Continuation<? super Velocity>, Object> {

    /* JADX INFO: renamed from: l */
    long f6881l;

    /* JADX INFO: renamed from: m */
    int f6882m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ long f6883n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ScrollingLogic f6884o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollingLogic$onDragStopped$performFling$1(ScrollingLogic scrollingLogic, Continuation continuation) {
        super(2, continuation);
        this.f6884o = scrollingLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$1 = new ScrollingLogic$onDragStopped$performFling$1(this.f6884o, continuation);
        scrollingLogic$onDragStopped$performFling$1.f6883n = ((Velocity) obj).getPackedValue();
        return scrollingLogic$onDragStopped$performFling$1;
    }

    /* JADX INFO: renamed from: g */
    public final Object m4794g(long j3, Continuation continuation) {
        return ((ScrollingLogic$onDragStopped$performFling$1) create(Velocity.m23685b(j3), continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m4794g(((Velocity) obj).getPackedValue(), (Continuation) obj2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0088  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM19223c;
        long j3;
        Object objM4784n;
        long j4;
        long j5;
        long packedValue;
        Object objM19221a;
        long j6;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6882m;
        if (i3 != 0) {
            if (i3 == 1) {
                j3 = this.f6883n;
                ResultKt.m150695b(obj);
                objM19223c = obj;
            } else if (i3 == 2) {
                j4 = this.f6881l;
                long j7 = this.f6883n;
                ResultKt.m150695b(obj);
                objM4784n = obj;
                j5 = j7;
                packedValue = ((Velocity) objM4784n).getPackedValue();
                NestedScrollDispatcher nestedScrollDispatcher = this.f6884o.nestedScrollDispatcher;
                long jM23694k = Velocity.m23694k(j4, packedValue);
                this.f6883n = j5;
                this.f6881l = packedValue;
                this.f6882m = 3;
                objM19221a = nestedScrollDispatcher.m19221a(jM23694k, packedValue, this);
                if (objM19221a == objF) {
                    return objF;
                }
                j6 = j5;
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j8 = this.f6881l;
                j6 = this.f6883n;
                ResultKt.m150695b(obj);
                packedValue = j8;
                objM19221a = obj;
            }
            return Velocity.m23685b(Velocity.m23694k(j6, Velocity.m23694k(packedValue, ((Velocity) objM19221a).getPackedValue())));
        }
        ResultKt.m150695b(obj);
        long j9 = this.f6883n;
        NestedScrollDispatcher nestedScrollDispatcher2 = this.f6884o.nestedScrollDispatcher;
        this.f6883n = j9;
        this.f6882m = 1;
        objM19223c = nestedScrollDispatcher2.m19223c(j9, this);
        if (objM19223c == objF) {
            return objF;
        }
        j3 = j9;
        long jM23694k2 = Velocity.m23694k(j3, ((Velocity) objM19223c).getPackedValue());
        ScrollingLogic scrollingLogic = this.f6884o;
        this.f6883n = j3;
        this.f6881l = jM23694k2;
        this.f6882m = 2;
        objM4784n = scrollingLogic.m4784n(jM23694k2, this);
        if (objM4784n == objF) {
            return objF;
        }
        j4 = jM23694k2;
        j5 = j3;
        packedValue = ((Velocity) objM4784n).getPackedValue();
        NestedScrollDispatcher nestedScrollDispatcher3 = this.f6884o.nestedScrollDispatcher;
        long jM23694k3 = Velocity.m23694k(j4, packedValue);
        this.f6883n = j5;
        this.f6881l = packedValue;
        this.f6882m = 3;
        objM19221a = nestedScrollDispatcher3.m19221a(jM23694k3, packedValue, this);
        if (objM19221a == objF) {
            return objF;
        }
        j6 = j5;
        return Velocity.m23685b(Velocity.m23694k(j6, Velocity.m23694k(packedValue, ((Velocity) objM19221a).getPackedValue())));
    }
}
