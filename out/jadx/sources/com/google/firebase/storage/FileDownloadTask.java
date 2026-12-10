package com.google.firebase.storage;

import com.google.android.gms.common.api.Status;
import com.google.firebase.storage.internal.ExponentialBackoffSender;

/* JADX INFO: loaded from: classes.dex */
public class FileDownloadTask extends StorageTask<TaskSnapshot> {

    /* JADX INFO: renamed from: l */
    private long f92375l;

    /* JADX INFO: renamed from: m */
    private StorageReference f92376m;

    /* JADX INFO: renamed from: n */
    private ExponentialBackoffSender f92377n;

    /* JADX INFO: renamed from: o */
    private volatile Exception f92378o;

    /* JADX INFO: renamed from: p */
    private long f92379p;

    /* JADX INFO: renamed from: q */
    private int f92380q;

    /* JADX INFO: loaded from: classes9.dex */
    public class TaskSnapshot extends StorageTask<TaskSnapshot>.SnapshotBase {

        /* JADX INFO: renamed from: c */
        private final long f92381c;

        TaskSnapshot(Exception exc, long j3) {
            super(exc);
            this.f92381c = j3;
        }
    }

    @Override // com.google.firebase.storage.StorageTask
    /* JADX INFO: renamed from: E */
    protected void mo86848E() {
        this.f92377n.m87002a();
        this.f92378o = StorageException.m86868c(Status.RESULT_CANCELED);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.storage.StorageTask
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public TaskSnapshot mo86849O() {
        return new TaskSnapshot(StorageException.m86870e(this.f92378o, this.f92380q), this.f92375l + this.f92379p);
    }

    @Override // com.google.firebase.storage.StorageTask
    /* JADX INFO: renamed from: z */
    StorageReference mo86851z() {
        return this.f92376m;
    }
}
