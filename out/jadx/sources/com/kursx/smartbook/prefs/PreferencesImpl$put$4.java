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

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.prefs.PreferencesImpl$put$4", m151441f = "PreferencesImpl.kt", m151442l = {78}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class PreferencesImpl$put$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f112547l;

    /* JADX INFO: renamed from: m */
    Object f112548m;

    /* JADX INFO: renamed from: n */
    Object f112549n;

    /* JADX INFO: renamed from: o */
    long f112550o;

    /* JADX INFO: renamed from: p */
    int f112551p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ PreferencesImpl f112552q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ String f112553r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ long f112554s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PreferencesImpl$put$4(PreferencesImpl preferencesImpl, String str, long j3, Continuation continuation) {
        super(2, continuation);
        this.f112552q = preferencesImpl;
        this.f112553r = str;
        this.f112554s = j3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PreferencesImpl$put$4(this.f112552q, this.f112553r, this.f112554s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PreferencesImpl$put$4) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        PreferencesImpl preferencesImpl;
        String str;
        long j3;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f112551p;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            mutex = this.f112552q.mutex;
            preferencesImpl = this.f112552q;
            String str2 = this.f112553r;
            long j4 = this.f112554s;
            this.f112547l = mutex;
            this.f112548m = preferencesImpl;
            this.f112549n = str2;
            this.f112550o = j4;
            this.f112551p = 1;
            if (mutex.mo159705d(null, this) == objF) {
                return objF;
            }
            str = str2;
            j3 = j4;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = this.f112550o;
            str = (String) this.f112549n;
            preferencesImpl = (PreferencesImpl) this.f112548m;
            mutex = (Mutex) this.f112547l;
            ResultKt.m150695b(obj);
        }
        try {
            preferencesImpl.settings.putLong(str, j3);
            Unit unit = Unit.f175455a;
            return Unit.f175455a;
        } finally {
            mutex.mo159706e(null);
        }
    }
}
