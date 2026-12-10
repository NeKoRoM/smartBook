package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.p346my.target.common.models.ImageData;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.i4 */
/* JADX INFO: loaded from: classes4.dex */
public class C17841i4 implements C17769e0.a, InterfaceC18120y4 {

    /* JADX INFO: renamed from: a */
    public final C17769e0 f128236a;

    /* JADX INFO: renamed from: b */
    public final C17907m2 f128237b;

    /* JADX INFO: renamed from: c */
    public final FrameLayout f128238c;

    /* JADX INFO: renamed from: d */
    public final Handler f128239d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e */
    public final C17836i f128240e;

    /* JADX INFO: renamed from: f */
    public e f128241f;

    /* JADX INFO: renamed from: g */
    public d f128242g;

    /* JADX INFO: renamed from: h */
    public InterfaceC18120y4.a f128243h;

    /* JADX INFO: renamed from: i */
    public long f128244i;

    /* JADX INFO: renamed from: j */
    public long f128245j;

    /* JADX INFO: renamed from: k */
    public C18087w3 f128246k;

    /* JADX INFO: renamed from: l */
    public long f128247l;

    /* JADX INFO: renamed from: m */
    public long f128248m;

    /* JADX INFO: renamed from: n */
    public C17785f f128249n;

    /* JADX INFO: renamed from: com.my.target.i4$a */
    /* JADX INFO: loaded from: classes5.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C17841i4.this.m116985c();
        }
    }

    /* JADX INFO: renamed from: com.my.target.i4$b */
    /* JADX INFO: loaded from: classes5.dex */
    public class b implements C17751d.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC17715b f128251a;

        public b(AbstractC17715b abstractC17715b) {
            this.f128251a = abstractC17715b;
        }

        @Override // com.p346my.target.C17751d.a
        /* JADX INFO: renamed from: a */
        public void mo116641a(Context context) {
            InterfaceC18120y4.a aVar = C17841i4.this.f128243h;
            if (aVar != null) {
                aVar.mo116422a(this.f128251a, context);
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.i4$c */
    public static class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final C17841i4 f128253a;

        public c(C17841i4 c17841i4) {
            this.f128253a = c17841i4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InterfaceC18120y4.a aVarM116987d = this.f128253a.m116987d();
            C17841i4 c17841i4 = this.f128253a;
            C18087w3 c18087w3 = c17841i4.f128246k;
            if (aVarM116987d == null || c18087w3 == null) {
                return;
            }
            aVarM116987d.mo116425b(c18087w3, c17841i4.f128238c.getContext());
        }
    }

    /* JADX INFO: renamed from: com.my.target.i4$d */
    /* JADX INFO: loaded from: classes7.dex */
    public static class d implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C17841i4 f128254a;

        public d(C17841i4 c17841i4) {
            this.f128254a = c17841i4;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC18120y4.a aVarM116987d = this.f128254a.m116987d();
            if (aVarM116987d != null) {
                aVarM116987d.mo116589b(this.f128254a.f128238c.getContext());
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.i4$e */
    /* JADX INFO: loaded from: classes10.dex */
    public static class e implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C17907m2 f128255a;

        public e(C17907m2 c17907m2) {
            this.f128255a = c17907m2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC17864ja.m117087a("InterstitialHtmlPresenter: Banner became just closeable");
            this.f128255a.setVisibility(0);
        }
    }

    public C17841i4(Context context) {
        C17769e0 c17769e0 = new C17769e0(context);
        this.f128236a = c17769e0;
        C17907m2 c17907m2 = new C17907m2(context);
        this.f128237b = c17907m2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f128238c = frameLayout;
        c17907m2.setContentDescription("Close");
        C17881ka.m117172b(c17907m2, "close_button");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388613;
        c17907m2.setVisibility(8);
        c17907m2.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 1;
        c17769e0.setLayoutParams(layoutParams2);
        frameLayout.addView(c17769e0);
        if (c17907m2.getParent() == null) {
            frameLayout.addView(c17907m2);
        }
        Bitmap bitmapM116819a = AbstractC17803g0.m116819a(C17881ka.m117180e(context).m117183b(28));
        if (bitmapM116819a != null) {
            c17907m2.m117307a(bitmapM116819a, false);
        }
        C17836i c17836i = new C17836i(context);
        this.f128240e = c17836i;
        int iM117156a = C17881ka.m117156a(10, context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.setMargins(iM117156a, iM117156a, iM117156a, iM117156a);
        frameLayout.addView(c17836i, layoutParams3);
    }

    /* JADX INFO: renamed from: a */
    public static C17841i4 m116977a(Context context) {
        return new C17841i4(context);
    }

    @Override // com.p346my.target.InterfaceC17956o4
    /* JADX INFO: renamed from: a */
    public void mo116978a() {
        long j3 = this.f128245j;
        if (j3 > 0) {
            m116980a(j3);
        }
        long j4 = this.f128248m;
        if (j4 > 0) {
            m116984b(j4);
        }
    }

    @Override // com.p346my.target.InterfaceC18120y4
    /* JADX INFO: renamed from: a */
    public void mo116979a(int i3) {
        this.f128236a.m116699b("window.playerDestroy && window.playerDestroy();");
        this.f128238c.removeView(this.f128236a);
        this.f128236a.m116895a(i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m116980a(long j3) {
        e eVar = this.f128241f;
        if (eVar == null) {
            return;
        }
        this.f128239d.removeCallbacks(eVar);
        this.f128244i = System.currentTimeMillis();
        this.f128239d.postDelayed(this.f128241f, j3);
    }

    @Override // com.p346my.target.C17769e0.a
    /* JADX INFO: renamed from: a */
    public void mo116703a(WebView webView) {
        InterfaceC18120y4.a aVar = this.f128243h;
        if (aVar != null) {
            aVar.mo116584a(webView);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116981a(AbstractC17715b abstractC17715b) {
        C17732c adChoices = abstractC17715b.getAdChoices();
        if (adChoices == null) {
            this.f128240e.setVisibility(8);
            return;
        }
        this.f128240e.setImageBitmap(adChoices.m116544c().getBitmap());
        this.f128240e.setOnClickListener(new a());
        List listM116541a = adChoices.m116541a();
        if (listM116541a == null) {
            return;
        }
        C17785f c17785fM116745a = C17785f.m116745a(listM116541a, new C17821h1());
        this.f128249n = c17785fM116745a;
        c17785fM116745a.m116748a(new b(abstractC17715b));
    }

    @Override // com.p346my.target.InterfaceC18120y4
    /* JADX INFO: renamed from: a */
    public void mo116982a(C17807g4 c17807g4, C18087w3 c18087w3) {
        this.f128246k = c18087w3;
        this.f128236a.setBannerWebViewListener(this);
        String source = c18087w3.getSource();
        if (source == null) {
            m116986c("failed to load, null source");
            return;
        }
        this.f128236a.setData(source);
        this.f128236a.setForceMediaPlayback(c18087w3.getForceMediaPlayback());
        ImageData closeIcon = c18087w3.getCloseIcon();
        if (closeIcon != null) {
            this.f128237b.m117307a(closeIcon.getBitmap(), false);
        }
        this.f128237b.setOnClickListener(new c(this));
        if (c18087w3.getAllowCloseDelay() > 0.0f) {
            AbstractC17864ja.m117087a("InterstitialHtmlPresenter: Banner will be allowed to close in " + c18087w3.getAllowCloseDelay() + " seconds");
            this.f128241f = new e(this.f128237b);
            long allowCloseDelay = (long) (c18087w3.getAllowCloseDelay() * 1000.0f);
            this.f128245j = allowCloseDelay;
            m116980a(allowCloseDelay);
        } else {
            AbstractC17864ja.m117087a("InterstitialHtmlPresenter: Banner is allowed to close");
            this.f128237b.setVisibility(0);
        }
        float timeToReward = c18087w3.getTimeToReward();
        if (timeToReward > 0.0f) {
            this.f128242g = new d(this);
            long j3 = ((long) timeToReward) * 1000;
            this.f128248m = j3;
            m116984b(j3);
        }
        m116981a(c18087w3);
        InterfaceC18120y4.a aVar = this.f128243h;
        if (aVar != null) {
            aVar.mo116423a(c18087w3, mo116988j());
        }
    }

    @Override // com.p346my.target.InterfaceC18120y4
    /* JADX INFO: renamed from: a */
    public void mo116983a(InterfaceC18120y4.a aVar) {
        this.f128243h = aVar;
    }

    @Override // com.p346my.target.C17769e0.a
    /* JADX INFO: renamed from: a */
    public void mo116704a(String str) {
        m116986c(str);
    }

    @Override // com.p346my.target.C17769e0.a
    /* JADX INFO: renamed from: b */
    public void mo116705b() {
        InterfaceC18120y4.a aVar = this.f128243h;
        if (aVar == null) {
            return;
        }
        C17721b5 c17721b5M116498e = C17721b5.m116490a("WebView error").m116498e("InterstitialHtml WebView renderer crashed");
        C18087w3 c18087w3 = this.f128246k;
        C17721b5 c17721b5M116497d = c17721b5M116498e.m116497d(c18087w3 == null ? null : c18087w3.getSource());
        C18087w3 c18087w4 = this.f128246k;
        aVar.mo116585a(c17721b5M116497d.m116496c(c18087w4 != null ? c18087w4.getId() : null));
    }

    /* JADX INFO: renamed from: b */
    public final void m116984b(long j3) {
        d dVar = this.f128242g;
        if (dVar == null) {
            return;
        }
        this.f128239d.removeCallbacks(dVar);
        this.f128247l = System.currentTimeMillis();
        this.f128239d.postDelayed(this.f128242g, j3);
    }

    @Override // com.p346my.target.C17769e0.a
    /* JADX INFO: renamed from: b */
    public void mo116706b(String str) {
        InterfaceC18120y4.a aVar = this.f128243h;
        if (aVar != null) {
            aVar.mo116424a(this.f128246k, str, 1, mo116988j().getContext());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m116985c() {
        C17732c adChoices;
        C18087w3 c18087w3 = this.f128246k;
        if (c18087w3 == null || (adChoices = c18087w3.getAdChoices()) == null) {
            return;
        }
        C17785f c17785f = this.f128249n;
        if (c17785f == null || !c17785f.m116749b()) {
            Context context = mo116988j().getContext();
            if (c17785f == null) {
                AbstractC17891l3.m117209a(adChoices.m116543b(), context);
            } else {
                c17785f.m116747a(context);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m116986c(String str) {
        InterfaceC18120y4.a aVar = this.f128243h;
        if (aVar != null) {
            aVar.mo116588a(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC18120y4.a m116987d() {
        return this.f128243h;
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public void destroy() {
        mo116979a(0);
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public View getCloseButton() {
        return this.f128237b;
    }

    @Override // com.p346my.target.InterfaceC17956o4
    /* JADX INFO: renamed from: j */
    public View mo116988j() {
        return this.f128238c;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    @Override // com.p346my.target.InterfaceC17956o4
    public void pause() {
        if (this.f128244i > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f128244i;
            if (jCurrentTimeMillis > 0) {
                long j3 = this.f128245j;
                if (jCurrentTimeMillis < j3) {
                    this.f128245j = j3 - jCurrentTimeMillis;
                } else {
                    this.f128245j = 0L;
                }
            } else {
                this.f128245j = 0L;
            }
        }
        if (this.f128247l > 0) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f128247l;
            if (jCurrentTimeMillis2 > 0) {
                long j4 = this.f128248m;
                if (jCurrentTimeMillis2 < j4) {
                    this.f128248m = j4 - jCurrentTimeMillis2;
                } else {
                    this.f128248m = 0L;
                }
            } else {
                this.f128248m = 0L;
            }
        }
        d dVar = this.f128242g;
        if (dVar != null) {
            this.f128239d.removeCallbacks(dVar);
        }
        e eVar = this.f128241f;
        if (eVar != null) {
            this.f128239d.removeCallbacks(eVar);
        }
    }

    @Override // com.p346my.target.InterfaceC17956o4
    public void stop() {
    }
}
