package androidx.compose.material;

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
@Metadata(m150670d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u0002*\u00020\u0003H\u0002ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0010H\u0096@ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0010H\u0096@ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m150671d2 = {"androidx/compose/material/SwipeableKt$PreUpPostDownNestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "", "Landroidx/compose/ui/geometry/Offset;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)J", "a", "(J)F", "available", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "source", "B1", "(JI)J", "consumed", "f0", "(JJI)J", "Landroidx/compose/ui/unit/Velocity;", "D0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SwipeableKt$PreUpPostDownNestedScrollConnection$1 implements NestedScrollConnection {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ SwipeableState f14597b;

    /* JADX INFO: renamed from: a */
    private final float m10217a(long j3) {
        return Offset.m17463n(j3);
    }

    /* JADX INFO: renamed from: b */
    private final long m10218b(float f3) {
        return OffsetKt.m17475a(0.0f, f3);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: B1 */
    public long mo4740B1(long available, int source) {
        float fM10217a = m10217a(available);
        return (fM10217a >= 0.0f || !NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19254b())) ? Offset.INSTANCE.m17474c() : m10218b(this.f14597b.m10260y(fM10217a));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: D0 */
    public Object mo4741D0(long j3, Continuation continuation) {
        SwipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1 swipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1;
        if (continuation instanceof SwipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1) {
            swipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1 = (SwipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1) continuation;
            int i3 = swipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1.f14605o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                swipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1.f14605o = i3 - Integer.MIN_VALUE;
            } else {
                swipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1 = new SwipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1(this, continuation);
            }
        } else {
            swipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1 = new SwipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1(this, continuation);
        }
        Object obj = swipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1.f14603m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = swipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1.f14605o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            float fM10217a = m10217a(OffsetKt.m17475a(Velocity.m23691h(j3), Velocity.m23692i(j3)));
            if (fM10217a >= 0.0f || ((Number) this.f14597b.m10255t().getValue()).floatValue() <= this.f14597b.getMinBound()) {
                j3 = Velocity.INSTANCE.m23699a();
            } else {
                SwipeableState swipeableState = this.f14597b;
                swipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1.f14602l = j3;
                swipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1.f14605o = 1;
                if (swipeableState.m10261z(fM10217a, swipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1) == objF) {
                    return objF;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = swipeableKt$PreUpPostDownNestedScrollConnection$1$onPreFling$1.f14602l;
            ResultKt.m150695b(obj);
        }
        return Velocity.m23685b(j3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: Q */
    public Object mo4742Q(long j3, long j4, Continuation continuation) {
        SwipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1 swipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1;
        if (continuation instanceof SwipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1) {
            swipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1 = (SwipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1) continuation;
            int i3 = swipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1.f14601o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                swipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1.f14601o = i3 - Integer.MIN_VALUE;
            } else {
                swipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1 = new SwipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1(this, continuation);
            }
        } else {
            swipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1 = new SwipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1(this, continuation);
        }
        Object obj = swipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1.f14599m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = swipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1.f14601o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            SwipeableState swipeableState = this.f14597b;
            float fM10217a = m10217a(OffsetKt.m17475a(Velocity.m23691h(j4), Velocity.m23692i(j4)));
            swipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1.f14598l = j4;
            swipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1.f14601o = 1;
            if (swipeableState.m10261z(fM10217a, swipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j4 = swipeableKt$PreUpPostDownNestedScrollConnection$1$onPostFling$1.f14598l;
            ResultKt.m150695b(obj);
        }
        return Velocity.m23685b(j4);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: f0 */
    public long mo4744f0(long consumed, long available, int source) {
        return NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19254b()) ? m10218b(this.f14597b.m10260y(m10217a(available))) : Offset.INSTANCE.m17474c();
    }
}
