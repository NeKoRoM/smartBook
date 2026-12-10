package com.kursx.smartbook.database.dao;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import tables.Text_translation;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Ltables/Text_translation;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightTextTranslationDao$findForTranslator$2", m151441f = "TextTranslationDao.kt", m151442l = {}, m151443m = "invokeSuspend")
final class DelightTextTranslationDao$findForTranslator$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Text_translation>, Object> {

    /* JADX INFO: renamed from: l */
    int f107417l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightTextTranslationDao f107418m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107419n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107420o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f107421p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightTextTranslationDao$findForTranslator$2(DelightTextTranslationDao delightTextTranslationDao, String str, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.f107418m = delightTextTranslationDao;
        this.f107419n = str;
        this.f107420o = str2;
        this.f107421p = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightTextTranslationDao$findForTranslator$2(this.f107418m, this.f107419n, this.f107420o, this.f107421p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightTextTranslationDao$findForTranslator$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107417l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return this.f107418m.database.getTextTranslationQueries().m168015I(this.f107419n, this.f107420o, this.f107421p).m42583d();
    }
}
