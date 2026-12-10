package com.kursx.smartbook.database.dao;

import com.json.mediationsdk.utils.IronSourceConstants;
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

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightTextTranslationDao$deleteTemporary$2", m151441f = "TextTranslationDao.kt", m151442l = {IronSourceConstants.TEST_SUITE_LAUNCH_TS}, m151443m = "invokeSuspend")
final class DelightTextTranslationDao$deleteTemporary$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107411l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightTextTranslationDao f107412m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightTextTranslationDao$deleteTemporary$2(DelightTextTranslationDao delightTextTranslationDao, Continuation continuation) {
        super(2, continuation);
        this.f107412m = delightTextTranslationDao;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightTextTranslationDao$deleteTemporary$2(this.f107412m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightTextTranslationDao$deleteTemporary$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107411l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            TextTranslationQueries textTranslationQueries = this.f107412m.database.getTextTranslationQueries();
            this.f107411l = 1;
            if (textTranslationQueries.m168012C(this) == objF) {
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
