package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.input.nestedscroll.AbstractC1604a;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.p005ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, m150671d2 = {"androidx/compose/material3/ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/ui/geometry/Offset;", "available", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "source", "B1", "(JI)J", "consumed", "f0", "(JJI)J", "Landroidx/compose/ui/unit/Velocity;", "Q", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 implements NestedScrollConnection {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ExitUntilCollapsedScrollBehavior f17847b;

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: B1 */
    public long mo4740B1(long available, int source) {
        if (!((Boolean) this.f17847b.getCanScroll().invoke()).booleanValue() || Offset.m17463n(available) > 0.0f) {
            return Offset.INSTANCE.m17474c();
        }
        float fM13435c = this.f17847b.getState().m13435c();
        this.f17847b.getState().m13439g(this.f17847b.getState().m13435c() + Offset.m17463n(available));
        return fM13435c == this.f17847b.getState().m13435c() ? Offset.INSTANCE.m17474c() : Offset.m17456g(available, 0.0f, 0.0f, 2, null);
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
        C1195x78ae0263 c1195x78ae0263;
        ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 exitUntilCollapsedScrollBehavior$nestedScrollConnection$1;
        long j5;
        if (continuation instanceof C1195x78ae0263) {
            c1195x78ae0263 = (C1195x78ae0263) continuation;
            int i3 = c1195x78ae0263.f17852p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1195x78ae0263.f17852p = i3 - Integer.MIN_VALUE;
            } else {
                c1195x78ae0263 = new C1195x78ae0263(this, continuation);
            }
        } else {
            c1195x78ae0263 = new C1195x78ae0263(this, continuation);
        }
        Object objM19255a = c1195x78ae0263.f17850n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c1195x78ae0263.f17852p;
        if (i4 != 0) {
            if (i4 == 1) {
                j4 = c1195x78ae0263.f17849m;
                exitUntilCollapsedScrollBehavior$nestedScrollConnection$1 = (ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1) c1195x78ae0263.f17848l;
                ResultKt.m150695b(objM19255a);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j5 = c1195x78ae0263.f17849m;
                ResultKt.m150695b(objM19255a);
            }
            return Velocity.m23685b(Velocity.m23695l(j5, ((Velocity) objM19255a).getPackedValue()));
        }
        ResultKt.m150695b(objM19255a);
        c1195x78ae0263.f17848l = this;
        c1195x78ae0263.f17849m = j4;
        c1195x78ae0263.f17852p = 1;
        objM19255a = AbstractC1604a.m19255a(this, j3, j4, c1195x78ae0263);
        if (objM19255a == objF) {
            return objF;
        }
        exitUntilCollapsedScrollBehavior$nestedScrollConnection$1 = this;
        long packedValue = ((Velocity) objM19255a).getPackedValue();
        TopAppBarState state = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1.f17847b.getState();
        float fM23692i = Velocity.m23692i(j4);
        DecayAnimationSpec flingAnimationSpec = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1.f17847b.getFlingAnimationSpec();
        AnimationSpec snapAnimationSpec = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1.f17847b.getSnapAnimationSpec();
        c1195x78ae0263.f17848l = null;
        c1195x78ae0263.f17849m = packedValue;
        c1195x78ae0263.f17852p = 2;
        objM19255a = AppBarKt.m10774C(state, fM23692i, flingAnimationSpec, snapAnimationSpec, c1195x78ae0263);
        if (objM19255a == objF) {
            return objF;
        }
        j5 = packedValue;
        return Velocity.m23685b(Velocity.m23695l(j5, ((Velocity) objM19255a).getPackedValue()));
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: f0 */
    public long mo4744f0(long consumed, long available, int source) {
        if (!((Boolean) this.f17847b.getCanScroll().invoke()).booleanValue()) {
            return Offset.INSTANCE.m17474c();
        }
        TopAppBarState state = this.f17847b.getState();
        state.m13438f(state.m13434b() + Offset.m17463n(consumed));
        if (Offset.m17463n(available) < 0.0f || Offset.m17463n(consumed) < 0.0f) {
            float fM13435c = this.f17847b.getState().m13435c();
            this.f17847b.getState().m13439g(this.f17847b.getState().m13435c() + Offset.m17463n(consumed));
            return OffsetKt.m17475a(0.0f, this.f17847b.getState().m13435c() - fM13435c);
        }
        if (Offset.m17463n(consumed) == 0.0f && Offset.m17463n(available) > 0.0f) {
            this.f17847b.getState().m13438f(0.0f);
        }
        if (Offset.m17463n(available) <= 0.0f) {
            return Offset.INSTANCE.m17474c();
        }
        float fM13435c2 = this.f17847b.getState().m13435c();
        this.f17847b.getState().m13439g(this.f17847b.getState().m13435c() + Offset.m17463n(available));
        return OffsetKt.m17475a(0.0f, this.f17847b.getState().m13435c() - fM13435c2);
    }
}
