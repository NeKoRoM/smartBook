package com.kursx.smartbook.p211db.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.json.C13832nb;
import com.kursx.smartbook.shared.dto.DictionaryOrderAndFiltersDto;
import com.kursx.smartbook.shared.dto.WordCard;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\tH¦@¢\u0006\u0004\b\u0016\u0010\u0017J*\u0010\u001c\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\fH¦@¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\fH¦@¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020!H&¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b%\u0010&J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH¦@¢\u0006\u0004\b'\u0010(J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00190\u000bH¦@¢\u0006\u0004\b)\u0010(J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH¦@¢\u0006\u0004\b*\u0010(J\u0010\u0010+\u001a\u00020\fH¦@¢\u0006\u0004\b+\u0010(¨\u0006,"}, m150671d2 = {"Lcom/kursx/smartbook/db/dao/WordsDao;", "", "Landroid/database/sqlite/SQLiteDatabase;", "database", "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "sortAndFilters", "Landroid/database/Cursor;", CampaignEx.JSON_KEY_AD_K, "(Landroid/database/sqlite/SQLiteDatabase;Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;)Landroid/database/Cursor;", "Lcom/kursx/smartbook/shared/dto/WordCard;", "wordCard", "", "", "tags", "Lkotlin/Result;", "", "c", "(Lcom/kursx/smartbook/shared/dto/WordCard;Ljava/util/List;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/shared/dto/WordCard;)Z", "data", "", "e", "(Lcom/kursx/smartbook/shared/dto/WordCard;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "language", "", "posIndex", "text", "i", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "word", "g", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/db/dao/WordSelector;", "wordSelector", "h", "(Lcom/kursx/smartbook/db/dao/WordSelector;)V", "o", "()Ljava/lang/String;", "m", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", C13832nb.f102296q, "j", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface WordsDao {
    /* JADX INFO: renamed from: b */
    boolean mo101477b(WordCard wordCard);

    /* JADX INFO: renamed from: c */
    Object mo101478c(WordCard wordCard, List tags);

    /* JADX INFO: renamed from: e */
    Object mo101479e(WordCard wordCard, Continuation continuation);

    /* JADX INFO: renamed from: g */
    Object mo101480g(String str, String str2, Continuation continuation);

    /* JADX INFO: renamed from: h */
    void mo101481h(WordSelector wordSelector);

    /* JADX INFO: renamed from: i */
    Object mo101482i(String str, int i3, String str2, Continuation continuation);

    /* JADX INFO: renamed from: j */
    Object mo101483j(Continuation continuation);

    /* JADX INFO: renamed from: k */
    Cursor mo101484k(SQLiteDatabase database, DictionaryOrderAndFiltersDto sortAndFilters);

    /* JADX INFO: renamed from: l */
    Object mo101485l(Continuation continuation);

    /* JADX INFO: renamed from: m */
    Object mo101486m(Continuation continuation);

    /* JADX INFO: renamed from: n */
    Object mo101487n(Continuation continuation);

    /* JADX INFO: renamed from: o */
    String mo101488o();
}
