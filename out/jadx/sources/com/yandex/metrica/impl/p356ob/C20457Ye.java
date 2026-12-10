package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yandex.metrica.C21198k;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ye */
/* JADX INFO: loaded from: classes2.dex */
public class C20457Ye {

    /* JADX INFO: renamed from: g */
    private static Map<EnumC20169N0, Integer> f146835g;

    /* JADX INFO: renamed from: h */
    private static final C20457Ye f146836h;

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20619ef f146837a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC20835mf f146838b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20382Ve f146839c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceC20482Ze f146840d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final InterfaceC20592df f146841e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final InterfaceC20646ff f146842f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ye$b */
    /* JADX INFO: loaded from: classes3.dex */
    public static class b {

        /* JADX INFO: renamed from: a */
        @NonNull
        private InterfaceC20619ef f146843a;

        /* JADX INFO: renamed from: b */
        @NonNull
        private InterfaceC20835mf f146844b;

        /* JADX INFO: renamed from: c */
        @NonNull
        private InterfaceC20382Ve f146845c;

        /* JADX INFO: renamed from: d */
        @NonNull
        private InterfaceC20482Ze f146846d;

        /* JADX INFO: renamed from: e */
        @NonNull
        private InterfaceC20592df f146847e;

        /* JADX INFO: renamed from: f */
        @NonNull
        private InterfaceC20646ff f146848f;

        private b(@NonNull C20457Ye c20457Ye) {
            this.f146843a = c20457Ye.f146837a;
            this.f146844b = c20457Ye.f146838b;
            this.f146845c = c20457Ye.f146839c;
            this.f146846d = c20457Ye.f146840d;
            this.f146847e = c20457Ye.f146841e;
            this.f146848f = c20457Ye.f146842f;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public b m131675a(@NonNull InterfaceC20382Ve interfaceC20382Ve) {
            this.f146845c = interfaceC20382Ve;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public b m131676a(@NonNull InterfaceC20482Ze interfaceC20482Ze) {
            this.f146846d = interfaceC20482Ze;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public b m131677a(@NonNull InterfaceC20592df interfaceC20592df) {
            this.f146847e = interfaceC20592df;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public b m131678a(@NonNull InterfaceC20619ef interfaceC20619ef) {
            this.f146843a = interfaceC20619ef;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public b m131679a(@NonNull InterfaceC20646ff interfaceC20646ff) {
            this.f146848f = interfaceC20646ff;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public b m131680a(@NonNull InterfaceC20835mf interfaceC20835mf) {
            this.f146844b = interfaceC20835mf;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C20457Ye m131681a() {
            return new C20457Ye(this);
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(EnumC20169N0.FIRST_OCCURRENCE, 1);
        map.put(EnumC20169N0.NON_FIRST_OCCURENCE, 0);
        map.put(EnumC20169N0.UNKNOWN, -1);
        f146835g = Collections.unmodifiableMap(map);
        f146836h = new C20457Ye(new C20754jf(), new C20781kf(), new C20673gf(), new C20727if(), new C20508af(), new C20536bf());
    }

    private C20457Ye(@NonNull b bVar) {
        this(bVar.f146843a, bVar.f146844b, bVar.f146845c, bVar.f146846d, bVar.f146847e, bVar.f146848f);
    }

    private C20457Ye(@NonNull InterfaceC20619ef interfaceC20619ef, @NonNull InterfaceC20835mf interfaceC20835mf, @NonNull InterfaceC20382Ve interfaceC20382Ve, @NonNull InterfaceC20482Ze interfaceC20482Ze, @NonNull InterfaceC20592df interfaceC20592df, @NonNull InterfaceC20646ff interfaceC20646ff) {
        this.f146837a = interfaceC20619ef;
        this.f146838b = interfaceC20835mf;
        this.f146839c = interfaceC20382Ve;
        this.f146840d = interfaceC20482Ze;
        this.f146841e = interfaceC20592df;
        this.f146842f = interfaceC20646ff;
    }

    /* JADX INFO: renamed from: a */
    public static b m131660a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public static C20457Ye m131662b() {
        return f146836h;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20383Vf.d.a m131668a(@NonNull C20432Xe c20432Xe, @NonNull C20756jh c20756jh) {
        C20383Vf.d.a.C28383a c28383a;
        int iM131697a;
        C20383Vf.d.a aVar = new C20383Vf.d.a();
        C20383Vf.d.a.b bVarMo131293a = this.f146842f.mo131293a(c20432Xe.f146758o, c20432Xe.f146759p, c20432Xe.f146752i, c20432Xe.f146751h);
        C20383Vf.b bVarMo131172a = this.f146841e.mo131172a(c20432Xe.f146750g);
        String str = c20432Xe.f146756m;
        try {
            if (TextUtils.isEmpty(str)) {
                c28383a = null;
            } else {
                C21198k c21198kM132247a = C20711i.m132247a(str);
                c28383a = new C20383Vf.d.a.C28383a();
                if (!TextUtils.isEmpty(c21198kM132247a.m133585f())) {
                    c28383a.f146556b = c21198kM132247a.m133585f();
                }
                if (!TextUtils.isEmpty(c21198kM132247a.m133583d())) {
                    c28383a.f146557c = c21198kM132247a.m133583d();
                }
                if (!C20345U2.m131424b(c21198kM132247a.m133580a())) {
                    c28383a.f146558d = C21166ym.m133504g(c21198kM132247a.m133580a());
                }
            }
        } catch (Throwable unused) {
        }
        if (bVarMo131293a != null) {
            aVar.f146539h = bVarMo131293a;
        }
        if (bVarMo131172a != null) {
            aVar.f146538g = bVarMo131172a;
        }
        String strMo131369a = this.f146837a.mo131369a(c20432Xe.f146744a);
        if (strMo131369a != null) {
            aVar.f146536e = strMo131369a;
        }
        aVar.f146537f = this.f146838b.mo131022a(c20432Xe, c20756jh);
        String str2 = c20432Xe.f146755l;
        if (str2 != null) {
            aVar.f146540i = str2;
        }
        if (c28383a != null) {
            aVar.f146541j = c28383a;
        }
        Integer numMo131716a = this.f146840d.mo131716a(c20432Xe);
        if (numMo131716a != null) {
            aVar.f146535d = numMo131716a.intValue();
        }
        Integer num = c20432Xe.f146746c;
        if (num != null) {
            aVar.f146533b = num.intValue();
        }
        Integer num2 = c20432Xe.f146747d;
        if (num2 != null) {
            aVar.f146547p = num2.intValue();
        }
        Integer num3 = c20432Xe.f146748e;
        if (num3 != null) {
            aVar.f146548q = num3.intValue();
        }
        Long l2 = c20432Xe.f146749f;
        if (l2 != null) {
            aVar.f146534c = l2.longValue();
        }
        Integer num4 = c20432Xe.f146757n;
        if (num4 != null) {
            aVar.f146542k = num4.intValue();
        }
        aVar.f146543l = this.f146839c.mo131482a(c20432Xe.f146761r);
        String str3 = c20432Xe.f146750g;
        if (str3 != null) {
            try {
                iM131697a = new C21016t7().m131697a(Boolean.valueOf(new C21166ym.a(str3).getBoolean("enabled")));
            } catch (Throwable unused2) {
                iM131697a = -1;
            }
        } else {
            iM131697a = -1;
        }
        aVar.f146544m = iM131697a;
        String str4 = c20432Xe.f146760q;
        if (str4 != null) {
            aVar.f146545n = str4.getBytes();
        }
        EnumC20169N0 enumC20169N0 = c20432Xe.f146762s;
        Integer num5 = enumC20169N0 != null ? f146835g.get(enumC20169N0) : null;
        if (num5 != null) {
            aVar.f146546o = num5.intValue();
        }
        C20143M.b.a aVar2 = c20432Xe.f146763t;
        if (aVar2 != null) {
            aVar.f146549r = C20579d2.m131903a(aVar2);
        }
        C20405Wc.a aVar3 = c20432Xe.f146764u;
        int iM131904a = aVar3 != null ? C20579d2.m131904a(aVar3) : 3;
        Integer num6 = c20432Xe.f146765v;
        if (num6 != null) {
            aVar.f146551t = num6.intValue();
        }
        aVar.f146550s = iM131904a;
        Integer num7 = c20432Xe.f146766w;
        aVar.f146552u = num7 == null ? 0 : num7.intValue();
        EnumC20044I0 enumC20044I0 = c20432Xe.f146767x;
        if (enumC20044I0 != null) {
            aVar.f146553v = enumC20044I0.f145345a;
        }
        Boolean bool = c20432Xe.f146768y;
        if (bool != null) {
            aVar.f146554w = bool.booleanValue();
        }
        Integer num8 = c20432Xe.f146769z;
        if (num8 != null) {
            aVar.f146555x = num8.intValue();
        }
        return aVar;
    }
}
