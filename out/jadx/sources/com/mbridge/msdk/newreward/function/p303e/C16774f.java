package com.mbridge.msdk.newreward.function.p303e;

import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.p304f.C16778d;
import com.mbridge.msdk.newreward.p288a.p290b.C16667l;
import com.mbridge.msdk.newreward.p288a.p290b.C16668m;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.io.IOException;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.e.f */
/* JADX INFO: loaded from: classes13.dex */
public final class C16774f {

    /* JADX INFO: renamed from: a */
    private String f124916a = C16315c.m112030m().m111997k();

    /* JADX INFO: renamed from: b */
    private String f124917b;

    /* JADX INFO: renamed from: c */
    private int f124918c;

    /* JADX INFO: renamed from: d */
    private C16180g f124919d;

    /* JADX INFO: renamed from: e */
    private C17517a f124920e;

    /* JADX INFO: renamed from: f */
    private C17519c f124921f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m114166a(EnumC16730f enumC16730f, int i3, String str) {
        int i4;
        try {
            C16456c c16456c = new C16456c();
            C16458e c16458e = new C16458e();
            c16458e.m112758a(C14170v8.h.f104159W, "2000112");
            c16458e.m112758a("st_net", Integer.valueOf(C16431d.m112589f().f123286s));
            if (enumC16730f == EnumC16730f.REPORT_SETTING_REQUEST_START) {
                i4 = 3;
            } else if (enumC16730f == EnumC16730f.REPORT_SETTING_REQUEST_SUCCESS) {
                i4 = 1;
            } else {
                i4 = enumC16730f == EnumC16730f.REPORT_SETTING_REQUEST_FAIL ? 2 : 0;
            }
            c16458e.m112758a("result", Integer.valueOf(i4));
            c16458e.m112758a("type", Integer.valueOf(i3));
            c16458e.m112758a("url", C16431d.m112589f().f123285r ? C16431d.m112589f().f123245J : C16431d.m112589f().f123244I);
            c16458e.m112758a("reason", str);
            c16456c.m112686a("2000112", c16458e);
            C16457d.m112733a().m112743a("2000112", c16456c);
        } catch (Throwable th) {
            C16489af.m112967b("SettingModel", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final C17517a m114169a() {
        return this.f124920e;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final void m114170a(Object obj, InterfaceC16657b interfaceC16657b) {
        try {
            if (TextUtils.isEmpty(this.f124917b) && (obj instanceof C16778d)) {
                this.f124917b = ((C16778d) obj).m114179b();
            }
        } catch (Throwable th) {
            C16489af.m112967b("SettingModel", th.getMessage());
        }
        try {
            this.f124919d = C16181h.m111482a().m111485a(this.f124916a);
            C17517a c17517aM115801e = C17518b.m115780a().m115801e();
            this.f124920e = c17517aM115801e;
            if (c17517aM115801e == null) {
                this.f124920e = C17518b.m115780a().m115795c();
            }
            try {
                this.f124921f = C17518b.m115780a().m115803f(this.f124916a, this.f124917b);
            } catch (Exception unused) {
            }
            if (this.f124921f == null) {
                this.f124921f = C17518b.m115780a().m115792b(this.f124918c == 287);
            } else {
                C17518b.m115780a().m115794b(this.f124917b, C17519c.f127097a);
            }
            interfaceC16657b.reqSuccessful(this);
            if (obj instanceof C16778d) {
                C16778d c16778d = (C16778d) obj;
                C17517a c17517a = this.f124920e;
                if (c17517a != null) {
                    if (this.f124920e.m115777i() + c17517a.m115770d() <= System.currentTimeMillis()) {
                        try {
                            new C16667l().mo113592a(c16778d, new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.function.e.f.1
                                @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                                public final void reqFailed(C16309b c16309b) {
                                    C16774f.this.m114166a(EnumC16730f.REPORT_SETTING_REQUEST_FAIL, 2, c16309b.m111952b());
                                }

                                @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                                public final void reqSuccessful(Object obj2) {
                                    if (obj2 instanceof C17517a) {
                                        C16774f.this.f124920e = (C17517a) obj2;
                                    }
                                    C16774f.this.m114166a(EnumC16730f.REPORT_SETTING_REQUEST_SUCCESS, 2, "");
                                }
                            });
                            m114166a(EnumC16730f.REPORT_SETTING_REQUEST_START, 2, "");
                        } catch (IOException e3) {
                            C16489af.m112967b("SettingModel", e3.getMessage());
                        }
                    }
                } else {
                    new C16667l().mo113592a(c16778d, new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.function.e.f.1
                        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                        public final void reqFailed(C16309b c16309b) {
                            C16774f.this.m114166a(EnumC16730f.REPORT_SETTING_REQUEST_FAIL, 2, c16309b.m111952b());
                        }

                        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                        public final void reqSuccessful(Object obj2) {
                            if (obj2 instanceof C17517a) {
                                C16774f.this.f124920e = (C17517a) obj2;
                            }
                            C16774f.this.m114166a(EnumC16730f.REPORT_SETTING_REQUEST_SUCCESS, 2, "");
                        }
                    });
                    m114166a(EnumC16730f.REPORT_SETTING_REQUEST_START, 2, "");
                }
                C17517a c17517a2 = this.f124920e;
                if (c17517a2 != null && this.f124921f != null) {
                    if (this.f124921f.m115868x() + c17517a2.m115772e() > System.currentTimeMillis()) {
                        return;
                    }
                }
                try {
                    new C16668m().mo113592a(c16778d, new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.function.e.f.2
                        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                        public final void reqFailed(C16309b c16309b) {
                            C16774f.this.m114166a(EnumC16730f.REPORT_SETTING_REQUEST_FAIL, 3, c16309b.m111952b());
                        }

                        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                        public final void reqSuccessful(Object obj2) {
                            if (obj2 instanceof C17519c) {
                                C16774f.this.f124921f = (C17519c) obj2;
                            }
                            C17518b c17518bM115780a = C17518b.m115780a();
                            String str = C16774f.this.f124917b;
                            C17519c unused2 = C16774f.this.f124921f;
                            c17518bM115780a.m115794b(str, C17519c.f127097a);
                            C16774f.this.m114166a(EnumC16730f.REPORT_SETTING_REQUEST_SUCCESS, 3, "");
                        }
                    });
                    m114166a(EnumC16730f.REPORT_SETTING_REQUEST_START, 3, "");
                } catch (IOException e4) {
                    C16489af.m112967b("SettingModel", e4.getMessage());
                }
            }
        } catch (Throwable th2) {
            interfaceC16657b.reqFailed(new C16309b(880000, "fetch setting fail : " + th2.getMessage()));
        }
    }

    /* JADX INFO: renamed from: b */
    public final C17519c m114171b() {
        return this.f124921f;
    }
}
