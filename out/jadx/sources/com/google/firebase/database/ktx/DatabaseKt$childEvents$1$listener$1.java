package com.google.firebase.database.ktx;

import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.Query;
import com.google.firebase.database.core.Repo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"com/google/firebase/database/ktx/DatabaseKt$childEvents$1$listener$1", "Lcom/google/firebase/database/ChildEventListener;", "Lcom/google/firebase/database/DataSnapshot;", "snapshot", "", "previousChildName", "", "c", "(Lcom/google/firebase/database/DataSnapshot;Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "(Lcom/google/firebase/database/DataSnapshot;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/google/firebase/database/DatabaseError;", "error", "a", "(Lcom/google/firebase/database/DatabaseError;)V", "com.google.firebase-firebase-database"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DatabaseKt$childEvents$1$listener$1 implements ChildEventListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Query f90762a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ProducerScope f90763b;

    DatabaseKt$childEvents$1$listener$1(Query query, ProducerScope producerScope) {
        this.f90762a = query;
        this.f90763b = producerScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m84743j(ProducerScope $this$callbackFlow, DataSnapshot snapshot, String str) {
        Intrinsics.m151744j($this$callbackFlow, "$$this$callbackFlow");
        Intrinsics.m151744j(snapshot, "$snapshot");
        ChannelsKt.m158944w($this$callbackFlow, new ChildEvent.Added(snapshot, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m84744k(ProducerScope $this$callbackFlow, DataSnapshot snapshot, String str) {
        Intrinsics.m151744j($this$callbackFlow, "$$this$callbackFlow");
        Intrinsics.m151744j(snapshot, "$snapshot");
        ChannelsKt.m158944w($this$callbackFlow, new ChildEvent.Changed(snapshot, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m84745l(ProducerScope $this$callbackFlow, DataSnapshot snapshot, String str) {
        Intrinsics.m151744j($this$callbackFlow, "$$this$callbackFlow");
        Intrinsics.m151744j(snapshot, "$snapshot");
        ChannelsKt.m158944w($this$callbackFlow, new ChildEvent.Moved(snapshot, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m84746m(ProducerScope $this$callbackFlow, DataSnapshot snapshot) {
        Intrinsics.m151744j($this$callbackFlow, "$$this$callbackFlow");
        Intrinsics.m151744j(snapshot, "$snapshot");
        ChannelsKt.m158944w($this$callbackFlow, new ChildEvent.Removed(snapshot));
    }

    @Override // com.google.firebase.database.ChildEventListener
    /* JADX INFO: renamed from: a */
    public void mo83671a(DatabaseError error) {
        Intrinsics.m151744j(error, "error");
        CoroutineScopeKt.m158409c(this.f90763b, "Error getting Query childEvent", error.m83689g());
    }

    @Override // com.google.firebase.database.ChildEventListener
    /* JADX INFO: renamed from: b */
    public void mo83672b(final DataSnapshot snapshot, final String previousChildName) {
        Intrinsics.m151744j(snapshot, "snapshot");
        Repo repoM83737g = this.f90762a.m83737g();
        final ProducerScope producerScope = this.f90763b;
        repoM83737g.m84257j0(new Runnable() { // from class: com.google.firebase.database.ktx.d
            @Override // java.lang.Runnable
            public final void run() {
                DatabaseKt$childEvents$1$listener$1.m84744k(producerScope, snapshot, previousChildName);
            }
        });
    }

    @Override // com.google.firebase.database.ChildEventListener
    /* JADX INFO: renamed from: c */
    public void mo83673c(final DataSnapshot snapshot, final String previousChildName) {
        Intrinsics.m151744j(snapshot, "snapshot");
        Repo repoM83737g = this.f90762a.m83737g();
        final ProducerScope producerScope = this.f90763b;
        repoM83737g.m84257j0(new Runnable() { // from class: com.google.firebase.database.ktx.a
            @Override // java.lang.Runnable
            public final void run() {
                DatabaseKt$childEvents$1$listener$1.m84743j(producerScope, snapshot, previousChildName);
            }
        });
    }

    @Override // com.google.firebase.database.ChildEventListener
    /* JADX INFO: renamed from: d */
    public void mo83674d(final DataSnapshot snapshot, final String previousChildName) {
        Intrinsics.m151744j(snapshot, "snapshot");
        Repo repoM83737g = this.f90762a.m83737g();
        final ProducerScope producerScope = this.f90763b;
        repoM83737g.m84257j0(new Runnable() { // from class: com.google.firebase.database.ktx.b
            @Override // java.lang.Runnable
            public final void run() {
                DatabaseKt$childEvents$1$listener$1.m84745l(producerScope, snapshot, previousChildName);
            }
        });
    }

    @Override // com.google.firebase.database.ChildEventListener
    /* JADX INFO: renamed from: e */
    public void mo83675e(final DataSnapshot snapshot) {
        Intrinsics.m151744j(snapshot, "snapshot");
        Repo repoM83737g = this.f90762a.m83737g();
        final ProducerScope producerScope = this.f90763b;
        repoM83737g.m84257j0(new Runnable() { // from class: com.google.firebase.database.ktx.c
            @Override // java.lang.Runnable
            public final void run() {
                DatabaseKt$childEvents$1$listener$1.m84746m(producerScope, snapshot);
            }
        });
    }
}
