package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.Collection;

/* JADX INFO: renamed from: com.applovin.impl.q3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4862q3 {
    /* JADX INFO: renamed from: a */
    static StringBuilder m50807a(int i3) {
        AbstractC4819p3.m50632a(i3, "size");
        return new StringBuilder((int) Math.min(((long) i3) * 8, 1073741824L));
    }

    /* JADX INFO: renamed from: a */
    static boolean m50808a(Collection collection, Object obj) {
        Preconditions.checkNotNull(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }
}
