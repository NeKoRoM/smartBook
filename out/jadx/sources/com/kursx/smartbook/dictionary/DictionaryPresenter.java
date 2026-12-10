package com.kursx.smartbook.dictionary;

import com.json.C12918ad;
import com.json.C13832nb;
import com.kursx.smartbook.dictionary.DictionaryMvpView;
import com.kursx.smartbook.dictionary.settings.DictionarySettingsManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.table.RecommendationEntity;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.dto.DictionaryOrderAndFiltersDto;
import com.kursx.smartbook.shared.mvp.BasePresenter;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.scopes.ActivityScoped;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes4.dex */
@ActivityScoped
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B1\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00152\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0015H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010'R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010/R0\u00106\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020 01j\b\u0012\u0004\u0012\u00020 `2008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u00103\u001a\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006;"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/DictionaryPresenter;", "Lcom/kursx/smartbook/dictionary/DictionaryMvpView;", "V", "Lcom/kursx/smartbook/shared/mvp/BasePresenter;", "Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;", "Lcom/kursx/smartbook/db/dao/WordsDao;", "wordsDao", "Lcom/kursx/smartbook/shared/TTS;", "tts", "Lcom/kursx/smartbook/db/DatabaseHelper;", "dbHelper", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "Lcom/kursx/smartbook/dictionary/settings/DictionarySettingsManager;", "dictionarySettings", "<init>", "(Lcom/kursx/smartbook/db/dao/WordsDao;Lcom/kursx/smartbook/shared/TTS;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/dictionary/settings/DictionarySettingsManager;)V", "", "getFilter", "()Ljava/lang/String;", "filter", "", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;)V", "Lkotlin/Result;", "Landroid/database/Cursor;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "word", C12918ad.f95477p, "i", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kursx/smartbook/db/table/RecommendationEntity;", "translationCache", "v", "(Lcom/kursx/smartbook/db/table/RecommendationEntity;)V", "f", "()V", "c", "(Lcom/kursx/smartbook/db/dao/WordsDao;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/db/dao/WordsDao;", "Lcom/kursx/smartbook/shared/TTS;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/db/DatabaseHelper;", "e", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "Lcom/kursx/smartbook/dictionary/settings/DictionarySettingsManager;", "Lkotlinx/coroutines/flow/Flow;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Lkotlinx/coroutines/flow/Flow;", "o", "()Lkotlinx/coroutines/flow/Flow;", "recommendations", "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", C13832nb.f102296q, "()Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "sortAndFiltersDto", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DictionaryPresenter<V extends DictionaryMvpView> extends BasePresenter<V> implements DictionaryMvpPresenter<V> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private WordsDao wordsDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TTS tts;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DatabaseHelper dbHelper;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final RecommendationsRepository recommendationsRepository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final DictionarySettingsManager dictionarySettings;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Flow recommendations;

    public DictionaryPresenter(WordsDao wordsDao, TTS tts, DatabaseHelper dbHelper, RecommendationsRepository recommendationsRepository, DictionarySettingsManager dictionarySettings) {
        Intrinsics.m151744j(wordsDao, "wordsDao");
        Intrinsics.m151744j(tts, "tts");
        Intrinsics.m151744j(dbHelper, "dbHelper");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        Intrinsics.m151744j(dictionarySettings, "dictionarySettings");
        this.wordsDao = wordsDao;
        this.tts = tts;
        this.dbHelper = dbHelper;
        this.recommendationsRepository = recommendationsRepository;
        this.dictionarySettings = dictionarySettings;
        this.recommendations = recommendationsRepository.mo101626j();
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpPresenter
    /* JADX INFO: renamed from: c */
    public void mo102150c(WordsDao wordsDao) {
        Intrinsics.m151744j(wordsDao, "wordsDao");
        this.wordsDao = wordsDao;
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpPresenter
    /* JADX INFO: renamed from: f */
    public void mo102151f() {
        this.dbHelper.clear();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.dictionary.DictionaryMvpPresenter
    /* JADX INFO: renamed from: g */
    public Object mo102152g(Continuation continuation) {
        DictionaryPresenter$getCursor$1 dictionaryPresenter$getCursor$1;
        if (continuation instanceof DictionaryPresenter$getCursor$1) {
            dictionaryPresenter$getCursor$1 = (DictionaryPresenter$getCursor$1) continuation;
            int i3 = dictionaryPresenter$getCursor$1.f108558n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dictionaryPresenter$getCursor$1.f108558n = i3 - Integer.MIN_VALUE;
            } else {
                dictionaryPresenter$getCursor$1 = new DictionaryPresenter$getCursor$1(this, continuation);
            }
        } else {
            dictionaryPresenter$getCursor$1 = new DictionaryPresenter$getCursor$1(this, continuation);
        }
        Object objM158288g = dictionaryPresenter$getCursor$1.f108556l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = dictionaryPresenter$getCursor$1.f108558n;
        if (i4 == 0) {
            ResultKt.m150695b(objM158288g);
            CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
            DictionaryPresenter$getCursor$2 dictionaryPresenter$getCursor$2 = new DictionaryPresenter$getCursor$2(this, null);
            dictionaryPresenter$getCursor$1.f108558n = 1;
            objM158288g = BuildersKt.m158288g(coroutineDispatcherM158454b, dictionaryPresenter$getCursor$2, dictionaryPresenter$getCursor$1);
            if (objM158288g == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM158288g);
        }
        return ((Result) objM158288g).getValue();
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpPresenter
    public String getFilter() {
        return this.dictionarySettings.m102438b();
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpPresenter
    /* JADX INFO: renamed from: i */
    public void mo102153i(String word, String lang) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(lang, "lang");
        TTS.m108533v(this.tts, word, lang, 0, null, null, 28, null);
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpPresenter
    /* JADX INFO: renamed from: n */
    public DictionaryOrderAndFiltersDto mo102154n() {
        return this.dictionarySettings.getSortAndFilters();
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpPresenter
    /* JADX INFO: renamed from: o, reason: from getter */
    public Flow getRecommendations() {
        return this.recommendations;
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpPresenter
    /* JADX INFO: renamed from: q */
    public void mo102156q(String filter) {
        Intrinsics.m151744j(filter, "filter");
        this.dictionarySettings.m102446j(filter);
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpPresenter
    /* JADX INFO: renamed from: v */
    public void mo102157v(RecommendationEntity translationCache) {
        Intrinsics.m151744j(translationCache, "translationCache");
        this.recommendationsRepository.mo101620a(translationCache.getWord(), translationCache.getLanguage());
    }
}
