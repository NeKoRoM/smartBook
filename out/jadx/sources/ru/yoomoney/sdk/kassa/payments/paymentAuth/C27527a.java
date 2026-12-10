package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import java.util.Comparator;
import kotlin.collections.ArraysKt;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27372d;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C27527a implements Comparator<EnumC27372d> {

    /* JADX INFO: renamed from: b */
    public final EnumC27372d[] f193183b = {EnumC27372d.SMS, EnumC27372d.TOTP, EnumC27372d.SECURE_PASSWORD, EnumC27372d.EMERGENCY, null};

    @Override // java.util.Comparator
    public final int compare(EnumC27372d enumC27372d, EnumC27372d enumC27372d2) {
        EnumC27372d enumC27372d3 = enumC27372d;
        EnumC27372d enumC27372d4 = enumC27372d2;
        if (!ArraysKt.m150978h0(this.f193183b, enumC27372d3)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!ArraysKt.m150978h0(this.f193183b, enumC27372d4)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (enumC27372d3 == enumC27372d4) {
            return 0;
        }
        if (enumC27372d3 == null) {
            return 1;
        }
        if (enumC27372d4 == null) {
            return -1;
        }
        return enumC27372d3.compareTo(enumC27372d4);
    }
}
