package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.B */
/* JADX INFO: loaded from: classes10.dex */
public final class C23354B {

    /* JADX INFO: renamed from: a */
    public final AdRevenue f162976a;

    /* JADX INFO: renamed from: b */
    public final boolean f162977b;

    /* JADX INFO: renamed from: c */
    public final C23906Xl f162978c;

    /* JADX INFO: renamed from: d */
    public final C23858Vl f162979d;

    public C23354B(AdRevenue adRevenue, boolean z2, PublicLogger publicLogger) {
        this.f162976a = adRevenue;
        this.f162977b = z2;
        this.f162978c = new C23906Xl(100, "ad revenue strings", publicLogger);
        this.f162979d = new C23858Vl(30720, "ad revenue payload", publicLogger);
    }

    /* JADX INFO: renamed from: a */
    public final Pair m143962a() {
        C24458t c24458t = new C24458t();
        int length = 0;
        for (Pair pair : CollectionsKt.m151045q(TuplesKt.m150704a(this.f162976a.adNetwork, new C24484u(c24458t)), TuplesKt.m150704a(this.f162976a.adPlacementId, new C24510v(c24458t)), TuplesKt.m150704a(this.f162976a.adPlacementName, new C24536w(c24458t)), TuplesKt.m150704a(this.f162976a.adUnitId, new C24562x(c24458t)), TuplesKt.m150704a(this.f162976a.adUnitName, new C24588y(c24458t)), TuplesKt.m150704a(this.f162976a.precision, new C24614z(c24458t)), TuplesKt.m150704a(this.f162976a.currency.getCurrencyCode(), new C23329A(c24458t)))) {
            String str = (String) pair.m150681e();
            Function1 function1 = (Function1) pair.m150682f();
            C23906Xl c23906Xl = this.f162978c;
            c23906Xl.getClass();
            String strMo144229a = c23906Xl.mo144229a(str);
            byte[] bArrStringToBytesForProtobuf = StringUtils.stringToBytesForProtobuf(str);
            byte[] bArrStringToBytesForProtobuf2 = StringUtils.stringToBytesForProtobuf(strMo144229a);
            function1.invoke(bArrStringToBytesForProtobuf2);
            length += bArrStringToBytesForProtobuf.length - bArrStringToBytesForProtobuf2.length;
        }
        Integer num = (Integer) AbstractC23379C.f163017a.get(this.f162976a.adType);
        c24458t.f165738d = num != null ? num.intValue() : 0;
        C24432s c24432s = new C24432s();
        BigDecimal bigDecimal = this.f162976a.adRevenue;
        BigInteger bigInteger = AbstractC24596y7.f165990a;
        int i3 = -bigDecimal.scale();
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        while (true) {
            if (bigIntegerUnscaledValue.compareTo(AbstractC24596y7.f165990a) <= 0 && bigIntegerUnscaledValue.compareTo(AbstractC24596y7.f165991b) >= 0) {
                break;
            }
            bigIntegerUnscaledValue = bigIntegerUnscaledValue.divide(BigInteger.TEN);
            i3++;
        }
        Pair pairM150704a = TuplesKt.m150704a(Long.valueOf(bigIntegerUnscaledValue.longValue()), Integer.valueOf(i3));
        long jLongValue = ((Number) pairM150704a.m150681e()).longValue();
        int iIntValue = ((Number) pairM150704a.m150682f()).intValue();
        c24432s.f165662a = jLongValue;
        c24432s.f165663b = iIntValue;
        c24458t.f165736b = c24432s;
        Map<String, String> map = this.f162976a.payload;
        if (map != null) {
            String strM144926b = AbstractC23995bb.m144926b(map);
            C23858Vl c23858Vl = this.f162979d;
            c23858Vl.getClass();
            byte[] bArrStringToBytesForProtobuf3 = StringUtils.stringToBytesForProtobuf(c23858Vl.mo144229a(strM144926b));
            c24458t.f165745k = bArrStringToBytesForProtobuf3;
            length += StringUtils.stringToBytesForProtobuf(strM144926b).length - bArrStringToBytesForProtobuf3.length;
        }
        if (this.f162977b) {
            c24458t.f165735a = "autocollected".getBytes(Charsets.UTF_8);
        }
        return TuplesKt.m150704a(MessageNano.toByteArray(c24458t), Integer.valueOf(length));
    }
}
