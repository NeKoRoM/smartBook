package com.google.android.datatransport.runtime.scheduling.persistence;

import androidx.annotation.WorkerThread;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
@WorkerThread
public interface EventStore extends Closeable {
    /* JADX INFO: renamed from: D1 */
    Iterable mo67005D1(TransportContext transportContext);

    /* JADX INFO: renamed from: M */
    int mo67006M();

    /* JADX INFO: renamed from: O0 */
    void mo67007O0(Iterable iterable);

    /* JADX INFO: renamed from: R */
    void mo67008R(TransportContext transportContext, long j3);

    /* JADX INFO: renamed from: Y0 */
    Iterable mo67009Y0();

    /* JADX INFO: renamed from: Y1 */
    PersistedEvent mo67010Y1(TransportContext transportContext, EventInternal eventInternal);

    /* JADX INFO: renamed from: n1 */
    long mo67011n1(TransportContext transportContext);

    /* JADX INFO: renamed from: p1 */
    boolean mo67012p1(TransportContext transportContext);

    /* JADX INFO: renamed from: q1 */
    void mo67013q1(Iterable iterable);
}
