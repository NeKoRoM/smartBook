package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.math.BigDecimal;
import java.math.BigInteger;
import kotlin.Pair;
import kotlin.TuplesKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.w7 */
/* JADX INFO: loaded from: classes7.dex */
public final class C24544w7 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24072e8 fromModel(@NonNull BigDecimal bigDecimal) {
        BigInteger bigInteger = AbstractC24596y7.f165990a;
        int i3 = -bigDecimal.scale();
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        while (true) {
            if (bigIntegerUnscaledValue.compareTo(AbstractC24596y7.f165990a) <= 0 && bigIntegerUnscaledValue.compareTo(AbstractC24596y7.f165991b) >= 0) {
                Pair pairM150704a = TuplesKt.m150704a(Long.valueOf(bigIntegerUnscaledValue.longValue()), Integer.valueOf(i3));
                C24570x7 c24570x7 = new C24570x7(((Number) pairM150704a.m150682f()).intValue(), ((Number) pairM150704a.m150681e()).longValue());
                C24072e8 c24072e8 = new C24072e8();
                c24072e8.f164669a = c24570x7.f165946a;
                c24072e8.f164670b = c24570x7.f165947b;
                return c24072e8;
            }
            bigIntegerUnscaledValue = bigIntegerUnscaledValue.divide(BigInteger.TEN);
            i3++;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final BigDecimal m145931a(@NonNull C24072e8 c24072e8) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
