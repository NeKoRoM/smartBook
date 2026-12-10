package com.applovin.impl;

import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.to */
/* JADX INFO: loaded from: classes3.dex */
public final class C5139to {

    /* JADX INFO: renamed from: a */
    public final int f59298a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5102so[] f59299b;

    /* JADX INFO: renamed from: c */
    private int f59300c;

    public C5139to(InterfaceC5102so... interfaceC5102soArr) {
        this.f59299b = interfaceC5102soArr;
        this.f59298a = interfaceC5102soArr.length;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC5102so m52717a(int i3) {
        return this.f59299b[i3];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5139to.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f59299b, ((C5139to) obj).f59299b);
    }

    public int hashCode() {
        if (this.f59300c == 0) {
            this.f59300c = Arrays.hashCode(this.f59299b) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        }
        return this.f59300c;
    }
}
