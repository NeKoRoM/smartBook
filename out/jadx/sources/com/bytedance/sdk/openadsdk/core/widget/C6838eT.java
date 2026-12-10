package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.eT */
/* JADX INFO: loaded from: classes9.dex */
public class C6838eT extends qsH {

    /* JADX INFO: renamed from: Sg */
    private long f67123Sg;
    private long YFl;

    public C6838eT(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setClickable(true);
    }

    public boolean AlY() {
        return this.YFl > 0 && this.f67123Sg > 0;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59779Sg(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, int i3) {
        if (isShown()) {
            return;
        }
        m59786Sg();
        setVisibility(0);
        this.YFl = SystemClock.elapsedRealtime();
        YFl(wwa, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.qsH
    protected boolean YFl() {
        return false;
    }

    public long getDisplayDuration() {
        if (this.YFl == 0) {
            return 0L;
        }
        if (this.f67123Sg == 0) {
            this.f67123Sg = SystemClock.elapsedRealtime();
        }
        return this.f67123Sg - this.YFl;
    }

    /* JADX INFO: renamed from: tN */
    public void m59780tN() {
        setVisibility(8);
        if (this.YFl != 0) {
            this.f67123Sg = SystemClock.elapsedRealtime();
        }
    }
}
