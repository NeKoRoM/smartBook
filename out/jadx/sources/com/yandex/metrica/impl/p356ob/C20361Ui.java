package com.yandex.metrica.impl.p356ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ui */
/* JADX INFO: loaded from: classes8.dex */
public class C20361Ui {

    /* JADX INFO: renamed from: a */
    public final long f146452a;

    public C20361Ui(long j3) {
        this.f146452a = j3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C20361Ui.class == obj.getClass() && this.f146452a == ((C20361Ui) obj).f146452a;
    }

    public int hashCode() {
        long j3 = this.f146452a;
        return (int) (j3 ^ (j3 >>> 32));
    }

    public String toString() {
        return "StatSending{disabledReportingInterval=" + this.f146452a + '}';
    }
}
