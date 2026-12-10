package com.json.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.Log;
import com.json.C13439el;
import com.json.C13546ha;
import com.json.C13548hc;
import com.json.C13557hl;
import com.json.C13558hm;
import com.json.C13573i0;
import com.json.C13582i9;
import com.json.C13583ia;
import com.json.C13654k8;
import com.json.C13686l3;
import com.json.C13832nb;
import com.json.C13947qf;
import com.json.C13979ra;
import com.json.C13984rf;
import com.json.C14066sf;
import com.json.C14170v8;
import com.json.C14176ve;
import com.json.C14187vp;
import com.json.C14229wu;
import com.json.C14251xf;
import com.json.C14281y8;
import com.json.C14288yf;
import com.json.EnumC13696ld;
import com.json.HandlerC13511gc;
import com.json.InterfaceC13622jd;
import com.json.InterfaceC13830n9;
import com.json.InterfaceC13867o9;
import com.json.InterfaceC13904p9;
import com.json.MessageToNative;
import com.json.sdk.IronSourceNetwork;
import com.json.sdk.utils.IronSourceStorageUtils;
import com.json.sdk.utils.Logger;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.e */
/* JADX INFO: loaded from: classes14.dex */
public class C14038e implements InterfaceC14034c, InterfaceC14047l {

    /* JADX INFO: renamed from: b */
    private InterfaceC14047l f103096b;

    /* JADX INFO: renamed from: d */
    private CountDownTimer f103098d;

    /* JADX INFO: renamed from: g */
    private final C14176ve f103101g;

    /* JADX INFO: renamed from: h */
    private final C14229wu f103102h;

    /* JADX INFO: renamed from: k */
    private final C13558hm f103105k;

    /* JADX INFO: renamed from: a */
    private final String f103095a = C14038e.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    private C13947qf.b f103097c = C13947qf.b.None;

    /* JADX INFO: renamed from: e */
    private final C13654k8 f103099e = new C13654k8("NativeCommandExecutor");

    /* JADX INFO: renamed from: f */
    private final C13654k8 f103100f = new C13654k8("ControllerCommandsExecutor");

    /* JADX INFO: renamed from: i */
    private final Map<String, InterfaceC14047l.a> f103103i = new HashMap();

    /* JADX INFO: renamed from: j */
    private final Map<String, InterfaceC14047l.b> f103104j = new HashMap();

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$a */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ JSONObject f103106a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC13867o9 f103107b;

        a(JSONObject jSONObject, InterfaceC13867o9 interfaceC13867o9) {
            this.f103106a = jSONObject;
            this.f103107b = interfaceC13867o9;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14038e.this.f103096b != null) {
                C14038e.this.f103096b.mo97955a(this.f103106a, this.f103107b);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$b */
    /* JADX INFO: loaded from: classes12.dex */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C13546ha f103109a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f103110b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC13867o9 f103111c;

        b(C13546ha c13546ha, Map map, InterfaceC13867o9 interfaceC13867o9) {
            this.f103109a = c13546ha;
            this.f103110b = map;
            this.f103111c = interfaceC13867o9;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14038e.this.f103096b != null) {
                C14038e.this.f103096b.mo97945a(this.f103109a, this.f103110b, this.f103111c);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$c */
    /* JADX INFO: loaded from: classes5.dex */
    class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f103113a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f103114b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C13546ha f103115c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ InterfaceC13830n9 f103116d;

        c(String str, String str2, C13546ha c13546ha, InterfaceC13830n9 interfaceC13830n9) {
            this.f103113a = str;
            this.f103114b = str2;
            this.f103115c = c13546ha;
            this.f103116d = interfaceC13830n9;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14038e.this.f103096b != null) {
                C14038e.this.f103096b.mo97950a(this.f103113a, this.f103114b, this.f103115c, this.f103116d);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$d */
    /* JADX INFO: loaded from: classes11.dex */
    class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ JSONObject f103118a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC13830n9 f103119b;

        d(JSONObject jSONObject, InterfaceC13830n9 interfaceC13830n9) {
            this.f103118a = jSONObject;
            this.f103119b = interfaceC13830n9;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14038e.this.f103096b != null) {
                C14038e.this.f103096b.mo97954a(this.f103118a, this.f103119b);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$e */
    class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C13546ha f103121a;

        e(C13546ha c13546ha) {
            this.f103121a = c13546ha;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14038e.this.f103096b != null) {
                C14038e.this.f103096b.mo97943a(this.f103121a);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$f */
    /* JADX INFO: loaded from: classes3.dex */
    class f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C13546ha f103123a;

        f(C13546ha c13546ha) {
            this.f103123a = c13546ha;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14038e.this.f103096b != null) {
                C14038e.this.f103096b.mo97959b(this.f103123a);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$g */
    /* JADX INFO: loaded from: classes12.dex */
    class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C13546ha f103125a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f103126b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC13830n9 f103127c;

        g(C13546ha c13546ha, Map map, InterfaceC13830n9 interfaceC13830n9) {
            this.f103125a = c13546ha;
            this.f103126b = map;
            this.f103127c = interfaceC13830n9;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14038e.this.f103096b != null) {
                C14038e.this.f103096b.mo97944a(this.f103125a, this.f103126b, this.f103127c);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$h */
    /* JADX INFO: loaded from: classes5.dex */
    class h implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC14047l.a f103129a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC14040f.MessageToController f103130b;

        h(InterfaceC14047l.a aVar, InterfaceC14040f.MessageToController messageToController) {
            this.f103129a = aVar;
            this.f103130b = messageToController;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14038e.this.f103096b != null) {
                if (this.f103129a != null) {
                    C14038e.this.f103103i.put(this.f103130b.getMsgId(), this.f103129a);
                }
                C14038e.this.f103096b.mo97946a(this.f103130b, this.f103129a);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$i */
    /* JADX INFO: loaded from: classes11.dex */
    class i implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ JSONObject f103132a;

        i(JSONObject jSONObject) {
            this.f103132a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14038e.this.f103096b != null) {
                C14038e.this.f103096b.mo97961b(this.f103132a);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$j */
    class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14038e.this.f103096b != null) {
                C14038e.this.f103096b.destroy();
                C14038e.this.f103096b = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$k */
    /* JADX INFO: loaded from: classes3.dex */
    class k extends CountDownTimer {
        k(long j3, long j4) {
            super(j3, j4);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.m98226i(C14038e.this.f103095a, "Global Controller Timer Finish");
            C14038e.this.m97933d(C14170v8.c.f104027k);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j3) {
            Logger.m98226i(C14038e.this.f103095a, "Global Controller Timer Tick " + j3);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$l */
    /* JADX INFO: loaded from: classes2.dex */
    class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C14038e.this.mo97891c();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$m */
    /* JADX INFO: loaded from: classes7.dex */
    class m implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f103137a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f103138b;

        m(String str, String str2) {
            this.f103137a = str;
            this.f103138b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C14038e c14038e = C14038e.this;
                c14038e.f103096b = c14038e.m97926b(c14038e.f103102h.m98812b(), C14038e.this.f103102h.m98814d(), C14038e.this.f103102h.m98816f(), C14038e.this.f103102h.m98815e(), C14038e.this.f103102h.m98817g(), C14038e.this.f103102h.m98813c(), this.f103137a, this.f103138b);
                C14038e.this.f103096b.mo97940a();
            } catch (Throwable th) {
                C13582i9.m95343d().m95345a(th);
                C14038e.this.m97933d(Log.getStackTraceString(th));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$n */
    /* JADX INFO: loaded from: classes12.dex */
    class n extends CountDownTimer {
        n(long j3, long j4) {
            super(j3, j4);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.m98226i(C14038e.this.f103095a, "Recovered Controller | Global Controller Timer Finish");
            C14038e.this.m97933d(C14170v8.c.f104027k);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j3) {
            Logger.m98226i(C14038e.this.f103095a, "Recovered Controller | Global Controller Timer Tick " + j3);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$o */
    /* JADX INFO: loaded from: classes11.dex */
    class o implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f103141a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f103142b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C13546ha f103143c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ InterfaceC13904p9 f103144d;

        o(String str, String str2, C13546ha c13546ha, InterfaceC13904p9 interfaceC13904p9) {
            this.f103141a = str;
            this.f103142b = str2;
            this.f103143c = c13546ha;
            this.f103144d = interfaceC13904p9;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14038e.this.f103096b != null) {
                C14038e.this.f103096b.mo97952a(this.f103141a, this.f103142b, this.f103143c, this.f103144d);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$p */
    class p implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ JSONObject f103146a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC13904p9 f103147b;

        p(JSONObject jSONObject, InterfaceC13904p9 interfaceC13904p9) {
            this.f103146a = jSONObject;
            this.f103147b = interfaceC13904p9;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14038e.this.f103096b != null) {
                C14038e.this.f103096b.mo97956a(this.f103146a, this.f103147b);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$q */
    /* JADX INFO: loaded from: classes5.dex */
    class q implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f103149a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f103150b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C13546ha f103151c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ InterfaceC13867o9 f103152d;

        q(String str, String str2, C13546ha c13546ha, InterfaceC13867o9 interfaceC13867o9) {
            this.f103149a = str;
            this.f103150b = str2;
            this.f103151c = c13546ha;
            this.f103152d = interfaceC13867o9;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14038e.this.f103096b != null) {
                C14038e.this.f103096b.mo97951a(this.f103149a, this.f103150b, this.f103151c, this.f103152d);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$r */
    /* JADX INFO: loaded from: classes2.dex */
    class r implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f103154a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC13867o9 f103155b;

        r(String str, InterfaceC13867o9 interfaceC13867o9) {
            this.f103154a = str;
            this.f103155b = interfaceC13867o9;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C14038e.this.f103096b != null) {
                C14038e.this.f103096b.mo97948a(this.f103154a, this.f103155b);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.e$s */
    /* JADX INFO: loaded from: classes3.dex */
    class s implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C13546ha f103157a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f103158b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC13867o9 f103159c;

        s(C13546ha c13546ha, Map map, InterfaceC13867o9 interfaceC13867o9) {
            this.f103157a = c13546ha;
            this.f103158b = map;
            this.f103159c = interfaceC13867o9;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14251xf.m98941a(C14187vp.f104353j, new C14066sf().m98233a(C13832nb.f102301v, this.f103157a.m95105f()).m98233a(C13832nb.f102302w, C14288yf.m99064a(this.f103157a, C13947qf.e.Interstitial)).m98233a(C13832nb.f102303x, Boolean.valueOf(C14288yf.m99067a(this.f103157a))).m98233a(C13832nb.f102267I, Long.valueOf(C13573i0.f100608a.m95276b(this.f103157a.m95107h()))).m98234a());
            if (C14038e.this.f103096b != null) {
                C14038e.this.f103096b.mo97960b(this.f103157a, this.f103158b, this.f103159c);
            }
        }
    }

    public C14038e(Context context, C14281y8 c14281y8, C13583ia c13583ia, C14176ve c14176ve, int i3, JSONObject jSONObject, String str, String str2, C13558hm c13558hm) {
        this.f103105k = c13558hm;
        this.f103101g = c14176ve;
        String networkStorageDir = IronSourceStorageUtils.getNetworkStorageDir(context);
        C13979ra c13979raM97704a = C13979ra.m97704a(networkStorageDir, c14176ve, jSONObject);
        this.f103102h = new C14229wu(context, c14281y8, c13583ia, i3, c13979raM97704a, networkStorageDir);
        m97918a(context, c14281y8, c13583ia, i3, c13979raM97704a, networkStorageDir, str, str2);
    }

    /* JADX INFO: renamed from: a */
    private void m97918a(final Context context, final C14281y8 c14281y8, final C13583ia c13583ia, final int i3, final C13979ra c13979ra, final String str, final String str2, final String str3) {
        int iMo90706a = C13439el.m94407N().mo94420d().mo90706a();
        if (iMo90706a > 0) {
            C14251xf.m98941a(C14187vp.f104343B, new C14066sf().m98233a(C13832nb.f102304y, String.valueOf(iMo90706a)).m98234a());
        }
        m97924a(new Runnable() { // from class: com.ironsource.sdk.controller.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f103466b.m97930c(context, c14281y8, c13583ia, i3, c13979ra, str, str2, str3);
            }
        }, iMo90706a);
        this.f103098d = new k(200000L, 1000L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m97919a(MessageToNative messageToNative) {
        InterfaceC14047l.b bVar = this.f103104j.get(messageToNative.m94924d());
        if (bVar != null) {
            bVar.mo93606a(messageToNative);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m97920a(C13947qf.e eVar, C13546ha c13546ha, String str, String str2) {
        Logger.m98226i(this.f103095a, "recoverWebController for product: " + eVar.toString());
        C14066sf c14066sf = new C14066sf();
        c14066sf.m98233a(C13832nb.f102302w, eVar.toString());
        c14066sf.m98233a(C13832nb.f102301v, c13546ha.m95105f());
        C14251xf.m98941a(C14187vp.f104345b, c14066sf.m98234a());
        this.f103102h.m98821n();
        destroy();
        m97928b(new m(str, str2));
        this.f103098d = new n(200000L, 1000L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m97923a(InterfaceC14040f.CallbackToNative callbackToNative) {
        InterfaceC14047l.a aVarRemove = this.f103103i.remove(callbackToNative.m97972c());
        if (aVarRemove != null) {
            aVarRemove.mo94145a(callbackToNative);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m97924a(Runnable runnable, long j3) {
        C14176ve c14176ve = this.f103101g;
        if (c14176ve != null) {
            c14176ve.m98661d(runnable, j3);
        } else {
            Logger.m98224e(this.f103095a, "mThreadManager = null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public C14057v m97926b(Context context, C14281y8 c14281y8, C13583ia c13583ia, int i3, C13979ra c13979ra, String str, String str2, String str3) throws Throwable {
        C14251xf.m98940a(C14187vp.f104346c);
        C14057v c14057v = new C14057v(context, c13583ia, c14281y8, this, this.f103101g, i3, c13979ra, str, m97935h(), m97936i(), str2, str3);
        C13548hc c13548hc = new C13548hc(context, c13979ra, new HandlerC13511gc(this.f103101g.m98653a()), new C13557hl(c13979ra.m97708a()));
        c14057v.m98165a(new C14056u(context));
        c14057v.m98163a(new C14050o(context));
        c14057v.m98164a(new C14052q(context));
        c14057v.m98161a(new C14044i(context));
        c14057v.m98160a(new C14030a(context));
        c14057v.m98162a(new C14045j(c13979ra.m97708a(), c13548hc));
        c14057v.m98158a(new C13686l3());
        return c14057v;
    }

    /* JADX INFO: renamed from: b */
    private void m97928b(Runnable runnable) {
        m97924a(runnable, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m97930c(Context context, C14281y8 c14281y8, C13583ia c13583ia, int i3, C13979ra c13979ra, String str, String str2, String str3) {
        try {
            C14057v c14057vM97926b = m97926b(context, c14281y8, c13583ia, i3, c13979ra, str, str2, str3);
            this.f103096b = c14057vM97926b;
            c14057vM97926b.mo97940a();
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            m97933d(Log.getStackTraceString(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m97933d(String str) {
        C14251xf.m98941a(C14187vp.f104347d, new C14066sf().m98233a(C13832nb.f102259A, str).m98234a());
        this.f103097c = C13947qf.b.Loading;
        this.f103096b = new C14049n(str, this.f103101g);
        this.f103099e.m95674c();
        this.f103099e.m95671a();
        C14176ve c14176ve = this.f103101g;
        if (c14176ve != null) {
            c14176ve.m98658c(new l());
        }
    }

    /* JADX INFO: renamed from: e */
    private void m97934e(String str) {
        IronSourceNetwork.updateInitFailed(new C13984rf(1001, str));
    }

    /* JADX INFO: renamed from: h */
    private InterfaceC14047l.a m97935h() {
        return new InterfaceC14047l.a() { // from class: com.ironsource.sdk.controller.y
            @Override // com.json.sdk.controller.InterfaceC14047l.a
            /* JADX INFO: renamed from: a */
            public final void mo94145a(InterfaceC14040f.CallbackToNative callbackToNative) {
                this.f103476a.m97923a(callbackToNative);
            }
        };
    }

    /* JADX INFO: renamed from: i */
    private InterfaceC14047l.b m97936i() {
        return new InterfaceC14047l.b() { // from class: com.ironsource.sdk.controller.x
            @Override // com.json.sdk.controller.InterfaceC14047l.b
            /* JADX INFO: renamed from: a */
            public final void mo93606a(MessageToNative messageToNative) {
                this.f103475a.m97919a(messageToNative);
            }
        };
    }

    /* JADX INFO: renamed from: k */
    private void m97937k() {
        Logger.m98226i(this.f103095a, "handleReadyState");
        this.f103097c = C13947qf.b.Ready;
        CountDownTimer countDownTimer = this.f103098d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        m97939m();
        this.f103100f.m95674c();
        this.f103100f.m95671a();
        InterfaceC14047l interfaceC14047l = this.f103096b;
        if (interfaceC14047l != null) {
            interfaceC14047l.mo97963e();
        }
    }

    /* JADX INFO: renamed from: l */
    private boolean m97938l() {
        return C13947qf.b.Ready.equals(this.f103097c);
    }

    /* JADX INFO: renamed from: m */
    private void m97939m() {
        this.f103102h.m98810a(true);
        InterfaceC14047l interfaceC14047l = this.f103096b;
        if (interfaceC14047l != null) {
            interfaceC14047l.mo97953a(this.f103102h.m98818i());
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97940a() {
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97941a(Activity activity) {
        this.f103096b.mo97941a(activity);
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97942a(Context context) {
        InterfaceC14047l interfaceC14047l;
        if (!m97938l() || (interfaceC14047l = this.f103096b) == null) {
            return;
        }
        interfaceC14047l.mo97942a(context);
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97943a(C13546ha c13546ha) {
        this.f103100f.m95672a(new e(c13546ha));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97944a(C13546ha c13546ha, Map<String, String> map, InterfaceC13830n9 interfaceC13830n9) {
        this.f103100f.m95672a(new g(c13546ha, map, interfaceC13830n9));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97945a(C13546ha c13546ha, Map<String, String> map, InterfaceC13867o9 interfaceC13867o9) {
        this.f103100f.m95672a(new b(c13546ha, map, interfaceC13867o9));
    }

    @Override // com.json.InterfaceC13834nd
    /* JADX INFO: renamed from: a */
    public void mo97098a(@NotNull InterfaceC13622jd interfaceC13622jd) {
        C14187vp.a aVar;
        C14066sf c14066sf;
        StringBuilder sb;
        EnumC13696ld strategy = interfaceC13622jd.getStrategy();
        if (strategy == EnumC13696ld.SendEvent) {
            aVar = C14187vp.f104342A;
            c14066sf = new C14066sf();
            sb = new StringBuilder();
        } else {
            if (strategy != EnumC13696ld.NativeController) {
                return;
            }
            C14049n c14049n = new C14049n(interfaceC13622jd.mo95493a(), this.f103101g);
            this.f103096b = c14049n;
            this.f103105k.m95241a(c14049n.mo97965g());
            C14251xf.m98941a(C14187vp.f104347d, new C14066sf().m98233a(C13832nb.f102259A, interfaceC13622jd.mo95493a() + " : strategy: " + strategy).m98234a());
            aVar = C14187vp.f104342A;
            c14066sf = new C14066sf();
            sb = new StringBuilder();
        }
        sb.append(interfaceC13622jd.mo95493a());
        sb.append(" : strategy: ");
        sb.append(strategy);
        C14251xf.m98941a(aVar, c14066sf.m98233a(C13832nb.f102304y, sb.toString()).m98234a());
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97946a(InterfaceC14040f.MessageToController messageToController, @Nullable InterfaceC14047l.a aVar) {
        this.f103100f.m95672a(new h(aVar, messageToController));
    }

    /* JADX INFO: renamed from: a */
    public void m97947a(Runnable runnable) {
        this.f103099e.m95672a(runnable);
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97948a(String str, InterfaceC13867o9 interfaceC13867o9) {
        Logger.m98226i(this.f103095a, "load interstitial");
        this.f103100f.m95672a(new r(str, interfaceC13867o9));
    }

    /* JADX INFO: renamed from: a */
    public void m97949a(String str, InterfaceC14047l.b bVar) {
        this.f103104j.put(str, bVar);
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97950a(String str, String str2, C13546ha c13546ha, InterfaceC13830n9 interfaceC13830n9) {
        if (this.f103102h.m98811a(mo97965g(), this.f103097c)) {
            m97920a(C13947qf.e.Banner, c13546ha, str, str2);
        }
        this.f103100f.m95672a(new c(str, str2, c13546ha, interfaceC13830n9));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97951a(String str, String str2, C13546ha c13546ha, InterfaceC13867o9 interfaceC13867o9) {
        if (this.f103102h.m98811a(mo97965g(), this.f103097c)) {
            m97920a(C13947qf.e.Interstitial, c13546ha, str, str2);
        }
        this.f103100f.m95672a(new q(str, str2, c13546ha, interfaceC13867o9));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97952a(String str, String str2, C13546ha c13546ha, InterfaceC13904p9 interfaceC13904p9) {
        if (this.f103102h.m98811a(mo97965g(), this.f103097c)) {
            m97920a(C13947qf.e.RewardedVideo, c13546ha, str, str2);
        }
        this.f103100f.m95672a(new o(str, str2, c13546ha, interfaceC13904p9));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97953a(JSONObject jSONObject) {
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97954a(JSONObject jSONObject, InterfaceC13830n9 interfaceC13830n9) {
        this.f103100f.m95672a(new d(jSONObject, interfaceC13830n9));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97955a(JSONObject jSONObject, InterfaceC13867o9 interfaceC13867o9) {
        this.f103100f.m95672a(new a(jSONObject, interfaceC13867o9));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97956a(JSONObject jSONObject, InterfaceC13904p9 interfaceC13904p9) {
        this.f103100f.m95672a(new p(jSONObject, interfaceC13904p9));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public boolean mo97957a(String str) {
        if (this.f103096b == null || !m97938l()) {
            return false;
        }
        return this.f103096b.mo97957a(str);
    }

    @Override // com.json.sdk.controller.InterfaceC14034c
    /* JADX INFO: renamed from: b */
    public void mo97889b() {
        Logger.m98226i(this.f103095a, "handleControllerLoaded");
        this.f103097c = C13947qf.b.Loaded;
        this.f103099e.m95674c();
        this.f103099e.m95671a();
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: b */
    public void mo97958b(Context context) {
        InterfaceC14047l interfaceC14047l;
        if (!m97938l() || (interfaceC14047l = this.f103096b) == null) {
            return;
        }
        interfaceC14047l.mo97958b(context);
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: b */
    public void mo97959b(C13546ha c13546ha) {
        this.f103100f.m95672a(new f(c13546ha));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: b */
    public void mo97960b(C13546ha c13546ha, Map<String, String> map, InterfaceC13867o9 interfaceC13867o9) {
        this.f103100f.m95672a(new s(c13546ha, map, interfaceC13867o9));
    }

    @Override // com.json.sdk.controller.InterfaceC14034c
    /* JADX INFO: renamed from: b */
    public void mo97890b(String str) {
        Logger.m98226i(this.f103095a, "handleControllerFailed ");
        C14066sf c14066sf = new C14066sf();
        c14066sf.m98233a(C13832nb.f102259A, str);
        c14066sf.m98233a(C13832nb.f102304y, String.valueOf(this.f103102h.m98819l()));
        C14251xf.m98941a(C14187vp.f104358o, c14066sf.m98234a());
        this.f103102h.m98810a(false);
        m97934e(str);
        if (this.f103098d != null) {
            Logger.m98226i(this.f103095a, "cancel timer mControllerReadyTimer");
            this.f103098d.cancel();
        }
        m97933d(str);
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: b */
    public void mo97961b(JSONObject jSONObject) {
        this.f103100f.m95672a(new i(jSONObject));
    }

    @Override // com.json.sdk.controller.InterfaceC14034c
    /* JADX INFO: renamed from: c */
    public void mo97891c() {
        Logger.m98226i(this.f103095a, "handleControllerReady ");
        this.f103105k.m95241a(mo97965g());
        if (C13947qf.c.Web.equals(mo97965g())) {
            C14251xf.m98941a(C14187vp.f104348e, new C14066sf().m98233a(C13832nb.f102304y, String.valueOf(this.f103102h.m98819l())).m98234a());
            IronSourceNetwork.updateInitSucceeded();
        }
        m97937k();
    }

    @Override // com.json.sdk.controller.InterfaceC14034c
    /* JADX INFO: renamed from: c */
    public void mo97892c(String str) {
        C14251xf.m98941a(C14187vp.f104368y, new C14066sf().m98233a(C13832nb.f102304y, str).m98234a());
        CountDownTimer countDownTimer = this.f103098d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        m97933d(str);
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: d */
    public void mo97962d() {
        InterfaceC14047l interfaceC14047l;
        if (!m97938l() || (interfaceC14047l = this.f103096b) == null) {
            return;
        }
        interfaceC14047l.mo97962d();
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    public void destroy() {
        Logger.m98226i(this.f103095a, "destroy controller");
        CountDownTimer countDownTimer = this.f103098d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        C13654k8 c13654k8 = this.f103100f;
        if (c13654k8 != null) {
            c13654k8.m95673b();
        }
        this.f103098d = null;
        m97928b(new j());
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    @Deprecated
    /* JADX INFO: renamed from: e */
    public void mo97963e() {
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: f */
    public void mo97964f() {
        InterfaceC14047l interfaceC14047l;
        if (!m97938l() || (interfaceC14047l = this.f103096b) == null) {
            return;
        }
        interfaceC14047l.mo97964f();
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: g */
    public C13947qf.c mo97965g() {
        InterfaceC14047l interfaceC14047l = this.f103096b;
        return interfaceC14047l != null ? interfaceC14047l.mo97965g() : C13947qf.c.None;
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC14047l m97966j() {
        return this.f103096b;
    }
}
