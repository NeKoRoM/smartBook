package com.kursx.smartbook.reader.controllers;

import com.json.mediationsdk.utils.IronSourceConstants;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.controllers.ReadingTimeInteractor$saveClick$1", m151441f = "ReadingTimeInteractor.kt", m151442l = {102, IronSourceConstants.RETRY_LIMIT, 64}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ReadingTimeInteractor$saveClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f113176l;

    /* JADX INFO: renamed from: m */
    Object f113177m;

    /* JADX INFO: renamed from: n */
    Object f113178n;

    /* JADX INFO: renamed from: o */
    int f113179o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ReadingTimeInteractor f113180p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ String f113181q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeInteractor$saveClick$1(ReadingTimeInteractor readingTimeInteractor, String str, Continuation continuation) {
        super(2, continuation);
        this.f113180p = readingTimeInteractor;
        this.f113181q = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ReadingTimeInteractor$saveClick$1(this.f113180p, this.f113181q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReadingTimeInteractor$saveClick$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v8, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        ReadingTimeInteractor readingTimeInteractor;
        String str;
        Mutex mutex2;
        Mutex mutex3;
        ?? F = IntrinsicsKt.m151432f();
        int i3 = this.f113179o;
        try {
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    mutex = this.f113180p.mutex;
                    readingTimeInteractor = this.f113180p;
                    str = this.f113181q;
                    this.f113176l = mutex;
                    this.f113177m = readingTimeInteractor;
                    this.f113178n = str;
                    this.f113179o = 1;
                    if (mutex.mo159705d(null, this) == F) {
                        return F;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            Mutex mutex4 = (Mutex) this.f113176l;
                            ResultKt.m150695b(obj);
                            mutex3 = mutex4;
                            ((Boolean) obj).booleanValue();
                            F = mutex3;
                            Unit unit = Unit.f175455a;
                            F.mo159706e(null);
                            return Unit.f175455a;
                        }
                        if (i3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Mutex mutex5 = (Mutex) this.f113176l;
                        ResultKt.m150695b(obj);
                        mutex2 = mutex5;
                        ((Boolean) obj).booleanValue();
                        F = mutex2;
                        Unit unit2 = Unit.f175455a;
                        F.mo159706e(null);
                        return Unit.f175455a;
                    }
                    str = (String) this.f113178n;
                    readingTimeInteractor = (ReadingTimeInteractor) this.f113177m;
                    Mutex mutex6 = (Mutex) this.f113176l;
                    ResultKt.m150695b(obj);
                    mutex = mutex6;
                }
                int time = ((int) (new Date().getTime() - readingTimeInteractor.lastTime)) / 1000;
                if (time >= 30) {
                    readingTimeInteractor.lastTime = new Date().getTime();
                }
                if (30 > time || time >= 301) {
                    ReadingTimeRepository readingTimeRepository = readingTimeInteractor.readingTimeRepository;
                    this.f113176l = mutex;
                    this.f113177m = null;
                    this.f113178n = null;
                    this.f113179o = 3;
                    Object objMo101615u = readingTimeRepository.mo101615u(0, 1, str, this);
                    if (objMo101615u == F) {
                        return F;
                    }
                    mutex2 = mutex;
                    obj = objMo101615u;
                    ((Boolean) obj).booleanValue();
                    F = mutex2;
                    Unit unit3 = Unit.f175455a;
                    F.mo159706e(null);
                    return Unit.f175455a;
                }
                ReadingTimeRepository readingTimeRepository2 = readingTimeInteractor.readingTimeRepository;
                this.f113176l = mutex;
                this.f113177m = null;
                this.f113178n = null;
                this.f113179o = 2;
                Object objMo101615u2 = readingTimeRepository2.mo101615u(time, 1, str, this);
                if (objMo101615u2 == F) {
                    return F;
                }
                mutex3 = mutex;
                obj = objMo101615u2;
                ((Boolean) obj).booleanValue();
                F = mutex3;
                Unit unit4 = Unit.f175455a;
                F.mo159706e(null);
                return Unit.f175455a;
            } catch (Throwable th) {
                F = mutex;
                th = th;
                F.mo159706e(null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
