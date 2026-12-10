package com.google.android.exoplayer2.upstream;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public interface Allocator {

    /* JADX INFO: loaded from: classes9.dex */
    public interface AllocationNode {
        /* JADX INFO: renamed from: a */
        Allocation mo70939a();

        AllocationNode next();
    }

    /* JADX INFO: renamed from: a */
    void mo73205a(Allocation allocation);

    Allocation allocate();

    /* JADX INFO: renamed from: b */
    void mo73206b(AllocationNode allocationNode);

    int getIndividualAllocationLength();

    void trim();
}
