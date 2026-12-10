package com.mbridge.msdk.newreward.function.command;

import com.mbridge.msdk.newreward.function.command.p300a.C16724b;
import com.mbridge.msdk.newreward.function.command.p300a.C16725c;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.c */
/* JADX INFO: loaded from: classes9.dex */
public final class C16727c {

    /* JADX INFO: renamed from: a */
    private AbstractC16722a f124629a;

    /* JADX INFO: renamed from: b */
    private AbstractC16722a f124630b;

    /* JADX INFO: renamed from: a */
    public final Object m113994a(Object obj, EnumC16730f enumC16730f) {
        if (this.f124629a == null) {
            return null;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113992a(obj);
        c16726b.m113991a(enumC16730f);
        return this.f124629a.mo113985a(c16726b).m114026a();
    }

    /* JADX INFO: renamed from: a */
    public final Map m113995a(Object... objArr) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (objArr.length % 2 != 0) {
            return concurrentHashMap;
        }
        for (int i3 = 0; i3 < objArr.length; i3++) {
            if (i3 % 2 == 0) {
                Object obj = objArr[i3];
                Object obj2 = objArr[i3 + 1];
                if (obj == null) {
                    obj = "";
                }
                if (obj2 == null) {
                    obj2 = "";
                }
                concurrentHashMap.put(obj, obj2);
            }
        }
        return concurrentHashMap;
    }

    /* JADX INFO: renamed from: a */
    public final void m113996a(AbstractC16722a abstractC16722a) {
        this.f124629a = abstractC16722a;
    }

    /* JADX INFO: renamed from: a */
    public final void m113997a(Object obj) {
        if (this.f124629a == null) {
            return;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113991a(EnumC16730f.SHOW);
        c16726b.m113992a(obj);
        this.f124629a.mo113985a(c16726b);
    }

    /* JADX INFO: renamed from: a */
    public final void m113998a(Object obj, InterfaceC16657b interfaceC16657b) {
        if (this.f124629a == null) {
            return;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113992a(obj);
        c16726b.m113991a(EnumC16730f.NORMAL_LOAD);
        this.f124629a.mo113986a(c16726b, interfaceC16657b);
    }

    /* JADX INFO: renamed from: a */
    public final void m113999a(Object obj, EnumC16730f enumC16730f, InterfaceC16657b interfaceC16657b) {
        if (this.f124629a == null) {
            return;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113992a(obj);
        c16726b.m113991a(enumC16730f);
        this.f124629a.mo113986a(c16726b, interfaceC16657b);
    }

    /* JADX INFO: renamed from: a */
    public final void m114000a(Object obj, EnumC16730f enumC16730f, Object obj2) {
        C16726b c16726b = new C16726b();
        c16726b.m113992a(obj2);
        c16726b.m113991a(enumC16730f);
        new C16724b(obj).mo113985a(c16726b);
    }

    /* JADX INFO: renamed from: a */
    public final void m114001a(Object obj, String str) {
        if (this.f124630b == null) {
            this.f124630b = new C16725c();
        }
        C16726b c16726b = new C16726b();
        c16726b.m113992a(obj);
        this.f124630b.mo113987a(c16726b, str);
    }

    /* JADX INFO: renamed from: b */
    public final Object m114002b(Object obj) {
        if (this.f124629a == null) {
            return null;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113992a(obj);
        c16726b.m113991a(EnumC16730f.CANDIDATE_LOAD_ACTION);
        return this.f124629a.mo113985a(c16726b).m114026a();
    }

    /* JADX INFO: renamed from: b */
    public final Object m114003b(Object obj, EnumC16730f enumC16730f) {
        if (this.f124629a == null) {
            return Boolean.FALSE;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113991a(enumC16730f);
        c16726b.m113992a(obj);
        return this.f124629a.mo113985a(c16726b).m114026a();
    }

    /* JADX INFO: renamed from: b */
    public final void m114004b(AbstractC16722a abstractC16722a) {
        if (this.f124630b == null) {
            this.f124630b = abstractC16722a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m114005b(Object obj, InterfaceC16657b interfaceC16657b) {
        if (this.f124629a == null) {
            return;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113992a(obj);
        c16726b.m113991a(EnumC16730f.SMART_LOAD);
        this.f124629a.mo113986a(c16726b, interfaceC16657b);
    }

    /* JADX INFO: renamed from: c */
    public final Object m114006c(Object obj, EnumC16730f enumC16730f) {
        if (this.f124629a == null) {
            return Boolean.FALSE;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113991a(enumC16730f);
        c16726b.m113992a(obj);
        return this.f124629a.mo113985a(c16726b).m114026a();
    }

    /* JADX INFO: renamed from: c */
    public final void m114007c(Object obj) throws MBridgeError {
        if (this.f124629a == null) {
            return;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113991a(EnumC16730f.CHECK_CAMPAIGN);
        c16726b.m113992a(obj);
        C16729e c16729eMo113985a = this.f124629a.mo113985a(c16726b);
        if (!c16729eMo113985a.m114029b()) {
            throw ((MBridgeError) c16729eMo113985a.m114026a());
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m114008c(Object obj, InterfaceC16657b interfaceC16657b) {
        if (this.f124629a == null) {
            return;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113992a(obj);
        c16726b.m113991a((EnumC16730f) ((Map) obj).get("command_type"));
        this.f124629a.mo113986a(c16726b, interfaceC16657b);
    }

    /* JADX INFO: renamed from: d */
    public final Object m114009d(Object obj, EnumC16730f enumC16730f) {
        if (this.f124630b == null) {
            return null;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113991a(enumC16730f);
        c16726b.m113992a(obj);
        return this.f124630b.mo113985a(c16726b).m114026a();
    }

    /* JADX INFO: renamed from: d */
    public final void m114010d(Object obj) throws MBridgeError {
        if (this.f124629a == null) {
            return;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113991a(EnumC16730f.CHECK_CAMPAIGN_EXCLUDE_INS);
        c16726b.m113992a(obj);
        C16729e c16729eMo113985a = this.f124629a.mo113985a(c16726b);
        if (!c16729eMo113985a.m114029b()) {
            throw ((MBridgeError) c16729eMo113985a.m114026a());
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m114011d(Object obj, InterfaceC16657b interfaceC16657b) {
        if (this.f124630b == null) {
            return;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113992a(obj);
        c16726b.m113991a((EnumC16730f) ((Map) obj).get("command_type"));
        this.f124630b.mo113986a(c16726b, interfaceC16657b);
    }

    /* JADX INFO: renamed from: e */
    public final Object m114012e(Object obj, EnumC16730f enumC16730f) {
        if (this.f124630b == null) {
            return null;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113991a(enumC16730f);
        c16726b.m113992a(obj);
        return this.f124630b.mo113985a(c16726b).m114026a();
    }

    /* JADX INFO: renamed from: e */
    public final void m114013e(Object obj) {
        if (this.f124629a == null) {
            return;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113992a(obj);
        c16726b.m113991a(EnumC16730f.HANDLER_ALREADY_INSTALL_CAMPAIGN);
        this.f124629a.mo113985a(c16726b);
    }

    /* JADX INFO: renamed from: e */
    public final void m114014e(Object obj, InterfaceC16657b interfaceC16657b) {
        if (this.f124630b == null) {
            return;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113991a((EnumC16730f) ((Map) obj).get("command_type"));
        c16726b.m113992a(obj);
        this.f124630b.mo113986a(c16726b, interfaceC16657b);
    }

    /* JADX INFO: renamed from: f */
    public final Object m114015f(Object obj, EnumC16730f enumC16730f) {
        if (this.f124630b == null) {
            return null;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113991a(enumC16730f);
        c16726b.m113992a(obj);
        return this.f124630b.mo113985a(c16726b).m114026a();
    }

    /* JADX INFO: renamed from: f */
    public final void m114016f(Object obj) {
        C16726b c16726b = new C16726b();
        c16726b.m113992a(obj);
        c16726b.m113991a(EnumC16730f.START_LOAD_CHECK);
        this.f124629a.mo113985a(c16726b);
    }

    /* JADX INFO: renamed from: g */
    public final Object m114017g(Object obj, EnumC16730f enumC16730f) {
        if (this.f124630b == null) {
            return null;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113991a(enumC16730f);
        c16726b.m113992a(obj);
        return this.f124630b.mo113985a(c16726b).m114026a();
    }

    /* JADX INFO: renamed from: h */
    public final Object m114018h(Object obj, EnumC16730f enumC16730f) {
        if (this.f124630b == null) {
            return null;
        }
        C16726b c16726b = new C16726b();
        c16726b.m113991a(enumC16730f);
        c16726b.m113992a(obj);
        return this.f124630b.mo113985a(c16726b).m114026a();
    }

    /* JADX INFO: renamed from: i */
    public final Object m114019i(Object obj, EnumC16730f enumC16730f) {
        if (this.f124630b == null) {
            this.f124630b = new C16725c();
        }
        C16726b c16726b = new C16726b();
        c16726b.m113991a(enumC16730f);
        c16726b.m113992a(obj);
        return this.f124630b.mo113985a(c16726b).m114026a();
    }
}
