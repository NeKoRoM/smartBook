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

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.prefs.PreferencesImpl$put$2", m151441f = "PreferencesImpl.kt", m151442l = {78}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class PreferencesImpl$put$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f112531l;

    /* JADX INFO: renamed from: m */
    Object f112532m;

    /* JADX INFO: renamed from: n */
    Object f112533n;

    /* JADX INFO: renamed from: o */
    Object f112534o;

    /* JADX INFO: renamed from: p */
    int f112535p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ PreferencesImpl f112536q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ String f112537r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ String f112538s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PreferencesImpl$put$2(PreferencesImpl preferencesImpl, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f112536q = preferencesImpl;
        this.f112537r = str;
        this.f112538s = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PreferencesImpl$put$2(this.f112536q, this.f112537r, this.f112538s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PreferencesImpl$put$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        String str;
        PreferencesImpl preferencesImpl;
        String str2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f112535p;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            mutex = this.f112536q.mutex;
            PreferencesImpl preferencesImpl2 = this.f112536q;
            str = this.f112537r;
            String str3 = this.f112538s;
            this.f112531l = mutex;
            this.f112532m = preferencesImpl2;
            this.f112533n = str;
            this.f112534o = str3;
            this.f112535p = 1;
            if (mutex.mo159705d(null, this) == objF) {
                return objF;
            }
            preferencesImpl = preferencesImpl2;
            str2 = str3;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) this.f112534o;
            str = (String) this.f112533n;
            preferencesImpl = (PreferencesImpl) this.f112532m;
            mutex = (Mutex) this.f112531l;
            ResultKt.m150695b(obj);
        }
        try {
            preferencesImpl.settings.putString(str, str2);
            Unit unit = Unit.f175455a;
            return Unit.f175455a;
        } finally {
            mutex.mo159706e(null);
        }
    }
}
