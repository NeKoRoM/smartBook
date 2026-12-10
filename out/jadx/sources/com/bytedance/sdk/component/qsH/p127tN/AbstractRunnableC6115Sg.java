package com.bytedance.sdk.component.qsH.p127tN;

/* JADX INFO: renamed from: com.bytedance.sdk.component.qsH.tN.Sg */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC6115Sg implements Comparable<AbstractRunnableC6115Sg>, Runnable {
    private long AlY;

    /* JADX INFO: renamed from: Sg */
    private String f64588Sg;
    private int YFl;

    /* JADX INFO: renamed from: tN */
    private Runnable f64589tN;

    /* JADX INFO: renamed from: vc */
    private long f64590vc;

    /* JADX INFO: renamed from: wN */
    private long f64591wN;

    public AbstractRunnableC6115Sg(int i3, String str) {
        this.YFl = i3;
        this.f64588Sg = str;
    }

    public AbstractRunnableC6115Sg(String str) {
        this.YFl = 5;
        this.f64588Sg = str;
    }

    public AbstractRunnableC6115Sg(String str, Runnable runnable) {
        this.YFl = 5;
        this.f64588Sg = str;
        this.f64589tN = runnable;
    }

    public long AlY() {
        return this.f64591wN;
    }

    public long DSW() {
        return this.f64590vc - this.f64591wN;
    }

    /* JADX INFO: renamed from: Sg */
    public String m57420Sg() {
        return this.f64588Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57421Sg(long j3) {
        this.f64591wN = j3;
    }

    public int YFl() {
        return this.YFl;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractRunnableC6115Sg abstractRunnableC6115Sg) {
        if (YFl() < abstractRunnableC6115Sg.YFl()) {
            return 1;
        }
        return YFl() >= abstractRunnableC6115Sg.YFl() ? -1 : 0;
    }

    public void YFl(int i3) {
        this.YFl = i3;
    }

    public void YFl(long j3) {
        this.AlY = j3;
    }

    public Runnable qsH() {
        return this.f64589tN;
    }

    /* JADX INFO: renamed from: tN */
    public long m57422tN() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: tN */
    public void m57423tN(long j3) {
        this.f64590vc = j3;
    }

    /* JADX INFO: renamed from: vc */
    public long m57424vc() {
        return this.f64591wN - this.AlY;
    }

    /* JADX INFO: renamed from: wN */
    public long m57425wN() {
        return this.f64590vc;
    }
}
