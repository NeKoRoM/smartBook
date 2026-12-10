package androidx.compose.material;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.p005ui.unit.Velocity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002*\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\bJ\"\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, m150671d2 = {"androidx/compose/material/DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "", "Landroidx/compose/ui/geometry/Offset;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)J", "Landroidx/compose/ui/unit/Velocity;", "c", "(J)F", "a", "available", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "source", "B1", "(JI)J", "consumed", "f0", "(JJI)J", "D0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/Orientation;", "Landroidx/compose/foundation/gestures/Orientation;", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "orientation", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class C1054xfccf8785 implements NestedScrollConnection {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Orientation orientation = Orientation.Vertical;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ AnchoredDraggableState f13075c;

    C1054xfccf8785(AnchoredDraggableState anchoredDraggableState) {
        this.f13075c = anchoredDraggableState;
    }

    /* JADX INFO: renamed from: a */
    private final float m9594a(long j3) {
        return this.orientation == Orientation.Horizontal ? Offset.m17462m(j3) : Offset.m17463n(j3);
    }

    /* JADX INFO: renamed from: b */
    private final long m9595b(float f3) {
        Orientation orientation = this.orientation;
        float f4 = orientation == Orientation.Horizontal ? f3 : 0.0f;
        if (orientation != Orientation.Vertical) {
            f3 = 0.0f;
        }
        return OffsetKt.m17475a(f4, f3);
    }

    /* JADX INFO: renamed from: c */
    private final float m9596c(long j3) {
        return this.orientation == Orientation.Horizontal ? Velocity.m23691h(j3) : Velocity.m23692i(j3);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: B1 */
    public long mo4740B1(long available, int source) {
        float fM9594a = m9594a(available);
        return (fM9594a >= 0.0f || !NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19254b())) ? Offset.INSTANCE.m17474c() : m9595b(this.f13075c.m9085n(fM9594a));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: D0 */
    public Object mo4741D0(long j3, Continuation continuation) {
        C1056x425444c4 c1056x425444c4;
        if (continuation instanceof C1056x425444c4) {
            c1056x425444c4 = (C1056x425444c4) continuation;
            int i3 = c1056x425444c4.f13083o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1056x425444c4.f13083o = i3 - Integer.MIN_VALUE;
            } else {
                c1056x425444c4 = new C1056x425444c4(this, continuation);
            }
        } else {
            c1056x425444c4 = new C1056x425444c4(this, continuation);
        }
        Object obj = c1056x425444c4.f13081m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c1056x425444c4.f13083o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            float fM9596c = m9596c(j3);
            float fM9080A = this.f13075c.m9080A();
            if (fM9596c >= 0.0f || fM9080A <= this.f13075c.m9086o().mo9542d()) {
                j3 = Velocity.INSTANCE.m23699a();
            } else {
                AnchoredDraggableState anchoredDraggableState = this.f13075c;
                c1056x425444c4.f13080l = j3;
                c1056x425444c4.f13083o = 1;
                if (anchoredDraggableState.m9081G(fM9596c, c1056x425444c4) == objF) {
                    return objF;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = c1056x425444c4.f13080l;
            ResultKt.m150695b(obj);
        }
        return Velocity.m23685b(j3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: Q */
    public Object mo4742Q(long j3, long j4, Continuation continuation) {
        C1055x1c3b93eb c1055x1c3b93eb;
        if (continuation instanceof C1055x1c3b93eb) {
            c1055x1c3b93eb = (C1055x1c3b93eb) continuation;
            int i3 = c1055x1c3b93eb.f13079o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1055x1c3b93eb.f13079o = i3 - Integer.MIN_VALUE;
            } else {
                c1055x1c3b93eb = new C1055x1c3b93eb(this, continuation);
            }
        } else {
            c1055x1c3b93eb = new C1055x1c3b93eb(this, continuation);
        }
        Object obj = c1055x1c3b93eb.f13077m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c1055x1c3b93eb.f13079o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            AnchoredDraggableState anchoredDraggableState = this.f13075c;
            float fM9596c = m9596c(j4);
            c1055x1c3b93eb.f13076l = j4;
            c1055x1c3b93eb.f13079o = 1;
            if (anchoredDraggableState.m9081G(fM9596c, c1055x1c3b93eb) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j4 = c1055x1c3b93eb.f13076l;
            ResultKt.m150695b(obj);
        }
        return Velocity.m23685b(j4);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: f0 */
    public long mo4744f0(long consumed, long available, int source) {
        return NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19254b()) ? m9595b(this.f13075c.m9085n(m9594a(available))) : Offset.INSTANCE.m17474c();
    }
}
