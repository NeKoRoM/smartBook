package com.kursx.smartbook.dictionary;

import android.database.Cursor;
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

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "Lkotlin/Result;", "Landroid/database/Cursor;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.DictionaryPresenter$getCursor$2", m151441f = "DictionaryPresenter.kt", m151442l = {}, m151443m = "invokeSuspend")
final class DictionaryPresenter$getCursor$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Cursor>>, Object> {

    /* JADX INFO: renamed from: l */
    int f108559l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f108560m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DictionaryPresenter f108561n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DictionaryPresenter$getCursor$2(DictionaryPresenter dictionaryPresenter, Continuation continuation) {
        super(2, continuation);
        this.f108561n = dictionaryPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DictionaryPresenter$getCursor$2 dictionaryPresenter$getCursor$2 = new DictionaryPresenter$getCursor$2(this.f108561n, continuation);
        dictionaryPresenter$getCursor$2.f108560m = obj;
        return dictionaryPresenter$getCursor$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DictionaryPresenter$getCursor$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM150685b;
        IntrinsicsKt.m151432f();
        if (this.f108559l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        DictionaryPresenter dictionaryPresenter = this.f108561n;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(dictionaryPresenter.wordsDao.mo101484k(dictionaryPresenter.dbHelper.getWritableDatabase(), dictionaryPresenter.dictionarySettings.getSortAndFilters()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        return Result.m150684a(objM150685b);
    }
}
