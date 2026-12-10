package app.cash.sqldelight.coroutines;

import app.cash.sqldelight.Query;
import app.cash.sqldelight.async.coroutines.QueryExtensionsKt;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "app.cash.sqldelight.coroutines.FlowQuery$mapToOneOrDefault$1$1", m151441f = "FlowExtensions.kt", m151442l = {68}, m151443m = "invokeSuspend")
final class FlowQuery$mapToOneOrDefault$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: l */
    int f49567l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Query f49568m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Object f49569n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowQuery$mapToOneOrDefault$1$1(Query query, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f49568m = query;
        this.f49569n = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FlowQuery$mapToOneOrDefault$1$1(this.f49568m, this.f49569n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FlowQuery$mapToOneOrDefault$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f49567l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Query query = this.f49568m;
            this.f49567l = 1;
            obj = QueryExtensionsKt.m42614c(query, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj == null ? this.f49569n : obj;
    }
}
