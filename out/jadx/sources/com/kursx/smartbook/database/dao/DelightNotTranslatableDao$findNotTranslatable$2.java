package com.kursx.smartbook.database.dao;

import java.util.List;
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
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightNotTranslatableDao$findNotTranslatable$2", m151441f = "NotTranslatableDao.kt", m151442l = {}, m151443m = "invokeSuspend")
final class DelightNotTranslatableDao$findNotTranslatable$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {

    /* JADX INFO: renamed from: l */
    int f107260l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightNotTranslatableDao f107261m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ List f107262n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107263o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f107264p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightNotTranslatableDao$findNotTranslatable$2(DelightNotTranslatableDao delightNotTranslatableDao, List list, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f107261m = delightNotTranslatableDao;
        this.f107262n = list;
        this.f107263o = str;
        this.f107264p = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightNotTranslatableDao$findNotTranslatable$2(this.f107261m, this.f107262n, this.f107263o, this.f107264p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightNotTranslatableDao$findNotTranslatable$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107260l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return this.f107261m.database.getNotTranslatableQueries().m167701H(this.f107262n, this.f107263o, this.f107264p).m42581b();
    }
}
