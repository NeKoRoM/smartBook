package com.google.firebase.database.ktx;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.database.core.Repo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"com/google/firebase/database/ktx/DatabaseKt$snapshots$1$listener$1", "Lcom/google/firebase/database/ValueEventListener;", "Lcom/google/firebase/database/DataSnapshot;", "snapshot", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/google/firebase/database/DataSnapshot;)V", "Lcom/google/firebase/database/DatabaseError;", "error", "a", "(Lcom/google/firebase/database/DatabaseError;)V", "com.google.firebase-firebase-database"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DatabaseKt$snapshots$1$listener$1 implements ValueEventListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Query f90769a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ProducerScope f90770b;

    DatabaseKt$snapshots$1$listener$1(Query query, ProducerScope producerScope) {
        this.f90769a = query;
        this.f90770b = producerScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m84748d(ProducerScope $this$callbackFlow, DataSnapshot snapshot) {
        Intrinsics.m151744j($this$callbackFlow, "$$this$callbackFlow");
        Intrinsics.m151744j(snapshot, "$snapshot");
        ChannelsKt.m158944w($this$callbackFlow, snapshot);
    }

    @Override // com.google.firebase.database.ValueEventListener
    /* JADX INFO: renamed from: a */
    public void mo83700a(DatabaseError error) {
        Intrinsics.m151744j(error, "error");
        CoroutineScopeKt.m158409c(this.f90770b, "Error getting Query snapshot", error.m83689g());
    }

    @Override // com.google.firebase.database.ValueEventListener
    /* JADX INFO: renamed from: b */
    public void mo83701b(final DataSnapshot snapshot) {
        Intrinsics.m151744j(snapshot, "snapshot");
        Repo repoM83737g = this.f90769a.m83737g();
        final ProducerScope producerScope = this.f90770b;
        repoM83737g.m84257j0(new Runnable() { // from class: com.google.firebase.database.ktx.e
            @Override // java.lang.Runnable
            public final void run() {
                DatabaseKt$snapshots$1$listener$1.m84748d(producerScope, snapshot);
            }
        });
    }
}
