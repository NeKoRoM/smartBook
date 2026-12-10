package com.p346my.target;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.n4 */
/* JADX INFO: loaded from: classes4.dex */
public class C17926n4 implements InterfaceC18120y4, C18057u5.a {

    /* JADX INFO: renamed from: a */
    public final C18132z0 f128572a;

    /* JADX INFO: renamed from: b */
    public final C18121y5 f128573b;

    /* JADX INFO: renamed from: c */
    public final C18057u5 f128574c;

    /* JADX INFO: renamed from: d */
    public final WeakReference f128575d;

    /* JADX INFO: renamed from: e */
    public final Context f128576e;

    /* JADX INFO: renamed from: f */
    public final Handler f128577f;

    /* JADX INFO: renamed from: g */
    public final c f128578g;

    /* JADX INFO: renamed from: h */
    public final C17836i f128579h;

    /* JADX INFO: renamed from: i */
    public String f128580i;

    /* JADX INFO: renamed from: j */
    public Integer f128581j;

    /* JADX INFO: renamed from: k */
    public C17785f f128582k;

    /* JADX INFO: renamed from: l */
    public C18137z5 f128583l;

    /* JADX INFO: renamed from: m */
    public InterfaceC18120y4.a f128584m;

    /* JADX INFO: renamed from: n */
    public C18087w3 f128585n;

    /* JADX INFO: renamed from: o */
    public boolean f128586o;

    /* JADX INFO: renamed from: p */
    public long f128587p;

    /* JADX INFO: renamed from: q */
    public long f128588q;

    /* JADX INFO: renamed from: r */
    public boolean f128589r;

    /* JADX INFO: renamed from: s */
    public boolean f128590s;

    /* JADX INFO: renamed from: t */
    public C18089w5 f128591t;

    /* JADX INFO: renamed from: com.my.target.n4$a */
    /* JADX INFO: loaded from: classes9.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C17926n4.this.m117395g();
        }
    }

    /* JADX INFO: renamed from: com.my.target.n4$b */
    /* JADX INFO: loaded from: classes14.dex */
    public class b implements C17751d.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC17715b f128593a;

        public b(AbstractC17715b abstractC17715b) {
            this.f128593a = abstractC17715b;
        }

        @Override // com.p346my.target.C17751d.a
        /* JADX INFO: renamed from: a */
        public void mo116641a(Context context) {
            InterfaceC18120y4.a aVar = C17926n4.this.f128584m;
            if (aVar != null) {
                aVar.mo116422a(this.f128593a, context);
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.n4$c */
    /* JADX INFO: loaded from: classes.dex */
    public static class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C18132z0 f128595a;

        public c(C18132z0 c18132z0) {
            this.f128595a = c18132z0;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC17864ja.m117087a("InterstitialMraidPresenter$ShowCloseButtonRunnable: Banner became just closeable");
            this.f128595a.setCloseVisible(true);
        }
    }

    public C17926n4(Context context) {
        this(C18057u5.m118007b("interstitial"), new Handler(Looper.getMainLooper()), new C18132z0(context), context);
    }

    public C17926n4(C18057u5 c18057u5, Handler handler, C18132z0 c18132z0, Context context) {
        this.f128590s = true;
        this.f128591t = C18089w5.m118158b();
        this.f128574c = c18057u5;
        this.f128576e = context.getApplicationContext();
        this.f128577f = handler;
        this.f128572a = c18132z0;
        this.f128575d = context instanceof Activity ? new WeakReference((Activity) context) : new WeakReference(null);
        this.f128580i = MRAIDCommunicatorUtil.STATES_LOADING;
        this.f128573b = C18121y5.m118322e();
        c18132z0.setOnCloseListener(new C18132z0.a() { // from class: com.my.target.bd
            @Override // com.p346my.target.C18132z0.a
            /* JADX INFO: renamed from: c */
            public final void mo116539c() {
                this.f127908a.m117396h();
            }
        });
        this.f128578g = new c(c18132z0);
        this.f128579h = new C17836i(context);
        c18057u5.m118011a(this);
    }

    /* JADX INFO: renamed from: a */
    public static C17926n4 m117370a(Context context) {
        return new C17926n4(context);
    }

    /* JADX INFO: renamed from: a */
    private void m117371a(long j3) {
        this.f128577f.removeCallbacks(this.f128578g);
        this.f128588q = System.currentTimeMillis();
        this.f128577f.postDelayed(this.f128578g, j3);
    }

    /* JADX INFO: renamed from: a */
    private void m117372a(AbstractC17715b abstractC17715b) {
        C17732c adChoices = abstractC17715b.getAdChoices();
        if (adChoices == null) {
            this.f128579h.setVisibility(8);
            return;
        }
        if (this.f128579h.getParent() != null) {
            return;
        }
        int iM117156a = C17881ka.m117156a(10, this.f128576e);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(iM117156a, iM117156a, iM117156a, iM117156a);
        this.f128572a.addView(this.f128579h, layoutParams);
        this.f128579h.setImageBitmap(adChoices.m116544c().getBitmap());
        this.f128579h.setOnClickListener(new a());
        List listM116541a = adChoices.m116541a();
        if (listM116541a == null) {
            return;
        }
        C17785f c17785fM116745a = C17785f.m116745a(listM116541a, new C17821h1());
        this.f128582k = c17785fM116745a;
        c17785fM116745a.m116748a(new b(abstractC17715b));
    }

    /* JADX INFO: renamed from: c */
    private void m117373c(String str) {
        C18087w3 c18087w3;
        AbstractC17864ja.m117087a("InterstitialMraidPresenter: MRAID state set to " + str);
        this.f128580i = str;
        this.f128574c.m118025e(str);
        if (MRAIDCommunicatorUtil.STATES_HIDDEN.equals(str)) {
            AbstractC17864ja.m117087a("InterstitialMraidPresenter: Mraid on close");
            InterfaceC18120y4.a aVar = this.f128584m;
            if (aVar == null || (c18087w3 = this.f128585n) == null) {
                return;
            }
            aVar.mo116425b(c18087w3, this.f128576e);
        }
    }

    /* JADX INFO: renamed from: i */
    private boolean m117374i() {
        C18137z5 c18137z5;
        Activity activity = (Activity) this.f128575d.get();
        if (activity == null || (c18137z5 = this.f128583l) == null) {
            return false;
        }
        return C17881ka.m117166a(activity, c18137z5);
    }

    /* JADX INFO: renamed from: l */
    private void m117375l() {
        DisplayMetrics displayMetrics = this.f128576e.getResources().getDisplayMetrics();
        this.f128573b.m118324a(displayMetrics.widthPixels, displayMetrics.heightPixels);
        this.f128573b.m118327b(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
        this.f128573b.m118325a(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
        this.f128573b.m118329c(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    @Override // com.p346my.target.InterfaceC17956o4
    /* JADX INFO: renamed from: a */
    public void mo116978a() {
        this.f128586o = false;
        C18137z5 c18137z5 = this.f128583l;
        if (c18137z5 != null) {
            c18137z5.m116903e();
        }
        long j3 = this.f128587p;
        if (j3 > 0) {
            m117371a(j3);
        }
    }

    @Override // com.p346my.target.InterfaceC18120y4
    /* JADX INFO: renamed from: a */
    public void mo116979a(int i3) {
        C18137z5 c18137z5;
        this.f128577f.removeCallbacks(this.f128578g);
        if (!this.f128586o) {
            this.f128586o = true;
            if (i3 <= 0 && (c18137z5 = this.f128583l) != null) {
                c18137z5.m118402a(true);
            }
        }
        ViewParent parent = this.f128572a.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f128572a);
        }
        this.f128574c.m118009a();
        C18137z5 c18137z6 = this.f128583l;
        if (c18137z6 != null) {
            c18137z6.m116895a(i3);
            this.f128583l = null;
        }
        this.f128572a.removeAllViews();
    }

    @Override // com.p346my.target.C18057u5.a
    /* JADX INFO: renamed from: a */
    public void mo117376a(Uri uri) {
        InterfaceC18120y4.a aVar = this.f128584m;
        if (aVar != null) {
            aVar.mo116424a(this.f128585n, uri.toString(), 1, this.f128572a.getContext());
        }
    }

    @Override // com.p346my.target.InterfaceC18120y4
    /* JADX INFO: renamed from: a */
    public void mo116982a(C17807g4 c17807g4, C18087w3 c18087w3) {
        this.f128585n = c18087w3;
        long allowCloseDelay = (long) (c18087w3.getAllowCloseDelay() * 1000.0f);
        this.f128587p = allowCloseDelay;
        if (allowCloseDelay > 0) {
            this.f128572a.setCloseVisible(false);
            AbstractC17864ja.m117087a("InterstitialMraidPresenter: Banner will be allowed to close in " + this.f128587p + " millis");
            m117371a(this.f128587p);
        } else {
            AbstractC17864ja.m117087a("InterstitialMraidPresenter: Banner is allowed to close");
            this.f128572a.setCloseVisible(true);
        }
        String source = c18087w3.getSource();
        if (source != null) {
            m117388b(source);
        }
        m117372a(c18087w3);
    }

    @Override // com.p346my.target.C18057u5.a
    /* JADX INFO: renamed from: a */
    public void mo117377a(C18057u5 c18057u5, WebView webView) {
        C18087w3 c18087w3;
        this.f128580i = "default";
        m117375l();
        ArrayList arrayList = new ArrayList();
        if (m117374i()) {
            arrayList.add("'inlineVideo'");
        }
        arrayList.add("'vpaid'");
        c18057u5.m118016a(arrayList);
        c18057u5.m118024d("interstitial");
        c18057u5.m118017a(c18057u5.m118022c());
        m117373c("default");
        c18057u5.m118023d();
        c18057u5.m118012a(this.f128573b);
        InterfaceC18120y4.a aVar = this.f128584m;
        if (aVar == null || (c18087w3 = this.f128585n) == null) {
            return;
        }
        aVar.mo116423a(c18087w3, this.f128572a);
        this.f128584m.mo116584a(webView);
    }

    @Override // com.p346my.target.InterfaceC18120y4
    /* JADX INFO: renamed from: a */
    public void mo116983a(InterfaceC18120y4.a aVar) {
        this.f128584m = aVar;
    }

    @Override // com.p346my.target.C18057u5.a
    /* JADX INFO: renamed from: a */
    public void mo117378a(boolean z2) {
        this.f128574c.m118017a(z2);
    }

    @Override // com.p346my.target.C18057u5.a
    /* JADX INFO: renamed from: a */
    public boolean mo117379a(float f3, float f4) {
        InterfaceC18120y4.a aVar;
        C18087w3 c18087w3;
        if (!this.f128589r) {
            this.f128574c.m118015a("playheadEvent", "Calling VPAID command before VPAID init");
            return false;
        }
        if (f3 < 0.0f || f4 < 0.0f || (aVar = this.f128584m) == null || (c18087w3 = this.f128585n) == null) {
            return true;
        }
        aVar.mo116586a(c18087w3, f3, f4, this.f128576e);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m117380a(int i3, int i4) {
        return (i3 & i4) != 0;
    }

    @Override // com.p346my.target.C18057u5.a
    /* JADX INFO: renamed from: a */
    public boolean mo117381a(int i3, int i4, int i5, int i6, boolean z2, int i7) {
        AbstractC17864ja.m117087a("InterstitialMraidPresenter: SetResizeProperties method not used with interstitials");
        return false;
    }

    @Override // com.p346my.target.C18057u5.a
    /* JADX INFO: renamed from: a */
    public boolean mo117382a(ConsoleMessage consoleMessage, C18057u5 c18057u5) {
        AbstractC17864ja.m117087a("InterstitialMraidPresenter: Console message - " + consoleMessage.message());
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m117383a(C18089w5 c18089w5) {
        if ("none".equals(c18089w5.toString())) {
            return true;
        }
        Activity activity = (Activity) this.f128575d.get();
        if (activity == null) {
            return false;
        }
        try {
            ActivityInfo activityInfo = activity.getPackageManager().getActivityInfo(new ComponentName(activity, activity.getClass()), 0);
            int i3 = activityInfo.screenOrientation;
            if (i3 != -1) {
                return i3 == c18089w5.m118159a();
            }
            return m117380a(activityInfo.configChanges, 128) && m117380a(activityInfo.configChanges, 1024);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.p346my.target.C18057u5.a
    /* JADX INFO: renamed from: a */
    public boolean mo117384a(String str) {
        if (!this.f128589r) {
            this.f128574c.m118015a("vpaidEvent", "Calling VPAID command before VPAID init");
            return false;
        }
        InterfaceC18120y4.a aVar = this.f128584m;
        boolean z2 = aVar != null;
        C18087w3 c18087w3 = this.f128585n;
        if ((c18087w3 != null) & z2) {
            aVar.mo116587a(c18087w3, str, this.f128576e);
        }
        return true;
    }

    @Override // com.p346my.target.C18057u5.a
    /* JADX INFO: renamed from: a */
    public boolean mo117385a(String str, JsResult jsResult) {
        AbstractC17864ja.m117087a("InterstitialMraidPresenter: JS Alert - " + str);
        jsResult.confirm();
        return true;
    }

    @Override // com.p346my.target.C18057u5.a
    /* JADX INFO: renamed from: a */
    public boolean mo117386a(boolean z2, C18089w5 c18089w5) {
        if (m117383a(c18089w5)) {
            this.f128590s = z2;
            this.f128591t = c18089w5;
            return m117394f();
        }
        this.f128574c.m118015a("setOrientationProperties", "Unable to force orientation to " + c18089w5);
        return false;
    }

    @Override // com.p346my.target.C18057u5.a
    /* JADX INFO: renamed from: b */
    public void mo117387b() {
        m117375l();
    }

    /* JADX INFO: renamed from: b */
    public void m117388b(String str) {
        C18137z5 c18137z5 = new C18137z5(this.f128576e);
        this.f128583l = c18137z5;
        this.f128574c.m118013a(c18137z5);
        this.f128572a.addView(this.f128583l, new FrameLayout.LayoutParams(-1, -1));
        this.f128574c.m118026f(str);
    }

    /* JADX INFO: renamed from: b */
    public boolean m117389b(int i3) {
        Activity activity = (Activity) this.f128575d.get();
        if (activity != null && m117383a(this.f128591t)) {
            if (this.f128581j == null) {
                this.f128581j = Integer.valueOf(activity.getRequestedOrientation());
            }
            activity.setRequestedOrientation(i3);
            return true;
        }
        this.f128574c.m118015a("setOrientationProperties", "Attempted to lock orientation to unsupported value: " + this.f128591t.toString());
        return false;
    }

    @Override // com.p346my.target.C18057u5.a
    /* JADX INFO: renamed from: b */
    public boolean mo117390b(Uri uri) {
        AbstractC17864ja.m117087a("InterstitialMraidPresenter: Expand method not used with interstitials");
        return false;
    }

    @Override // com.p346my.target.C18057u5.a
    /* JADX INFO: renamed from: c */
    public void mo117391c() {
        m117396h();
    }

    @Override // com.p346my.target.C18057u5.a
    /* JADX INFO: renamed from: d */
    public void mo117392d() {
        this.f128589r = true;
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public void destroy() {
        mo116979a(0);
    }

    @Override // com.p346my.target.C18057u5.a
    /* JADX INFO: renamed from: e */
    public boolean mo117393e() {
        AbstractC17864ja.m117087a("InterstitialMraidPresenter: Resize method not used with interstitials");
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m117394f() {
        if (!"none".equals(this.f128591t.toString())) {
            return m117389b(this.f128591t.m118159a());
        }
        if (this.f128590s) {
            m117397k();
            return true;
        }
        Activity activity = (Activity) this.f128575d.get();
        if (activity != null) {
            return m117389b(C17881ka.m117157a(activity));
        }
        this.f128574c.m118015a("setOrientationProperties", "Unable to set MRAID expand orientation to 'none'; expected passed in Activity Context.");
        return false;
    }

    /* JADX INFO: renamed from: g */
    public void m117395g() {
        C17732c adChoices;
        C18087w3 c18087w3 = this.f128585n;
        if (c18087w3 == null || (adChoices = c18087w3.getAdChoices()) == null) {
            return;
        }
        C17785f c17785f = this.f128582k;
        if (c17785f == null || !c17785f.m116749b()) {
            Activity activity = (Activity) this.f128575d.get();
            if (c17785f == null || activity == null) {
                AbstractC17891l3.m117209a(adChoices.m116543b(), this.f128576e);
            } else {
                c17785f.m116747a(activity);
            }
        }
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public View getCloseButton() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public void m117396h() {
        if (this.f128583l == null || MRAIDCommunicatorUtil.STATES_LOADING.equals(this.f128580i) || MRAIDCommunicatorUtil.STATES_HIDDEN.equals(this.f128580i)) {
            return;
        }
        m117397k();
        if ("default".equals(this.f128580i)) {
            this.f128572a.setVisibility(4);
            m117373c(MRAIDCommunicatorUtil.STATES_HIDDEN);
        }
    }

    @Override // com.p346my.target.InterfaceC17956o4
    /* JADX INFO: renamed from: j */
    public View mo116988j() {
        return this.f128572a;
    }

    /* JADX INFO: renamed from: k */
    public void m117397k() {
        Integer num;
        Activity activity = (Activity) this.f128575d.get();
        if (activity != null && (num = this.f128581j) != null) {
            activity.setRequestedOrientation(num.intValue());
        }
        this.f128581j = null;
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public void pause() {
        this.f128586o = true;
        C18137z5 c18137z5 = this.f128583l;
        if (c18137z5 != null) {
            c18137z5.m118402a(false);
        }
        this.f128577f.removeCallbacks(this.f128578g);
        if (this.f128588q > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f128588q;
            if (jCurrentTimeMillis > 0) {
                long j3 = this.f128587p;
                if (jCurrentTimeMillis < j3) {
                    this.f128587p = j3 - jCurrentTimeMillis;
                    return;
                }
            }
            this.f128587p = 0L;
        }
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public void stop() {
        this.f128586o = true;
        C18137z5 c18137z5 = this.f128583l;
        if (c18137z5 != null) {
            c18137z5.m118402a(false);
        }
    }
}
