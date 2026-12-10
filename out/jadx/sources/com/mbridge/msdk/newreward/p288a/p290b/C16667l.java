package com.mbridge.msdk.newreward.p288a.p290b;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.net.C16425d;
import com.mbridge.msdk.foundation.same.net.C16427e;
import com.mbridge.msdk.foundation.same.net.InterfaceC16421b;
import com.mbridge.msdk.foundation.same.net.p261a.C16420a;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.newreward.function.common.MBridgeTaskManager;
import com.mbridge.msdk.newreward.function.p296c.p298b.C16690d;
import com.mbridge.msdk.newreward.function.p296c.p298b.C16692f;
import com.mbridge.msdk.newreward.function.p296c.p298b.C16694h;
import com.mbridge.msdk.newreward.function.p296c.p298b.InterfaceC16691e;
import com.mbridge.msdk.newreward.function.p304f.C16778d;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.tracker.network.AbstractC17179u;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.l */
/* JADX INFO: loaded from: classes9.dex */
public final class C16667l implements InterfaceC16656a {

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.l$a */
    /* JADX INFO: loaded from: classes12.dex */
    private static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private final C16309b f124327a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC16657b f124328b;

        public a(C16309b c16309b, InterfaceC16657b interfaceC16657b) {
            this.f124327a = c16309b;
            this.f124328b = interfaceC16657b;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C16309b c16309b;
            InterfaceC16657b interfaceC16657b = this.f124328b;
            if (interfaceC16657b == null || (c16309b = this.f124327a) == null) {
                return;
            }
            interfaceC16657b.reqFailed(c16309b);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.l$b */
    /* JADX INFO: loaded from: classes3.dex */
    private static class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private JSONObject f124329a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC16657b f124330b;

        public b(JSONObject jSONObject, InterfaceC16657b interfaceC16657b) {
            this.f124329a = jSONObject;
            this.f124330b = interfaceC16657b;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C17517a c17517aM115760a;
            if (this.f124330b == null || this.f124329a == null) {
                return;
            }
            try {
                String strM111997k = C16315c.m112030m().m111997k();
                if (C16494ak.m113040a(this.f124329a)) {
                    JSONObject jSONObjectOptJSONObject = this.f124329a.optJSONObject("data");
                    this.f124329a = jSONObjectOptJSONObject;
                    if (jSONObjectOptJSONObject != null) {
                        if (jSONObjectOptJSONObject.optInt("vtag_status", 0) == 1) {
                            String strM115805g = C17518b.m115780a().m115805g(strM111997k);
                            if (!TextUtils.isEmpty(strM115805g)) {
                                this.f124329a = C16181h.m111482a().m111487a(new JSONObject(strM115805g), this.f124329a);
                            }
                        }
                        this.f124329a.put("current_time", System.currentTimeMillis());
                        C17518b.m115780a().m115797c(strM111997k, this.f124329a.toString());
                        c17517aM115760a = C17517a.m115760a(this.f124329a.toString());
                    }
                    this.f124330b.reqSuccessful(c17517aM115760a);
                }
                C17518b.m115780a().m115804f(strM111997k);
                c17517aM115760a = null;
                this.f124330b.reqSuccessful(c17517aM115760a);
            } catch (Throwable th) {
                C16489af.m112967b("ReqRewardSettingService", th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.l$c */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class c implements InterfaceC16421b<JSONObject>, InterfaceC16691e {

        /* JADX INFO: renamed from: a */
        private final InterfaceC16657b f124331a;

        public c(InterfaceC16657b interfaceC16657b) {
            this.f124331a = interfaceC16657b;
        }

        @Override // com.mbridge.msdk.newreward.function.p296c.p298b.InterfaceC16691e
        /* JADX INFO: renamed from: a */
        public final void mo113618a(AbstractC17179u<JSONObject> abstractC17179u, C16690d c16690d) {
            C17518b.m115780a().m115790a(false);
            MBridgeTaskManager.commonExecute(new a(new C16309b(880002, c16690d.m113946a()), this.f124331a));
        }

        @Override // com.mbridge.msdk.newreward.function.p296c.p298b.InterfaceC16691e
        /* JADX INFO: renamed from: a */
        public final void mo113619a(JSONObject jSONObject, AbstractC17179u<JSONObject> abstractC17179u) {
            C17518b.m115780a().m115790a(false);
            MBridgeTaskManager.commonExecute(new b(jSONObject, this.f124331a));
        }

        @Override // com.mbridge.msdk.foundation.same.net.InterfaceC16421b
        public final void onError(C16420a c16420a) {
            C17518b.m115780a().m115790a(false);
            MBridgeTaskManager.commonExecute(new a(new C16309b(880002, c16420a.getMessage()), this.f124331a));
        }

        @Override // com.mbridge.msdk.foundation.same.net.InterfaceC16421b
        public final void onSuccess(C16425d<JSONObject> c16425d) {
            C17518b.m115780a().m115790a(false);
            MBridgeTaskManager.commonExecute(new b(c16425d.f123207c, this.f124331a));
        }
    }

    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16656a
    /* JADX INFO: renamed from: a */
    public final void mo113592a(Object obj, InterfaceC16657b interfaceC16657b) throws IOException {
        int iM112597d;
        if (obj == null) {
            throw new IOException("ReqRewardSettingService doReq: params is null");
        }
        C16778d c16778d = (C16778d) obj;
        c16778d.m114180b(C16694h.f124558a);
        if (C17518b.m115780a().m115799d()) {
            return;
        }
        C17518b.m115780a().m115790a(true);
        try {
            C17517a c17517aM115801e = C17518b.m115780a().m115801e();
            c16778d.m114181b(c17517aM115801e == null ? "" : c17517aM115801e.m115761a());
        } catch (Throwable th) {
            C16489af.m112967b("ReqRewardSettingService", th.getMessage());
        }
        try {
            String str = C16431d.m112589f().f123285r ? C16431d.m112589f().f123245J : C16431d.m112589f().f123244I;
            if (C16431d.m112589f().f123285r) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uri", str);
                jSONObject.put("data", c16778d.m114183d());
                C16427e.m112570a().m112573a(C16431d.m112589f().f123279l, C16431d.m112589f().f123283p, jSONObject.toString(), true, new c(interfaceC16657b));
                return;
            }
            C16694h c16694h = new C16694h(str);
            c16694h.m113954a(c16778d.m114182c());
            c16694h.m113952a((InterfaceC16691e) new c(interfaceC16657b));
            byte[] bArrM114782p = c16694h.m114782p();
            int length = bArrM114782p != null ? bArrM114782p.length : 0;
            HashMap map = new HashMap();
            map.put(C16436e.f123303h, String.valueOf(length));
            c16694h.m113954a((Map<String, String>) map);
            if (bArrM114782p != null && (iM112597d = C16431d.m112589f().m112597d()) > 0 && length > iM112597d) {
                c16694h.m114758a(1);
                c16694h.m113953a("Content-Type", "application/x-www-form-urlencoded");
            }
            C16692f.m113947a().m113951a(c16694h);
        } catch (Exception e3) {
            throw new IOException(e3);
        }
    }
}
