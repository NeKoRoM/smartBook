package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.c7 */
/* JADX INFO: loaded from: classes2.dex */
public final class C24018c7 implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    public final C23491Gd f164467a;

    /* JADX INFO: renamed from: b */
    public final C24232k7 f164468b;

    /* JADX WARN: Multi-variable type inference failed */
    public C24018c7() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public C24018c7(@NotNull C23491Gd c23491Gd, @NotNull C24232k7 c24232k7) {
        this.f164467a = c23491Gd;
        this.f164468b = c24232k7;
    }

    public /* synthetic */ C24018c7(C23491Gd c23491Gd, C24232k7 c24232k7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new C23491Gd() : c23491Gd, (i3 & 2) != 0 ? new C24232k7(null, 1, null) : c24232k7);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24071e7 toModel(@NotNull C24310n7 c24310n7) {
        EnumC24234k9 enumC24234k9;
        C24310n7 c24310n8 = new C24310n7();
        int i3 = c24310n7.f165375a;
        Integer numValueOf = i3 != c24310n8.f165375a ? Integer.valueOf(i3) : null;
        String str = c24310n7.f165376b;
        String str2 = !Intrinsics.m151739e(str, c24310n8.f165376b) ? str : null;
        String str3 = c24310n7.f165377c;
        String str4 = !Intrinsics.m151739e(str3, c24310n8.f165377c) ? str3 : null;
        long j3 = c24310n7.f165378d;
        Long lValueOf = j3 != c24310n8.f165378d ? Long.valueOf(j3) : null;
        C24206j7 model = this.f164468b.toModel(c24310n7.f165379e);
        String str5 = c24310n7.f165380f;
        String str6 = !Intrinsics.m151739e(str5, c24310n8.f165380f) ? str5 : null;
        String str7 = c24310n7.f165381g;
        String str8 = !Intrinsics.m151739e(str7, c24310n8.f165381g) ? str7 : null;
        long j4 = c24310n7.f165382h;
        Long lValueOf2 = Long.valueOf(j4);
        if (j4 == c24310n8.f165382h) {
            lValueOf2 = null;
        }
        int i4 = c24310n7.f165383i;
        Integer numValueOf2 = i4 != c24310n8.f165383i ? Integer.valueOf(i4) : null;
        int i5 = c24310n7.f165384j;
        Integer numValueOf3 = i5 != c24310n8.f165384j ? Integer.valueOf(i5) : null;
        String str9 = c24310n7.f165385k;
        String str10 = !Intrinsics.m151739e(str9, c24310n8.f165385k) ? str9 : null;
        int i6 = c24310n7.f165386l;
        Integer numValueOf4 = Integer.valueOf(i6);
        if (i6 == c24310n8.f165386l) {
            numValueOf4 = null;
        }
        EnumC23438E8 enumC23438E8M144090a = numValueOf4 != null ? EnumC23438E8.m144090a(Integer.valueOf(numValueOf4.intValue())) : null;
        String str11 = c24310n7.f165387m;
        String str12 = !Intrinsics.m151739e(str11, c24310n8.f165387m) ? str11 : null;
        int i7 = c24310n7.f165388n;
        Integer numValueOf5 = Integer.valueOf(i7);
        if (i7 == c24310n8.f165388n) {
            numValueOf5 = null;
        }
        EnumC23967aa enumC23967aaM144869a = numValueOf5 != null ? EnumC23967aa.m144869a(Integer.valueOf(numValueOf5.intValue())) : null;
        int i8 = c24310n7.f165389o;
        Integer numValueOf6 = Integer.valueOf(i8);
        if (i8 == c24310n8.f165389o) {
            numValueOf6 = null;
        }
        if (numValueOf6 != null) {
            int iIntValue = numValueOf6.intValue();
            EnumC24234k9[] enumC24234k9ArrValues = EnumC24234k9.values();
            int length = enumC24234k9ArrValues.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    enumC24234k9 = EnumC24234k9.NATIVE;
                    break;
                }
                EnumC24234k9 enumC24234k10 = enumC24234k9ArrValues[i9];
                EnumC24234k9[] enumC24234k9Arr = enumC24234k9ArrValues;
                if (enumC24234k10.f165163a == iIntValue) {
                    enumC24234k9 = enumC24234k10;
                    break;
                }
                i9++;
                enumC24234k9ArrValues = enumC24234k9Arr;
            }
        } else {
            enumC24234k9 = null;
        }
        Boolean boolM144191a = this.f164467a.m144191a(c24310n7.f165390p);
        int i10 = c24310n7.f165391q;
        Integer numValueOf7 = i10 != c24310n8.f165391q ? Integer.valueOf(i10) : null;
        byte[] bArr = c24310n7.f165392r;
        return new C24071e7(numValueOf, str2, str4, lValueOf, model, str6, str8, lValueOf2, numValueOf2, numValueOf3, str10, enumC23438E8M144090a, str12, enumC23967aaM144869a, enumC24234k9, boolM144191a, numValueOf7, !Arrays.equals(bArr, c24310n8.f165392r) ? bArr : null);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24310n7 fromModel(@NotNull C24071e7 c24071e7) {
        C24310n7 c24310n7 = new C24310n7();
        Integer num = c24071e7.f164650a;
        if (num != null) {
            c24310n7.f165375a = num.intValue();
        }
        String str = c24071e7.f164651b;
        if (str != null) {
            c24310n7.f165376b = str;
        }
        String str2 = c24071e7.f164652c;
        if (str2 != null) {
            c24310n7.f165377c = str2;
        }
        Long l2 = c24071e7.f164653d;
        if (l2 != null) {
            c24310n7.f165378d = l2.longValue();
        }
        C24206j7 c24206j7 = c24071e7.f164654e;
        if (c24206j7 != null) {
            c24310n7.f165379e = this.f164468b.fromModel(c24206j7);
        }
        String str3 = c24071e7.f164655f;
        if (str3 != null) {
            c24310n7.f165380f = str3;
        }
        String str4 = c24071e7.f164656g;
        if (str4 != null) {
            c24310n7.f165381g = str4;
        }
        Long l3 = c24071e7.f164657h;
        if (l3 != null) {
            c24310n7.f165382h = l3.longValue();
        }
        Integer num2 = c24071e7.f164658i;
        if (num2 != null) {
            c24310n7.f165383i = num2.intValue();
        }
        Integer num3 = c24071e7.f164659j;
        if (num3 != null) {
            c24310n7.f165384j = num3.intValue();
        }
        String str5 = c24071e7.f164660k;
        if (str5 != null) {
            c24310n7.f165385k = str5;
        }
        EnumC23438E8 enumC23438E8 = c24071e7.f164661l;
        if (enumC23438E8 != null) {
            c24310n7.f165386l = enumC23438E8.f163156a;
        }
        String str6 = c24071e7.f164662m;
        if (str6 != null) {
            c24310n7.f165387m = str6;
        }
        EnumC23967aa enumC23967aa = c24071e7.f164663n;
        if (enumC23967aa != null) {
            c24310n7.f165388n = enumC23967aa.f164355a;
        }
        EnumC24234k9 enumC24234k9 = c24071e7.f164664o;
        if (enumC24234k9 != null) {
            c24310n7.f165389o = enumC24234k9.f165163a;
        }
        Boolean bool = c24071e7.f164665p;
        if (bool != null) {
            c24310n7.f165390p = this.f164467a.fromModel(bool).intValue();
        }
        Integer num4 = c24071e7.f164666q;
        if (num4 != null) {
            c24310n7.f165391q = num4.intValue();
        }
        byte[] bArr = c24071e7.f164667r;
        if (bArr != null) {
            c24310n7.f165392r = bArr;
        }
        return c24310n7;
    }
}
