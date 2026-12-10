package com.bytedance.adsdk.p085Sg;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class YoT<V> {

    /* JADX INFO: renamed from: Sg */
    private final Throwable f63142Sg;
    private final V YFl;

    public YoT(V v2) {
        this.YFl = v2;
        this.f63142Sg = null;
    }

    public YoT(Throwable th) {
        this.f63142Sg = th;
        this.YFl = null;
    }

    /* JADX INFO: renamed from: Sg */
    public Throwable m56256Sg() {
        return this.f63142Sg;
    }

    public V YFl() {
        return this.YFl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YoT)) {
            return false;
        }
        YoT yoT = (YoT) obj;
        if (YFl() != null && YFl().equals(yoT.YFl())) {
            return true;
        }
        if (m56256Sg() == null || yoT.m56256Sg() == null) {
            return false;
        }
        return m56256Sg().toString().equals(m56256Sg().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{YFl(), m56256Sg()});
    }
}
