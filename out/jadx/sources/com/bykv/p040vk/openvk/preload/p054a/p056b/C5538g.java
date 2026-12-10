package com.bykv.p040vk.openvk.preload.p054a.p056b;

import java.math.BigDecimal;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.g */
/* JADX INFO: loaded from: classes10.dex */
public final class C5538g extends Number {

    /* JADX INFO: renamed from: a */
    private final String f62511a;

    public C5538g(String str) {
        this.f62511a = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f62511a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5538g)) {
            return false;
        }
        String str = this.f62511a;
        String str2 = ((C5538g) obj).f62511a;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f62511a);
    }

    public final int hashCode() {
        return this.f62511a.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        try {
            try {
                return Integer.parseInt(this.f62511a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f62511a);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f62511a).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        try {
            return Long.parseLong(this.f62511a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f62511a).longValue();
        }
    }

    public final String toString() {
        return this.f62511a;
    }
}
