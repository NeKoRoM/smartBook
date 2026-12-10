package com.yandex.div.storage.database;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.storage.DivDataRepository;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001d\u0010\r\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0002\b\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00132\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m150671d2 = {"Lcom/yandex/div/storage/database/SingleTransactionDataSavePerformer;", "", "Lcom/yandex/div/storage/database/StorageStatementExecutor;", "storageStatementsExecutor", "<init>", "(Lcom/yandex/div/storage/database/StorageStatementExecutor;)V", "Lcom/yandex/div/storage/DivDataRepository$ActionOnError;", "actionOnError", "Lkotlin/Function1;", "", "Lcom/yandex/div/storage/database/StorageStatement;", "", "Lkotlin/ExtensionFunctionType;", "statementsBuilder", "Lcom/yandex/div/storage/database/ExecutionResult;", "e", "(Lcom/yandex/div/storage/DivDataRepository$ActionOnError;Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/storage/database/ExecutionResult;", "", "groupId", "", "Lcom/yandex/div/storage/RawDataAndMetadata;", "cards", "c", "(Ljava/lang/String;Ljava/util/List;)Lcom/yandex/div/storage/database/StorageStatement;", "Lcom/yandex/div/storage/rawjson/RawJson;", "rawJsons", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/List;)Lcom/yandex/div/storage/database/StorageStatement;", "f", "(Ljava/util/List;Lcom/yandex/div/storage/DivDataRepository$ActionOnError;)Lcom/yandex/div/storage/database/ExecutionResult;", "a", "Lcom/yandex/div/storage/database/StorageStatementExecutor;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class SingleTransactionDataSavePerformer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final StorageStatementExecutor storageStatementsExecutor;

    public SingleTransactionDataSavePerformer(StorageStatementExecutor storageStatementsExecutor) {
        Intrinsics.m151744j(storageStatementsExecutor, "storageStatementsExecutor");
        this.storageStatementsExecutor = storageStatementsExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final StorageStatement m124375c(String groupId, List cards) {
        return StorageStatements.m124390j(StorageStatements.f136576a, groupId, cards, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final StorageStatement m124376d(List rawJsons) {
        return StorageStatements.m124391l(StorageStatements.f136576a, rawJsons, null, 2, null);
    }

    /* JADX INFO: renamed from: e */
    private final ExecutionResult m124377e(DivDataRepository.ActionOnError actionOnError, Function1 statementsBuilder) {
        ArrayList arrayList = new ArrayList();
        statementsBuilder.invoke(arrayList);
        StorageStatementExecutor storageStatementExecutor = this.storageStatementsExecutor;
        StorageStatement[] storageStatementArr = (StorageStatement[]) arrayList.toArray(new StorageStatement[0]);
        return storageStatementExecutor.m124386a(actionOnError, (StorageStatement[]) Arrays.copyOf(storageStatementArr, storageStatementArr.length));
    }

    /* JADX INFO: renamed from: f */
    public final ExecutionResult m124378f(final List rawJsons, DivDataRepository.ActionOnError actionOnError) {
        Intrinsics.m151744j(rawJsons, "rawJsons");
        Intrinsics.m151744j(actionOnError, "actionOnError");
        return m124377e(actionOnError, new Function1<List<StorageStatement>, Unit>() { // from class: com.yandex.div.storage.database.SingleTransactionDataSavePerformer$saveRawJsons$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m124380b(List executeStatements) {
                Intrinsics.m151744j(executeStatements, "$this$executeStatements");
                executeStatements.add(this.f136571g.m124376d(rawJsons));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m124380b((List) obj);
                return Unit.f175455a;
            }
        });
    }
}
