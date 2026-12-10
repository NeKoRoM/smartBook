package com.kursx.smartbook.dictionary.adapters;

import android.database.Cursor;
import android.widget.TextView;
import com.json.C12918ad;
import com.json.C14170v8;
import com.kursx.smartbook.dictionary.DictionaryMvpPresenter;
import com.kursx.smartbook.dictionary.WordViewHolder;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.InternalWordsDao;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.p211db.model.EnWord;
import com.kursx.smartbook.p211db.model.Word;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.dto.WordCard;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020(8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010)R\u0016\u0010-\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010,R\u0016\u0010/\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010,R\u0016\u00101\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010,R\u0016\u00103\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010,¨\u00064"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/adapters/InternalDictionaryAdapter;", "Lcom/kursx/smartbook/dictionary/adapters/WordCardsAdapter;", "Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;", "Lcom/kursx/smartbook/dictionary/DictionaryMvpView;", "presenter", "Lcom/kursx/smartbook/db/dao/WordsDao;", "wordsDao", "Lcom/kursx/smartbook/db/DatabaseHelper;", "databaseHelper", "<init>", "(Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;Lcom/kursx/smartbook/db/dao/WordsDao;Lcom/kursx/smartbook/db/DatabaseHelper;)V", "", "adapterPos", "Lcom/kursx/smartbook/db/model/EnWord;", "s", "(I)Lcom/kursx/smartbook/db/model/EnWord;", "Landroid/database/Cursor;", "cursor", "", CampaignEx.JSON_KEY_AD_K, "(Landroid/database/Cursor;)V", "t", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/shared/dto/WordCard;", TtmlNode.TAG_P, "(I)Lcom/kursx/smartbook/shared/dto/WordCard;", "Lcom/kursx/smartbook/dictionary/WordViewHolder;", "holder", CampaignEx.JSON_KEY_AD_Q, "(Lcom/kursx/smartbook/dictionary/WordViewHolder;Landroid/database/Cursor;)V", C14170v8.h.f104147L, "m", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o", "Lcom/kursx/smartbook/db/dao/WordsDao;", "getWordsDao", "()Lcom/kursx/smartbook/db/dao/WordsDao;", "Lcom/kursx/smartbook/db/DatabaseHelper;", "getDatabaseHelper", "()Lcom/kursx/smartbook/db/DatabaseHelper;", "", "Ljava/lang/String;", "translation", "r", "I", "idColumnIndex", "wordColumnIndex", "posColumnIndex", "u", "langColumnIndex", "v", "translationColumnIndex", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class InternalDictionaryAdapter extends WordCardsAdapter {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final WordsDao wordsDao;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final DatabaseHelper databaseHelper;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final String translation;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int idColumnIndex;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private int wordColumnIndex;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private int posColumnIndex;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private int langColumnIndex;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private int translationColumnIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalDictionaryAdapter(DictionaryMvpPresenter presenter, WordsDao wordsDao, DatabaseHelper databaseHelper) {
        super(presenter);
        Intrinsics.m151744j(presenter, "presenter");
        Intrinsics.m151744j(wordsDao, "wordsDao");
        Intrinsics.m151744j(databaseHelper, "databaseHelper");
        this.wordsDao = wordsDao;
        this.databaseHelper = databaseHelper;
        this.translation = "translation";
        this.idColumnIndex = -1;
        this.wordColumnIndex = -1;
        this.posColumnIndex = -1;
        this.langColumnIndex = -1;
        this.translationColumnIndex = -1;
    }

    /* JADX INFO: renamed from: s */
    private final EnWord m102289s(int adapterPos) {
        m102286i().moveToPosition(adapterPos);
        int i3 = m102286i().getInt(this.idColumnIndex);
        try {
            WordsDao wordsDao = this.wordsDao;
            Intrinsics.m151742h(wordsDao, "null cannot be cast to non-null type com.kursx.smartbook.db.dao.InternalWordsDao");
            EnWord enWordMo101459d = ((InternalWordsDao) wordsDao).mo101459d(i3);
            Intrinsics.m151741g(enWordMo101459d);
            return enWordMo101459d;
        } catch (NullPointerException e3) {
            LoggerKt.m108354a("id = " + i3 + ", count = " + m102286i().getCount());
            throw e3;
        }
    }

    @Override // com.kursx.smartbook.dictionary.adapters.CursorRecyclerViewAdapter
    /* JADX INFO: renamed from: k */
    public void mo102287k(Cursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        super.mo102287k(cursor);
        this.idColumnIndex = cursor.getColumnIndex(BaseEntity.f107935ID);
        this.wordColumnIndex = cursor.getColumnIndex("word");
        this.posColumnIndex = cursor.getColumnIndex("part_of_speech");
        this.langColumnIndex = cursor.getColumnIndex(C12918ad.f95477p);
        this.translationColumnIndex = cursor.getColumnIndex(this.translation);
    }

    @Override // com.kursx.smartbook.dictionary.adapters.WordCardsAdapter
    /* JADX INFO: renamed from: m */
    public Object mo102290m(int i3, Continuation continuation) {
        m102286i().moveToPosition(i3);
        WordsDao wordsDao = this.wordsDao;
        Intrinsics.m151742h(wordsDao, "null cannot be cast to non-null type com.kursx.smartbook.db.dao.InternalWordsDao");
        ((InternalWordsDao) wordsDao).mo101458a(m102289s(i3).getId());
        Object objM102291t = m102291t(continuation);
        return objM102291t == IntrinsicsKt.m151432f() ? objM102291t : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.dictionary.adapters.WordCardsAdapter
    /* JADX INFO: renamed from: p */
    public WordCard mo102281p(int adapterPos) {
        return m102289s(adapterPos).toWordCard();
    }

    @Override // com.kursx.smartbook.dictionary.adapters.WordCardsAdapter, com.kursx.smartbook.dictionary.adapters.CursorRecyclerViewAdapter
    /* JADX INFO: renamed from: q */
    public void mo102280j(WordViewHolder holder, Cursor cursor) {
        Intrinsics.m151744j(holder, "holder");
        Intrinsics.m151744j(cursor, "cursor");
        super.mo102280j(holder, cursor);
        TextView textView = holder.getBinding().f108852h;
        String string = cursor.getString(this.wordColumnIndex);
        Intrinsics.m151743i(string, "getString(...)");
        textView.setText(StringExtensionsKt.m108767f(string));
        int i3 = cursor.getInt(this.posColumnIndex);
        holder.getBinding().f108848d.setText((i3 == 0 || i3 == 13) ? "" : StringExtensionsKt.m108767f(StringExtensionsKt.m108767f(Word.INSTANCE.getParts()[i3])));
        TextView pos = holder.getBinding().f108848d;
        Intrinsics.m151743i(pos, "pos");
        pos.setVisibility(i3 != 0 && i3 != 13 ? 0 : 8);
        TextView textView2 = holder.getBinding().f108846b;
        String string2 = cursor.getString(this.langColumnIndex);
        Intrinsics.m151743i(string2, "getString(...)");
        textView2.setText(StringExtensionsKt.m108767f(string2));
        TextView textView3 = holder.getBinding().f108851g;
        String string3 = cursor.getString(this.translationColumnIndex);
        Intrinsics.m151743i(string3, "getString(...)");
        textView3.setText(StringsKt.m157963J(string3, StringUtils.COMMA, "\n", false, 4, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: t */
    public final Object m102291t(Continuation continuation) {
        InternalDictionaryAdapter$invalidate$1 internalDictionaryAdapter$invalidate$1;
        InternalDictionaryAdapter internalDictionaryAdapter;
        Object value;
        Object obj;
        if (continuation instanceof InternalDictionaryAdapter$invalidate$1) {
            internalDictionaryAdapter$invalidate$1 = (InternalDictionaryAdapter$invalidate$1) continuation;
            int i3 = internalDictionaryAdapter$invalidate$1.f108768o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                internalDictionaryAdapter$invalidate$1.f108768o = i3 - Integer.MIN_VALUE;
            } else {
                internalDictionaryAdapter$invalidate$1 = new InternalDictionaryAdapter$invalidate$1(this, continuation);
            }
        } else {
            internalDictionaryAdapter$invalidate$1 = new InternalDictionaryAdapter$invalidate$1(this, continuation);
        }
        Object objM158288g = internalDictionaryAdapter$invalidate$1.f108766m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = internalDictionaryAdapter$invalidate$1.f108768o;
        if (i4 != 0) {
            if (i4 == 1) {
                internalDictionaryAdapter = (InternalDictionaryAdapter) internalDictionaryAdapter$invalidate$1.f108765l;
                ResultKt.m150695b(objM158288g);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = internalDictionaryAdapter$invalidate$1.f108765l;
                ResultKt.m150695b(objM158288g);
            }
            value = obj;
            Result.m150688e(value);
            return Unit.f175455a;
        }
        ResultKt.m150695b(objM158288g);
        CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
        InternalDictionaryAdapter$invalidate$2 internalDictionaryAdapter$invalidate$2 = new InternalDictionaryAdapter$invalidate$2(this, null);
        internalDictionaryAdapter$invalidate$1.f108765l = this;
        internalDictionaryAdapter$invalidate$1.f108768o = 1;
        objM158288g = BuildersKt.m158288g(coroutineDispatcherM158454b, internalDictionaryAdapter$invalidate$2, internalDictionaryAdapter$invalidate$1);
        if (objM158288g == objF) {
            return objF;
        }
        internalDictionaryAdapter = this;
        value = ((Result) objM158288g).getValue();
        if (Result.m150691i(value)) {
            Cursor cursor = (Cursor) value;
            if (cursor == null) {
                return Unit.f175455a;
            }
            internalDictionaryAdapter.m102288l(cursor);
            MainCoroutineDispatcher mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
            InternalDictionaryAdapter$invalidate$3$1 internalDictionaryAdapter$invalidate$3$1 = new InternalDictionaryAdapter$invalidate$3$1(internalDictionaryAdapter, cursor, null);
            internalDictionaryAdapter$invalidate$1.f108765l = value;
            internalDictionaryAdapter$invalidate$1.f108768o = 2;
            if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, internalDictionaryAdapter$invalidate$3$1, internalDictionaryAdapter$invalidate$1) == objF) {
                return objF;
            }
            obj = value;
            value = obj;
        }
        Result.m150688e(value);
        return Unit.f175455a;
    }
}
