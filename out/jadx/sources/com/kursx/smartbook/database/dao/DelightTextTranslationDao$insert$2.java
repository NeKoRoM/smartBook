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
import tables.TextTranslationQueries;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightTextTranslationDao$insert$2", m151441f = "TextTranslationDao.kt", m151442l = {44}, m151443m = "invokeSuspend")
final class DelightTextTranslationDao$insert$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107422l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightTextTranslationDao f107423m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107424n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107425o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f107426p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ String f107427q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ boolean f107428r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightTextTranslationDao$insert$2(DelightTextTranslationDao delightTextTranslationDao, String str, String str2, String str3, String str4, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.f107423m = delightTextTranslationDao;
        this.f107424n = str;
        this.f107425o = str2;
        this.f107426p = str3;
        this.f107427q = str4;
        this.f107428r = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightTextTranslationDao$insert$2(this.f107423m, this.f107424n, this.f107425o, this.f107426p, this.f107427q, this.f107428r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightTextTranslationDao$insert$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107422l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            TextTranslationQueries textTranslationQueries = this.f107423m.database.getTextTranslationQueries();
            String str = this.f107424n;
            String str2 = this.f107425o;
            String str3 = this.f107426p;
            String str4 = this.f107427q;
            long j3 = this.f107428r ? 1L : 0L;
            this.f107422l = 1;
            if (textTranslationQueries.m168017M(str, str2, str3, str4, j3, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
