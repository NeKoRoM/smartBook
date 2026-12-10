package io.appmetrica.analytics.impl;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Pair;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.b4 */
/* JADX INFO: loaded from: classes10.dex */
public final class C23988b4 extends C23794T5 {

    /* JADX INFO: renamed from: q */
    public HashMap f164388q;

    /* JADX INFO: renamed from: r */
    public C23906Xl f164389r;

    /* JADX INFO: renamed from: s */
    public C23858Vl f164390s;

    /* JADX INFO: renamed from: t */
    public C23858Vl f164391t;

    /* JADX INFO: renamed from: u */
    public C24384q3 f164392u;

    /* JADX INFO: renamed from: v */
    public C23906Xl f164393v;

    @VisibleForTesting
    public C23988b4(@NonNull PublicLogger publicLogger) {
        this.f164388q = new HashMap();
        m144896a(publicLogger);
    }

    public C23988b4(String str, int i3, @NonNull PublicLogger publicLogger) {
        this("", str, i3, publicLogger);
    }

    public C23988b4(String str, String str2, int i3, int i4, @NonNull PublicLogger publicLogger) {
        this.f164388q = new HashMap();
        m144896a(publicLogger);
        this.f163859b = m144900e(str);
        this.f163858a = m144899d(str2);
        setType(i3);
        setCustomType(i4);
    }

    public C23988b4(String str, String str2, int i3, @NonNull PublicLogger publicLogger) {
        this(str, str2, i3, 0, publicLogger);
    }

    public C23988b4(byte[] bArr, @Nullable String str, int i3, @NonNull PublicLogger publicLogger) {
        this.f164388q = new HashMap();
        m144896a(publicLogger);
        m144898a(bArr);
        this.f163858a = m144899d(str);
        setType(i3);
    }

    /* JADX INFO: renamed from: a */
    public static C23794T5 m144889a(@NonNull C24087en c24087en) {
        C23794T5 c23794t5M144894o = m144894o();
        c23794t5M144894o.setValue(new String(Base64.encode(MessageNano.toByteArray(c24087en), 0)));
        return c23794t5M144894o;
    }

    /* JADX INFO: renamed from: a */
    public static C23988b4 m144890a(PublicLogger publicLogger, C23354B c23354b) {
        C23988b4 c23988b4 = new C23988b4(publicLogger);
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        c23988b4.f163861d = 40977;
        Pair pairM143962a = c23354b.m143962a();
        c23988b4.f163859b = c23988b4.m144900e(new String(Base64.encode((byte[]) pairM143962a.m150681e(), 0)));
        c23988b4.f163864g = ((Integer) pairM143962a.m150682f()).intValue();
        return c23988b4;
    }

    /* JADX INFO: renamed from: a */
    public static C23988b4 m144891a(PublicLogger publicLogger, C24082ei c24082ei) {
        int length;
        C23988b4 c23988b4 = new C23988b4(publicLogger);
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        c23988b4.f163861d = 40976;
        C24029ci c24029ci = new C24029ci();
        c24029ci.f164531b = c24082ei.f164717a.currency.getCurrencyCode().getBytes();
        c24029ci.f164535f = c24082ei.f164717a.priceMicros;
        c24029ci.f164532c = StringUtils.stringToBytesForProtobuf(new C23906Xl(200, "revenue productID", c24082ei.f164721e).mo144229a(c24082ei.f164717a.productID));
        c24029ci.f164530a = ((Integer) WrapUtils.getOrDefault(c24082ei.f164717a.quantity, 1)).intValue();
        C23858Vl c23858Vl = c24082ei.f164718b;
        String str = c24082ei.f164717a.payload;
        c23858Vl.getClass();
        c24029ci.f164533d = StringUtils.stringToBytesForProtobuf(c23858Vl.mo144229a(str));
        if (AbstractC24168hn.m145264a(c24082ei.f164717a.receipt)) {
            C23902Xh c23902Xh = new C23902Xh();
            String str2 = (String) c24082ei.f164719c.mo144229a(c24082ei.f164717a.receipt.data);
            length = !StringUtils.equalsNullSafety(c24082ei.f164717a.receipt.data, str2) ? c24082ei.f164717a.receipt.data.length() : 0;
            String str3 = (String) c24082ei.f164720d.mo144229a(c24082ei.f164717a.receipt.signature);
            c23902Xh.f164148a = StringUtils.stringToBytesForProtobuf(str2);
            c23902Xh.f164149b = StringUtils.stringToBytesForProtobuf(str3);
            c24029ci.f164534e = c23902Xh;
        } else {
            length = 0;
        }
        android.util.Pair pair = new android.util.Pair(MessageNano.toByteArray(c24029ci), Integer.valueOf(length));
        c23988b4.f163859b = c23988b4.m144900e(new String(Base64.encode((byte[]) pair.first, 0)));
        c23988b4.f163864g = ((Integer) pair.second).intValue();
        return c23988b4;
    }

    /* JADX INFO: renamed from: b */
    public static C23794T5 m144892b(String str, String str2) {
        C23794T5 c23794t5 = new C23794T5("", 0);
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        c23794t5.f163861d = 5376;
        c23794t5.m144602a(str, str2);
        return c23794t5;
    }

    /* JADX INFO: renamed from: n */
    public static C23794T5 m144893n() {
        C23794T5 c23794t5 = new C23794T5("", 0);
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        c23794t5.f163861d = 5632;
        return c23794t5;
    }

    /* JADX INFO: renamed from: o */
    public static C23794T5 m144894o() {
        C23794T5 c23794t5 = new C23794T5("", 0);
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        c23794t5.f163861d = 40961;
        return c23794t5;
    }

    /* JADX INFO: renamed from: a */
    public final C23988b4 m144895a(@NonNull HashMap<EnumC23961a4, Integer> map) {
        this.f164388q = map;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final void m144896a(PublicLogger publicLogger) {
        this.f164389r = new C23906Xl(1000, "event name", publicLogger);
        this.f164390s = new C23858Vl(245760, "event value", publicLogger);
        this.f164391t = new C23858Vl(1024000, "event extended value", publicLogger);
        this.f164392u = new C24384q3(245760, "event value bytes", publicLogger);
        this.f164393v = new C23906Xl(200, "user profile id", publicLogger);
    }

    /* JADX INFO: renamed from: a */
    public final void m144897a(String str, String str2, EnumC23961a4 enumC23961a4) {
        if (StringUtils.equalsNullSafety(str, str2)) {
            this.f164388q.remove(enumC23961a4);
        } else {
            this.f164388q.put(enumC23961a4, Integer.valueOf(StringUtils.getUTF8Bytes(str).length - StringUtils.getUTF8Bytes(str2).length));
        }
        Iterator it = this.f164388q.values().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Integer) it.next()).intValue();
        }
        this.f163864g = iIntValue;
    }

    /* JADX INFO: renamed from: a */
    public final void m144898a(byte[] bArr) {
        C24384q3 c24384q3 = this.f164392u;
        c24384q3.getClass();
        byte[] bArrMo144229a = c24384q3.mo144229a(bArr);
        EnumC23961a4 enumC23961a4 = EnumC23961a4.VALUE;
        if (bArr.length != bArrMo144229a.length) {
            this.f164388q.put(enumC23961a4, Integer.valueOf(bArr.length - bArrMo144229a.length));
        } else {
            this.f164388q.remove(enumC23961a4);
        }
        Iterator it = this.f164388q.values().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Integer) it.next()).intValue();
        }
        this.f163864g = iIntValue;
        super.setValueBytes(bArrMo144229a);
    }

    @Override // io.appmetrica.analytics.impl.C23794T5
    @NonNull
    /* JADX INFO: renamed from: c */
    public final void mo144608c(@Nullable String str) {
        C23906Xl c23906Xl = this.f164393v;
        c23906Xl.getClass();
        this.f163865h = c23906Xl.mo144229a(str);
    }

    /* JADX INFO: renamed from: d */
    public final String m144899d(String str) {
        C23906Xl c23906Xl = this.f164389r;
        c23906Xl.getClass();
        String strMo144229a = c23906Xl.mo144229a(str);
        m144897a(str, strMo144229a, EnumC23961a4.NAME);
        return strMo144229a;
    }

    /* JADX INFO: renamed from: e */
    public final String m144900e(String str) {
        C23858Vl c23858Vl = this.f164390s;
        c23858Vl.getClass();
        String strMo144229a = c23858Vl.mo144229a(str);
        m144897a(str, strMo144229a, EnumC23961a4.VALUE);
        return strMo144229a;
    }

    /* JADX INFO: renamed from: f */
    public final C23988b4 m144901f(@NonNull String str) {
        C23858Vl c23858Vl = this.f164391t;
        c23858Vl.getClass();
        String strMo144229a = c23858Vl.mo144229a(str);
        m144897a(str, strMo144229a, EnumC23961a4.VALUE);
        this.f163859b = strMo144229a;
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public final HashMap<EnumC23961a4, Integer> m144902p() {
        return this.f164388q;
    }

    @Override // io.appmetrica.analytics.impl.C23794T5, io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setName(@Nullable String str) {
        this.f163858a = m144899d(str);
    }

    @Override // io.appmetrica.analytics.impl.C23794T5, io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    public final void setValue(@Nullable String str) {
        this.f163859b = m144900e(str);
    }

    @Override // io.appmetrica.analytics.impl.C23794T5, io.appmetrica.analytics.coreapi.internal.event.CounterReportApi
    @Nullable
    public final void setValueBytes(@Nullable byte[] bArr) {
        m144898a(bArr);
    }
}
