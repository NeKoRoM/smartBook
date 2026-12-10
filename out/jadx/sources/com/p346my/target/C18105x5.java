package com.p346my.target;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.json.C14170v8;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import com.p346my.target.common.models.IAdLoadingError;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.my.target.x5 */
/* JADX INFO: loaded from: classes4.dex */
public class C18105x5 implements InterfaceC17704aa, DialogC17870k.a {

    /* JADX INFO: renamed from: a */
    public final C17787f1 f129474a;

    /* JADX INFO: renamed from: b */
    public final Context f129475b;

    /* JADX INFO: renamed from: c */
    public final C18121y5 f129476c;

    /* JADX INFO: renamed from: d */
    public final C18132z0.a f129477d;

    /* JADX INFO: renamed from: e */
    public final a f129478e;

    /* JADX INFO: renamed from: f */
    public final C18057u5.a f129479f;

    /* JADX INFO: renamed from: g */
    public final C18057u5 f129480g;

    /* JADX INFO: renamed from: h */
    public final WeakReference f129481h;

    /* JADX INFO: renamed from: i */
    public String f129482i;

    /* JADX INFO: renamed from: j */
    public C18057u5 f129483j;

    /* JADX INFO: renamed from: k */
    public C18137z5 f129484k;

    /* JADX INFO: renamed from: l */
    public InterfaceC17704aa.a f129485l;

    /* JADX INFO: renamed from: m */
    public c f129486m;

    /* JADX INFO: renamed from: n */
    public C18011r9 f129487n;

    /* JADX INFO: renamed from: o */
    public boolean f129488o;

    /* JADX INFO: renamed from: p */
    public C18132z0 f129489p;

    /* JADX INFO: renamed from: q */
    public DialogC17870k f129490q;

    /* JADX INFO: renamed from: r */
    public ViewGroup f129491r;

    /* JADX INFO: renamed from: s */
    public f f129492s;

    /* JADX INFO: renamed from: t */
    public C18137z5 f129493t;

    /* JADX INFO: renamed from: u */
    public Uri f129494u;

    /* JADX INFO: renamed from: v */
    public e f129495v;

    /* JADX INFO: renamed from: com.my.target.x5$a */
    /* JADX INFO: loaded from: classes13.dex */
    public final class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final C18057u5 f129496a;

        public a(C18057u5 c18057u5) {
            this.f129496a = c18057u5;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            C18105x5 c18105x5 = C18105x5.this;
            c18105x5.f129492s = null;
            c18105x5.m118220c();
            this.f129496a.m118012a(C18105x5.this.f129476c);
        }
    }

    /* JADX INFO: renamed from: com.my.target.x5$b */
    /* JADX INFO: loaded from: classes2.dex */
    public final class b implements C18132z0.a {
        public b() {
        }

        @Override // com.p346my.target.C18132z0.a
        /* JADX INFO: renamed from: c */
        public void mo116539c() {
            DialogC17870k dialogC17870k = C18105x5.this.f129490q;
            if (dialogC17870k != null) {
                dialogC17870k.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.x5$c */
    /* JADX INFO: loaded from: classes14.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo117987a();

        /* JADX INFO: renamed from: a */
        void mo117988a(float f3, float f4, C18011r9 c18011r9, Context context);

        /* JADX INFO: renamed from: a */
        void mo117989a(String str, C18011r9 c18011r9, Context context);

        /* JADX INFO: renamed from: b */
        void mo117990b();

        void onLoad();

        void onNoAd(IAdLoadingError iAdLoadingError);
    }

    /* JADX INFO: renamed from: com.my.target.x5$d */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class d implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C18057u5 f129499a;

        /* JADX INFO: renamed from: b */
        public final C18011r9 f129500b;

        /* JADX INFO: renamed from: c */
        public final Context f129501c;

        /* JADX INFO: renamed from: d */
        public final DialogC17870k f129502d;

        /* JADX INFO: renamed from: e */
        public final Uri f129503e;

        public d(C18011r9 c18011r9, DialogC17870k dialogC17870k, Uri uri, C18057u5 c18057u5, Context context) {
            this.f129500b = c18011r9;
            this.f129501c = context.getApplicationContext();
            this.f129502d = dialogC17870k;
            this.f129503e = uri;
            this.f129499a = c18057u5;
        }

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void m118221a(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.f129499a.m118026f(str);
            } else {
                this.f129499a.m118015a("expand", "Failed to handling mraid");
                this.f129502d.dismiss();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            final String strM116397a = C17695a1.m116397a(this.f129500b.getMraidJs(), (String) C18117y1.m118286a().m116485a(this.f129503e.toString(), null, this.f129501c).m116562c());
            AbstractC17733c0.m116553e(new Runnable() { // from class: com.my.target.cf
                @Override // java.lang.Runnable
                public final void run() {
                    this.f127971b.m118221a(strM116397a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.my.target.x5$e */
    /* JADX INFO: loaded from: classes10.dex */
    public final class e implements C18057u5.a {

        /* JADX INFO: renamed from: a */
        public final C18057u5 f129504a;

        /* JADX INFO: renamed from: b */
        public final String f129505b;

        public e(C18057u5 c18057u5, String str) {
            this.f129504a = c18057u5;
            this.f129505b = str;
        }

        /* JADX INFO: renamed from: a */
        public void m118222a() {
            C18105x5 c18105x5 = C18105x5.this;
            C18132z0 c18132z0 = c18105x5.f129489p;
            if (c18132z0 == null || c18105x5.f129484k == null) {
                return;
            }
            if (c18132z0.getParent() != null) {
                ((ViewGroup) C18105x5.this.f129489p.getParent()).removeView(C18105x5.this.f129489p);
                C18105x5.this.f129489p.removeAllViews();
                C18105x5.this.f129489p.setOnCloseListener(null);
                C18105x5 c18105x6 = C18105x5.this;
                c18105x6.f129489p = null;
                c18105x6.m118216a(c18105x6.f129484k);
                C18105x5.this.m118217a("default");
            }
            c cVar = C18105x5.this.f129486m;
            if (cVar != null) {
                cVar.mo117990b();
            }
        }

        @Override // com.p346my.target.C18057u5.a
        /* JADX INFO: renamed from: a */
        public void mo117376a(Uri uri) {
            C18011r9 c18011r9;
            C18105x5 c18105x5 = C18105x5.this;
            InterfaceC17704aa.a aVar = c18105x5.f129485l;
            if (aVar == null || (c18011r9 = c18105x5.f129487n) == null) {
                return;
            }
            aVar.mo116463a(c18011r9, uri.toString());
        }

        @Override // com.p346my.target.C18057u5.a
        /* JADX INFO: renamed from: a */
        public void mo117377a(C18057u5 c18057u5, WebView webView) {
            C18105x5 c18105x5;
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("MraidPresenter$MyMraidBridgeListener: onPageLoaded callback from ");
            sb.append(c18057u5 == C18105x5.this.f129483j ? " second " : " primary ");
            sb.append(C14170v8.h.f104145K);
            AbstractC17864ja.m117087a(sb.toString());
            ArrayList arrayList = new ArrayList();
            if (C18105x5.this.m118219b()) {
                arrayList.add("'inlineVideo'");
            }
            arrayList.add("'vpaid'");
            c18057u5.m118016a(arrayList);
            c18057u5.m118024d(this.f129505b);
            c18057u5.m118017a(c18057u5.m118022c());
            DialogC17870k dialogC17870k = C18105x5.this.f129490q;
            if (dialogC17870k == null || !dialogC17870k.isShowing()) {
                c18105x5 = C18105x5.this;
                str = "default";
            } else {
                c18105x5 = C18105x5.this;
                str = MRAIDCommunicatorUtil.STATES_EXPANDED;
            }
            c18105x5.m118217a(str);
            c18057u5.m118023d();
            C18105x5 c18105x6 = C18105x5.this;
            if (c18057u5 != c18105x6.f129483j) {
                c cVar = c18105x6.f129486m;
                if (cVar != null) {
                    cVar.onLoad();
                }
                InterfaceC17704aa.a aVar = C18105x5.this.f129485l;
                if (aVar != null) {
                    aVar.mo116460a(webView);
                }
            }
        }

        @Override // com.p346my.target.C18057u5.a
        /* JADX INFO: renamed from: a */
        public void mo117378a(boolean z2) {
            if (!z2 || C18105x5.this.f129490q == null) {
                this.f129504a.m118017a(z2);
            }
        }

        @Override // com.p346my.target.C18057u5.a
        /* JADX INFO: renamed from: a */
        public boolean mo117379a(float f3, float f4) {
            c cVar;
            C18011r9 c18011r9;
            C18105x5 c18105x5 = C18105x5.this;
            if (!c18105x5.f129488o) {
                this.f129504a.m118015a("playheadEvent", "Calling VPAID command before VPAID init");
                return false;
            }
            if (f3 < 0.0f || f4 < 0.0f || (cVar = c18105x5.f129486m) == null || (c18011r9 = c18105x5.f129487n) == null) {
                return true;
            }
            cVar.mo117988a(f3, f4, c18011r9, c18105x5.f129475b);
            return true;
        }

        @Override // com.p346my.target.C18057u5.a
        /* JADX INFO: renamed from: a */
        public boolean mo117381a(int i3, int i4, int i5, int i6, boolean z2, int i7) {
            C18057u5 c18057u5;
            String str;
            C18105x5.this.f129492s = new f();
            C18105x5 c18105x5 = C18105x5.this;
            if (c18105x5.f129491r == null) {
                AbstractC17864ja.m117087a("MraidPresenter$MyMraidBridgeListener: Unable to set resize properties: container view for resize is not defined");
                c18057u5 = this.f129504a;
                str = "container view for resize is not defined";
            } else if (i3 < 50 || i4 < 50) {
                AbstractC17864ja.m117087a("MraidPresenter$MyMraidBridgeListener: Unable to set resize properties: properties cannot be less than closeable container");
                c18057u5 = this.f129504a;
                str = "properties cannot be less than closeable container";
            } else {
                C17881ka c17881kaM117180e = C17881ka.m117180e(c18105x5.f129475b);
                C18105x5.this.f129492s.m118226a(z2);
                C18105x5.this.f129492s.m118224a(c17881kaM117180e.m117183b(i3), c17881kaM117180e.m117183b(i4), c17881kaM117180e.m117183b(i5), c17881kaM117180e.m117183b(i6), i7);
                if (z2) {
                    return true;
                }
                Rect rect = new Rect();
                C18105x5.this.f129491r.getGlobalVisibleRect(rect);
                if (C18105x5.this.f129492s.m118227a(rect)) {
                    return true;
                }
                AbstractC17864ja.m117087a("MraidPresenter$MyMraidBridgeListener: Unable to set resize properties: allowOffscreen is false, maxSize is (" + rect.width() + StringUtils.COMMA + rect.height() + ") resize properties: (" + C18105x5.this.f129492s.m118229b() + StringUtils.COMMA + C18105x5.this.f129492s.m118223a() + ")");
                c18057u5 = this.f129504a;
                str = "resize properties with allowOffscreen false out of viewport";
            }
            c18057u5.m118015a("setResizeProperties", str);
            C18105x5.this.f129492s = null;
            return false;
        }

        @Override // com.p346my.target.C18057u5.a
        /* JADX INFO: renamed from: a */
        public boolean mo117382a(ConsoleMessage consoleMessage, C18057u5 c18057u5) {
            StringBuilder sb = new StringBuilder();
            sb.append("MraidPresenter$MyMraidBridgeListener: Console message: from ");
            sb.append(c18057u5 == C18105x5.this.f129483j ? " second " : " primary ");
            sb.append("webview: ");
            sb.append(consoleMessage.message());
            AbstractC17864ja.m117087a(sb.toString());
            return true;
        }

        @Override // com.p346my.target.C18057u5.a
        /* JADX INFO: renamed from: a */
        public boolean mo117384a(String str) {
            C18011r9 c18011r9;
            C18105x5 c18105x5 = C18105x5.this;
            if (!c18105x5.f129488o) {
                this.f129504a.m118015a("vpaidEvent", "Calling VPAID command before VPAID init");
                return false;
            }
            c cVar = c18105x5.f129486m;
            if (cVar == null || (c18011r9 = c18105x5.f129487n) == null) {
                return true;
            }
            cVar.mo117989a(str, c18011r9, c18105x5.f129475b);
            return true;
        }

        @Override // com.p346my.target.C18057u5.a
        /* JADX INFO: renamed from: a */
        public boolean mo117385a(String str, JsResult jsResult) {
            AbstractC17864ja.m117087a("MraidPresenter$MyMraidBridgeListener: JS Alert - " + str);
            jsResult.confirm();
            return true;
        }

        @Override // com.p346my.target.C18057u5.a
        /* JADX INFO: renamed from: a */
        public boolean mo117386a(boolean z2, C18089w5 c18089w5) {
            AbstractC17864ja.m117087a("MraidPresenter$MyMraidBridgeListener: Orientation properties isn't supported in standard banners");
            return false;
        }

        @Override // com.p346my.target.C18057u5.a
        /* JADX INFO: renamed from: b */
        public void mo117387b() {
        }

        @Override // com.p346my.target.C18057u5.a
        /* JADX INFO: renamed from: b */
        public boolean mo117390b(Uri uri) {
            return C18105x5.this.m118218a(uri);
        }

        @Override // com.p346my.target.C18057u5.a
        /* JADX INFO: renamed from: c */
        public void mo117391c() {
            DialogC17870k dialogC17870k = C18105x5.this.f129490q;
            if (dialogC17870k != null) {
                dialogC17870k.dismiss();
            }
        }

        @Override // com.p346my.target.C18057u5.a
        /* JADX INFO: renamed from: d */
        public void mo117392d() {
            C18105x5.this.f129488o = true;
        }

        @Override // com.p346my.target.C18057u5.a
        /* JADX INFO: renamed from: e */
        public boolean mo117393e() {
            C18137z5 c18137z5;
            if (!C18105x5.this.f129482i.equals("default")) {
                AbstractC17864ja.m117087a("MraidPresenter$MyMraidBridgeListener: Unable to resize - wrong state for resize - " + C18105x5.this.f129482i);
                this.f129504a.m118015a("resize", "wrong state for resize " + C18105x5.this.f129482i);
                return false;
            }
            C18105x5 c18105x5 = C18105x5.this;
            f fVar = c18105x5.f129492s;
            if (fVar == null) {
                AbstractC17864ja.m117087a("MraidPresenter$MyMraidBridgeListener: Unable to resize - resize properties not set");
                this.f129504a.m118015a("resize", "resize properties not set");
                return false;
            }
            ViewGroup viewGroup = c18105x5.f129491r;
            if (viewGroup == null || (c18137z5 = c18105x5.f129484k) == null) {
                AbstractC17864ja.m117087a("MraidPresenter$MyMraidBridgeListener: Unable to resize - views not initialized");
                this.f129504a.m118015a("resize", "views not initialized");
                return false;
            }
            if (!fVar.m118228a(viewGroup, c18137z5)) {
                AbstractC17864ja.m117087a("MraidPresenter$MyMraidBridgeListener: Unable to resize - views not visible");
                this.f129504a.m118015a("resize", "views not visible");
                return false;
            }
            C18105x5.this.f129489p = new C18132z0(C18105x5.this.f129475b);
            C18105x5 c18105x6 = C18105x5.this;
            c18105x6.f129492s.m118225a(c18105x6.f129489p);
            C18105x5 c18105x7 = C18105x5.this;
            if (!c18105x7.f129492s.m118230b(c18105x7.f129489p)) {
                AbstractC17864ja.m117087a("MraidPresenter$MyMraidBridgeListener: Unable to resize - close button is out of visible range");
                this.f129504a.m118015a("resize", "close button is out of visible range");
                C18105x5.this.f129489p = null;
                return false;
            }
            ViewGroup viewGroup2 = (ViewGroup) C18105x5.this.f129484k.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(C18105x5.this.f129484k);
            }
            C18105x5 c18105x8 = C18105x5.this;
            c18105x8.f129489p.addView(c18105x8.f129484k, new FrameLayout.LayoutParams(-1, -1));
            C18105x5.this.f129489p.setOnCloseListener(new C18132z0.a() { // from class: com.my.target.df
                @Override // com.p346my.target.C18132z0.a
                /* JADX INFO: renamed from: c */
                public final void mo116539c() {
                    this.f128012a.m118222a();
                }
            });
            C18105x5 c18105x9 = C18105x5.this;
            c18105x9.f129491r.addView(c18105x9.f129489p);
            C18105x5.this.m118217a(MRAIDCommunicatorUtil.STATES_RESIZED);
            c cVar = C18105x5.this.f129486m;
            if (cVar == null) {
                return true;
            }
            cVar.mo117987a();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.my.target.x5$f */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public boolean f129507a = true;

        /* JADX INFO: renamed from: b */
        public int f129508b;

        /* JADX INFO: renamed from: c */
        public int f129509c;

        /* JADX INFO: renamed from: d */
        public int f129510d;

        /* JADX INFO: renamed from: e */
        public int f129511e;

        /* JADX INFO: renamed from: f */
        public int f129512f;

        /* JADX INFO: renamed from: g */
        public int f129513g;

        /* JADX INFO: renamed from: h */
        public int f129514h;

        /* JADX INFO: renamed from: i */
        public Rect f129515i;

        /* JADX INFO: renamed from: j */
        public Rect f129516j;

        /* JADX INFO: renamed from: a */
        public int m118223a() {
            return this.f129511e;
        }

        /* JADX INFO: renamed from: a */
        public void m118224a(int i3, int i4, int i5, int i6, int i7) {
            this.f129510d = i3;
            this.f129511e = i4;
            this.f129508b = i5;
            this.f129509c = i6;
            this.f129512f = i7;
        }

        /* JADX INFO: renamed from: a */
        public void m118225a(C18132z0 c18132z0) {
            Rect rect;
            Rect rect2 = this.f129516j;
            if (rect2 == null || (rect = this.f129515i) == null) {
                AbstractC17864ja.m117087a("MraidPresenter$ResizeHelper: Setup views before resizing");
                return;
            }
            int i3 = (rect2.top - rect.top) + this.f129509c;
            this.f129513g = i3;
            this.f129514h = (rect2.left - rect.left) + this.f129508b;
            if (!this.f129507a) {
                if (i3 + this.f129511e > rect.height()) {
                    AbstractC17864ja.m117087a("MraidPresenter$ResizeHelper: Try to reposition creative vertically because of resize allowOffscreen:false and out of max size properties");
                    this.f129513g = this.f129515i.height() - this.f129511e;
                }
                if (this.f129514h + this.f129510d > this.f129515i.width()) {
                    AbstractC17864ja.m117087a("MraidPresenter$ResizeHelper: Try to reposition creative horizontally because of resize allowOffscreen:false and out of max size properties");
                    this.f129514h = this.f129515i.width() - this.f129510d;
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f129510d, this.f129511e);
            layoutParams.topMargin = this.f129513g;
            layoutParams.leftMargin = this.f129514h;
            c18132z0.setLayoutParams(layoutParams);
            c18132z0.setCloseGravity(this.f129512f);
        }

        /* JADX INFO: renamed from: a */
        public void m118226a(boolean z2) {
            this.f129507a = z2;
        }

        /* JADX INFO: renamed from: a */
        public boolean m118227a(Rect rect) {
            return this.f129510d <= rect.width() && this.f129511e <= rect.height();
        }

        /* JADX INFO: renamed from: a */
        public boolean m118228a(ViewGroup viewGroup, C18137z5 c18137z5) {
            this.f129515i = new Rect();
            this.f129516j = new Rect();
            return viewGroup.getGlobalVisibleRect(this.f129515i) && c18137z5.getGlobalVisibleRect(this.f129516j);
        }

        /* JADX INFO: renamed from: b */
        public int m118229b() {
            return this.f129510d;
        }

        /* JADX INFO: renamed from: b */
        public boolean m118230b(C18132z0 c18132z0) {
            if (this.f129515i == null) {
                return false;
            }
            int i3 = this.f129514h;
            int i4 = this.f129513g;
            Rect rect = this.f129515i;
            Rect rect2 = new Rect(i3, i4, rect.right, rect.bottom);
            int i5 = this.f129514h;
            int i6 = this.f129513g;
            Rect rect3 = new Rect(i5, i6, this.f129510d + i5, this.f129511e + i6);
            Rect rect4 = new Rect();
            c18132z0.m118383b(this.f129512f, rect3, rect4);
            return rect2.contains(rect4);
        }
    }

    public C18105x5(ViewGroup viewGroup) {
        this(C18057u5.m118007b(MRAIDCommunicatorUtil.PLACEMENT_INLINE), new C18137z5(viewGroup.getContext()), new C17787f1(viewGroup.getContext()), viewGroup);
    }

    public C18105x5(C18057u5 c18057u5, C18137z5 c18137z5, C17787f1 c17787f1, ViewGroup viewGroup) {
        View rootView;
        this.f129477d = new b();
        this.f129480g = c18057u5;
        this.f129484k = c18137z5;
        this.f129474a = c17787f1;
        Context context = viewGroup.getContext();
        this.f129475b = context;
        if (!(context instanceof Activity)) {
            this.f129481h = new WeakReference(null);
            rootView = viewGroup.getRootView();
            if (rootView != null) {
                ViewGroup viewGroup2 = (ViewGroup) rootView.findViewById(R.id.content);
                this.f129491r = viewGroup2;
                if (viewGroup2 == null) {
                }
            }
            this.f129482i = MRAIDCommunicatorUtil.STATES_LOADING;
            this.f129476c = C18121y5.m118322e();
            e eVar = new e(c18057u5, MRAIDCommunicatorUtil.PLACEMENT_INLINE);
            this.f129479f = eVar;
            c18057u5.m118011a(eVar);
            a aVar = new a(c18057u5);
            this.f129478e = aVar;
            this.f129484k.addOnLayoutChangeListener(aVar);
            m118216a(c18137z5);
        }
        Activity activity = (Activity) context;
        this.f129481h = new WeakReference(activity);
        rootView = activity.getWindow().getDecorView().findViewById(R.id.content);
        this.f129491r = (ViewGroup) rootView;
        this.f129482i = MRAIDCommunicatorUtil.STATES_LOADING;
        this.f129476c = C18121y5.m118322e();
        e eVar2 = new e(c18057u5, MRAIDCommunicatorUtil.PLACEMENT_INLINE);
        this.f129479f = eVar2;
        c18057u5.m118011a(eVar2);
        a aVar2 = new a(c18057u5);
        this.f129478e = aVar2;
        this.f129484k.addOnLayoutChangeListener(aVar2);
        m118216a(c18137z5);
    }

    /* JADX INFO: renamed from: a */
    public static C18105x5 m118211a(ViewGroup viewGroup) {
        return new C18105x5(viewGroup);
    }

    @Override // com.p346my.target.InterfaceC17704aa
    /* JADX INFO: renamed from: a */
    public void mo116455a() {
        C18137z5 c18137z5;
        if ((this.f129490q == null || this.f129483j != null) && (c18137z5 = this.f129484k) != null) {
            c18137z5.m116903e();
        }
    }

    @Override // com.p346my.target.InterfaceC17704aa
    /* JADX INFO: renamed from: a */
    public void mo116456a(int i3) {
        m118217a(MRAIDCommunicatorUtil.STATES_HIDDEN);
        m118214a((c) null);
        mo116457a((InterfaceC17704aa.a) null);
        this.f129480g.m118009a();
        C18132z0 c18132z0 = this.f129489p;
        if (c18132z0 != null) {
            c18132z0.removeAllViews();
            this.f129489p.setOnCloseListener(null);
            ViewParent parent = this.f129489p.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.f129489p);
            }
            this.f129489p = null;
        }
        C18137z5 c18137z5 = this.f129484k;
        if (c18137z5 != null) {
            if (i3 <= 0) {
                c18137z5.m118402a(true);
            }
            if (this.f129484k.getParent() != null) {
                ((ViewGroup) this.f129484k.getParent()).removeView(this.f129484k);
            }
            this.f129484k.m116895a(i3);
            this.f129484k = null;
        }
        C18057u5 c18057u5 = this.f129483j;
        if (c18057u5 != null) {
            c18057u5.m118009a();
            this.f129483j = null;
        }
        C18137z5 c18137z6 = this.f129493t;
        if (c18137z6 != null) {
            c18137z6.m118402a(true);
            if (this.f129493t.getParent() != null) {
                ((ViewGroup) this.f129493t.getParent()).removeView(this.f129493t);
            }
            this.f129493t.m116895a(0);
            this.f129493t = null;
        }
    }

    @Override // com.p346my.target.InterfaceC17704aa
    /* JADX INFO: renamed from: a */
    public void mo116457a(InterfaceC17704aa.a aVar) {
        this.f129485l = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m118212a(IAdLoadingError iAdLoadingError) {
        c cVar = this.f129486m;
        if (cVar != null) {
            cVar.onNoAd(iAdLoadingError);
        }
    }

    @Override // com.p346my.target.DialogC17870k.a
    /* JADX INFO: renamed from: a */
    public void mo116811a(DialogC17870k dialogC17870k, FrameLayout frameLayout) {
        this.f129490q = dialogC17870k;
        C18132z0 c18132z0 = this.f129489p;
        if (c18132z0 != null && c18132z0.getParent() != null) {
            ((ViewGroup) this.f129489p.getParent()).removeView(this.f129489p);
        }
        C18132z0 c18132z1 = new C18132z0(this.f129475b);
        this.f129489p = c18132z1;
        m118215a(c18132z1, frameLayout);
    }

    @Override // com.p346my.target.InterfaceC17704aa
    /* JADX INFO: renamed from: a */
    public void mo116458a(C18011r9 c18011r9) {
        C18137z5 c18137z5;
        this.f129487n = c18011r9;
        String source = c18011r9.getSource();
        if (source == null || (c18137z5 = this.f129484k) == null) {
            m118212a(C17904m.f128506q);
        } else {
            this.f129480g.m118013a(c18137z5);
            this.f129480g.m118026f(source);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118213a(C18057u5 c18057u5, C18137z5 c18137z5, C18132z0 c18132z0) {
        Uri uri;
        e eVar = new e(c18057u5, MRAIDCommunicatorUtil.PLACEMENT_INLINE);
        this.f129495v = eVar;
        c18057u5.m118011a(eVar);
        c18132z0.addView(c18137z5, new ViewGroup.LayoutParams(-1, -1));
        c18057u5.m118013a(c18137z5);
        DialogC17870k dialogC17870k = this.f129490q;
        if (dialogC17870k == null) {
            return;
        }
        C18011r9 c18011r9 = this.f129487n;
        if (c18011r9 == null || (uri = this.f129494u) == null) {
            dialogC17870k.dismiss();
        } else {
            AbstractC17733c0.m116550b(new d(c18011r9, dialogC17870k, uri, c18057u5, this.f129475b));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118214a(c cVar) {
        this.f129486m = cVar;
    }

    /* JADX INFO: renamed from: a */
    public void m118215a(C18132z0 c18132z0, FrameLayout frameLayout) {
        this.f129474a.setVisibility(8);
        frameLayout.addView(c18132z0, new ViewGroup.LayoutParams(-1, -1));
        if (this.f129494u != null) {
            this.f129483j = C18057u5.m118007b(MRAIDCommunicatorUtil.PLACEMENT_INLINE);
            C18137z5 c18137z5 = new C18137z5(this.f129475b);
            this.f129493t = c18137z5;
            m118213a(this.f129483j, c18137z5, c18132z0);
        } else {
            C18137z5 c18137z6 = this.f129484k;
            if (c18137z6 != null && c18137z6.getParent() != null) {
                ((ViewGroup) this.f129484k.getParent()).removeView(this.f129484k);
                c18132z0.addView(this.f129484k, new ViewGroup.LayoutParams(-1, -1));
                m118217a(MRAIDCommunicatorUtil.STATES_EXPANDED);
            }
        }
        c18132z0.setCloseVisible(true);
        c18132z0.setOnCloseListener(this.f129477d);
        c cVar = this.f129486m;
        if (cVar != null && this.f129494u == null) {
            cVar.mo117987a();
        }
        AbstractC17864ja.m117087a("MraidPresenter: MRAID dialog create");
    }

    /* JADX INFO: renamed from: a */
    public void m118216a(C18137z5 c18137z5) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 1;
        this.f129474a.addView(c18137z5, 0);
        c18137z5.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: a */
    public void m118217a(String str) {
        AbstractC17864ja.m117087a("MraidPresenter: MRAID state set to " + str);
        this.f129482i = str;
        this.f129480g.m118025e(str);
        C18057u5 c18057u5 = this.f129483j;
        if (c18057u5 != null) {
            c18057u5.m118025e(str);
        }
        if (MRAIDCommunicatorUtil.STATES_HIDDEN.equals(str)) {
            AbstractC17864ja.m117087a("MraidPresenter: Mraid on close");
        }
    }

    @Override // com.p346my.target.InterfaceC17704aa
    /* JADX INFO: renamed from: a */
    public void mo116459a(boolean z2) {
        C18137z5 c18137z5;
        if ((this.f129490q == null || this.f129483j != null) && (c18137z5 = this.f129484k) != null) {
            c18137z5.m118402a(z2);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m118218a(Uri uri) {
        if (this.f129484k == null) {
            AbstractC17864ja.m117087a("MraidPresenter: Cannot expand - webview destroyed");
            return false;
        }
        if (!this.f129482i.equals("default") && !this.f129482i.equals(MRAIDCommunicatorUtil.STATES_RESIZED)) {
            return false;
        }
        this.f129494u = uri;
        DialogC17870k.m117096a(this, this.f129475b).show();
        return true;
    }

    @Override // com.p346my.target.DialogC17870k.a
    /* JADX INFO: renamed from: b */
    public void mo116813b(boolean z2) {
        C18057u5 c18057u5 = this.f129483j;
        if (c18057u5 == null) {
            c18057u5 = this.f129480g;
        }
        c18057u5.m118017a(z2);
        C18137z5 c18137z5 = this.f129493t;
        if (c18137z5 == null) {
            return;
        }
        if (z2) {
            c18137z5.m116903e();
        } else {
            c18137z5.m118402a(false);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m118219b() {
        C18137z5 c18137z5;
        Activity activity = (Activity) this.f129481h.get();
        if (activity == null || (c18137z5 = this.f129484k) == null) {
            return false;
        }
        return C17881ka.m117166a(activity, c18137z5);
    }

    /* JADX INFO: renamed from: c */
    public void m118220c() {
        C18121y5 c18121y5;
        int i3;
        int i4;
        int measuredWidth;
        int i5;
        C18137z5 c18137z5;
        int[] iArr = new int[2];
        DisplayMetrics displayMetrics = this.f129475b.getResources().getDisplayMetrics();
        this.f129476c.m118324a(displayMetrics.widthPixels, displayMetrics.heightPixels);
        ViewGroup viewGroup = this.f129491r;
        if (viewGroup != null) {
            viewGroup.getLocationOnScreen(iArr);
            C18121y5 c18121y6 = this.f129476c;
            int i6 = iArr[0];
            c18121y6.m118329c(i6, iArr[1], this.f129491r.getMeasuredWidth() + i6, iArr[1] + this.f129491r.getMeasuredHeight());
        }
        if (!this.f129482i.equals(MRAIDCommunicatorUtil.STATES_EXPANDED) && !this.f129482i.equals(MRAIDCommunicatorUtil.STATES_RESIZED)) {
            this.f129474a.getLocationOnScreen(iArr);
            C18121y5 c18121y7 = this.f129476c;
            int i7 = iArr[0];
            c18121y7.m118327b(i7, iArr[1], this.f129474a.getMeasuredWidth() + i7, iArr[1] + this.f129474a.getMeasuredHeight());
        }
        C18137z5 c18137z6 = this.f129493t;
        if (c18137z6 != null) {
            c18137z6.getLocationOnScreen(iArr);
            c18121y5 = this.f129476c;
            i3 = iArr[0];
            i4 = iArr[1];
            measuredWidth = this.f129493t.getMeasuredWidth() + i3;
            i5 = iArr[1];
            c18137z5 = this.f129493t;
        } else {
            C18137z5 c18137z7 = this.f129484k;
            if (c18137z7 == null) {
                return;
            }
            c18137z7.getLocationOnScreen(iArr);
            c18121y5 = this.f129476c;
            i3 = iArr[0];
            i4 = iArr[1];
            measuredWidth = this.f129484k.getMeasuredWidth() + i3;
            i5 = iArr[1];
            c18137z5 = this.f129484k;
        }
        c18121y5.m118325a(i3, i4, measuredWidth, i5 + c18137z5.getMeasuredHeight());
    }

    @Override // com.p346my.target.InterfaceC17704aa
    public C17787f1 getView() {
        return this.f129474a;
    }

    @Override // com.p346my.target.InterfaceC17704aa
    public void pause() {
        C18137z5 c18137z5;
        if ((this.f129490q == null || this.f129483j != null) && (c18137z5 = this.f129484k) != null) {
            c18137z5.m118402a(false);
        }
    }

    @Override // com.p346my.target.DialogC17870k.a
    /* JADX INFO: renamed from: q */
    public void mo116815q() {
        this.f129474a.setVisibility(0);
        if (this.f129494u != null) {
            this.f129494u = null;
            C18057u5 c18057u5 = this.f129483j;
            if (c18057u5 != null) {
                c18057u5.m118017a(false);
                this.f129483j.m118025e(MRAIDCommunicatorUtil.STATES_HIDDEN);
                this.f129483j.m118009a();
                this.f129483j = null;
                this.f129480g.m118017a(true);
            }
            C18137z5 c18137z5 = this.f129493t;
            if (c18137z5 != null) {
                c18137z5.m118402a(true);
                if (this.f129493t.getParent() != null) {
                    ((ViewGroup) this.f129493t.getParent()).removeView(this.f129493t);
                }
                this.f129493t.m116895a(0);
                this.f129493t = null;
            }
        } else {
            C18137z5 c18137z6 = this.f129484k;
            if (c18137z6 != null) {
                if (c18137z6.getParent() != null) {
                    ((ViewGroup) this.f129484k.getParent()).removeView(this.f129484k);
                }
                m118216a(this.f129484k);
            }
        }
        C18132z0 c18132z0 = this.f129489p;
        if (c18132z0 != null && c18132z0.getParent() != null) {
            ((ViewGroup) this.f129489p.getParent()).removeView(this.f129489p);
        }
        this.f129489p = null;
        m118217a("default");
        c cVar = this.f129486m;
        if (cVar != null) {
            cVar.mo117990b();
        }
        m118220c();
        this.f129480g.m118012a(this.f129476c);
        C18137z5 c18137z7 = this.f129484k;
        if (c18137z7 != null) {
            c18137z7.m116903e();
        }
    }

    @Override // com.p346my.target.InterfaceC17704aa
    public void start() {
        C18011r9 c18011r9;
        InterfaceC17704aa.a aVar = this.f129485l;
        if (aVar == null || (c18011r9 = this.f129487n) == null) {
            return;
        }
        aVar.mo116462a(c18011r9);
    }
}
