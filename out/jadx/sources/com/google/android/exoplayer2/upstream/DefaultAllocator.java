package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class DefaultAllocator implements Allocator {

    /* JADX INFO: renamed from: a */
    private final boolean f80056a;

    /* JADX INFO: renamed from: b */
    private final int f80057b;

    /* JADX INFO: renamed from: c */
    private final byte[] f80058c;

    /* JADX INFO: renamed from: d */
    private int f80059d;

    /* JADX INFO: renamed from: e */
    private int f80060e;

    /* JADX INFO: renamed from: f */
    private int f80061f;

    /* JADX INFO: renamed from: g */
    private Allocation[] f80062g;

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* JADX INFO: renamed from: a */
    public synchronized void mo73205a(Allocation allocation) {
        Allocation[] allocationArr = this.f80062g;
        int i3 = this.f80061f;
        this.f80061f = i3 + 1;
        allocationArr[i3] = allocation;
        this.f80060e--;
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    public synchronized Allocation allocate() {
        Allocation allocation;
        try {
            this.f80060e++;
            int i3 = this.f80061f;
            if (i3 > 0) {
                Allocation[] allocationArr = this.f80062g;
                int i4 = i3 - 1;
                this.f80061f = i4;
                allocation = (Allocation) Assertions.m73586e(allocationArr[i4]);
                this.f80062g[this.f80061f] = null;
            } else {
                allocation = new Allocation(new byte[this.f80057b], 0);
                int i5 = this.f80060e;
                Allocation[] allocationArr2 = this.f80062g;
                if (i5 > allocationArr2.length) {
                    this.f80062g = (Allocation[]) Arrays.copyOf(allocationArr2, allocationArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return allocation;
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    /* JADX INFO: renamed from: b */
    public synchronized void mo73206b(Allocator.AllocationNode allocationNode) {
        while (allocationNode != null) {
            try {
                Allocation[] allocationArr = this.f80062g;
                int i3 = this.f80061f;
                this.f80061f = i3 + 1;
                allocationArr[i3] = allocationNode.mo70939a();
                this.f80060e--;
                allocationNode = allocationNode.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    /* JADX INFO: renamed from: c */
    public synchronized int m73305c() {
        return this.f80060e * this.f80057b;
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m73306d() {
        if (this.f80056a) {
            m73307e(0);
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m73307e(int i3) {
        boolean z2 = i3 < this.f80059d;
        this.f80059d = i3;
        if (z2) {
            trim();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    public int getIndividualAllocationLength() {
        return this.f80057b;
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    public synchronized void trim() {
        try {
            int i3 = 0;
            int iMax = Math.max(0, Util.m74040l(this.f80059d, this.f80057b) - this.f80060e);
            int i4 = this.f80061f;
            if (iMax >= i4) {
                return;
            }
            if (this.f80058c != null) {
                int i5 = i4 - 1;
                while (i3 <= i5) {
                    Allocation allocation = (Allocation) Assertions.m73586e(this.f80062g[i3]);
                    if (allocation.f79951a == this.f80058c) {
                        i3++;
                    } else {
                        Allocation allocation2 = (Allocation) Assertions.m73586e(this.f80062g[i5]);
                        if (allocation2.f79951a != this.f80058c) {
                            i5--;
                        } else {
                            Allocation[] allocationArr = this.f80062g;
                            allocationArr[i3] = allocation2;
                            allocationArr[i5] = allocation;
                            i5--;
                            i3++;
                        }
                    }
                }
                iMax = Math.max(iMax, i3);
                if (iMax >= this.f80061f) {
                    return;
                }
            }
            Arrays.fill(this.f80062g, iMax, this.f80061f, (Object) null);
            this.f80061f = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }
}
