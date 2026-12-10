package com.kursx.smartbook.dictionary;

import com.json.C12918ad;
import com.json.C13832nb;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.table.RecommendationEntity;
import com.kursx.smartbook.shared.dto.DictionaryOrderAndFiltersDto;
import com.kursx.smartbook.shared.mvp.MvpPresenter;
import com.kursx.smartbook.shared.mvp.MvpView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH¦@¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H&¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cR*\u0010\"\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00190\u001ej\b\u0012\u0004\u0012\u00020\u0019`\u001f0\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;", "Lcom/kursx/smartbook/shared/mvp/MvpView;", "V", "Lcom/kursx/smartbook/shared/mvp/MvpPresenter;", "Lcom/kursx/smartbook/db/dao/WordsDao;", "wordsDao", "", "c", "(Lcom/kursx/smartbook/db/dao/WordsDao;)V", "", "getFilter", "()Ljava/lang/String;", "filter", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;)V", "Lkotlin/Result;", "Landroid/database/Cursor;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "()V", "word", C12918ad.f95477p, "i", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kursx/smartbook/db/table/RecommendationEntity;", "translationCache", "v", "(Lcom/kursx/smartbook/db/table/RecommendationEntity;)V", "Lkotlinx/coroutines/flow/Flow;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "o", "()Lkotlinx/coroutines/flow/Flow;", "recommendations", "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", C13832nb.f102296q, "()Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "sortAndFiltersDto", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface DictionaryMvpPresenter<V extends MvpView> extends MvpPresenter<V> {
    /* JADX INFO: renamed from: c */
    void mo102150c(WordsDao wordsDao);

    /* JADX INFO: renamed from: f */
    void mo102151f();

    /* JADX INFO: renamed from: g */
    Object mo102152g(Continuation continuation);

    String getFilter();

    /* JADX INFO: renamed from: i */
    void mo102153i(String word, String lang);

    /* JADX INFO: renamed from: n */
    DictionaryOrderAndFiltersDto mo102154n();

    /* JADX INFO: renamed from: o */
    Flow mo102155o();

    /* JADX INFO: renamed from: q */
    void mo102156q(String filter);

    /* JADX INFO: renamed from: v */
    void mo102157v(RecommendationEntity translationCache);
}
