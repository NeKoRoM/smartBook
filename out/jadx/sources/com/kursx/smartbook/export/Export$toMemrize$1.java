package com.kursx.smartbook.export;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.dao.p212sb.SBWordsDao;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.p211db.model.EnWord;
import com.kursx.smartbook.p211db.model.PairWord;
import com.kursx.smartbook.p211db.model.Word;
import com.kursx.smartbook.shared.BaseActivity;
import com.kursx.smartbook.shared.files.Files;
import java.io.File;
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
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, m150671d2 = {"<anonymous>", "Ljava/io/File;", "callback", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.export.Export$toMemrize$1", m151441f = "Export.kt", m151442l = {}, m151443m = "invokeSuspend")
final class Export$toMemrize$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super File>, Object> {

    /* JADX INFO: renamed from: l */
    int f109195l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f109196m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WordsDao f109197n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ SQLiteDatabase f109198o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ BaseActivity f109199p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ String f109200q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Export$toMemrize$1(WordsDao wordsDao, SQLiteDatabase sQLiteDatabase, BaseActivity baseActivity, String str, Continuation continuation) {
        super(2, continuation);
        this.f109197n = wordsDao;
        this.f109198o = sQLiteDatabase;
        this.f109199p = baseActivity;
        this.f109200q = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Export$toMemrize$1 export$toMemrize$1 = new Export$toMemrize$1(this.f109197n, this.f109198o, this.f109199p, this.f109200q, continuation);
        export$toMemrize$1.f109196m = obj;
        return export$toMemrize$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((Export$toMemrize$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f109195l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Function1 function1 = (Function1) this.f109196m;
        StringBuilder sb = new StringBuilder();
        WordsDao wordsDao = this.f109197n;
        Intrinsics.m151742h(wordsDao, "null cannot be cast to non-null type com.kursx.smartbook.db.dao.sb.SBWordsDao");
        Cursor cursorM101515x = ((SBWordsDao) wordsDao).m101515x(this.f109198o);
        if (cursorM101515x.moveToFirst()) {
            int columnIndex = cursorM101515x.getColumnIndex(BaseEntity.f107935ID);
            int count = cursorM101515x.getCount();
            for (int i3 = 0; i3 < count; i3++) {
                cursorM101515x.moveToPosition(i3);
                EnWord enWordMo101459d = ((SBWordsDao) this.f109197n).mo101459d(cursorM101515x.getInt(columnIndex));
                Intrinsics.m151741g(enWordMo101459d);
                for (PairWord pairWord : enWordMo101459d.getWordPairs()) {
                    sb.append(enWordMo101459d.getWord());
                    sb.append(Word.TAGS_SPLITTER);
                    sb.append(pairWord.getRussian().getWord());
                    sb.append(Word.TAGS_SPLITTER);
                    sb.append(enWordMo101459d.getTranscription());
                    sb.append(Word.TAGS_SPLITTER);
                    sb.append(enWordMo101459d.getPartOfSpeech());
                    sb.append("\n");
                }
                function1.invoke(Boxing.m151437e((i3 * 100) / count));
            }
        }
        cursorM101515x.close();
        return Files.f118226a.m108816i(sb, "smart-book.txt", this.f109199p, this.f109200q);
    }
}
