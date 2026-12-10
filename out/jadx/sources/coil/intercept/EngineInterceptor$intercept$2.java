package coil.intercept;

import coil.EventListener;
import coil.memory.MemoryCache;
import coil.p513util.Utils;
import coil.request.ImageRequest;
import coil.request.Options;
import coil.request.SuccessResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lcoil/request/SuccessResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "coil.intercept.EngineInterceptor$intercept$2", m151441f = "EngineInterceptor.kt", m151442l = {77}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class EngineInterceptor$intercept$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SuccessResult>, Object> {

    /* JADX INFO: renamed from: l */
    int f50146l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ EngineInterceptor f50147m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ImageRequest f50148n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Object f50149o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Options f50150p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ EventListener f50151q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ MemoryCache.Key f50152r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Interceptor.Chain f50153s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EngineInterceptor$intercept$2(EngineInterceptor engineInterceptor, ImageRequest imageRequest, Object obj, Options options, EventListener eventListener, MemoryCache.Key key, Interceptor.Chain chain, Continuation continuation) {
        super(2, continuation);
        this.f50147m = engineInterceptor;
        this.f50148n = imageRequest;
        this.f50149o = obj;
        this.f50150p = options;
        this.f50151q = eventListener;
        this.f50152r = key;
        this.f50153s = chain;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EngineInterceptor$intercept$2(this.f50147m, this.f50148n, this.f50149o, this.f50150p, this.f50151q, this.f50152r, this.f50153s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EngineInterceptor$intercept$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f50146l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            EngineInterceptor engineInterceptor = this.f50147m;
            ImageRequest imageRequest = this.f50148n;
            Object obj2 = this.f50149o;
            Options options = this.f50150p;
            EventListener eventListener = this.f50151q;
            this.f50146l = 1;
            obj = engineInterceptor.m43029j(imageRequest, obj2, options, eventListener, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        EngineInterceptor.ExecuteResult executeResult = (EngineInterceptor.ExecuteResult) obj;
        this.f50147m.systemCallbacks.m43385c();
        return new SuccessResult(executeResult.getDrawable(), this.f50148n, executeResult.getDataSource(), this.f50147m.memoryCacheService.m43083h(this.f50152r, this.f50148n, executeResult) ? this.f50152r : null, executeResult.getDiskCacheKey(), executeResult.getIsSampled(), Utils.m43361u(this.f50153s));
    }
}
