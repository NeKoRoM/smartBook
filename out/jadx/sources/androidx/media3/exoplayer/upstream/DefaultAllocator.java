package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class DefaultAllocator implements Allocator {

    /* JADX INFO: renamed from: a */
    private final boolean f43438a;

    /* JADX INFO: renamed from: b */
    private final int f43439b;

    /* JADX INFO: renamed from: c */
    private final byte[] f43440c;

    /* JADX INFO: renamed from: d */
    private int f43441d;

    /* JADX INFO: renamed from: e */
    private int f43442e;

    /* JADX INFO: renamed from: f */
    private int f43443f;

    /* JADX INFO: renamed from: g */
    private Allocation[] f43444g;

    public DefaultAllocator(boolean z2, int i3) {
        this(z2, i3, 0);
    }

    public DefaultAllocator(boolean z2, int i3, int i4) {
        Assertions.m32640a(i3 > 0);
        Assertions.m32640a(i4 >= 0);
        this.f43438a = z2;
        this.f43439b = i3;
        this.f43443f = i4;
        this.f43444g = new Allocation[i4 + 100];
        if (i4 <= 0) {
            this.f43440c = null;
            return;
        }
        this.f43440c = new byte[i4 * i3];
        for (int i5 = 0; i5 < i4; i5++) {
            this.f43444g[i5] = new Allocation(this.f43440c, i5 * i3);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    /* JADX INFO: renamed from: a */
    public synchronized void mo36662a(Allocator.AllocationNode allocationNode) {
        while (allocationNode != null) {
            try {
                Allocation[] allocationArr = this.f43444g;
                int i3 = this.f43443f;
                this.f43443f = i3 + 1;
                allocationArr[i3] = allocationNode.mo36131a();
                this.f43442e--;
                allocationNode = allocationNode.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    public synchronized Allocation allocate() {
        Allocation allocation;
        try {
            this.f43442e++;
            int i3 = this.f43443f;
            if (i3 > 0) {
                Allocation[] allocationArr = this.f43444g;
                int i4 = i3 - 1;
                this.f43443f = i4;
                allocation = (Allocation) Assertions.m32644e(allocationArr[i4]);
                this.f43444g[this.f43443f] = null;
            } else {
                allocation = new Allocation(new byte[this.f43439b], 0);
                int i5 = this.f43442e;
                Allocation[] allocationArr2 = this.f43444g;
                if (i5 > allocationArr2.length) {
                    this.f43444g = (Allocation[]) Arrays.copyOf(allocationArr2, allocationArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return allocation;
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    /* JADX INFO: renamed from: b */
    public synchronized void mo36663b(Allocation allocation) {
        Allocation[] allocationArr = this.f43444g;
        int i3 = this.f43443f;
        this.f43443f = i3 + 1;
        allocationArr[i3] = allocation;
        this.f43442e--;
        notifyAll();
    }

    /* JADX INFO: renamed from: c */
    public synchronized int m36756c() {
        return this.f43442e * this.f43439b;
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m36757d() {
        if (this.f43438a) {
            m36758e(0);
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m36758e(int i3) {
        boolean z2 = i3 < this.f43441d;
        this.f43441d = i3;
        if (z2) {
            trim();
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    public int getIndividualAllocationLength() {
        return this.f43439b;
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    public synchronized void trim() {
        try {
            int i3 = 0;
            int iMax = Math.max(0, Util.m33005k(this.f43441d, this.f43439b) - this.f43442e);
            int i4 = this.f43443f;
            if (iMax >= i4) {
                return;
            }
            if (this.f43440c != null) {
                int i5 = i4 - 1;
                while (i3 <= i5) {
                    Allocation allocation = (Allocation) Assertions.m32644e(this.f43444g[i3]);
                    if (allocation.f43362a == this.f43440c) {
                        i3++;
                    } else {
                        Allocation allocation2 = (Allocation) Assertions.m32644e(this.f43444g[i5]);
                        if (allocation2.f43362a != this.f43440c) {
                            i5--;
                        } else {
                            Allocation[] allocationArr = this.f43444g;
                            allocationArr[i3] = allocation2;
                            allocationArr[i5] = allocation;
                            i5--;
                            i3++;
                        }
                    }
                }
                iMax = Math.max(iMax, i3);
                if (iMax >= this.f43443f) {
                    return;
                }
            }
            Arrays.fill(this.f43444g, iMax, this.f43443f, (Object) null);
            this.f43443f = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }
}
