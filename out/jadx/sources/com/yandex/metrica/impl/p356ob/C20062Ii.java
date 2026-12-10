package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.IParamsCallback;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ii */
/* JADX INFO: loaded from: classes14.dex */
public class C20062Ii implements InterfaceC20112Ki, InterfaceC20494a1 {

    /* JADX INFO: renamed from: j */
    static final Map<EnumC20037Hi, IParamsCallback.Reason> f145393j = Collections.unmodifiableMap(new a());

    /* JADX INFO: renamed from: a */
    private final List<String> f145394a;

    /* JADX INFO: renamed from: b */
    private final C20849n2 f145395b;

    /* JADX INFO: renamed from: c */
    private final C20187Ni f145396c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final Handler f145397d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private C20066Im f145398e;

    /* JADX INFO: renamed from: f */
    private final ResultReceiverC20847n0.a f145399f;

    /* JADX INFO: renamed from: g */
    private final Object f145400g;

    /* JADX INFO: renamed from: h */
    private final Map<InterfaceC21162yi, List<String>> f145401h;

    /* JADX INFO: renamed from: i */
    private Map<String, String> f145402i;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ii$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a extends HashMap<EnumC20037Hi, IParamsCallback.Reason> {
        a() {
            put(EnumC20037Hi.UNKNOWN, IParamsCallback.Reason.UNKNOWN);
            put(EnumC20037Hi.NETWORK, IParamsCallback.Reason.NETWORK);
            put(EnumC20037Hi.PARSE, IParamsCallback.Reason.INVALID_RESPONSE);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ii$b */
    /* JADX INFO: loaded from: classes2.dex */
    class b implements ResultReceiverC20847n0.a {
        b(C20062Ii c20062Ii) {
        }

        @Override // com.yandex.metrica.impl.p356ob.ResultReceiverC20847n0.a
        /* JADX INFO: renamed from: a */
        public void mo130541a(int i3, @NonNull Bundle bundle) {
        }
    }

    public C20062Ii(@NonNull Context context, C20849n2 c20849n2, C19978F9 c19978f9, @NonNull Handler handler) {
        this(c20849n2, new C20187Ni(context, c19978f9), handler);
    }

    @VisibleForTesting
    C20062Ii(C20849n2 c20849n2, @NonNull C20187Ni c20187Ni, @NonNull Handler handler) {
        this.f145394a = Arrays.asList("yandex_mobile_metrica_uuid", "yandex_mobile_metrica_device_id", "appmetrica_device_id_hash", "yandex_mobile_metrica_get_ad_url", "yandex_mobile_metrica_report_ad_url", IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS);
        this.f145400g = new Object();
        this.f145401h = new WeakHashMap();
        this.f145395b = c20849n2;
        this.f145396c = c20187Ni;
        this.f145397d = handler;
        this.f145399f = new b(this);
    }

    /* JADX INFO: renamed from: a */
    private void m130525a(@NonNull InterfaceC21162yi interfaceC21162yi, @NonNull Bundle bundle) {
        EnumC20037Hi enumC20037Hi;
        IParamsCallback.Reason reason;
        if (this.f145401h.containsKey(interfaceC21162yi)) {
            List<String> list = this.f145401h.get(interfaceC21162yi);
            HashMap map = null;
            if (this.f145396c.m130835a((Collection<String>) list)) {
                if (list != null) {
                    map = new HashMap();
                    this.f145396c.m130832a(list, map);
                }
                interfaceC21162yi.onReceive(map);
            } else {
                if (bundle.containsKey("startup_error_key_code")) {
                    int i3 = bundle.getInt("startup_error_key_code");
                    enumC20037Hi = EnumC20037Hi.UNKNOWN;
                    if (i3 == 1) {
                        enumC20037Hi = EnumC20037Hi.NETWORK;
                    } else if (i3 == 2) {
                        enumC20037Hi = EnumC20037Hi.PARSE;
                    }
                } else {
                    enumC20037Hi = null;
                }
                if (enumC20037Hi != null) {
                    reason = null;
                } else if (this.f145396c.m130834a()) {
                    enumC20037Hi = EnumC20037Hi.UNKNOWN;
                    reason = null;
                } else {
                    C20066Im c20066Im = this.f145398e;
                    if (c20066Im != null) {
                        c20066Im.m133569c("Clids error. Passed clids: %s, and clids from server are empty.", this.f145402i);
                    }
                    reason = IParamsCallback.Reason.INCONSISTENT_CLIDS;
                }
                if (reason == null) {
                    Map<EnumC20037Hi, IParamsCallback.Reason> map2 = f145393j;
                    IParamsCallback.Reason reason2 = IParamsCallback.Reason.UNKNOWN;
                    IParamsCallback.Reason reason3 = map2.get(enumC20037Hi);
                    if (reason3 != null) {
                        reason2 = reason3;
                    }
                    reason = reason2;
                }
                if (list != null) {
                    map = new HashMap();
                    this.f145396c.m130832a(list, map);
                }
                interfaceC21162yi.mo132823a(reason, map);
            }
            this.f145401h.remove(interfaceC21162yi);
            if (this.f145401h.isEmpty()) {
                this.f145395b.m132662f();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m130526f() {
        WeakHashMap weakHashMap = new WeakHashMap();
        for (Map.Entry<InterfaceC21162yi, List<String>> entry : this.f145401h.entrySet()) {
            List<String> value = entry.getValue();
            if (this.f145396c.m130835a((Collection<String>) value)) {
                weakHashMap.put(entry.getKey(), value);
            }
        }
        Iterator it = weakHashMap.entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC21162yi interfaceC21162yi = (InterfaceC21162yi) ((Map.Entry) it.next()).getKey();
            if (interfaceC21162yi != null) {
                m130525a(interfaceC21162yi, new Bundle());
            }
        }
        weakHashMap.clear();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20494a1
    /* JADX INFO: renamed from: a */
    public long mo130527a() {
        return this.f145396c.m130840e();
    }

    /* JADX INFO: renamed from: a */
    public void m130528a(@NonNull Bundle bundle, @Nullable InterfaceC21162yi interfaceC21162yi) {
        synchronized (this.f145400g) {
            try {
                this.f145396c.m130829a(bundle);
                m130526f();
                m130526f();
                if (interfaceC21162yi != null) {
                    m130525a(interfaceC21162yi, bundle);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m130529a(IIdentifierCallback iIdentifierCallback, @NonNull List<String> list, @Nullable Map<String, String> map) {
        C20946qi c20946qi = new C20946qi(iIdentifierCallback);
        synchronized (this.f145400g) {
            try {
                this.f145396c.m130833a(map);
                if (this.f145401h.isEmpty()) {
                    this.f145395b.m132663g();
                }
                this.f145401h.put(c20946qi, list);
                if (this.f145396c.m130837b(list)) {
                    this.f145395b.m132650a(list, new ResultReceiverC20847n0(this.f145397d, new C20087Ji(this, c20946qi)), map);
                } else {
                    m130525a(c20946qi, new Bundle());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m130530a(@NonNull C20066Im c20066Im) {
        this.f145398e = c20066Im;
    }

    /* JADX INFO: renamed from: a */
    public void m130531a(@NonNull InterfaceC20090Jl interfaceC20090Jl) {
        this.f145396c.m130830a(interfaceC20090Jl);
    }

    /* JADX INFO: renamed from: a */
    public void m130532a(String str) {
        synchronized (this.f145400g) {
            this.f145395b.m132646a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m130533a(List<String> list) {
        synchronized (this.f145400g) {
            try {
                List<String> listM130836b = this.f145396c.m130836b();
                if (C20345U2.m131423b(list)) {
                    if (!C20345U2.m131423b(listM130836b)) {
                        this.f145396c.m130831a((List<String>) null);
                        this.f145395b.m132649a((List<String>) null);
                    }
                } else if (C20345U2.m131419a(list, listM130836b)) {
                    this.f145395b.m132649a(listM130836b);
                } else {
                    this.f145396c.m130831a(list);
                    this.f145395b.m132649a(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m130534a(Map<String, String> map) {
        if (C20345U2.m131424b(map)) {
            return;
        }
        synchronized (this.f145400g) {
            Map<String, String> mapM133506i = C21166ym.m133506i(map);
            this.f145402i = mapM133506i;
            this.f145395b.m132651a(mapM133506i);
            this.f145396c.m130833a(mapM133506i);
        }
    }

    /* JADX INFO: renamed from: b */
    public String m130535b() {
        return this.f145396c.m130838c();
    }

    /* JADX INFO: renamed from: b */
    public void m130536b(@Nullable String str) {
        synchronized (this.f145400g) {
            this.f145395b.m132656b(str);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public C20428Xa m130537c() {
        return this.f145396c.m130839d();
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public C20065Il m130538d() {
        return this.f145396c.m130841f();
    }

    /* JADX INFO: renamed from: e */
    public String m130539e() {
        return this.f145396c.m130842g();
    }

    /* JADX INFO: renamed from: g */
    public void m130540g() {
        boolean zM130837b;
        synchronized (this.f145400g) {
            try {
                C20187Ni c20187Ni = this.f145396c;
                synchronized (c20187Ni) {
                    zM130837b = c20187Ni.m130837b(Arrays.asList(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS, "appmetrica_device_id_hash", "yandex_mobile_metrica_device_id", "yandex_mobile_metrica_get_ad_url", "yandex_mobile_metrica_report_ad_url", "yandex_mobile_metrica_uuid"));
                }
                if (zM130837b) {
                    Map<String, String> map = this.f145402i;
                    this.f145395b.m132650a(this.f145394a, new ResultReceiverC20847n0(this.f145397d, this.f145399f), map);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
