package com.kursx.smartbook.reader.holder.fb2;

import android.util.Base64;
import com.kursx.fb2.Binary;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001*\u00020\u0004H\n"}, m150671d2 = {"<anonymous>", "Lkotlin/Result;", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.fb2.FB2ImageHolder$Companion$binaryToBytes$2", m151441f = "FB2ImageHolder.kt", m151442l = {}, m151443m = "invokeSuspend")
final class FB2ImageHolder$Companion$binaryToBytes$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends byte[]>>, Object> {

    /* JADX INFO: renamed from: l */
    int f113559l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Binary f113560m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FB2ImageHolder$Companion$binaryToBytes$2(Binary binary, Continuation continuation) {
        super(2, continuation);
        this.f113560m = binary;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FB2ImageHolder$Companion$binaryToBytes$2(this.f113560m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FB2ImageHolder$Companion$binaryToBytes$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM150685b;
        IntrinsicsKt.m151432f();
        if (this.f113559l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        try {
            Result.Companion companion = Result.INSTANCE;
            return Result.m150684a(Result.m150685b(Base64.decode(this.f113560m.m99280c(), 0)));
        } catch (IllegalArgumentException e3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(e3));
            return Result.m150684a(objM150685b);
        } catch (OutOfMemoryError e4) {
            Result.Companion companion3 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(e4));
            return Result.m150684a(objM150685b);
        }
    }
}
