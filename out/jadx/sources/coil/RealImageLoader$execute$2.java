package coil;

import coil.p513util.Utils;
import coil.request.ImageRequest;
import coil.request.ImageResult;
import coil.target.ViewTarget;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lcoil/request/ImageResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "coil.RealImageLoader$execute$2", m151441f = "RealImageLoader.kt", m151442l = {136}, m151443m = "invokeSuspend")
final class RealImageLoader$execute$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ImageResult>, Object> {

    /* JADX INFO: renamed from: l */
    int f49890l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f49891m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ImageRequest f49892n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ RealImageLoader f49893o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RealImageLoader$execute$2(ImageRequest imageRequest, RealImageLoader realImageLoader, Continuation continuation) {
        super(2, continuation);
        this.f49892n = imageRequest;
        this.f49893o = realImageLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RealImageLoader$execute$2 realImageLoader$execute$2 = new RealImageLoader$execute$2(this.f49892n, this.f49893o, continuation);
        realImageLoader$execute$2.f49891m = obj;
        return realImageLoader$execute$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((RealImageLoader$execute$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f49890l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Deferred deferredM158292b = BuildersKt__Builders_commonKt.m158292b((CoroutineScope) this.f49891m, Dispatchers.m158455c().mo158676G0(), null, new RealImageLoader$execute$2$job$1(this.f49893o, this.f49892n, null), 2, null);
            if (this.f49892n.getTarget() instanceof ViewTarget) {
                Utils.m43353m(((ViewTarget) this.f49892n.getTarget()).getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String()).m43273b(deferredM158292b);
            }
            this.f49890l = 1;
            obj = deferredM158292b.mo158357d(this);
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
