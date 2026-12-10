package com.yandex.metrica.billing_interface;

/* JADX INFO: renamed from: com.yandex.metrica.billing_interface.a */
/* JADX INFO: loaded from: classes12.dex */
public class C19802a {

    /* JADX INFO: renamed from: a */
    public final EnumC19806e f144657a;

    /* JADX INFO: renamed from: b */
    public final String f144658b;

    /* JADX INFO: renamed from: c */
    public final String f144659c;

    /* JADX INFO: renamed from: d */
    public final long f144660d;

    /* JADX INFO: renamed from: e */
    public long f144661e;

    public C19802a(EnumC19806e enumC19806e, String str, String str2, long j3, long j4) {
        this.f144657a = enumC19806e;
        this.f144658b = str;
        this.f144659c = str2;
        this.f144660d = j3;
        this.f144661e = j4;
    }

    public String toString() {
        return "BillingInfo{type=" + this.f144657a + "sku='" + this.f144658b + "'purchaseToken='" + this.f144659c + "'purchaseTime=" + this.f144660d + "sendTime=" + this.f144661e + "}";
    }
}
