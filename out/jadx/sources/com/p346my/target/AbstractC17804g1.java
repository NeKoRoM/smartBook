package com.p346my.target;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.my.target.g1 */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC17804g1 extends AbstractC17796fa {

    /* JADX INFO: renamed from: d */
    public final long f128130d;

    /* JADX INFO: renamed from: e */
    public long f128131e;

    public AbstractC17804g1(InterfaceC17873k2 interfaceC17873k2, ArrayList arrayList, long j3) {
        super(interfaceC17873k2, arrayList);
        this.f128131e = 0L;
        this.f128130d = j3;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m116823a(boolean z2) {
        if (!z2) {
            this.f128131e = 0L;
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f128131e == 0) {
            this.f128131e = jCurrentTimeMillis;
        }
        if (jCurrentTimeMillis - this.f128131e < this.f128130d) {
            AbstractC17864ja.m117089b("ViewabilityTracker: ContinuousVisibilityBaseTracker", "view continuous visibility < " + this.f128130d + " millis");
            return false;
        }
        AbstractC17864ja.m117089b("ViewabilityTracker: ContinuousVisibilityBaseTracker", "view continuous visible for " + this.f128130d + " millis");
        return true;
    }
}
