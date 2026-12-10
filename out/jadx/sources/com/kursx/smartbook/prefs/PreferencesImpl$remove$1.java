package com.kursx.smartbook.prefs;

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
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.prefs.PreferencesImpl$remove$1", m151441f = "PreferencesImpl.kt", m151442l = {78}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class PreferencesImpl$remove$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f112555l;

    /* JADX INFO: renamed from: m */
    Object f112556m;

    /* JADX INFO: renamed from: n */
    Object f112557n;

    /* JADX INFO: renamed from: o */
    int f112558o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ PreferencesImpl f112559p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ String f112560q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PreferencesImpl$remove$1(PreferencesImpl preferencesImpl, String str, Continuation continuation) {
        super(2, continuation);
        this.f112559p = preferencesImpl;
        this.f112560q = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PreferencesImpl$remove$1(this.f112559p, this.f112560q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PreferencesImpl$remove$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PreferencesImpl preferencesImpl;
        Mutex mutex;
        String str;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f112558o;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Mutex mutex2 = this.f112559p.mutex;
            preferencesImpl = this.f112559p;
            String str2 = this.f112560q;
            this.f112555l = mutex2;
            this.f112556m = preferencesImpl;
            this.f112557n = str2;
            this.f112558o = 1;
            if (mutex2.mo159705d(null, this) == objF) {
                return objF;
            }
            mutex = mutex2;
            str = str2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.f112557n;
            preferencesImpl = (PreferencesImpl) this.f112556m;
            mutex = (Mutex) this.f112555l;
            ResultKt.m150695b(obj);
        }
        try {
            preferencesImpl.settings.remove(str);
            Unit unit = Unit.f175455a;
            return Unit.f175455a;
        } finally {
            mutex.mo159706e(null);
        }
    }
}
