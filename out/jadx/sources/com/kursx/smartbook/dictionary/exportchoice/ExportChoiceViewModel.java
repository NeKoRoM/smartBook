package com.kursx.smartbook.dictionary.exportchoice;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelKt;
import com.json.C13832nb;
import com.kursx.smartbook.dictionary.exportchoice.adapters.ExportChoiceItem;
import com.kursx.smartbook.dictionary.exportchoice.adapters.ExportChoiceWordItem;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.dao.p212sb.SBWordsDao;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.kursx.smartbook.p211db.model.EnWord;
import com.kursx.smartbook.shared.dto.DictionaryOrderAndFiltersDto;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.assisted.AssistedFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u00018B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0017¢\u0006\u0004\b \u0010!J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\r¢\u0006\u0004\b#\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R \u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R#\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r008\u0006¢\u0006\f\n\u0004\b\u001e\u00101\u001a\u0004\b2\u00103R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u001c0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010.R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u001c008\u0006¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b6\u00103¨\u00069"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/exportchoice/ExportChoiceViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "sortAndFilters", "Lcom/kursx/smartbook/db/DatabaseHelper;", "databaseHelper", "Lcom/kursx/smartbook/db/dao/WordsDao;", "sbWordsDao", "<init>", "(Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/db/dao/WordsDao;)V", "Lkotlinx/coroutines/Job;", TtmlNode.TAG_P, "()Lkotlinx/coroutines/Job;", "", "Lcom/kursx/smartbook/dictionary/exportchoice/adapters/ExportChoiceItem;", C13832nb.f102296q, "()Ljava/util/List;", "Lcom/kursx/smartbook/dictionary/exportchoice/adapters/ExportChoiceWordItem;", "list", "o", "(Ljava/util/List;)Ljava/util/List;", "", "id", "", "i", "(I)V", "", "groupId", "", "isSelected", "h", "(JZ)V", CampaignEx.JSON_KEY_AD_Q, "()V", "Lcom/kursx/smartbook/db/model/EnWord;", CampaignEx.JSON_KEY_AD_K, "c", "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/db/dao/WordsDao;", "Landroid/database/sqlite/SQLiteDatabase;", "f", "Landroid/database/sqlite/SQLiteDatabase;", "database", "Lkotlinx/coroutines/flow/MutableStateFlow;", "g", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_state", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "l", "()Lkotlinx/coroutines/flow/StateFlow;", "state", "_selectButton", "j", "selectButton", "Factory", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ExportChoiceViewModel extends ViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DictionaryOrderAndFiltersDto sortAndFilters;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final WordsDao sbWordsDao;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final SQLiteDatabase database;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableStateFlow _state;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final StateFlow state;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MutableStateFlow _selectButton;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final StateFlow selectButton;

    /* JADX INFO: loaded from: classes7.dex */
    @AssistedFactory
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/exportchoice/ExportChoiceViewModel$Factory;", "", "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "sortAndFilters", "Lcom/kursx/smartbook/dictionary/exportchoice/ExportChoiceViewModel;", "a", "(Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;)Lcom/kursx/smartbook/dictionary/exportchoice/ExportChoiceViewModel;", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface Factory {
        /* JADX INFO: renamed from: a */
        ExportChoiceViewModel mo99721a(DictionaryOrderAndFiltersDto sortAndFilters);
    }

    public ExportChoiceViewModel(DictionaryOrderAndFiltersDto sortAndFilters, DatabaseHelper databaseHelper, WordsDao sbWordsDao) {
        Intrinsics.m151744j(sortAndFilters, "sortAndFilters");
        Intrinsics.m151744j(databaseHelper, "databaseHelper");
        Intrinsics.m151744j(sbWordsDao, "sbWordsDao");
        this.sortAndFilters = sortAndFilters;
        this.sbWordsDao = sbWordsDao;
        this.database = databaseHelper.getWritableDatabase();
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(m102367n());
        this._state = mutableStateFlowM159308a;
        this.state = FlowKt.m159099c(mutableStateFlowM159308a);
        MutableStateFlow mutableStateFlowM159308a2 = StateFlowKt.m159308a(Boolean.TRUE);
        this._selectButton = mutableStateFlowM159308a2;
        this.selectButton = FlowKt.m159099c(mutableStateFlowM159308a2);
    }

    /* JADX INFO: renamed from: n */
    private final List m102367n() {
        Object objM150685b;
        try {
            Result.Companion companion = Result.INSTANCE;
            WordsDao wordsDao = this.sbWordsDao;
            Intrinsics.m151742h(wordsDao, "null cannot be cast to non-null type com.kursx.smartbook.db.dao.sb.SBWordsDao");
            objM150685b = Result.m150685b(((SBWordsDao) wordsDao).mo101484k(this.database, this.sortAndFilters));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        if (Result.m150690g(objM150685b)) {
            objM150685b = null;
        }
        Cursor cursor = (Cursor) objM150685b;
        if (cursor == null) {
            return CollectionsKt.m151042n();
        }
        ArrayList arrayList = new ArrayList();
        if (cursor.moveToFirst()) {
            int columnIndex = cursor.getColumnIndex(BaseEntity.f107935ID);
            int count = cursor.getCount();
            for (int i3 = 0; i3 < count; i3++) {
                cursor.moveToPosition(i3);
                WordsDao wordsDao2 = this.sbWordsDao;
                Intrinsics.m151742h(wordsDao2, "null cannot be cast to non-null type com.kursx.smartbook.db.dao.sb.SBWordsDao");
                EnWord enWordMo101459d = ((SBWordsDao) wordsDao2).mo101459d(cursor.getInt(columnIndex));
                Intrinsics.m151741g(enWordMo101459d);
                arrayList.add(new ExportChoiceWordItem(enWordMo101459d, true));
            }
        }
        cursor.close();
        return m102368o(arrayList);
    }

    /* JADX INFO: renamed from: o */
    private final List m102368o(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            String str = (String) StringsKt.m157995O0(((ExportChoiceWordItem) obj).getWord().getAdded(), new String[]{" "}, false, 0, 6, null).get(0);
            Object arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        AtomicLong atomicLong = new AtomicLong(0L);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            arrayList2.add(new ExportChoiceItem(atomicLong.incrementAndGet(), (List) entry.getValue(), str2));
        }
        return CollectionsKt.m151137o1(arrayList2);
    }

    /* JADX INFO: renamed from: p */
    private final Job m102369p() {
        return BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new ExportChoiceViewModel$refreshSelectButton$1(this, null), 3, null);
    }

    /* JADX INFO: renamed from: h */
    public final void m102370h(long groupId, boolean isSelected) {
        Object value;
        ArrayList arrayList;
        MutableStateFlow mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            List<ExportChoiceItem> list = (List) value;
            arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (ExportChoiceItem exportChoiceItemM102388b : list) {
                if (exportChoiceItemM102388b.getId() == groupId) {
                    List items = exportChoiceItemM102388b.getItems();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(items, 10));
                    Iterator it = items.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(ExportChoiceWordItem.m102399b((ExportChoiceWordItem) it.next(), null, isSelected, 1, null));
                    }
                    exportChoiceItemM102388b = ExportChoiceItem.m102388b(exportChoiceItemM102388b, 0L, arrayList2, null, 5, null);
                }
                arrayList.add(exportChoiceItemM102388b);
            }
        } while (!mutableStateFlow.compareAndSet(value, arrayList));
        m102369p();
    }

    /* JADX INFO: renamed from: i */
    public final void m102371i(int id) {
        Object value;
        ArrayList arrayList;
        MutableStateFlow mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            List<ExportChoiceItem> list = (List) value;
            arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (ExportChoiceItem exportChoiceItem : list) {
                List<ExportChoiceWordItem> items = exportChoiceItem.getItems();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(items, 10));
                for (ExportChoiceWordItem exportChoiceWordItemM102399b : items) {
                    if (exportChoiceWordItemM102399b.getWord().getId() == id) {
                        exportChoiceWordItemM102399b = ExportChoiceWordItem.m102399b(exportChoiceWordItemM102399b, null, !exportChoiceWordItemM102399b.getIsSelected(), 1, null);
                    }
                    arrayList2.add(exportChoiceWordItemM102399b);
                }
                arrayList.add(ExportChoiceItem.m102388b(exportChoiceItem, 0L, arrayList2, null, 5, null));
            }
        } while (!mutableStateFlow.compareAndSet(value, arrayList));
        m102369p();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final StateFlow getSelectButton() {
        return this.selectButton;
    }

    /* JADX INFO: renamed from: k */
    public final List m102373k() {
        Iterable iterable = (Iterable) this._state.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((ExportChoiceItem) it.next()).getItems());
        }
        List listA = CollectionsKt.m151054A(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listA) {
            if (((ExportChoiceWordItem) obj).getIsSelected()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((ExportChoiceWordItem) it2.next()).getWord());
        }
        return arrayList3;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final StateFlow getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: q */
    public final void m102375q() {
        Object value;
        ArrayList arrayList;
        MutableStateFlow mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            List<ExportChoiceItem> list = (List) value;
            arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (ExportChoiceItem exportChoiceItem : list) {
                List items = exportChoiceItem.getItems();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(items, 10));
                Iterator it = items.iterator();
                while (it.hasNext()) {
                    arrayList2.add(ExportChoiceWordItem.m102399b((ExportChoiceWordItem) it.next(), null, !((Boolean) this._selectButton.getValue()).booleanValue(), 1, null));
                }
                arrayList.add(ExportChoiceItem.m102388b(exportChoiceItem, 0L, arrayList2, null, 5, null));
            }
        } while (!mutableStateFlow.compareAndSet(value, arrayList));
        m102369p();
    }
}
