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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@¨\u0006\u0004"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/channels/ProducerScope;", "com/russhwolf/settings/coroutines/CoroutineExtensionsKt$createFlow$1"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.CoroutineExtensionsKt$getIntFlow$$inlined$createFlow$1", m151441f = "CoroutineExtensions.kt", m151442l = {DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER, C24020c9.f164484K}, m151443m = "invokeSuspend")
@SourceDebugExtension
public final class CoroutineExtensionsKt$getIntFlow$$inlined$createFlow$1 extends SuspendLambda implements Function2<ProducerScope<? super Integer>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f130781l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f130782m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ObservableSettings f130783n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f130784o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Object f130785p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineExtensionsKt$getIntFlow$$inlined$createFlow$1(ObservableSettings observableSettings, String str, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f130783n = observableSettings;
        this.f130784o = str;
        this.f130785p = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CoroutineExtensionsKt$getIntFlow$$inlined$createFlow$1 coroutineExtensionsKt$getIntFlow$$inlined$createFlow$1 = new CoroutineExtensionsKt$getIntFlow$$inlined$createFlow$1(this.f130783n, this.f130784o, this.f130785p, continuation);
        coroutineExtensionsKt$getIntFlow$$inlined$createFlow$1.f130782m = obj;
        return coroutineExtensionsKt$getIntFlow$$inlined$createFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((CoroutineExtensionsKt$getIntFlow$$inlined$createFlow$1) create(producerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f130781l;
        if (i3 != 0) {
            if (i3 == 1) {
                producerScope = (ProducerScope) this.f130782m;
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
        producerScope = (ProducerScope) this.f130782m;
        Integer numM151437e = Boxing.m151437e(this.f130783n.getInt(this.f130784o, ((Number) this.f130785p).intValue()));
        this.f130782m = producerScope;
        this.f130781l = 1;
        if (producerScope.mo147631H(numM151437e, this) == objF) {
            return objF;
        }
        ObservableSettings observableSettings = this.f130783n;
        String str = this.f130784o;
        Object obj2 = this.f130785p;
        final SettingsListener settingsListenerMo119376d = observableSettings.mo119376d(str, ((Number) obj2).intValue(), new Function1<Integer, Unit>() { // from class: com.russhwolf.settings.coroutines.CoroutineExtensionsKt$getIntFlow$$inlined$createFlow$1.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m119425b(Object obj3) {
                producerScope.mo147629A(obj3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                m119425b(obj3);
                return Unit.f175455a;
            }
        });
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.russhwolf.settings.coroutines.CoroutineExtensionsKt$getIntFlow$$inlined$createFlow$1.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168421invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168421invoke() {
                settingsListenerMo119376d.deactivate();
            }
        };
        this.f130782m = null;
        this.f130781l = 2;
        if (ProduceKt.m158981a(producerScope, function0, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
