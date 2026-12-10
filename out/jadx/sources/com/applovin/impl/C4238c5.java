package com.applovin.impl;

import android.app.Activity;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabColorSchemeParams;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsServiceConnection;
import androidx.browser.customtabs.CustomTabsSession;
import com.applovin.impl.adview.C4133a;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.sdk.C5388R;
import com.json.C14170v8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.c5 */
/* JADX INFO: loaded from: classes3.dex */
public class C4238c5 {

    /* JADX INFO: renamed from: a */
    private final C5018j f53528a;

    /* JADX INFO: renamed from: b */
    private CustomTabsClient f53529b;

    /* JADX INFO: renamed from: com.applovin.impl.c5$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a extends CustomTabsServiceConnection {
        a() {
        }

        @Override // androidx.browser.customtabs.CustomTabsServiceConnection
        public void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
            C4238c5.this.f53528a.m52003I();
            if (C5030n.m52216a()) {
                C4238c5.this.f53528a.m52003I().m52227a("CustomTabsManager", "Connection successful: " + componentName);
            }
            C4238c5.this.f53529b = customTabsClient;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C4238c5.this.f53528a.m52003I();
            if (C5030n.m52216a()) {
                C4238c5.this.f53528a.m52003I().m52227a("CustomTabsManager", "Service disconnected: " + componentName);
            }
            C4238c5.this.f53529b = null;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.c5$b */
    /* JADX INFO: loaded from: classes2.dex */
    private class b extends CustomTabsCallback {

        /* JADX INFO: renamed from: a */
        private final WeakReference f53531a;

        public b(C4133a c4133a) {
            this.f53531a = new WeakReference(c4133a);
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public void onNavigationEvent(int i3, Bundle bundle) {
            C4133a c4133a = (C4133a) this.f53531a.get();
            if (c4133a == null) {
                C4238c5.this.f53528a.m52003I();
                if (C5030n.m52216a()) {
                    C4238c5.this.f53528a.m52003I().m52230b("CustomTabsManager", "Unable to track navigation event (" + i3 + "). Controller is null.");
                }
                return;
            }
            AbstractC4963b abstractC4963bM45945i = c4133a.m45945i();
            if (abstractC4963bM45945i == null) {
                C4238c5.this.f53528a.m52003I();
                if (C5030n.m52216a()) {
                    C4238c5.this.f53528a.m52003I().m52230b("CustomTabsManager", "Unable to track navigation event (" + i3 + "). No ad specified.");
                    return;
                }
                return;
            }
            switch (i3) {
                case 1:
                    if (abstractC4963bM45945i.m51722T0()) {
                        C4238c5.this.f53528a.m52067j().trackCustomTabsNavigationStarted(abstractC4963bM45945i);
                    }
                    break;
                case 2:
                    if (abstractC4963bM45945i.m51722T0()) {
                        C4238c5.this.f53528a.m52067j().trackCustomTabsNavigationFinished(abstractC4963bM45945i);
                    }
                    break;
                case 3:
                    if (abstractC4963bM45945i.m51722T0()) {
                        C4238c5.this.f53528a.m52067j().trackCustomTabsNavigationFailed(abstractC4963bM45945i);
                    }
                    break;
                case 4:
                    if (abstractC4963bM45945i.m51722T0()) {
                        C4238c5.this.f53528a.m52067j().trackCustomTabsNavigationAborted(abstractC4963bM45945i);
                    }
                    break;
                case 5:
                    if (abstractC4963bM45945i.m51722T0()) {
                        C4238c5.this.f53528a.m52067j().trackCustomTabsTabShown(abstractC4963bM45945i);
                    }
                    AbstractC4358fc.m47902c(c4133a.m45942e(), abstractC4963bM45945i, c4133a.m45947k());
                    break;
                case 6:
                    if (abstractC4963bM45945i.m51722T0()) {
                        C4238c5.this.f53528a.m52067j().trackCustomTabsTabHidden(abstractC4963bM45945i);
                    }
                    AbstractC4358fc.m47834a(c4133a.m45942e(), abstractC4963bM45945i, c4133a.m45947k());
                    break;
                default:
                    C4238c5.this.f53528a.m52003I();
                    if (C5030n.m52216a()) {
                        C4238c5.this.f53528a.m52003I().m52227a("CustomTabsManager", "Unknown navigation event: " + i3);
                    }
                    break;
            }
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public void onRelationshipValidationResult(int i3, Uri uri, boolean z2, Bundle bundle) {
            C4238c5.this.f53528a.m52003I();
            if (C5030n.m52216a()) {
                C5030n c5030nM52003I = C4238c5.this.f53528a.m52003I();
                StringBuilder sb = new StringBuilder();
                sb.append("Validation ");
                sb.append(z2 ? "succeeded" : C14170v8.h.f104200t);
                sb.append(" for session-URL relation(");
                sb.append(i3);
                sb.append("), requestedOrigin(");
                sb.append(uri);
                sb.append(")");
                c5030nM52003I.m52227a("CustomTabsManager", sb.toString());
            }
        }
    }

    public C4238c5(C5018j c5018j) {
        this.f53528a = c5018j;
    }

    /* JADX INFO: renamed from: a */
    private CustomTabsIntent m46766a(C4133a c4133a, Activity activity) {
        this.f53528a.m52003I();
        if (C5030n.m52216a()) {
            this.f53528a.m52003I().m52227a("CustomTabsManager", "Creating Custom Tabs intent");
        }
        AbstractC4963b abstractC4963bM45945i = c4133a.m45945i();
        CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder(c4133a.m45946j());
        C4277d5 c4277d5M51795x = abstractC4963bM45945i != null ? abstractC4963bM45945i.m51795x() : null;
        if (((Boolean) this.f53528a.m52027a(C5097sj.f59069u6)).booleanValue()) {
            builder.m2020l(activity, C5388R.anim.applovin_slide_up_animation, C5388R.anim.applovin_slide_down_animation);
            builder.m2015e(activity, C5388R.anim.applovin_slide_up_animation, C5388R.anim.applovin_slide_down_animation);
        }
        if (c4277d5M51795x != null) {
            Integer numM47097h = c4277d5M51795x.m47097h();
            if (numM47097h != null) {
                builder.m2014d(new CustomTabColorSchemeParams.Builder().m1995b(numM47097h.intValue()).m1994a());
            }
            Integer numM47090a = c4277d5M51795x.m47090a();
            if (numM47090a != null) {
                builder.m2013b(2, new CustomTabColorSchemeParams.Builder().m1995b(numM47090a.intValue()).m1994a());
            }
            Boolean boolM47098i = c4277d5M51795x.m47098i();
            if (boolM47098i != null) {
                builder.m2021m(boolM47098i.booleanValue());
            }
            Boolean boolM47096g = c4277d5M51795x.m47096g();
            if (boolM47096g != null) {
                builder.m2019k(boolM47096g.booleanValue());
            }
            Boolean boolM47092c = c4277d5M51795x.m47092c();
            if (boolM47092c != null) {
                builder.m2016f(boolM47092c.booleanValue());
            }
            Integer numM47095f = c4277d5M51795x.m47095f();
            if (numM47095f != null) {
                builder.m2018j(numM47095f.intValue());
            }
        }
        CustomTabsIntent customTabsIntentM2012a = builder.m2012a();
        if (c4277d5M51795x != null) {
            String strM47093d = c4277d5M51795x.m47093d();
            if (strM47093d != null) {
                customTabsIntentM2012a.f3736a.putExtra("android.intent.extra.REFERRER", Uri.parse(strM47093d));
            }
            Bundle bundleM51786s = abstractC4963bM45945i.m51786s();
            if (!bundleM51786s.isEmpty()) {
                customTabsIntentM2012a.f3736a.putExtra("com.android.browser.headers", bundleM51786s);
            }
        }
        return customTabsIntentM2012a;
    }

    /* JADX INFO: renamed from: a */
    private void m46768a(final CustomTabsSession customTabsSession, final AbstractC4963b abstractC4963b) {
        if (abstractC4963b == null || !abstractC4963b.m51693B0()) {
            return;
        }
        m46772a("client warmup", new Runnable() { // from class: com.applovin.impl.nu
            @Override // java.lang.Runnable
            public final void run() {
                this.f57029b.m46771a(abstractC4963b, customTabsSession);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m46769a(C4133a c4133a, Activity activity, String str) {
        m46766a(c4133a, activity).m2003a(activity, Uri.parse(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m46771a(AbstractC4963b abstractC4963b, CustomTabsSession customTabsSession) {
        this.f53529b.m2002g(0L);
        C4277d5 c4277d5M51795x = abstractC4963b.m51795x();
        if (c4277d5M51795x == null) {
            return;
        }
        Integer numM47094e = c4277d5M51795x.m47094e();
        String strM47091b = c4277d5M51795x.m47091b();
        if (numM47094e == null || TextUtils.isEmpty(strM47091b)) {
            return;
        }
        if (customTabsSession == null) {
            this.f53528a.m52003I();
            if (C5030n.m52216a()) {
                this.f53528a.m52003I().m52230b("CustomTabsManager", "Cannot validate session-URL relation because the session is null");
                return;
            }
            return;
        }
        this.f53528a.m52003I();
        if (C5030n.m52216a()) {
            this.f53528a.m52003I().m52227a("CustomTabsManager", "Validating session-URL relation: " + numM47094e + " with digital asset link: " + strM47091b);
        }
        customTabsSession.m2053n(numM47094e.intValue(), Uri.parse(strM47091b), null);
    }

    /* JADX INFO: renamed from: a */
    private void m46772a(String str, Runnable runnable) {
        try {
            this.f53528a.m52003I();
            if (C5030n.m52216a()) {
                this.f53528a.m52003I().m52227a("CustomTabsManager", "Running operation: " + str);
            }
            runnable.run();
            this.f53528a.m52003I();
            if (C5030n.m52216a()) {
                this.f53528a.m52003I().m52227a("CustomTabsManager", "Finished operation: " + str);
            }
        } catch (Throwable th) {
            this.f53528a.m52003I();
            if (C5030n.m52216a()) {
                this.f53528a.m52003I().m52228a("CustomTabsManager", "Failed to run operation: " + str, th);
            }
            this.f53528a.m51997D().m49517a("CustomTabsManager", str, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0073 A[DONT_GENERATE] */
    /* JADX INFO: renamed from: a */
    private void m46773a(LinkedList linkedList) {
        boolean zM1996a = false;
        try {
            zM1996a = CustomTabsClient.m1996a(C5018j.m51984m(), (String) linkedList.poll(), new a());
            if (!zM1996a) {
                this.f53528a.m52003I();
                if (C5030n.m52216a()) {
                    this.f53528a.m52003I().m52230b("CustomTabsManager", "Custom Tabs service not available");
                }
            }
            if (zM1996a || linkedList.isEmpty()) {
                return;
            }
            this.f53528a.m52003I();
            if (C5030n.m52216a()) {
            }
        } catch (Throwable th) {
            try {
                this.f53528a.m52003I();
                if (C5030n.m52216a()) {
                    this.f53528a.m52003I().m52228a("CustomTabsManager", "Failed to bind to service", th);
                }
            } finally {
                if (!zM1996a && !linkedList.isEmpty()) {
                    this.f53528a.m52003I();
                    if (C5030n.m52216a()) {
                        this.f53528a.m52003I().m52227a("CustomTabsManager", "Retrying with next package name...");
                    }
                    m46773a(linkedList);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m46774a(List list, CustomTabsSession customTabsSession) {
        this.f53528a.m52003I();
        if (C5030n.m52216a()) {
            this.f53528a.m52003I().m52227a("CustomTabsManager", "Warming up URLs: " + list);
        }
        String str = (String) list.remove(0);
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            Bundle bundle = new Bundle();
            bundle.putParcelable("android.support.customtabs.otherurls.URL", Uri.parse(str2));
            arrayList.add(bundle);
        }
        boolean zM2048i = customTabsSession.m2048i(Uri.parse(str), null, arrayList);
        this.f53528a.m52003I();
        if (C5030n.m52216a()) {
            C5030n c5030nM52003I = this.f53528a.m52003I();
            StringBuilder sb = new StringBuilder();
            sb.append("Warmup for URLs ");
            sb.append(zM2048i ? "succeeded" : C14170v8.h.f104200t);
            c5030nM52003I.m52227a("CustomTabsManager", sb.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public CustomTabsSession m46777a(C4133a c4133a) {
        if (this.f53529b == null) {
            this.f53528a.m52003I();
            if (C5030n.m52216a()) {
                this.f53528a.m52003I().m52227a("CustomTabsManager", "Custom Tabs service is not connected, cannot start session");
            }
            return null;
        }
        this.f53528a.m52003I();
        if (C5030n.m52216a()) {
            this.f53528a.m52003I().m52227a("CustomTabsManager", "Starting Custom Tabs session");
        }
        try {
            CustomTabsSession customTabsSessionM2001e = this.f53529b.m2001e(new b(c4133a));
            m46768a(customTabsSessionM2001e, c4133a.m45945i());
            return customTabsSessionM2001e;
        } catch (Exception e3) {
            this.f53528a.m52003I();
            if (C5030n.m52216a()) {
                this.f53528a.m52003I().m52228a("CustomTabsManager", "Failed to create Custom Tabs session", e3);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m46778a() {
        if (((Boolean) this.f53528a.m52027a(C5097sj.f59045r6)).booleanValue() && this.f53529b == null) {
            String strM1999d = CustomTabsClient.m1999d(C5018j.m51984m(), this.f53528a.m52049c(C5097sj.f59053s6), true);
            String strM1998c = CustomTabsClient.m1998c(C5018j.m51984m(), null);
            LinkedList linkedList = new LinkedList();
            if (((Boolean) this.f53528a.m52027a(C5097sj.f59061t6)).booleanValue()) {
                CollectionUtils.addUniqueObjectIfExists(strM1998c, linkedList);
                CollectionUtils.addUniqueObjectIfExists(strM1999d, linkedList);
            } else {
                CollectionUtils.addUniqueObjectIfExists(strM1999d, linkedList);
                CollectionUtils.addUniqueObjectIfExists(strM1998c, linkedList);
            }
            if (!linkedList.isEmpty()) {
                m46773a(linkedList);
                return;
            }
            this.f53528a.m52003I();
            if (C5030n.m52216a()) {
                this.f53528a.m52003I().m52230b("CustomTabsManager", "Unable to find a supported Custom Tabs package name");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m46779a(final String str, final C4133a c4133a, final Activity activity) {
        m46772a("launch url", new Runnable() { // from class: com.applovin.impl.lu
            @Override // java.lang.Runnable
            public final void run() {
                this.f56174b.m46769a(c4133a, activity, str);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m46780b(final List list, final CustomTabsSession customTabsSession) {
        if (list.isEmpty()) {
            return;
        }
        if (customTabsSession != null) {
            m46772a("warmup urls", new Runnable() { // from class: com.applovin.impl.mu
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56822b.m46774a(list, customTabsSession);
                }
            });
            return;
        }
        this.f53528a.m52003I();
        if (C5030n.m52216a()) {
            this.f53528a.m52003I().m52227a("CustomTabsManager", "Custom Tabs session is null, cannot warmup urls");
        }
    }
}
