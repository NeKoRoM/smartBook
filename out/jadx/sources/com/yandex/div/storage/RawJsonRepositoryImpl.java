package com.yandex.div.storage;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.storage.database.StorageException;
import com.yandex.div.storage.rawjson.RawJson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0010\u0010\t\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\r\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0011*\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\n2\u0010\u0010\t\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0011H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010!\u001a\u00020 2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cH\u0017¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010#R$\u0010&\u001a\u0012\u0012\b\u0012\u00060\u0007j\u0002`\b\u0012\u0004\u0012\u00020\u001d0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010%R \u0010(\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010'¨\u0006)"}, m150671d2 = {"Lcom/yandex/div/storage/RawJsonRepositoryImpl;", "Lcom/yandex/div/storage/RawJsonRepository;", "Lcom/yandex/div/storage/DivStorage;", "divStorage", "<init>", "(Lcom/yandex/div/storage/DivStorage;)V", "", "", "Lcom/yandex/div/storage/JsonId;", "ids", "Lcom/yandex/div/storage/RawJsonRepositoryResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/Set;)Lcom/yandex/div/storage/RawJsonRepositoryResult;", "deletedRecords", "", "e", "(Ljava/util/Set;)V", "", "Lcom/yandex/div/storage/database/StorageException;", "Lcom/yandex/div/storage/RawJsonRepositoryException;", "f", "(Ljava/util/List;)Ljava/util/List;", "Lcom/yandex/div/storage/RawJsonRepository$Payload;", "payload", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/storage/RawJsonRepository$Payload;)Lcom/yandex/div/storage/RawJsonRepositoryResult;", "a", "(Ljava/util/List;)Lcom/yandex/div/storage/RawJsonRepositoryResult;", "Lkotlin/Function1;", "Lcom/yandex/div/storage/rawjson/RawJson;", "", "predicate", "Lcom/yandex/div/storage/RawJsonRepositoryRemoveResult;", "c", "(Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/storage/RawJsonRepositoryRemoveResult;", "Lcom/yandex/div/storage/DivStorage;", "", "Ljava/util/Map;", "inMemoryData", "Ljava/util/Set;", "jsonIdsWithErrors", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class RawJsonRepositoryImpl implements RawJsonRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivStorage divStorage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map inMemoryData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Set jsonIdsWithErrors;

    public RawJsonRepositoryImpl(DivStorage divStorage) {
        Intrinsics.m151744j(divStorage, "divStorage");
        this.divStorage = divStorage;
        this.inMemoryData = new LinkedHashMap();
        this.jsonIdsWithErrors = SetsKt.m151242e();
    }

    /* JADX INFO: renamed from: d */
    private final RawJsonRepositoryResult m124330d(Set ids) {
        ArrayList arrayList = new ArrayList();
        DivStorage.LoadDataResult loadDataResultMo124258a = this.divStorage.mo124258a(ids);
        List listM124263a = loadDataResultMo124258a.m124263a();
        arrayList.addAll(m124332f(loadDataResultMo124258a.m124264b()));
        return new RawJsonRepositoryResult(listM124263a, arrayList);
    }

    /* JADX INFO: renamed from: e */
    private final void m124331e(Set deletedRecords) {
        Iterator it = deletedRecords.iterator();
        while (it.hasNext()) {
            this.inMemoryData.remove((String) it.next());
        }
    }

    /* JADX INFO: renamed from: f */
    private final List m124332f(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new RawJsonRepositoryException((StorageException) it.next()));
        }
        return arrayList;
    }

    @Override // com.yandex.div.storage.RawJsonRepository
    /* JADX INFO: renamed from: a */
    public RawJsonRepositoryResult mo124325a(List ids) {
        Intrinsics.m151744j(ids, "ids");
        KAssert kAssert = KAssert.f135472a;
        if (Assert.m123228q()) {
            Assert.m123216e();
        }
        if (ids.isEmpty()) {
            return RawJsonRepositoryResult.INSTANCE.m124339a();
        }
        List<String> list = ids;
        Set setS1 = CollectionsKt.m151145s1(list);
        ArrayList arrayList = new ArrayList(ids.size());
        for (String str : list) {
            RawJson rawJson = (RawJson) this.inMemoryData.get(str);
            if (rawJson != null) {
                arrayList.add(rawJson);
                setS1.remove(str);
            }
        }
        if (setS1.isEmpty()) {
            return new RawJsonRepositoryResult(arrayList, CollectionsKt.m151042n());
        }
        RawJsonRepositoryResult rawJsonRepositoryResultM124330d = m124330d(setS1);
        for (RawJson rawJson2 : rawJsonRepositoryResultM124330d.getResultData()) {
            this.inMemoryData.put(rawJson2.getId(), rawJson2);
        }
        return rawJsonRepositoryResultM124330d.m124335b(arrayList);
    }

    @Override // com.yandex.div.storage.RawJsonRepository
    /* JADX INFO: renamed from: b */
    public RawJsonRepositoryResult mo124326b(RawJsonRepository.Payload payload) {
        Intrinsics.m151744j(payload, "payload");
        KAssert kAssert = KAssert.f135472a;
        if (Assert.m123228q()) {
            Assert.m123216e();
        }
        List<RawJson> jsons = payload.getJsons();
        for (RawJson rawJson : jsons) {
            this.inMemoryData.put(rawJson.getId(), rawJson);
        }
        List errors = this.divStorage.mo124262e(jsons, payload.getActionOnError()).getErrors();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(m124332f(errors));
        return new RawJsonRepositoryResult(jsons, arrayList);
    }

    @Override // com.yandex.div.storage.RawJsonRepository
    /* JADX INFO: renamed from: c */
    public RawJsonRepositoryRemoveResult mo124327c(Function1 predicate) {
        Intrinsics.m151744j(predicate, "predicate");
        KAssert kAssert = KAssert.f135472a;
        if (Assert.m123228q()) {
            Assert.m123216e();
        }
        DivStorage.RemoveResult removeResultMo124261d = this.divStorage.mo124261d(predicate);
        Set ids = removeResultMo124261d.getIds();
        List listM124332f = m124332f(removeResultMo124261d.getErrors());
        m124331e(ids);
        return new RawJsonRepositoryRemoveResult(ids, listM124332f);
    }
}
