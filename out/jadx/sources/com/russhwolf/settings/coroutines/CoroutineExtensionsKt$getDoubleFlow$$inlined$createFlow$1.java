package com.russhwolf.settings.coroutines;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.protobuf.DescriptorProtos;
import com.russhwolf.settings.ObservableSettings;
import com.russhwolf.settings.SettingsListener;
import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@¨\u0006\u0004"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/channels/ProducerScope;", "com/russhwolf/settings/coroutines/CoroutineExtensionsKt$createFlow$1"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.CoroutineExtensionsKt$getDoubleFlow$$inlined$createFlow$1", m151441f = "CoroutineExtensions.kt", m151442l = {DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER, C24020c9.f164484K}, m151443m = "invokeSuspend")
@SourceDebugExtension
public final class CoroutineExtensionsKt$getDoubleFlow$$inlined$createFlow$1 extends SuspendLambda implements Function2<ProducerScope<? super Double>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f130753l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f130754m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ObservableSettings f130755n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f130756o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Object f130757p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineExtensionsKt$getDoubleFlow$$inlined$createFlow$1(ObservableSettings observableSettings, String str, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f130755n = observableSettings;
        this.f130756o = str;
        this.f130757p = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CoroutineExtensionsKt$getDoubleFlow$$inlined$createFlow$1 coroutineExtensionsKt$getDoubleFlow$$inlined$createFlow$1 = new CoroutineExtensionsKt$getDoubleFlow$$inlined$createFlow$1(this.f130755n, this.f130756o, this.f130757p, continuation);
        coroutineExtensionsKt$getDoubleFlow$$inlined$createFlow$1.f130754m = obj;
        return coroutineExtensionsKt$getDoubleFlow$$inlined$createFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((CoroutineExtensionsKt$getDoubleFlow$$inlined$createFlow$1) create(producerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f130753l;
        if (i3 != 0) {
            if (i3 == 1) {
                producerScope = (ProducerScope) this.f130754m;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        producerScope = (ProducerScope) this.f130754m;
        Double dM151435c = Boxing.m151435c(this.f130755n.mo119389b(this.f130756o, ((Number) this.f130757p).doubleValue()));
        this.f130754m = producerScope;
        this.f130753l = 1;
        if (producerScope.mo147631H(dM151435c, this) == objF) {
            return objF;
        }
        ObservableSettings observableSettings = this.f130755n;
        String str = this.f130756o;
        Object obj2 = this.f130757p;
        final SettingsListener settingsListenerMo119386t = observableSettings.mo119386t(str, ((Number) obj2).doubleValue(), new Function1<Double, Unit>() { // from class: com.russhwolf.settings.coroutines.CoroutineExtensionsKt$getDoubleFlow$$inlined$createFlow$1.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m119421b(Object obj3) {
                producerScope.mo147629A(obj3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                m119421b(obj3);
                return Unit.f175455a;
            }
        });
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.russhwolf.settings.coroutines.CoroutineExtensionsKt$getDoubleFlow$$inlined$createFlow$1.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168417invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168417invoke() {
                settingsListenerMo119386t.deactivate();
            }
        };
        this.f130754m = null;
        this.f130753l = 2;
        if (ProduceKt.m158981a(producerScope, function0, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
