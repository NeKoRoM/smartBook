package com.arkivanov.mvikotlin.extensions.coroutines;

import com.arkivanov.mvikotlin.core.p039rx.Disposable;
import com.arkivanov.mvikotlin.core.p039rx.ObserverKt;
import com.arkivanov.mvikotlin.core.store.Store;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0004H\u008a@¨\u0006\u0005"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "Lkotlinx/coroutines/channels/ProducerScope;", "com/arkivanov/mvikotlin/extensions/coroutines/UtilsKt$toFlow$1"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.arkivanov.mvikotlin.extensions.coroutines.StoreExtKt$special$$inlined$toFlow$2", m151441f = "StoreExt.kt", m151442l = {22}, m151443m = "invokeSuspend")
@SourceDebugExtension
public final class StoreExtKt$special$$inlined$toFlow$2 extends SuspendLambda implements Function2<ProducerScope<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f61936l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f61937m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Object f61938n;

    /* JADX INFO: renamed from: com.arkivanov.mvikotlin.extensions.coroutines.StoreExtKt$special$$inlined$toFlow$2$3 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @SourceDebugExtension
    public /* synthetic */ class C54293 extends FunctionReferenceImpl implements Function0<Unit> {
        public C54293(Object obj) {
            super(0, obj, Disposable.class, "dispose", "dispose()V", 0);
        }

        /* JADX INFO: renamed from: M */
        public final void m55299M() {
            ((Disposable) this.receiver).dispose();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m55299M();
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreExtKt$special$$inlined$toFlow$2(Object obj, Continuation continuation) {
        super(2, continuation);
        this.f61938n = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StoreExtKt$special$$inlined$toFlow$2 storeExtKt$special$$inlined$toFlow$2 = new StoreExtKt$special$$inlined$toFlow$2(this.f61938n, continuation);
        storeExtKt$special$$inlined$toFlow$2.f61937m = obj;
        return storeExtKt$special$$inlined$toFlow$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((StoreExtKt$special$$inlined$toFlow$2) create(producerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f61936l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final ProducerScope producerScope = (ProducerScope) this.f61937m;
            C54293 c54293 = new C54293(((Store) this.f61938n).mo55246b(ObserverKt.m55215a(new Function0<Unit>() { // from class: com.arkivanov.mvikotlin.extensions.coroutines.StoreExtKt$special$$inlined$toFlow$2.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168347invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168347invoke() {
                    SendChannel.DefaultImpls.m158990a(producerScope.mo158703y(), null, 1, null);
                }
            }, new Function1<Object, Unit>() { // from class: com.arkivanov.mvikotlin.extensions.coroutines.StoreExtKt$special$$inlined$toFlow$2.2
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m55298b(Object obj2) {
                    producerScope.mo158703y().mo147629A(obj2);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m55298b(obj2);
                    return Unit.f175455a;
                }
            })));
            this.f61936l = 1;
            if (ProduceKt.m158981a(producerScope, c54293, this) == objF) {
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
