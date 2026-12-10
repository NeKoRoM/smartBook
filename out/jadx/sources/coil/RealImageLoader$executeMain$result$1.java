package coil;

import android.graphics.Bitmap;
import coil.intercept.RealInterceptorChain;
import coil.p512size.Size;
import coil.request.ImageRequest;
import coil.request.ImageResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lcoil/request/ImageResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "coil.RealImageLoader$executeMain$result$1", m151441f = "RealImageLoader.kt", m151442l = {187}, m151443m = "invokeSuspend")
final class RealImageLoader$executeMain$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ImageResult>, Object> {

    /* JADX INFO: renamed from: l */
    int f49905l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ImageRequest f49906m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RealImageLoader f49907n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Size f49908o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ EventListener f49909p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Bitmap f49910q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RealImageLoader$executeMain$result$1(ImageRequest imageRequest, RealImageLoader realImageLoader, Size size, EventListener eventListener, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f49906m = imageRequest;
        this.f49907n = realImageLoader;
        this.f49908o = size;
        this.f49909p = eventListener;
        this.f49910q = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RealImageLoader$executeMain$result$1(this.f49906m, this.f49907n, this.f49908o, this.f49909p, this.f49910q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((RealImageLoader$executeMain$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f49905l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            RealInterceptorChain realInterceptorChain = new RealInterceptorChain(this.f49906m, this.f49907n.interceptors, 0, this.f49906m, this.f49908o, this.f49909p, this.f49910q != null);
            ImageRequest imageRequest = this.f49906m;
            this.f49905l = 1;
            obj = realInterceptorChain.m43045g(imageRequest, this);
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
