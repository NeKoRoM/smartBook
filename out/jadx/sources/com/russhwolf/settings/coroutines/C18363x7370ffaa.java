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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: renamed from: com.russhwolf.settings.coroutines.CoroutineExtensionsKt$getBooleanOrNullFlow$$inlined$createNullableFlow$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@¨\u0006\u0005"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/channels/ProducerScope;", "com/russhwolf/settings/coroutines/CoroutineExtensionsKt$createFlow$1", "com/russhwolf/settings/coroutines/CoroutineExtensionsKt$createNullableFlow$$inlined$createFlow$1"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.CoroutineExtensionsKt$getBooleanOrNullFlow$$inlined$createNullableFlow$1", m151441f = "CoroutineExtensions.kt", m151442l = {DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER, C24020c9.f164484K}, m151443m = "invokeSuspend")
@SourceDebugExtension
public final class C18363x7370ffaa extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f130746l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f130747m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ObservableSettings f130748n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f130749o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Object f130750p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18363x7370ffaa(ObservableSettings observableSettings, String str, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f130748n = observableSettings;
        this.f130749o = str;
        this.f130750p = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C18363x7370ffaa c18363x7370ffaa = new C18363x7370ffaa(this.f130748n, this.f130749o, this.f130750p, continuation);
        c18363x7370ffaa.f130747m = obj;
        return c18363x7370ffaa;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((C18363x7370ffaa) create(producerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f130746l;
        if (i3 != 0) {
            if (i3 == 1) {
                producerScope = (ProducerScope) this.f130747m;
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
        producerScope = (ProducerScope) this.f130747m;
        Boolean boolMo119394l = this.f130748n.mo119394l(this.f130749o);
        this.f130747m = producerScope;
        this.f130746l = 1;
        if (producerScope.mo147631H(boolMo119394l, this) == objF) {
            return objF;
        }
        final SettingsListener settingsListenerMo119387u = this.f130748n.mo119387u(this.f130749o, new Function1<Boolean, Unit>() { // from class: com.russhwolf.settings.coroutines.CoroutineExtensionsKt$getBooleanOrNullFlow$$inlined$createNullableFlow$1.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m119420b(Object obj2) {
                producerScope.mo147629A(obj2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                m119420b(obj2);
                return Unit.f175455a;
            }
        });
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.russhwolf.settings.coroutines.CoroutineExtensionsKt$getBooleanOrNullFlow$$inlined$createNullableFlow$1.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168416invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168416invoke() {
                settingsListenerMo119387u.deactivate();
            }
        };
        this.f130747m = null;
        this.f130746l = 2;
        if (ProduceKt.m158981a(producerScope, function0, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
