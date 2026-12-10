package com.kursx.smartbook.export.anki;

import android.content.Context;
import android.database.Cursor;
import com.kursx.smartbook.shared.dto.WordCard;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "Lcom/kursx/smartbook/shared/dto/WordCard;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.export.anki.AnkiCardsDao$getWords$2", m151441f = "AnkiCardsDao.kt", m151442l = {}, m151443m = "invokeSuspend")
final class AnkiCardsDao$getWords$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends WordCard>>, Object> {

    /* JADX INFO: renamed from: l */
    int f109251l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AnkiCardsDao f109252m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f109253n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnkiCardsDao$getWords$2(AnkiCardsDao ankiCardsDao, String str, Continuation continuation) {
        super(2, continuation);
        this.f109252m = ankiCardsDao;
        this.f109253n = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AnkiCardsDao$getWords$2(this.f109252m, this.f109253n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AnkiCardsDao$getWords$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f109251l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Object objM102686s = this.f109252m.getHelper().m102686s();
        if (Result.m150690g(objM102686s)) {
            objM102686s = null;
        }
        Long l2 = (Long) objM102686s;
        if (l2 == null) {
            return CollectionsKt.m151042n();
        }
        long jLongValue = l2.longValue();
        AnkiApi helper = this.f109252m.getHelper();
        Context context = this.f109252m.getContext();
        String lowerCase = this.f109253n.toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        Cursor cursorM102675h = helper.m102675h(context, lowerCase, jLongValue);
        if (cursorM102675h == null) {
            return CollectionsKt.m151042n();
        }
        ArrayList arrayList = new ArrayList();
        while (cursorM102675h.moveToNext()) {
            WordCard wordCardM102691f = this.f109252m.m102691f(cursorM102675h);
            if (wordCardM102691f != null) {
                Boxing.m151433a(arrayList.add(wordCardM102691f));
            }
        }
        cursorM102675h.close();
        return arrayList;
    }
}
