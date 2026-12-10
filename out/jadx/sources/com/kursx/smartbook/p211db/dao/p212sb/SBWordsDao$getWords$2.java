package com.kursx.smartbook.p211db.dao.p212sb;

import com.kursx.smartbook.p211db.model.EnWord;
import com.kursx.smartbook.p211db.model.PairWord;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.dto.WordCard;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UninitializedPropertyAccessException;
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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "Lcom/kursx/smartbook/shared/dto/WordCard;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.dao.sb.SBWordsDao$getWords$2", m151441f = "SBWordsDao.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class SBWordsDao$getWords$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends WordCard>>, Object> {

    /* JADX INFO: renamed from: l */
    int f107874l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SBWordsDao f107875m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107876n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107877o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SBWordsDao$getWords$2(SBWordsDao sBWordsDao, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f107875m = sBWordsDao;
        this.f107876n = str;
        this.f107877o = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SBWordsDao$getWords$2(this.f107875m, this.f107876n, this.f107877o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SBWordsDao$getWords$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107874l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        List<EnWord> arrayList = new ArrayList();
        try {
            SBWordsDao sBWordsDao = this.f107875m;
            String str = this.f107876n;
            String lowerCase = this.f107877o.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            arrayList = sBWordsDao.m101506E("SELECT * FROM enword WHERE lang = ? AND word = ?;", new String[]{str, lowerCase});
            for (EnWord enWord : arrayList) {
                Iterator<PairWord> it = enWord.getWordPairs().iterator();
                while (it.hasNext()) {
                    try {
                        this.f107875m.getRuDao().m101495e(it.next().getRussian());
                    } catch (UninitializedPropertyAccessException e3) {
                        LoggerKt.m108356c(e3, null, 2, null);
                        this.f107875m.m101511t();
                    }
                }
                enWord.refreshTranslationsList(this.f107875m.getRelDao(), this.f107875m);
            }
        } catch (SQLException e4) {
            LoggerKt.m108356c(e4, null, 2, null);
        }
        List list = arrayList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((EnWord) it2.next()).toWordCard());
        }
        return arrayList2;
    }
}
