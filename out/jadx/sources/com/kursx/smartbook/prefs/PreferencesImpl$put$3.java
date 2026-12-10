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

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.prefs.PreferencesImpl$put$3", m151441f = "PreferencesImpl.kt", m151442l = {78}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class PreferencesImpl$put$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f112539l;

    /* JADX INFO: renamed from: m */
    Object f112540m;

    /* JADX INFO: renamed from: n */
    Object f112541n;

    /* JADX INFO: renamed from: o */
    int f112542o;

    /* JADX INFO: renamed from: p */
    int f112543p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ PreferencesImpl f112544q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ String f112545r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ int f112546s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PreferencesImpl$put$3(PreferencesImpl preferencesImpl, String str, int i3, Continuation continuation) {
        super(2, continuation);
        this.f112544q = preferencesImpl;
        this.f112545r = str;
        this.f112546s = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PreferencesImpl$put$3(this.f112544q, this.f112545r, this.f112546s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PreferencesImpl$put$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        String str;
        PreferencesImpl preferencesImpl;
        int i3;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = this.f112543p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            mutex = this.f112544q.mutex;
            PreferencesImpl preferencesImpl2 = this.f112544q;
            str = this.f112545r;
            int i5 = this.f112546s;
            this.f112539l = mutex;
            this.f112540m = preferencesImpl2;
            this.f112541n = str;
            this.f112542o = i5;
            this.f112543p = 1;
            if (mutex.mo159705d(null, this) == objF) {
                return objF;
            }
            preferencesImpl = preferencesImpl2;
            i3 = i5;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = this.f112542o;
            str = (String) this.f112541n;
            preferencesImpl = (PreferencesImpl) this.f112540m;
            mutex = (Mutex) this.f112539l;
            ResultKt.m150695b(obj);
        }
        try {
            preferencesImpl.settings.putInt(str, i3);
            Unit unit = Unit.f175455a;
            return Unit.f175455a;
        } finally {
            mutex.mo159706e(null);
        }
    }
}
