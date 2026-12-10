package com.applovin.impl;

import java.util.Iterator;

/* JADX INFO: renamed from: com.applovin.impl.uz */
/* JADX INFO: loaded from: classes13.dex */
public abstract /* synthetic */ class AbstractC5187uz {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m53070a(CharSequence charSequence, Iterable iterable) {
        if (charSequence == null) {
            throw new NullPointerException("delimiter");
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append(charSequence);
            }
        }
        return sb.toString();
    }
}
