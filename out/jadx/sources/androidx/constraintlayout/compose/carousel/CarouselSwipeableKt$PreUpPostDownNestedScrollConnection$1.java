package androidx.constraintlayout.compose.carousel;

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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u0002*\u00020\u0003H\u0002ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0010H\u0096@ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0010H\u0096@ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m150671d2 = {"androidx/constraintlayout/compose/carousel/CarouselSwipeableKt$PreUpPostDownNestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "", "Landroidx/compose/ui/geometry/Offset;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)J", "a", "(J)F", "available", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "source", "B1", "(JI)J", "consumed", "f0", "(JJI)J", "Landroidx/compose/ui/unit/Velocity;", "D0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CarouselSwipeableKt$PreUpPostDownNestedScrollConnection$1 implements NestedScrollConnection {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ CarouselSwipeableState f31656b;

    /* JADX INFO: renamed from: a */
    private final float m24296a(long j3) {
        return Offset.m17463n(j3);
    }

    /* JADX INFO: renamed from: b */
    private final long m24297b(float f3) {
        return OffsetKt.m17475a(0.0f, f3);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: B1 */
    public long mo4740B1(long available, int source) {
        float fM24296a = m24296a(available);
        return (fM24296a >= 0.0f || !NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19254b())) ? Offset.INSTANCE.m17474c() : m24297b(this.f31656b.m24340y(fM24296a));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: D0 */
    public Object mo4741D0(long j3, Continuation continuation) {
        C1884xdb739941 c1884xdb739941;
        if (continuation instanceof C1884xdb739941) {
            c1884xdb739941 = (C1884xdb739941) continuation;
            int i3 = c1884xdb739941.f31664o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1884xdb739941.f31664o = i3 - Integer.MIN_VALUE;
            } else {
                c1884xdb739941 = new C1884xdb739941(this, continuation);
            }
        } else {
            c1884xdb739941 = new C1884xdb739941(this, continuation);
        }
        Object obj = c1884xdb739941.f31662m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c1884xdb739941.f31664o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            float fM24296a = m24296a(OffsetKt.m17475a(Velocity.m23691h(j3), Velocity.m23692i(j3)));
            if (fM24296a >= 0.0f || this.f31656b.m24335t().mo15227c() <= this.f31656b.getMinBound()) {
                j3 = Velocity.INSTANCE.m23699a();
            } else {
                CarouselSwipeableState carouselSwipeableState = this.f31656b;
                c1884xdb739941.f31661l = j3;
                c1884xdb739941.f31664o = 1;
                if (carouselSwipeableState.m24341z(fM24296a, c1884xdb739941) == objF) {
                    return objF;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = c1884xdb739941.f31661l;
            ResultKt.m150695b(obj);
        }
        return Velocity.m23685b(j3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: Q */
    public Object mo4742Q(long j3, long j4, Continuation continuation) {
        C1883xa706cf0e c1883xa706cf0e;
        if (continuation instanceof C1883xa706cf0e) {
            c1883xa706cf0e = (C1883xa706cf0e) continuation;
            int i3 = c1883xa706cf0e.f31660o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1883xa706cf0e.f31660o = i3 - Integer.MIN_VALUE;
            } else {
                c1883xa706cf0e = new C1883xa706cf0e(this, continuation);
            }
        } else {
            c1883xa706cf0e = new C1883xa706cf0e(this, continuation);
        }
        Object obj = c1883xa706cf0e.f31658m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c1883xa706cf0e.f31660o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            CarouselSwipeableState carouselSwipeableState = this.f31656b;
            float fM24296a = m24296a(OffsetKt.m17475a(Velocity.m23691h(j4), Velocity.m23692i(j4)));
            c1883xa706cf0e.f31657l = j4;
            c1883xa706cf0e.f31660o = 1;
            if (carouselSwipeableState.m24341z(fM24296a, c1883xa706cf0e) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j4 = c1883xa706cf0e.f31657l;
            ResultKt.m150695b(obj);
        }
        return Velocity.m23685b(j4);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: f0 */
    public long mo4744f0(long consumed, long available, int source) {
        return NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19254b()) ? m24297b(this.f31656b.m24340y(m24296a(available))) : Offset.INSTANCE.m17474c();
    }
}
