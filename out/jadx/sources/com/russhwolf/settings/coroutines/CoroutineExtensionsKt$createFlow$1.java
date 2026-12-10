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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/channels/ProducerScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.CoroutineExtensionsKt$createFlow$1", m151441f = "CoroutineExtensions.kt", m151442l = {DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER, C24020c9.f164484K}, m151443m = "invokeSuspend")
@SourceDebugExtension
public final class CoroutineExtensionsKt$createFlow$1 extends SuspendLambda implements Function2<ProducerScope<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f130721l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f130722m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function3 f130723n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ObservableSettings f130724o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f130725p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Object f130726q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Function4 f130727r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineExtensionsKt$createFlow$1(Function3 function3, ObservableSettings observableSettings, String str, Object obj, Function4 function4, Continuation continuation) {
        super(2, continuation);
        this.f130723n = function3;
        this.f130724o = observableSettings;
        this.f130725p = str;
        this.f130726q = obj;
        this.f130727r = function4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CoroutineExtensionsKt$createFlow$1 coroutineExtensionsKt$createFlow$1 = new CoroutineExtensionsKt$createFlow$1(this.f130723n, this.f130724o, this.f130725p, this.f130726q, this.f130727r, continuation);
        coroutineExtensionsKt$createFlow$1.f130722m = obj;
        return coroutineExtensionsKt$createFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((CoroutineExtensionsKt$createFlow$1) create(producerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f130721l;
        if (i3 != 0) {
            if (i3 == 1) {
                producerScope = (ProducerScope) this.f130722m;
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
        producerScope = (ProducerScope) this.f130722m;
        Object objInvoke = this.f130723n.invoke(this.f130724o, this.f130725p, this.f130726q);
        this.f130722m = producerScope;
        this.f130721l = 1;
        if (producerScope.mo147631H(objInvoke, this) == objF) {
            return objF;
        }
        final SettingsListener settingsListener = (SettingsListener) this.f130727r.mo2346z(this.f130724o, this.f130725p, this.f130726q, new Function1<Object, Unit>() { // from class: com.russhwolf.settings.coroutines.CoroutineExtensionsKt$createFlow$1$listener$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m119417b(Object obj2) {
                producerScope.mo147629A(obj2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                m119417b(obj2);
                return Unit.f175455a;
            }
        });
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.russhwolf.settings.coroutines.CoroutineExtensionsKt$createFlow$1.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168413invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168413invoke() {
                settingsListener.deactivate();
            }
        };
        this.f130722m = null;
        this.f130721l = 2;
        if (ProduceKt.m158981a(producerScope, function0, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
