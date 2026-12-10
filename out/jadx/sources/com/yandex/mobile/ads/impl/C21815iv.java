package com.yandex.mobile.ads.impl;

import kotlin.Result;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.iv */
/* JADX INFO: loaded from: classes12.dex */
@DebugMetadata(m151440c = "com.yandex.mobile.ads.features.debugpanel.data.repo.DebugPanelRepositoryImpl$getAllData$2", m151441f = "DebugPanelRepositoryImpl.kt", m151442l = {47, 25}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class C21815iv extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C22146nu>, Object> {

    /* JADX INFO: renamed from: b */
    Mutex f153928b;

    /* JADX INFO: renamed from: c */
    C21886jv f153929c;

    /* JADX INFO: renamed from: d */
    C21886jv f153930d;

    /* JADX INFO: renamed from: e */
    boolean f153931e;

    /* JADX INFO: renamed from: f */
    int f153932f;

    /* JADX INFO: renamed from: g */
    final /* synthetic */ C21886jv f153933g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ boolean f153934h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C21815iv(C21886jv c21886jv, boolean z2, Continuation<? super C21815iv> continuation) {
        super(2, continuation);
        this.f153933g = c21886jv;
        this.f153934h = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new C21815iv(this.f153933g, this.f153934h, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C21815iv(this.f153933g, this.f153934h, (Continuation) obj2).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Mutex mutex;
        C21886jv c21886jv;
        boolean z2;
        Mutex mutex2;
        Throwable th;
        C21886jv c21886jv2;
        Object value;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f153932f;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                mutex = this.f153933g.f154322f;
                c21886jv = this.f153933g;
                z2 = this.f153934h;
                this.f153928b = mutex;
                this.f153929c = c21886jv;
                this.f153931e = z2;
                this.f153932f = 1;
                if (mutex.mo159705d(null, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c21886jv2 = this.f153930d;
                    c21886jv = this.f153929c;
                    mutex2 = this.f153928b;
                    try {
                        ResultKt.m150695b(obj);
                        value = ((Result) obj).getValue();
                        if (Result.m150690g(value)) {
                            value = null;
                        }
                        c21886jv2.f154321e = (C21503dv) value;
                        C22146nu c22146nuM139541a = c21886jv.f154319c.m139541a(c21886jv.f154317a.mo143276a(), c21886jv.f154321e);
                        mutex2.mo159706e(null);
                        return c22146nuM139541a;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.mo159706e(null);
                        throw th;
                    }
                }
                boolean z3 = this.f153931e;
                C21886jv c21886jv3 = this.f153929c;
                Mutex mutex3 = this.f153928b;
                ResultKt.m150695b(obj);
                mutex = mutex3;
                z2 = z3;
                c21886jv = c21886jv3;
            }
            if (c21886jv.f154321e == null || z2) {
                di1 di1Var = c21886jv.f154318b;
                this.f153928b = mutex;
                this.f153929c = c21886jv;
                this.f153930d = c21886jv;
                this.f153932f = 2;
                Object objMo135469a = di1Var.mo135469a(this);
                if (objMo135469a == objF) {
                    return objF;
                }
                c21886jv2 = c21886jv;
                mutex2 = mutex;
                value = objMo135469a;
                if (Result.m150690g(value)) {
                    value = null;
                }
                c21886jv2.f154321e = (C21503dv) value;
            } else {
                mutex2 = mutex;
            }
            C22146nu c22146nuM139541a2 = c21886jv.f154319c.m139541a(c21886jv.f154317a.mo143276a(), c21886jv.f154321e);
            mutex2.mo159706e(null);
            return c22146nuM139541a2;
        } catch (Throwable th3) {
            mutex2 = mutex;
            th = th3;
            mutex2.mo159706e(null);
            throw th;
        }
    }
}
