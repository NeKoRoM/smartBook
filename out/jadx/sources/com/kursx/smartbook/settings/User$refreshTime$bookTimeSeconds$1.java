package com.kursx.smartbook.settings;

import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.User$refreshTime$bookTimeSeconds$1", m151441f = "User.kt", m151442l = {33}, m151443m = "invokeSuspend")
final class User$refreshTime$bookTimeSeconds$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {

    /* JADX INFO: renamed from: l */
    int f115555l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ReadingTimeRepository f115556m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f115557n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    User$refreshTime$bookTimeSeconds$1(ReadingTimeRepository readingTimeRepository, String str, Continuation continuation) {
        super(2, continuation);
        this.f115556m = readingTimeRepository;
        this.f115557n = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new User$refreshTime$bookTimeSeconds$1(this.f115556m, this.f115557n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((User$refreshTime$bookTimeSeconds$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115555l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ReadingTimeRepository readingTimeRepository = this.f115556m;
            String str = this.f115557n;
            this.f115555l = 1;
            obj = readingTimeRepository.mo101607m(str, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Boxing.m151438f(((Number) obj).intValue());
    }
}
