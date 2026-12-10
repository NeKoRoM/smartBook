package com.yandex.div.storage.database;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div/storage/database/ExecutionResult;", "", "", "Lcom/yandex/div/storage/database/StorageException;", "errors", "<init>", "(Ljava/util/List;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "isSuccessful", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class ExecutionResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List errors;

    public ExecutionResult(List errors) {
        Intrinsics.m151744j(errors, "errors");
        this.errors = errors;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public List getErrors() {
        return this.errors;
    }

    /* JADX INFO: renamed from: b */
    public boolean m124371b() {
        return getErrors().isEmpty();
    }
}
