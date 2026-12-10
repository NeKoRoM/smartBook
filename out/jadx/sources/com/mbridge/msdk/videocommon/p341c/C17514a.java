package com.mbridge.msdk.videocommon.p341c;

import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.controller.C16316d;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.same.net.p266f.AbstractC16435d;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.c.a */
/* JADX INFO: loaded from: classes6.dex */
public class C17514a {

    /* JADX INFO: renamed from: a */
    private static final String f127068a = "com.mbridge.msdk.videocommon.c.a";

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m115756a(int i3, int i4, String str) {
        try {
            C16456c c16456c = new C16456c();
            C16458e c16458e = new C16458e();
            c16458e.m112758a(C14170v8.h.f104159W, "2000112");
            c16458e.m112758a("st_net", Integer.valueOf(C16431d.m112589f().f123286s));
            c16458e.m112758a("result", Integer.valueOf(i3));
            c16458e.m112758a("type", Integer.valueOf(i4));
            c16458e.m112758a("url", C16431d.m112589f().f123285r ? C16431d.m112589f().f123245J : C16431d.m112589f().f123244I);
            c16458e.m112758a("reason", str);
            c16456c.m112686a("2000112", c16458e);
            C16457d.m112733a().m112743a("2000112", c16456c);
        } catch (Throwable th) {
            C16489af.m112967b(f127068a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115758a(Context context, final String str, String str2) {
        C16436e c16436e = new C16436e();
        c16436e.m112603a("app_id", str);
        c16436e.m112603a("sign", SameMD5.getMD5(str + str2));
        try {
            C17517a c17517aM115801e = C17518b.m115780a().m115801e();
            if (c17517aM115801e == null) {
                c16436e.m112603a("vtag", "");
            } else {
                String strM115761a = c17517aM115801e.m115761a();
                if (TextUtils.isEmpty(strM115761a)) {
                    strM115761a = "";
                }
                c16436e.m112603a("vtag", strM115761a);
            }
        } catch (Throwable th) {
            C16489af.m112967b(f127068a, th.getMessage());
        }
        new C17515b(context).get(1, C16431d.m112589f().f123244I, c16436e, new AbstractC16435d() { // from class: com.mbridge.msdk.videocommon.c.a.1
            @Override // com.mbridge.msdk.foundation.same.net.p266f.AbstractC16435d
            /* JADX INFO: renamed from: a */
            public final void mo111516a(String str3) {
                C17518b.m115780a().m115790a(false);
                C16489af.m112967b(C17514a.f127068a, str3);
                C17514a.this.m115756a(2, 2, str3);
            }

            @Override // com.mbridge.msdk.foundation.same.net.p266f.AbstractC16435d
            /* JADX INFO: renamed from: a */
            public final void mo111517a(JSONObject jSONObject) {
                try {
                    if (C16494ak.m113040a(jSONObject)) {
                        C17518b.m115780a().m115790a(false);
                        if (jSONObject.optInt("vtag_status", 0) == 1) {
                            String strM115805g = C17518b.m115780a().m115805g(str);
                            if (!TextUtils.isEmpty(strM115805g)) {
                                try {
                                    jSONObject = C16181h.m111482a().m111487a(new JSONObject(strM115805g), jSONObject);
                                } catch (Exception e3) {
                                    C16489af.m112967b(C17514a.f127068a, e3.getMessage());
                                }
                            }
                        }
                        try {
                            jSONObject.put("current_time", System.currentTimeMillis());
                            C17518b.m115780a().m115797c(str, jSONObject.toString());
                        } catch (JSONException e4) {
                            C16489af.m112967b(C17514a.f127068a, e4.getMessage());
                        }
                    } else {
                        C17518b.m115780a().m115804f(str);
                    }
                    C17514a.this.m115756a(1, 2, "");
                } catch (Throwable th2) {
                    C16489af.m112967b(C17514a.f127068a, th2.getMessage());
                }
            }
        }, "setting", ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
        m115756a(3, 2, "");
    }

    /* JADX INFO: renamed from: a */
    public final void m115759a(Context context, final String str, String str2, String str3, final InterfaceC17516c interfaceC17516c) {
        C16436e c16436e = new C16436e();
        c16436e.m112603a("app_id", str);
        c16436e.m112603a("sign", SameMD5.getMD5(str + str2));
        c16436e.m112603a("unit_ids", C14170v8.i.f104246d + str3 + C14170v8.i.f104248e);
        try {
            C17519c c17519cM115803f = C17518b.m115780a().m115803f(str, str3);
            if (c17519cM115803f == null) {
                c16436e.m112603a("vtag", "");
            } else {
                String strM115840j = c17519cM115803f.m115840j();
                if (TextUtils.isEmpty(strM115840j)) {
                    strM115840j = "";
                }
                c16436e.m112603a("vtag", strM115840j);
            }
        } catch (Throwable th) {
            C16489af.m112967b(f127068a, th.getMessage());
        }
        AbstractC16435d abstractC16435d = new AbstractC16435d() { // from class: com.mbridge.msdk.videocommon.c.a.2
            @Override // com.mbridge.msdk.foundation.same.net.p266f.AbstractC16435d
            /* JADX INFO: renamed from: a */
            public final void mo111516a(String str4) {
                try {
                    C17518b.m115780a().m115793b(this.unitId);
                } catch (Exception e3) {
                    C16489af.m112967b(C17514a.f127068a, e3.getMessage());
                }
                if (TextUtils.isEmpty(str4)) {
                    InterfaceC17516c interfaceC17516c2 = interfaceC17516c;
                    if (interfaceC17516c2 != null) {
                        interfaceC17516c2.mo114469b("request error");
                    }
                } else {
                    InterfaceC17516c interfaceC17516c3 = interfaceC17516c;
                    if (interfaceC17516c3 != null) {
                        interfaceC17516c3.mo114469b(str4);
                    }
                }
                C17514a.this.m115756a(2, 3, str4);
            }

            @Override // com.mbridge.msdk.foundation.same.net.p266f.AbstractC16435d
            /* JADX INFO: renamed from: a */
            public final void mo111517a(final JSONObject jSONObject) {
                try {
                    try {
                        C17518b.m115780a().m115793b(this.unitId);
                    } catch (Exception e3) {
                        C16489af.m112967b(C17514a.f127068a, e3.getMessage());
                    }
                    if (C16494ak.m113040a(jSONObject)) {
                        if (jSONObject.optInt("vtag_status", 0) == 1) {
                            String strM115802e = C17518b.m115780a().m115802e(str, this.unitId);
                            if (!TextUtils.isEmpty(strM115802e)) {
                                try {
                                    jSONObject = C16181h.m111482a().m111487a(new JSONObject(strM115802e), jSONObject);
                                } catch (Exception e4) {
                                    C16489af.m112967b(C17514a.f127068a, e4.getMessage());
                                }
                            }
                        }
                        if (C17518b.m115782e(jSONObject.toString())) {
                            jSONObject.put("current_time", System.currentTimeMillis());
                            Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.videocommon.c.a.2.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C17518b c17518bM115780a = C17518b.m115780a();
                                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                    c17518bM115780a.m115788a(str, anonymousClass2.unitId, jSONObject.toString());
                                }
                            };
                            C16316d.m112031a();
                            C16416a.m112553b().execute(runnable);
                            InterfaceC17516c interfaceC17516c2 = interfaceC17516c;
                            if (interfaceC17516c2 != null) {
                                interfaceC17516c2.mo114468a("request success");
                            }
                        } else {
                            InterfaceC17516c interfaceC17516c3 = interfaceC17516c;
                            if (interfaceC17516c3 != null) {
                                interfaceC17516c3.mo114469b("data error");
                            }
                        }
                    } else {
                        C17518b.m115780a().m115798d(str, this.unitId);
                    }
                    C17514a.this.m115756a(1, 3, "");
                } catch (Throwable th2) {
                    C16489af.m112967b(C17514a.f127068a, th2.getMessage());
                }
            }
        };
        abstractC16435d.setUnitId(str3);
        new C17515b(context).get(1, C16431d.m112589f().f123244I, c16436e, abstractC16435d, "setting", ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
        m115756a(3, 3, "");
    }
}
