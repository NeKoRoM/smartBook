package coil.intercept;

import coil.ComponentRegistry;
import coil.EventListener;
import coil.fetch.SourceResult;
import coil.request.ImageRequest;
import coil.request.Options;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lcoil/intercept/EngineInterceptor$ExecuteResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "coil.intercept.EngineInterceptor$execute$executeResult$1", m151441f = "EngineInterceptor.kt", m151442l = {131}, m151443m = "invokeSuspend")
final class EngineInterceptor$execute$executeResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EngineInterceptor.ExecuteResult>, Object> {

    /* JADX INFO: renamed from: l */
    int f50122l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ EngineInterceptor f50123m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Ref.ObjectRef f50124n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Ref.ObjectRef f50125o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ImageRequest f50126p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Object f50127q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Ref.ObjectRef f50128r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ EventListener f50129s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EngineInterceptor$execute$executeResult$1(EngineInterceptor engineInterceptor, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, ImageRequest imageRequest, Object obj, Ref.ObjectRef objectRef3, EventListener eventListener, Continuation continuation) {
        super(2, continuation);
        this.f50123m = engineInterceptor;
        this.f50124n = objectRef;
        this.f50125o = objectRef2;
        this.f50126p = imageRequest;
        this.f50127q = obj;
        this.f50128r = objectRef3;
        this.f50129s = eventListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EngineInterceptor$execute$executeResult$1(this.f50123m, this.f50124n, this.f50125o, this.f50126p, this.f50127q, this.f50128r, this.f50129s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EngineInterceptor$execute$executeResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f50122l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            EngineInterceptor engineInterceptor = this.f50123m;
            SourceResult sourceResult = (SourceResult) this.f50124n.f175969b;
            ComponentRegistry componentRegistry = (ComponentRegistry) this.f50125o.f175969b;
            ImageRequest imageRequest = this.f50126p;
            Object obj2 = this.f50127q;
            Options options = (Options) this.f50128r.f175969b;
            EventListener eventListener = this.f50129s;
            this.f50122l = 1;
            obj = engineInterceptor.m43028i(sourceResult, componentRegistry, imageRequest, obj2, options, eventListener, this);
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
