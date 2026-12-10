package com.kursx.smartbook.cards;

import com.kursx.smartbook.p211db.dao.WordsDao;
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

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.cards.WordCreatingPresenter$isWordExists$2", m151441f = "WordCreatingPresenter.kt", m151442l = {77}, m151443m = "invokeSuspend")
final class WordCreatingPresenter$isWordExists$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: l */
    int f106530l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordCreatingPresenter f106531m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f106532n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f106533o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f106534p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordCreatingPresenter$isWordExists$2(WordCreatingPresenter wordCreatingPresenter, String str, int i3, String str2, Continuation continuation) {
        super(2, continuation);
        this.f106531m = wordCreatingPresenter;
        this.f106532n = str;
        this.f106533o = i3;
        this.f106534p = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordCreatingPresenter$isWordExists$2(this.f106531m, this.f106532n, this.f106533o, this.f106534p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordCreatingPresenter$isWordExists$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106530l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WordsDao wordsDao = this.f106531m.wordsDao;
            String str = this.f106532n;
            int i4 = this.f106533o;
            String str2 = this.f106534p;
            this.f106530l = 1;
            obj = wordsDao.mo101482i(str, i4, str2, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Boxing.m151433a(obj != null);
    }
}
