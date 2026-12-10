package com.kursx.smartbook.export.reword;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.dao.p212sb.SBWordsDao;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.p211db.model.EnWord;
import com.kursx.smartbook.p211db.model.PairWord;
import com.kursx.smartbook.shared.dto.WordCard;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, m150671d2 = {"<anonymous>", "", "callback", "Lkotlin/Function1;", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.export.reword.ReWord$export$3", m151441f = "ReWord.kt", m151442l = {}, m151443m = "invokeSuspend")
final class ReWord$export$3 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f109360l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f109361m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordsDao f109362n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ SQLiteDatabase f109363o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ReWordDao f109364p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReWord$export$3(WordsDao wordsDao, SQLiteDatabase sQLiteDatabase, ReWordDao reWordDao, Continuation continuation) {
        super(2, continuation);
        this.f109362n = wordsDao;
        this.f109363o = sQLiteDatabase;
        this.f109364p = reWordDao;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ReWord$export$3 reWord$export$3 = new ReWord$export$3(this.f109362n, this.f109363o, this.f109364p, continuation);
        reWord$export$3.f109361m = obj;
        return reWord$export$3;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((ReWord$export$3) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f109360l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Function1 function1 = (Function1) this.f109361m;
        WordsDao wordsDao = this.f109362n;
        Intrinsics.m151742h(wordsDao, "null cannot be cast to non-null type com.kursx.smartbook.db.dao.sb.SBWordsDao");
        Cursor cursorM101515x = ((SBWordsDao) wordsDao).m101515x(this.f109363o);
        if (cursorM101515x.moveToFirst()) {
            int columnIndex = cursorM101515x.getColumnIndex(BaseEntity.f107935ID);
            int count = cursorM101515x.getCount();
            for (int i3 = 0; i3 < count; i3++) {
                cursorM101515x.moveToPosition(i3);
                EnWord enWordMo101459d = ((SBWordsDao) this.f109362n).mo101459d(cursorM101515x.getInt(columnIndex));
                Intrinsics.m151741g(enWordMo101459d);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (PairWord pairWord : enWordMo101459d.getWordPairs()) {
                    arrayList.add(pairWord.getRussian().getWord());
                    if (pairWord.getContext().length() > 0) {
                        arrayList2.add(pairWord.getContext());
                    }
                }
                WordCard wordCard = enWordMo101459d.toWordCard();
                this.f109364p.mo101478c(wordCard, wordCard.getTags());
                function1.invoke(Boxing.m151437e((i3 * 100) / count));
            }
        }
        return Unit.f175455a;
    }
}
