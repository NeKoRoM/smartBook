package com.bytedance.sdk.component.p129vc.YFl.p137wN;

import java.util.UUID;

/* JADX INFO: renamed from: com.bytedance.sdk.component.vc.YFl.wN.wN */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractRunnableC6181wN implements Comparable<AbstractRunnableC6181wN>, Runnable {

    /* JADX INFO: renamed from: tN */
    private String f64794tN;
    private int YFl = 5;

    /* JADX INFO: renamed from: Sg */
    private String f64793Sg = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());

    public AbstractRunnableC6181wN(String str) {
        this.f64794tN = str;
    }

    public int YFl() {
        return this.YFl;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractRunnableC6181wN abstractRunnableC6181wN) {
        if (YFl() < abstractRunnableC6181wN.YFl()) {
            return 1;
        }
        return YFl() >= abstractRunnableC6181wN.YFl() ? -1 : 0;
    }

    public void YFl(int i3) {
        this.YFl = i3;
    }
}
