package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.W4 */
/* JADX INFO: loaded from: classes14.dex */
public class C20397W4 {

    /* JADX INFO: renamed from: h */
    public static final Map<Integer, Integer> f146631h = Collections.unmodifiableMap(new a());

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20766k0 f146632a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20422X4 f146633b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20472Z4 f146634c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20167Mn f146635d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20167Mn f146636e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final InterfaceC20216Om f146637f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C20716i4 f146638g;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.W4$a */
    /* JADX INFO: loaded from: classes.dex */
    class a extends HashMap<Integer, Integer> {
        a() {
            put(Integer.valueOf(EnumC20767k1.EVENT_TYPE_DIAGNOSTIC.m132437b()), 22);
            put(Integer.valueOf(EnumC20767k1.EVENT_TYPE_DIAGNOSTIC_STATBOX.m132437b()), 23);
            put(Integer.valueOf(EnumC20767k1.EVENT_TYPE_DIAGNOSTIC_DISABLE_STAT_SENDING.m132437b()), 24);
            put(Integer.valueOf(EnumC20767k1.EVENT_TYPE_APPMETRICA_DIAGNOSTICS.m132437b()), 24);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.W4$b */
    public static class b {
    }

    public C20397W4(@NonNull C20766k0 c20766k0, @NonNull C20422X4 c20422x4, @NonNull C20472Z4 c20472z4, @NonNull C20716i4 c20716i4, @NonNull C20167Mn c20167Mn, @NonNull C20167Mn c20167Mn2, @NonNull InterfaceC20216Om interfaceC20216Om) {
        this.f146632a = c20766k0;
        this.f146633b = c20422x4;
        this.f146634c = c20472z4;
        this.f146638g = c20716i4;
        this.f146636e = c20167Mn;
        this.f146635d = c20167Mn2;
        this.f146637f = interfaceC20216Om;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m131557a() {
        C20383Vf c20383Vf = new C20383Vf();
        C20383Vf.d dVar = new C20383Vf.d();
        c20383Vf.f146495b = new C20383Vf.d[]{dVar};
        C20472Z4.a aVarM131710a = this.f146634c.m131710a();
        dVar.f146529b = aVarM131710a.f146890a;
        C20383Vf.d.b bVar = new C20383Vf.d.b();
        dVar.f146530c = bVar;
        bVar.f146565d = 2;
        bVar.f146563b = new C20383Vf.f();
        C20383Vf.f fVar = dVar.f146530c.f146563b;
        long j3 = aVarM131710a.f146891b;
        fVar.f146571b = j3;
        fVar.f146572c = C20711i.m132243a(j3);
        dVar.f146530c.f146564c = this.f146633b.m131968l();
        C20383Vf.d.a aVar = new C20383Vf.d.a();
        dVar.f146531d = new C20383Vf.d.a[]{aVar};
        aVar.f146533b = aVarM131710a.f146892c;
        aVar.f146548q = this.f146638g.m132266a(this.f146632a.m132431n());
        aVar.f146534c = this.f146637f.mo130850b() - aVarM131710a.f146891b;
        aVar.f146535d = f146631h.get(Integer.valueOf(this.f146632a.m132431n())).intValue();
        if (!TextUtils.isEmpty(this.f146632a.m132424g())) {
            aVar.f146536e = this.f146636e.mo130191a(this.f146632a.m132424g());
        }
        if (!TextUtils.isEmpty(this.f146632a.m132433p())) {
            String strM132433p = this.f146632a.m132433p();
            String strMo130191a = this.f146635d.mo130191a(strM132433p);
            if (!TextUtils.isEmpty(strMo130191a)) {
                aVar.f146537f = strMo130191a.getBytes();
            }
            int length = strM132433p.getBytes().length;
            byte[] bArr = aVar.f146537f;
            aVar.f146542k = length - (bArr != null ? bArr.length : 0);
        }
        return AbstractC20603e.m131990a(c20383Vf);
    }
}
