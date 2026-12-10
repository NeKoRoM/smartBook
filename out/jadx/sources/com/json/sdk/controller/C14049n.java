package com.json.sdk.controller;

import android.app.Activity;
import android.content.Context;
import com.json.C13546ha;
import com.json.C13582i9;
import com.json.C13947qf;
import com.json.C14176ve;
import com.json.InterfaceC13830n9;
import com.json.InterfaceC13867o9;
import com.json.InterfaceC13904p9;
import com.json.mediationsdk.logger.IronLog;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.n */
/* JADX INFO: loaded from: classes8.dex */
public class C14049n implements InterfaceC14047l {

    /* JADX INFO: renamed from: a */
    private final C14176ve f103215a;

    /* JADX INFO: renamed from: b */
    private final String f103216b;

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.n$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC14047l.a f103217a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC14040f.MessageToController f103218b;

        a(InterfaceC14047l.a aVar, InterfaceC14040f.MessageToController messageToController) {
            this.f103217a = aVar;
            this.f103218b = messageToController;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f103217a == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", false);
                jSONObject.put("reason", C14049n.this.f103216b);
                this.f103217a.mo94145a(new InterfaceC14040f.CallbackToNative(this.f103218b.getMsgId(), jSONObject));
            } catch (JSONException e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.n$b */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC13904p9 f103220a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C13546ha f103221b;

        b(InterfaceC13904p9 interfaceC13904p9, C13546ha c13546ha) {
            this.f103220a = interfaceC13904p9;
            this.f103221b = c13546ha;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f103220a.mo96150a(C13947qf.e.RewardedVideo, this.f103221b.m95107h(), C14049n.this.f103216b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.n$c */
    /* JADX INFO: loaded from: classes.dex */
    class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC13904p9 f103223a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ JSONObject f103224b;

        c(InterfaceC13904p9 interfaceC13904p9, JSONObject jSONObject) {
            this.f103223a = interfaceC13904p9;
            this.f103224b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f103223a.mo97392d(this.f103224b.optString("demandSourceName"), C14049n.this.f103216b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.n$d */
    /* JADX INFO: loaded from: classes12.dex */
    class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC13867o9 f103226a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C13546ha f103227b;

        d(InterfaceC13867o9 interfaceC13867o9, C13546ha c13546ha) {
            this.f103226a = interfaceC13867o9;
            this.f103227b = c13546ha;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f103226a.mo96150a(C13947qf.e.Interstitial, this.f103227b.m95107h(), C14049n.this.f103216b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.n$e */
    /* JADX INFO: loaded from: classes5.dex */
    class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC13867o9 f103229a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f103230b;

        e(InterfaceC13867o9 interfaceC13867o9, String str) {
            this.f103229a = interfaceC13867o9;
            this.f103230b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f103229a.mo97209c(this.f103230b, C14049n.this.f103216b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.n$f */
    /* JADX INFO: loaded from: classes3.dex */
    class f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC13867o9 f103232a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C13546ha f103233b;

        f(InterfaceC13867o9 interfaceC13867o9, C13546ha c13546ha) {
            this.f103232a = interfaceC13867o9;
            this.f103233b = c13546ha;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f103232a.mo97209c(this.f103233b.m95107h(), C14049n.this.f103216b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.n$g */
    /* JADX INFO: loaded from: classes.dex */
    class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC13867o9 f103235a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ JSONObject f103236b;

        g(InterfaceC13867o9 interfaceC13867o9, JSONObject jSONObject) {
            this.f103235a = interfaceC13867o9;
            this.f103236b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f103235a.mo97208b(this.f103236b.optString("demandSourceName"), C14049n.this.f103216b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.n$h */
    class h implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC13867o9 f103238a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C13546ha f103239b;

        h(InterfaceC13867o9 interfaceC13867o9, C13546ha c13546ha) {
            this.f103238a = interfaceC13867o9;
            this.f103239b = c13546ha;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f103238a.mo97208b(this.f103239b.m95107h(), C14049n.this.f103216b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.n$i */
    /* JADX INFO: loaded from: classes5.dex */
    class i implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC13830n9 f103241a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f103242b;

        i(InterfaceC13830n9 interfaceC13830n9, Map map) {
            this.f103241a = interfaceC13830n9;
            this.f103242b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f103241a.mo97093a((String) this.f103242b.get("demandSourceName"), C14049n.this.f103216b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.n$j */
    /* JADX INFO: loaded from: classes11.dex */
    class j implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC13830n9 f103244a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ JSONObject f103245b;

        j(InterfaceC13830n9 interfaceC13830n9, JSONObject jSONObject) {
            this.f103244a = interfaceC13830n9;
            this.f103245b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f103244a.mo97093a(this.f103245b.optString("demandSourceName"), C14049n.this.f103216b);
        }
    }

    C14049n(String str, C14176ve c14176ve) {
        this.f103215a = c14176ve;
        this.f103216b = str;
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97940a() {
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97941a(Activity activity) {
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97942a(Context context) {
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97943a(C13546ha c13546ha) {
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97944a(C13546ha c13546ha, Map<String, String> map, InterfaceC13830n9 interfaceC13830n9) {
        if (interfaceC13830n9 != null) {
            m98009a(new i(interfaceC13830n9, map));
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97945a(C13546ha c13546ha, Map<String, String> map, InterfaceC13867o9 interfaceC13867o9) {
        if (interfaceC13867o9 != null) {
            m98009a(new h(interfaceC13867o9, c13546ha));
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97946a(InterfaceC14040f.MessageToController messageToController, @Nullable InterfaceC14047l.a aVar) {
        m98009a(new a(aVar, messageToController));
    }

    /* JADX INFO: renamed from: a */
    void m98009a(Runnable runnable) {
        C14176ve c14176ve = this.f103215a;
        if (c14176ve != null) {
            c14176ve.m98658c(runnable);
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97948a(String str, InterfaceC13867o9 interfaceC13867o9) {
        if (interfaceC13867o9 != null) {
            m98009a(new e(interfaceC13867o9, str));
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97950a(String str, String str2, C13546ha c13546ha, InterfaceC13830n9 interfaceC13830n9) {
        if (interfaceC13830n9 != null) {
            interfaceC13830n9.mo96150a(C13947qf.e.Banner, c13546ha.m95107h(), this.f103216b);
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97951a(String str, String str2, C13546ha c13546ha, InterfaceC13867o9 interfaceC13867o9) {
        if (interfaceC13867o9 != null) {
            m98009a(new d(interfaceC13867o9, c13546ha));
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97952a(String str, String str2, C13546ha c13546ha, InterfaceC13904p9 interfaceC13904p9) {
        if (interfaceC13904p9 != null) {
            m98009a(new b(interfaceC13904p9, c13546ha));
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97953a(JSONObject jSONObject) {
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97954a(JSONObject jSONObject, InterfaceC13830n9 interfaceC13830n9) {
        if (interfaceC13830n9 != null) {
            m98009a(new j(interfaceC13830n9, jSONObject));
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97955a(JSONObject jSONObject, InterfaceC13867o9 interfaceC13867o9) {
        if (interfaceC13867o9 != null) {
            m98009a(new g(interfaceC13867o9, jSONObject));
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97956a(JSONObject jSONObject, InterfaceC13904p9 interfaceC13904p9) {
        if (interfaceC13904p9 != null) {
            m98009a(new c(interfaceC13904p9, jSONObject));
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public boolean mo97957a(String str) {
        return false;
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: b */
    public void mo97958b(Context context) {
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: b */
    public void mo97959b(C13546ha c13546ha) {
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: b */
    public void mo97960b(C13546ha c13546ha, Map<String, String> map, InterfaceC13867o9 interfaceC13867o9) {
        if (interfaceC13867o9 != null) {
            m98009a(new f(interfaceC13867o9, c13546ha));
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: b */
    public void mo97961b(JSONObject jSONObject) {
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: d */
    public void mo97962d() {
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    public void destroy() {
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: e */
    public void mo97963e() {
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: f */
    public void mo97964f() {
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: g */
    public C13947qf.c mo97965g() {
        return C13947qf.c.Native;
    }
}
