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

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Ltables/Text_translation;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightTextTranslationDao$find$2", m151441f = "TextTranslationDao.kt", m151442l = {}, m151443m = "invokeSuspend")
final class DelightTextTranslationDao$find$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Text_translation>, Object> {

    /* JADX INFO: renamed from: l */
    int f107413l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightTextTranslationDao f107414m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107415n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107416o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightTextTranslationDao$find$2(DelightTextTranslationDao delightTextTranslationDao, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f107414m = delightTextTranslationDao;
        this.f107415n = str;
        this.f107416o = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightTextTranslationDao$find$2(this.f107414m, this.f107415n, this.f107416o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightTextTranslationDao$find$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107413l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return this.f107414m.database.getTextTranslationQueries().m168013E(this.f107415n, this.f107416o).m42583d();
    }
}
