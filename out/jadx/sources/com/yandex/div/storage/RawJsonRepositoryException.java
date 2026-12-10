package com.yandex.div.storage;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.storage.database.StorageException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div/storage/RawJsonRepositoryException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/yandex/div/storage/database/StorageException;", "storageException", "<init>", "(Lcom/yandex/div/storage/database/StorageException;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getJsonId", "()Ljava/lang/String;", "jsonId", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class RawJsonRepositoryException extends Exception {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String jsonId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RawJsonRepositoryException(StorageException storageException) {
        super(storageException.getMessage(), storageException);
        Intrinsics.m151744j(storageException, "storageException");
        this.jsonId = storageException.getCardId();
    }
}
