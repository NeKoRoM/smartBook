package com.yandex.div.storage;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lcom/yandex/div/storage/InternalStorageComponent;", "Lcom/yandex/div/storage/DivStorageComponent;", "Lcom/yandex/div/storage/DivDataRepository;", "repository", "Lcom/yandex/div/storage/RawJsonRepository;", "rawJsonRepository", "Lcom/yandex/div/storage/DivStorage;", C14170v8.a.f103995j, "<init>", "(Lcom/yandex/div/storage/DivDataRepository;Lcom/yandex/div/storage/RawJsonRepository;Lcom/yandex/div/storage/DivStorage;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/storage/DivDataRepository;", "getRepository", "()Lcom/yandex/div/storage/DivDataRepository;", "c", "Lcom/yandex/div/storage/RawJsonRepository;", "a", "()Lcom/yandex/div/storage/RawJsonRepository;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/storage/DivStorage;", "getStorage", "()Lcom/yandex/div/storage/DivStorage;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class InternalStorageComponent implements DivStorageComponent {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivDataRepository repository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final RawJsonRepository rawJsonRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivStorage storage;

    public InternalStorageComponent(DivDataRepository repository, RawJsonRepository rawJsonRepository, DivStorage storage) {
        Intrinsics.m151744j(repository, "repository");
        Intrinsics.m151744j(rawJsonRepository, "rawJsonRepository");
        Intrinsics.m151744j(storage, "storage");
        this.repository = repository;
        this.rawJsonRepository = rawJsonRepository;
        this.storage = storage;
    }

    @Override // com.yandex.div.storage.DivStorageComponent
    /* JADX INFO: renamed from: a, reason: from getter */
    public RawJsonRepository getRawJsonRepository() {
        return this.rawJsonRepository;
    }
}
