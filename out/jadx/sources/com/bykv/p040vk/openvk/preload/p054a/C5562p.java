package com.bykv.p040vk.openvk.preload.p054a;

import com.bykv.p040vk.openvk.preload.p054a.p056b.C5514a;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5538g;
import java.math.BigInteger;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C5562p extends AbstractC5557k {

    /* JADX INFO: renamed from: a */
    public final Object f62639a;

    public C5562p(Boolean bool) {
        this.f62639a = C5514a.m55786a(bool);
    }

    public C5562p(Number number) {
        this.f62639a = C5514a.m55786a(number);
    }

    public C5562p(String str) {
        this.f62639a = C5514a.m55786a(str);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m55967a(C5562p c5562p) {
        Object obj = c5562p.f62639a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5557k
    /* JADX INFO: renamed from: a */
    public final Number mo55957a() {
        Object obj = this.f62639a;
        return obj instanceof String ? new C5538g((String) obj) : (Number) obj;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5557k
    /* JADX INFO: renamed from: b */
    public final String mo55959b() {
        Object obj = this.f62639a;
        if (obj instanceof Number) {
            return mo55957a().toString();
        }
        return obj instanceof Boolean ? ((Boolean) obj).toString() : (String) obj;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5557k
    /* JADX INFO: renamed from: c */
    public final double mo55960c() {
        return this.f62639a instanceof Number ? mo55957a().doubleValue() : Double.parseDouble(mo55959b());
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5557k
    /* JADX INFO: renamed from: d */
    public final long mo55961d() {
        return this.f62639a instanceof Number ? mo55957a().longValue() : Long.parseLong(mo55959b());
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5557k
    /* JADX INFO: renamed from: e */
    public final int mo55962e() {
        return this.f62639a instanceof Number ? mo55957a().intValue() : Integer.parseInt(mo55959b());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5562p.class != obj.getClass()) {
            return false;
        }
        C5562p c5562p = (C5562p) obj;
        if (this.f62639a == null) {
            return c5562p.f62639a == null;
        }
        if (m55967a(this) && m55967a(c5562p)) {
            return mo55957a().longValue() == c5562p.mo55957a().longValue();
        }
        Object obj2 = this.f62639a;
        if (!(obj2 instanceof Number) || !(c5562p.f62639a instanceof Number)) {
            return obj2.equals(c5562p.f62639a);
        }
        double dDoubleValue = mo55957a().doubleValue();
        double dDoubleValue2 = c5562p.mo55957a().doubleValue();
        return dDoubleValue == dDoubleValue2 || (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2));
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5557k
    /* JADX INFO: renamed from: f */
    public final boolean mo55963f() {
        Object obj = this.f62639a;
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(mo55959b());
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        if (this.f62639a == null) {
            return 31;
        }
        if (m55967a(this)) {
            jDoubleToLongBits = mo55957a().longValue();
        } else {
            Object obj = this.f62639a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(mo55957a().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }
}
