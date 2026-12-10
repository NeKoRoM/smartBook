package com.bytedance.sdk.component.p114Sg.YFl.YFl.YFl;

import com.bytedance.sdk.component.p114Sg.YFl.AlY;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5942Sg;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes14.dex */
public class YFl extends AlY {
    public static volatile NjR YFl;
    private ExecutorService AlY;

    /* JADX INFO: renamed from: Sg */
    private List<InterfaceC5942Sg> f63993Sg = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: tN */
    private List<InterfaceC5942Sg> f63994tN = new CopyOnWriteArrayList();

    public YFl(ExecutorService executorService) {
        this.AlY = executorService;
    }

    public static void YFl(NjR njR) {
        YFl = njR;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AlY
    public List<InterfaceC5942Sg> AlY() {
        return this.f63994tN;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AlY
    /* JADX INFO: renamed from: Sg */
    public ExecutorService mo56803Sg() {
        ExecutorService executorServiceYFl = YFl != null ? YFl.YFl() : null;
        return executorServiceYFl != null ? executorServiceYFl : this.AlY;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AlY
    public int YFl() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AlY
    public void YFl(int i3) {
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.AlY
    /* JADX INFO: renamed from: tN */
    public List<InterfaceC5942Sg> mo56804tN() {
        return this.f63993Sg;
    }

    /* JADX INFO: renamed from: wN */
    public boolean m56854wN() {
        return (YFl == null || YFl.YFl() == null) ? false : true;
    }
}
