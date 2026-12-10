package androidx.compose.material;

import androidx.compose.p005ui.unit.Density;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.SwipeableKt$swipeable$3$3$1", m151441f = "Swipeable.kt", m151442l = {IronSourceError.ERROR_BN_BANNER_CONTAINER_IS_NULL}, m151443m = "invokeSuspend")
final class SwipeableKt$swipeable$3$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f14628l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SwipeableState f14629m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Map f14630n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ResistanceConfig f14631o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Density f14632p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function2 f14633q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ float f14634r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SwipeableKt$swipeable$3$3$1(SwipeableState swipeableState, Map map, ResistanceConfig resistanceConfig, Density density, Function2 function2, float f3, Continuation continuation) {
        super(2, continuation);
        this.f14629m = swipeableState;
        this.f14630n = map;
        this.f14631o = resistanceConfig;
        this.f14632p = density;
        this.f14633q = function2;
        this.f14634r = f3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SwipeableKt$swipeable$3$3$1(this.f14629m, this.f14630n, this.f14631o, this.f14632p, this.f14633q, this.f14634r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SwipeableKt$swipeable$3$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f14628l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Map mapM10248m = this.f14629m.m10248m();
            this.f14629m.m10242B(this.f14630n);
            this.f14629m.m10243E(this.f14631o);
            SwipeableState swipeableState = this.f14629m;
            final Map map = this.f14630n;
            final Function2 function2 = this.f14633q;
            final Density density = this.f14632p;
            swipeableState.m10244F(new Function2<Float, Float, Float>() { // from class: androidx.compose.material.SwipeableKt$swipeable$3$3$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final Float m10225b(float f3, float f4) {
                    return Float.valueOf(((ThresholdConfig) function2.invoke(MapsKt.m151207l(map, Float.valueOf(f3)), MapsKt.m151207l(map, Float.valueOf(f4)))).mo9695a(density, f3, f4));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    return m10225b(((Number) obj2).floatValue(), ((Number) obj3).floatValue());
                }
            });
            this.f14629m.m10245G(this.f14632p.mo4383D1(this.f14634r));
            SwipeableState swipeableState2 = this.f14629m;
            Map map2 = this.f14630n;
            this.f14628l = 1;
            if (swipeableState2.m10241A(mapM10248m, map2, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
