package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.S */
/* JADX INFO: loaded from: classes5.dex */
public class C20292S extends C20766k0 {

    /* JADX INFO: renamed from: q */
    private HashMap<a, Integer> f146242q;

    /* JADX INFO: renamed from: r */
    private InterfaceC20242Pn<String> f146243r;

    /* JADX INFO: renamed from: s */
    private InterfaceC20242Pn<String> f146244s;

    /* JADX INFO: renamed from: t */
    private InterfaceC20242Pn<String> f146245t;

    /* JADX INFO: renamed from: u */
    private InterfaceC20242Pn<byte[]> f146246u;

    /* JADX INFO: renamed from: v */
    private InterfaceC20242Pn<String> f146247v;

    /* JADX INFO: renamed from: w */
    private InterfaceC20242Pn<String> f146248w;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.S$a */
    /* JADX INFO: loaded from: classes3.dex */
    public enum a {
        NAME,
        VALUE,
        USER_INFO
    }

    @VisibleForTesting
    public C20292S(@NonNull C20066Im c20066Im) {
        this.f146242q = new HashMap<>();
        m131266a(c20066Im);
    }

    public C20292S(String str, String str2, int i3, int i4, @NonNull C20066Im c20066Im) {
        this.f146242q = new HashMap<>();
        m131266a(c20066Im);
        this.f147786b = m131269h(str);
        this.f147785a = m131268g(str2);
        this.f147789e = i3;
        this.f147790f = i4;
    }

    public C20292S(String str, String str2, int i3, @NonNull C20066Im c20066Im) {
        this(str, str2, i3, 0, c20066Im);
    }

    public C20292S(byte[] bArr, @Nullable String str, int i3, @NonNull C20066Im c20066Im) {
        this.f146242q = new HashMap<>();
        m131266a(c20066Im);
        mo131273a(bArr);
        this.f147785a = m131268g(str);
        this.f147789e = i3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    static C20766k0 m131265a(@Nullable String str, @NonNull C20066Im c20066Im) {
        C20292S c20292s = new C20292S(c20066Im);
        c20292s.f147789e = EnumC20767k1.EVENT_TYPE_SET_USER_PROFILE_ID.m132437b();
        return super.mo131275d(c20292s.f146247v.mo130191a(str));
    }

    /* JADX INFO: renamed from: a */
    private void m131266a(@NonNull C20066Im c20066Im) {
        this.f146243r = new C20192Nn(1000, "event name", c20066Im);
        this.f146244s = new C20167Mn(245760, "event value", c20066Im);
        this.f146245t = new C20167Mn(1024000, "event extended value", c20066Im);
        this.f146246u = new C19942Dn(245760, "event value bytes", c20066Im);
        this.f146247v = new C20192Nn(200, "user profile id", c20066Im);
        this.f146248w = new C20192Nn(10000, "UserInfo", c20066Im);
    }

    /* JADX INFO: renamed from: a */
    private void m131267a(@Nullable String str, @Nullable String str2, a aVar) {
        if (C20711i.m132253a(str, str2)) {
            this.f146242q.put(aVar, Integer.valueOf(C20196O2.m130864c(str).length - C20196O2.m130864c(str2).length));
        } else {
            this.f146242q.remove(aVar);
        }
        m131271t();
    }

    /* JADX INFO: renamed from: g */
    private String m131268g(@Nullable String str) {
        String strMo130191a = this.f146243r.mo130191a(str);
        m131267a(str, strMo130191a, a.NAME);
        return strMo130191a;
    }

    /* JADX INFO: renamed from: h */
    private String m131269h(String str) {
        String strMo130191a = this.f146244s.mo130191a(str);
        m131267a(str, strMo130191a, a.VALUE);
        return strMo130191a;
    }

    /* JADX INFO: renamed from: r */
    public static C20766k0 m131270r() {
        C20766k0 c20766k0 = new C20766k0();
        c20766k0.f147789e = EnumC20767k1.EVENT_TYPE_SEND_USER_PROFILE.m132437b();
        return c20766k0;
    }

    /* JADX INFO: renamed from: t */
    private void m131271t() {
        this.f147792h = 0;
        Iterator<Integer> it = this.f146242q.values().iterator();
        while (it.hasNext()) {
            this.f147792h += it.next().intValue();
        }
    }

    /* JADX INFO: renamed from: a */
    public C20292S m131272a(@NonNull HashMap<a, Integer> map) {
        this.f146242q = map;
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20766k0
    /* JADX INFO: renamed from: a */
    public final C20766k0 mo131273a(@Nullable byte[] bArr) {
        byte[] bArrMo130191a = this.f146246u.mo130191a(bArr);
        a aVar = a.VALUE;
        if (bArr.length != bArrMo130191a.length) {
            this.f146242q.put(aVar, Integer.valueOf(bArr.length - bArrMo130191a.length));
        } else {
            this.f146242q.remove(aVar);
        }
        m131271t();
        return super.mo131273a(bArrMo130191a);
    }

    @Override // com.yandex.metrica.impl.p356ob.C20766k0
    /* JADX INFO: renamed from: b */
    public C20766k0 mo131274b(String str) {
        String strMo130191a = this.f146243r.mo130191a(str);
        m131267a(str, strMo130191a, a.NAME);
        this.f147785a = strMo130191a;
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20766k0
    @NonNull
    /* JADX INFO: renamed from: d */
    public C20766k0 mo131275d(@Nullable String str) {
        return super.mo131275d(this.f146247v.mo130191a(str));
    }

    @Override // com.yandex.metrica.impl.p356ob.C20766k0
    /* JADX INFO: renamed from: e */
    public C20766k0 mo131276e(String str) {
        String strMo130191a = this.f146248w.mo130191a(str);
        m131267a(str, strMo130191a, a.USER_INFO);
        return super.mo131276e(strMo130191a);
    }

    @Override // com.yandex.metrica.impl.p356ob.C20766k0
    /* JADX INFO: renamed from: f */
    public C20766k0 mo131277f(String str) {
        String strMo130191a = this.f146244s.mo130191a(str);
        m131267a(str, strMo130191a, a.VALUE);
        this.f147786b = strMo130191a;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C20292S m131278i(@NonNull String str) {
        String strMo130191a = this.f146245t.mo130191a(str);
        m131267a(str, strMo130191a, a.VALUE);
        this.f147786b = strMo130191a;
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: s */
    public HashMap<a, Integer> m131279s() {
        return this.f146242q;
    }
}
