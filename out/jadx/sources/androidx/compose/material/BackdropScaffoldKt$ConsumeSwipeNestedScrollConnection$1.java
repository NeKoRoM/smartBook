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

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002*\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\bJ\"\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, m150671d2 = {"androidx/compose/material/BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "", "Landroidx/compose/ui/geometry/Offset;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)J", "Landroidx/compose/ui/unit/Velocity;", "c", "(J)F", "a", "available", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "source", "B1", "(JI)J", "consumed", "f0", "(JJI)J", "D0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1 implements NestedScrollConnection {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ AnchoredDraggableState f12334b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Orientation f12335c;

    BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1(AnchoredDraggableState anchoredDraggableState, Orientation orientation) {
        this.f12334b = anchoredDraggableState;
        this.f12335c = orientation;
    }

    /* JADX INFO: renamed from: a */
    private final float m9196a(long j3) {
        return this.f12335c == Orientation.Horizontal ? Offset.m17462m(j3) : Offset.m17463n(j3);
    }

    /* JADX INFO: renamed from: b */
    private final long m9197b(float f3) {
        Orientation orientation = this.f12335c;
        float f4 = orientation == Orientation.Horizontal ? f3 : 0.0f;
        if (orientation != Orientation.Vertical) {
            f3 = 0.0f;
        }
        return OffsetKt.m17475a(f4, f3);
    }

    /* JADX INFO: renamed from: c */
    private final float m9198c(long j3) {
        return this.f12335c == Orientation.Horizontal ? Velocity.m23691h(j3) : Velocity.m23692i(j3);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: B1 */
    public long mo4740B1(long available, int source) {
        float fM9196a = m9196a(available);
        return (fM9196a >= 0.0f || !NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19254b())) ? Offset.INSTANCE.m17474c() : m9197b(this.f12334b.m9085n(fM9196a));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: D0 */
    public Object mo4741D0(long j3, Continuation continuation) {
        C1025x677cf7ed c1025x677cf7ed;
        if (continuation instanceof C1025x677cf7ed) {
            c1025x677cf7ed = (C1025x677cf7ed) continuation;
            int i3 = c1025x677cf7ed.f12343o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1025x677cf7ed.f12343o = i3 - Integer.MIN_VALUE;
            } else {
                c1025x677cf7ed = new C1025x677cf7ed(this, continuation);
            }
        } else {
            c1025x677cf7ed = new C1025x677cf7ed(this, continuation);
        }
        Object obj = c1025x677cf7ed.f12341m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c1025x677cf7ed.f12343o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            float fM9198c = m9198c(j3);
            float fM9080A = this.f12334b.m9080A();
            if (fM9198c >= 0.0f || fM9080A <= this.f12334b.m9086o().mo9542d()) {
                j3 = Velocity.INSTANCE.m23699a();
            } else {
                AnchoredDraggableState anchoredDraggableState = this.f12334b;
                c1025x677cf7ed.f12340l = j3;
                c1025x677cf7ed.f12343o = 1;
                if (anchoredDraggableState.m9081G(fM9198c, c1025x677cf7ed) == objF) {
                    return objF;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = c1025x677cf7ed.f12340l;
            ResultKt.m150695b(obj);
        }
        return Velocity.m23685b(j3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: Q */
    public Object mo4742Q(long j3, long j4, Continuation continuation) {
        C1024x9c2945e2 c1024x9c2945e2;
        if (continuation instanceof C1024x9c2945e2) {
            c1024x9c2945e2 = (C1024x9c2945e2) continuation;
            int i3 = c1024x9c2945e2.f12339o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1024x9c2945e2.f12339o = i3 - Integer.MIN_VALUE;
            } else {
                c1024x9c2945e2 = new C1024x9c2945e2(this, continuation);
            }
        } else {
            c1024x9c2945e2 = new C1024x9c2945e2(this, continuation);
        }
        Object obj = c1024x9c2945e2.f12337m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c1024x9c2945e2.f12339o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            AnchoredDraggableState anchoredDraggableState = this.f12334b;
            float fM9198c = m9198c(j4);
            c1024x9c2945e2.f12336l = j4;
            c1024x9c2945e2.f12339o = 1;
            if (anchoredDraggableState.m9081G(fM9198c, c1024x9c2945e2) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j4 = c1024x9c2945e2.f12336l;
            ResultKt.m150695b(obj);
        }
        return Velocity.m23685b(j4);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: f0 */
    public long mo4744f0(long consumed, long available, int source) {
        return NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19254b()) ? m9197b(this.f12334b.m9085n(m9196a(available))) : Offset.INSTANCE.m17474c();
    }
}
