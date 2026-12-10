package com.kursx.smartbook.reader.controllers;

import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import java.util.Date;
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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.controllers.ReadingTimeInteractor$saveTime$1", m151441f = "ReadingTimeInteractor.kt", m151442l = {102, 48}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ReadingTimeInteractor$saveTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f113182l;

    /* JADX INFO: renamed from: m */
    Object f113183m;

    /* JADX INFO: renamed from: n */
    Object f113184n;

    /* JADX INFO: renamed from: o */
    int f113185o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ReadingTimeInteractor f113186p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ String f113187q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeInteractor$saveTime$1(ReadingTimeInteractor readingTimeInteractor, String str, Continuation continuation) {
        super(2, continuation);
        this.f113186p = readingTimeInteractor;
        this.f113187q = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ReadingTimeInteractor$saveTime$1(this.f113186p, this.f113187q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReadingTimeInteractor$saveTime$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        ReadingTimeInteractor readingTimeInteractor;
        String str;
        Mutex mutex2;
        Throwable th;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f113185o;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                mutex = this.f113186p.mutex;
                ReadingTimeInteractor readingTimeInteractor2 = this.f113186p;
                String str2 = this.f113187q;
                this.f113182l = mutex;
                this.f113183m = readingTimeInteractor2;
                this.f113184n = str2;
                this.f113185o = 1;
                if (mutex.mo159705d(null, this) == objF) {
                    return objF;
                }
                readingTimeInteractor = readingTimeInteractor2;
                str = str2;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) this.f113182l;
                    try {
                        ResultKt.m150695b(obj);
                        Unit unit = Unit.f175455a;
                        mutex2.mo159706e(null);
                        return Unit.f175455a;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.mo159706e(null);
                        throw th;
                    }
                }
                str = (String) this.f113184n;
                readingTimeInteractor = (ReadingTimeInteractor) this.f113183m;
                Mutex mutex3 = (Mutex) this.f113182l;
                ResultKt.m150695b(obj);
                mutex = mutex3;
            }
            int time = ((int) (new Date().getTime() - readingTimeInteractor.lastTime)) / 1000;
            if (time >= 30) {
                readingTimeInteractor.lastTime = new Date().getTime();
                readingTimeInteractor.m105361k();
            }
            if (30 <= time && time < 301) {
                ReadingTimeRepository readingTimeRepository = readingTimeInteractor.readingTimeRepository;
                this.f113182l = mutex;
                this.f113183m = null;
                this.f113184n = null;
                this.f113185o = 2;
                if (readingTimeRepository.mo101615u(time, 0, str, this) == objF) {
                    return objF;
                }
            }
            mutex2 = mutex;
            Unit unit2 = Unit.f175455a;
            mutex2.mo159706e(null);
            return Unit.f175455a;
        } catch (Throwable th3) {
            mutex2 = mutex;
            th = th3;
            mutex2.mo159706e(null);
            throw th;
        }
    }
}
