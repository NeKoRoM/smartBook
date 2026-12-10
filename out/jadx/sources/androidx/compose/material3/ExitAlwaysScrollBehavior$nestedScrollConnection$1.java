package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.nestedscroll.AbstractC1604a;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.p005ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J*\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, m150671d2 = {"androidx/compose/material3/ExitAlwaysScrollBehavior$nestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/ui/geometry/Offset;", "consumed", "available", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "source", "f0", "(JJI)J", "Landroidx/compose/ui/unit/Velocity;", "Q", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ExitAlwaysScrollBehavior$nestedScrollConnection$1 implements NestedScrollConnection {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ExitAlwaysScrollBehavior f17835b;

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: B1 */
    public /* synthetic */ long mo4740B1(long j3, int i3) {
        return AbstractC1604a.m19258d(this, j3, i3);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: D0 */
    public /* synthetic */ Object mo4741D0(long j3, Continuation continuation) {
        return AbstractC1604a.m19257c(this, j3, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: Q */
    public Object mo4742Q(long j3, long j4, Continuation continuation) {
        ExitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1 exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1;
        ExitAlwaysScrollBehavior$nestedScrollConnection$1 exitAlwaysScrollBehavior$nestedScrollConnection$1;
        long j5;
        if (continuation instanceof ExitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1) {
            exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1 = (ExitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1) continuation;
            int i3 = exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1.f17840p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1.f17840p = i3 - Integer.MIN_VALUE;
            } else {
                exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1 = new ExitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1(this, continuation);
            }
        } else {
            exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1 = new ExitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1(this, continuation);
        }
        Object objM19255a = exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1.f17838n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1.f17840p;
        if (i4 != 0) {
            if (i4 == 1) {
                j4 = exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1.f17837m;
                exitAlwaysScrollBehavior$nestedScrollConnection$1 = (ExitAlwaysScrollBehavior$nestedScrollConnection$1) exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1.f17836l;
                ResultKt.m150695b(objM19255a);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j5 = exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1.f17837m;
                ResultKt.m150695b(objM19255a);
            }
            return Velocity.m23685b(Velocity.m23695l(j5, ((Velocity) objM19255a).getPackedValue()));
        }
        ResultKt.m150695b(objM19255a);
        exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1.f17836l = this;
        exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1.f17837m = j4;
        exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1.f17840p = 1;
        objM19255a = AbstractC1604a.m19255a(this, j3, j4, exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1);
        if (objM19255a == objF) {
            return objF;
        }
        exitAlwaysScrollBehavior$nestedScrollConnection$1 = this;
        long packedValue = ((Velocity) objM19255a).getPackedValue();
        BottomAppBarState state = exitAlwaysScrollBehavior$nestedScrollConnection$1.f17835b.getState();
        float fM23692i = Velocity.m23692i(j4);
        DecayAnimationSpec flingAnimationSpec = exitAlwaysScrollBehavior$nestedScrollConnection$1.f17835b.getFlingAnimationSpec();
        AnimationSpec snapAnimationSpec = exitAlwaysScrollBehavior$nestedScrollConnection$1.f17835b.getSnapAnimationSpec();
        exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1.f17836l = null;
        exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1.f17837m = packedValue;
        exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1.f17840p = 2;
        objM19255a = AppBarKt.m10775D(state, fM23692i, flingAnimationSpec, snapAnimationSpec, exitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1);
        if (objM19255a == objF) {
            return objF;
        }
        j5 = packedValue;
        return Velocity.m23685b(Velocity.m23695l(j5, ((Velocity) objM19255a).getPackedValue()));
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: f0 */
    public long mo4744f0(long consumed, long available, int source) {
        if (!((Boolean) this.f17835b.getCanScroll().invoke()).booleanValue()) {
            return Offset.INSTANCE.m17474c();
        }
        BottomAppBarState state = this.f17835b.getState();
        state.mo10900f(state.mo10899e() + Offset.m17463n(consumed));
        if ((this.f17835b.getState().mo10898d() == 0.0f || this.f17835b.getState().mo10898d() == this.f17835b.getState().mo10896b()) && Offset.m17463n(consumed) == 0.0f && Offset.m17463n(available) > 0.0f) {
            this.f17835b.getState().mo10900f(0.0f);
        }
        this.f17835b.getState().mo10897c(this.f17835b.getState().mo10898d() + Offset.m17463n(consumed));
        return Offset.INSTANCE.m17474c();
    }
}
