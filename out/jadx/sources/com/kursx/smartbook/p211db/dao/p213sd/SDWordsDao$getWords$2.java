package com.kursx.smartbook.p211db.dao.p213sd;

import com.kursx.smartbook.p211db.model.EnWord;
import com.kursx.smartbook.shared.dto.WordCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "Lcom/kursx/smartbook/shared/dto/WordCard;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.dao.sd.SDWordsDao$getWords$2", m151441f = "SDWordsDao.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class SDWordsDao$getWords$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends WordCard>>, Object> {

    /* JADX INFO: renamed from: l */
    int f107912l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SDWordsDao f107913m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107914n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SDWordsDao$getWords$2(SDWordsDao sDWordsDao, String str, Continuation continuation) {
        super(2, continuation);
        this.f107913m = sDWordsDao;
        this.f107914n = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SDWordsDao$getWords$2(this.f107913m, this.f107914n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SDWordsDao$getWords$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107912l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        SDWordsDao sDWordsDao = this.f107913m;
        String lowerCase = this.f107914n.toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        ArrayList arrayListM101519r = sDWordsDao.m101519r(new String[]{lowerCase});
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(arrayListM101519r, 10));
        Iterator it = arrayListM101519r.iterator();
        while (it.hasNext()) {
            arrayList.add(((EnWord) it.next()).toWordCard());
        }
        return arrayList;
    }
}
