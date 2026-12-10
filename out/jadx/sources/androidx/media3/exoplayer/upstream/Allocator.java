package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public interface Allocator {

    public interface AllocationNode {
        /* JADX INFO: renamed from: a */
        Allocation mo36131a();

        AllocationNode next();
    }

    /* JADX INFO: renamed from: a */
    void mo36662a(AllocationNode allocationNode);

    Allocation allocate();

    /* JADX INFO: renamed from: b */
    void mo36663b(Allocation allocation);

    int getIndividualAllocationLength();

    void trim();
}
