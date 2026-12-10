package com.google.firebase.storage;

import android.net.Uri;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.storage.internal.ExponentialBackoffSender;
import com.google.firebase.storage.internal.Sleeper;
import com.google.firebase.storage.internal.SleeperImpl;
import com.google.firebase.storage.internal.Util;
import com.google.firebase.storage.network.ResumableUploadCancelRequest;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes13.dex */
public class UploadTask extends StorageTask<TaskSnapshot> {

    /* JADX INFO: renamed from: v */
    private static final Random f92498v = new Random();

    /* JADX INFO: renamed from: w */
    static Sleeper f92499w = new SleeperImpl();

    /* JADX INFO: renamed from: x */
    static Clock f92500x = DefaultClock.getInstance();

    /* JADX INFO: renamed from: l */
    private final StorageReference f92501l;

    /* JADX INFO: renamed from: m */
    private final AtomicLong f92502m;

    /* JADX INFO: renamed from: n */
    private final InternalAuthProvider f92503n;

    /* JADX INFO: renamed from: o */
    private final InteropAppCheckTokenProvider f92504o;

    /* JADX INFO: renamed from: p */
    private ExponentialBackoffSender f92505p;

    /* JADX INFO: renamed from: q */
    private volatile StorageMetadata f92506q;

    /* JADX INFO: renamed from: r */
    private volatile Uri f92507r;

    /* JADX INFO: renamed from: s */
    private volatile Exception f92508s;

    /* JADX INFO: renamed from: t */
    private volatile Exception f92509t;

    /* JADX INFO: renamed from: u */
    private volatile int f92510u;

    /* JADX INFO: loaded from: classes3.dex */
    public class TaskSnapshot extends StorageTask<TaskSnapshot>.SnapshotBase {

        /* JADX INFO: renamed from: c */
        private final long f92513c;

        /* JADX INFO: renamed from: d */
        private final Uri f92514d;

        /* JADX INFO: renamed from: e */
        private final StorageMetadata f92515e;

        TaskSnapshot(Exception exc, long j3, Uri uri, StorageMetadata storageMetadata) {
            super(exc);
            this.f92513c = j3;
            this.f92514d = uri;
            this.f92515e = storageMetadata;
        }
    }

    @Override // com.google.firebase.storage.StorageTask
    /* JADX INFO: renamed from: E */
    protected void mo86848E() {
        this.f92505p.m87002a();
        final ResumableUploadCancelRequest resumableUploadCancelRequest = this.f92507r != null ? new ResumableUploadCancelRequest(this.f92501l.m86916g(), this.f92501l.m86914d(), this.f92507r) : null;
        if (resumableUploadCancelRequest != null) {
            StorageTaskScheduler.m86963a().m86967e(new Runnable() { // from class: com.google.firebase.storage.UploadTask.1
                @Override // java.lang.Runnable
                public void run() {
                    resumableUploadCancelRequest.m87030B(Util.m87016b(UploadTask.this.f92503n), Util.m87015a(UploadTask.this.f92504o), UploadTask.this.f92501l.m86914d().m82279k());
                }
            });
        }
        this.f92508s = StorageException.m86868c(Status.RESULT_CANCELED);
        super.mo86848E();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.storage.StorageTask
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public TaskSnapshot mo86849O() {
        return new TaskSnapshot(StorageException.m86870e(this.f92508s != null ? this.f92508s : this.f92509t, this.f92510u), this.f92502m.get(), this.f92507r, this.f92506q);
    }

    @Override // com.google.firebase.storage.StorageTask
    /* JADX INFO: renamed from: z */
    StorageReference mo86851z() {
        return this.f92501l;
    }
}
