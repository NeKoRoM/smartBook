package com.kursx.smartbook.dictionary.adapters;

import android.database.Cursor;
import com.kursx.smartbook.dictionary.DictionaryMvpView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.adapters.InternalDictionaryAdapter$invalidate$3$1", m151441f = "InternalDictionaryAdapter.kt", m151442l = {}, m151443m = "invokeSuspend")
final class InternalDictionaryAdapter$invalidate$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f108771l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ InternalDictionaryAdapter f108772m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Cursor f108773n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InternalDictionaryAdapter$invalidate$3$1(InternalDictionaryAdapter internalDictionaryAdapter, Cursor cursor, Continuation continuation) {
        super(2, continuation);
        this.f108772m = internalDictionaryAdapter;
        this.f108773n = cursor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new InternalDictionaryAdapter$invalidate$3$1(this.f108772m, this.f108773n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((InternalDictionaryAdapter$invalidate$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f108771l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        ((DictionaryMvpView) this.f108772m.getPresenter().mo108887s()).mo102086H(this.f108773n.getCount() == 0);
        return Unit.f175455a;
    }
}
