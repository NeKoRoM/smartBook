package com.json;

import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.ironsource.l8 */
/* JADX INFO: loaded from: classes9.dex */
public class C13691l8 {

    /* JADX INFO: renamed from: a */
    private boolean f101079a = true;

    /* JADX INFO: renamed from: b */
    private IronSourceError f101080b = null;

    /* JADX INFO: renamed from: a */
    public IronSourceError m95836a() {
        return this.f101080b;
    }

    /* JADX INFO: renamed from: a */
    public void m95837a(IronSourceError ironSourceError) {
        this.f101079a = false;
        this.f101080b = ironSourceError;
    }

    /* JADX INFO: renamed from: b */
    public boolean m95838b() {
        return this.f101079a;
    }

    /* JADX INFO: renamed from: c */
    public void m95839c() {
        this.f101079a = true;
        this.f101080b = null;
    }

    public String toString() {
        StringBuilder sb;
        if (m95838b()) {
            sb = new StringBuilder();
            sb.append("valid:");
            sb.append(this.f101079a);
        } else {
            sb = new StringBuilder();
            sb.append("valid:");
            sb.append(this.f101079a);
            sb.append(", IronSourceError:");
            sb.append(this.f101080b);
        }
        return sb.toString();
    }
}
