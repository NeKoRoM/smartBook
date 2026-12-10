package com.kursx.smartbook.dictionary.adapters;

import android.database.Cursor;
import com.kursx.smartbook.dictionary.DictionaryMvpPresenter;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "Lkotlin/Result;", "Landroid/database/Cursor;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.adapters.InternalDictionaryAdapter$invalidate$2", m151441f = "InternalDictionaryAdapter.kt", m151442l = {46}, m151443m = "invokeSuspend")
final class InternalDictionaryAdapter$invalidate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Cursor>>, Object> {

    /* JADX INFO: renamed from: l */
    int f108769l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ InternalDictionaryAdapter f108770m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InternalDictionaryAdapter$invalidate$2(InternalDictionaryAdapter internalDictionaryAdapter, Continuation continuation) {
        super(2, continuation);
        this.f108770m = internalDictionaryAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new InternalDictionaryAdapter$invalidate$2(this.f108770m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((InternalDictionaryAdapter$invalidate$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objMo102152g;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f108769l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            DictionaryMvpPresenter dictionaryMvpPresenterM102303o = this.f108770m.getPresenter();
            this.f108769l = 1;
            objMo102152g = dictionaryMvpPresenterM102303o.mo102152g(this);
            if (objMo102152g == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objMo102152g = ((Result) obj).getValue();
        }
        return Result.m150684a(objMo102152g);
    }
}
