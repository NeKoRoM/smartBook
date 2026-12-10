package com.bytedance.sdk.component.YFl;

import com.bytedance.component.sdk.annotation.CallSuper;

/* JADX INFO: loaded from: classes14.dex */
public abstract class AlY<P, R> extends AbstractC5963Sg<P, R> {

    /* JADX INFO: renamed from: Sg */
    private YFl f64024Sg;
    private boolean YFl = true;

    /* JADX INFO: renamed from: tN */
    private C5973vc f64025tN;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.YFl.AlY$Sg */
    public interface InterfaceC5957Sg {
        AlY YFl();
    }

    interface YFl {
        void YFl(Object obj);

        void YFl(Throwable th);
    }

    /* JADX INFO: renamed from: vc */
    private boolean m56862vc() {
        if (this.YFl) {
            return true;
        }
        NjR.YFl(new IllegalStateException("Jsb async call already finished: " + YFl() + ", hashcode: " + hashCode()));
        return false;
    }

    @CallSuper
    protected void AlY() {
        this.YFl = false;
        this.f64025tN = null;
    }

    @Override // com.bytedance.sdk.component.YFl.AbstractC5963Sg
    public /* bridge */ /* synthetic */ String YFl() {
        return super.YFl();
    }

    protected final void YFl(R r2) {
        if (m56862vc()) {
            this.f64024Sg.YFl(r2);
            AlY();
        }
    }

    protected abstract void YFl(P p2, C5973vc c5973vc) throws Exception;

    void YFl(P p2, C5973vc c5973vc, YFl yFl) throws Exception {
        this.f64025tN = c5973vc;
        this.f64024Sg = yFl;
        YFl(p2, c5973vc);
    }

    protected final void YFl(Throwable th) {
        if (m56862vc()) {
            this.f64024Sg.YFl(th);
            AlY();
        }
    }

    /* JADX INFO: renamed from: tN */
    protected final void m56863tN() {
        YFl((Throwable) null);
    }

    /* JADX INFO: renamed from: wN */
    void m56864wN() {
        AlY();
    }
}
