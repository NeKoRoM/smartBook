package com.yandex.div.storage.database;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"", "Lcom/yandex/div/storage/database/StorageStatement;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)V"}, m150672k = 3, m150673mv = {1, 5, 1})
final class SingleTransactionDataSavePerformer$saveDivData$1 extends Lambda implements Function1<List<StorageStatement>, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ String f136567g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ List f136568h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ SingleTransactionDataSavePerformer f136569i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ List f136570j;

    /* JADX INFO: renamed from: b */
    public final void m124379b(List executeStatements) {
        Intrinsics.m151744j(executeStatements, "$this$executeStatements");
        StorageStatements storageStatements = StorageStatements.f136576a;
        executeStatements.add(storageStatements.m124401n(this.f136567g, this.f136568h));
        executeStatements.add(this.f136569i.m124375c(this.f136567g, this.f136570j));
        executeStatements.add(storageStatements.m124400m(this.f136568h));
        executeStatements.add(storageStatements.m124393d());
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m124379b((List) obj);
        return Unit.f175455a;
    }
}
