package com.bytedance.sdk.component.p114Sg.YFl;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.bytedance.sdk.component.Sg.YFl.eT */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC5951eT implements Cloneable {
    public long AlY;
    public TimeUnit DSW;

    /* JADX INFO: renamed from: Sg */
    public long f64005Sg;
    public List<qsH> YFl;

    /* JADX INFO: renamed from: tN */
    public TimeUnit f64006tN;

    /* JADX INFO: renamed from: vc */
    public long f64007vc;

    /* JADX INFO: renamed from: wN */
    public TimeUnit f64008wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Sg.YFl.eT$YFl */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class YFl {
        public long AlY;
        public TimeUnit DSW;

        /* JADX INFO: renamed from: Sg */
        public long f64009Sg;
        public final List<qsH> YFl;

        /* JADX INFO: renamed from: tN */
        public TimeUnit f64010tN;

        /* JADX INFO: renamed from: vc */
        public long f64011vc;

        /* JADX INFO: renamed from: wN */
        public TimeUnit f64012wN;

        public YFl() {
            this.YFl = new ArrayList();
            this.f64009Sg = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f64010tN = timeUnit;
            this.AlY = 10000L;
            this.f64012wN = timeUnit;
            this.f64011vc = 10000L;
            this.DSW = timeUnit;
        }

        public YFl(AbstractC5951eT abstractC5951eT) {
            this.YFl = new ArrayList();
            this.f64009Sg = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f64010tN = timeUnit;
            this.AlY = 10000L;
            this.f64012wN = timeUnit;
            this.f64011vc = 10000L;
            this.DSW = timeUnit;
            this.f64009Sg = abstractC5951eT.f64005Sg;
            this.f64010tN = abstractC5951eT.f64006tN;
            this.AlY = abstractC5951eT.AlY;
            this.f64012wN = abstractC5951eT.f64008wN;
            this.f64011vc = abstractC5951eT.f64007vc;
            this.DSW = abstractC5951eT.DSW;
        }

        public YFl(String str) {
            this.YFl = new ArrayList();
            this.f64009Sg = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f64010tN = timeUnit;
            this.AlY = 10000L;
            this.f64012wN = timeUnit;
            this.f64011vc = 10000L;
            this.DSW = timeUnit;
        }

        /* JADX INFO: renamed from: Sg */
        public YFl m56859Sg(long j3, TimeUnit timeUnit) {
            this.AlY = j3;
            this.f64012wN = timeUnit;
            return this;
        }

        public YFl YFl(long j3, TimeUnit timeUnit) {
            this.f64009Sg = j3;
            this.f64010tN = timeUnit;
            return this;
        }

        public YFl YFl(qsH qsh) {
            this.YFl.add(qsh);
            return this;
        }

        public AbstractC5951eT YFl() {
            return com.bytedance.sdk.component.p114Sg.YFl.YFl.YFl.YFl(this);
        }

        /* JADX INFO: renamed from: tN */
        public YFl m56860tN(long j3, TimeUnit timeUnit) {
            this.f64011vc = j3;
            this.DSW = timeUnit;
            return this;
        }
    }

    public AbstractC5951eT(YFl yFl) {
        this.f64005Sg = yFl.f64009Sg;
        this.AlY = yFl.AlY;
        this.f64007vc = yFl.f64011vc;
        List<qsH> list = yFl.YFl;
        this.f64006tN = yFl.f64010tN;
        this.f64008wN = yFl.f64012wN;
        this.DSW = yFl.DSW;
        this.YFl = list;
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m56858Sg() {
        return new YFl(this);
    }

    public abstract AlY YFl();

    public abstract InterfaceC5942Sg YFl(AbstractC5941GA abstractC5941GA);
}
