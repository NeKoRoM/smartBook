package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import android.support.customtabs.IEngagementSignalsCallback;
import androidx.annotation.RestrictTo;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
public final class CustomTabsSession {

    /* JADX INFO: renamed from: a */
    private final Object f3752a = new Object();

    /* JADX INFO: renamed from: b */
    private final ICustomTabsService f3753b;

    /* JADX INFO: renamed from: c */
    private final ICustomTabsCallback f3754c;

    /* JADX INFO: renamed from: d */
    private final ComponentName f3755d;

    /* JADX INFO: renamed from: e */
    private final PendingIntent f3756e;

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsSession$1 */
    /* JADX INFO: loaded from: classes5.dex */
    class BinderC04901 extends IEngagementSignalsCallback.Stub {

        /* JADX INFO: renamed from: b */
        private final Handler f3757b = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: c */
        final /* synthetic */ EngagementSignalsCallback f3758c;

        BinderC04901(EngagementSignalsCallback engagementSignalsCallback) {
            this.f3758c = engagementSignalsCallback;
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onGreatestScrollPercentageIncreased(final int i3, final Bundle bundle) {
            Handler handler = this.f3757b;
            final EngagementSignalsCallback engagementSignalsCallback = this.f3758c;
            handler.post(new Runnable() { // from class: androidx.browser.customtabs.c
                @Override // java.lang.Runnable
                public final void run() {
                    engagementSignalsCallback.onGreatestScrollPercentageIncreased(i3, bundle);
                }
            });
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onSessionEnded(final boolean z2, final Bundle bundle) {
            Handler handler = this.f3757b;
            final EngagementSignalsCallback engagementSignalsCallback = this.f3758c;
            handler.post(new Runnable() { // from class: androidx.browser.customtabs.b
                @Override // java.lang.Runnable
                public final void run() {
                    engagementSignalsCallback.onSessionEnded(z2, bundle);
                }
            });
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onVerticalScrollEvent(final boolean z2, final Bundle bundle) {
            Handler handler = this.f3757b;
            final EngagementSignalsCallback engagementSignalsCallback = this.f3758c;
            handler.post(new Runnable() { // from class: androidx.browser.customtabs.d
                @Override // java.lang.Runnable
                public final void run() {
                    engagementSignalsCallback.onVerticalScrollEvent(z2, bundle);
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsSession$2 */
    /* JADX INFO: loaded from: classes.dex */
    class BinderC04912 extends IEngagementSignalsCallback.Stub {

        /* JADX INFO: renamed from: b */
        private final Executor f3760b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ EngagementSignalsCallback f3761c;

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onGreatestScrollPercentageIncreased(final int i3, final Bundle bundle) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                Executor executor = this.f3760b;
                final EngagementSignalsCallback engagementSignalsCallback = this.f3761c;
                executor.execute(new Runnable() { // from class: androidx.browser.customtabs.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        engagementSignalsCallback.onGreatestScrollPercentageIncreased(i3, bundle);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onSessionEnded(final boolean z2, final Bundle bundle) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                Executor executor = this.f3760b;
                final EngagementSignalsCallback engagementSignalsCallback = this.f3761c;
                executor.execute(new Runnable() { // from class: androidx.browser.customtabs.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        engagementSignalsCallback.onSessionEnded(z2, bundle);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // android.support.customtabs.IEngagementSignalsCallback
        public void onVerticalScrollEvent(final boolean z2, final Bundle bundle) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                Executor executor = this.f3760b;
                final EngagementSignalsCallback engagementSignalsCallback = this.f3761c;
                executor.execute(new Runnable() { // from class: androidx.browser.customtabs.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        engagementSignalsCallback.onVerticalScrollEvent(z2, bundle);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class MockSession extends ICustomTabsService.Stub {
        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: E */
        public Bundle mo182E(String str, Bundle bundle) {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: H */
        public boolean mo183H(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: I */
        public boolean mo184I(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: Z */
        public boolean mo185Z(ICustomTabsCallback iCustomTabsCallback, Uri uri) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: b */
        public boolean mo186b(ICustomTabsCallback iCustomTabsCallback, int i3, Uri uri, Bundle bundle) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: e */
        public boolean mo187e(ICustomTabsCallback iCustomTabsCallback, Uri uri, int i3, Bundle bundle) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: e0 */
        public boolean mo188e0(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: j */
        public boolean mo189j(ICustomTabsCallback iCustomTabsCallback, IBinder iBinder, Bundle bundle) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: l */
        public boolean mo190l(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: p */
        public boolean mo191p(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle, List list) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: q */
        public boolean mo192q(long j3) {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: t */
        public int mo193t(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle) {
            return 0;
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: v */
        public boolean mo194v(ICustomTabsCallback iCustomTabsCallback) {
            return false;
        }
    }

    @RestrictTo
    public static class PendingSession {
    }

    CustomTabsSession(ICustomTabsService iCustomTabsService, ICustomTabsCallback iCustomTabsCallback, ComponentName componentName, PendingIntent pendingIntent) {
        this.f3753b = iCustomTabsService;
        this.f3754c = iCustomTabsCallback;
        this.f3755d = componentName;
        this.f3756e = pendingIntent;
    }

    /* JADX INFO: renamed from: a */
    private void m2040a(Bundle bundle) {
        PendingIntent pendingIntent = this.f3756e;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
    }

    /* JADX INFO: renamed from: b */
    private Bundle m2041b(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        m2040a(bundle2);
        return bundle2;
    }

    /* JADX INFO: renamed from: c */
    private IEngagementSignalsCallback.Stub m2042c(EngagementSignalsCallback engagementSignalsCallback) {
        return new BinderC04901(engagementSignalsCallback);
    }

    /* JADX INFO: renamed from: d */
    private Bundle m2043d(Uri uri) {
        Bundle bundle = new Bundle();
        if (uri != null) {
            bundle.putParcelable("target_origin", uri);
        }
        if (this.f3756e != null) {
            m2040a(bundle);
        }
        if (bundle.isEmpty()) {
            return null;
        }
        return bundle;
    }

    /* JADX INFO: renamed from: e */
    IBinder m2044e() {
        return this.f3754c.asBinder();
    }

    /* JADX INFO: renamed from: f */
    ComponentName m2045f() {
        return this.f3755d;
    }

    /* JADX INFO: renamed from: g */
    PendingIntent m2046g() {
        return this.f3756e;
    }

    /* JADX INFO: renamed from: h */
    public boolean m2047h(Bundle bundle) {
        try {
            return this.f3753b.mo188e0(this.f3754c, m2041b(bundle));
        } catch (SecurityException e3) {
            throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e3);
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean m2048i(Uri uri, Bundle bundle, List list) {
        try {
            return this.f3753b.mo191p(this.f3754c, uri, m2041b(bundle), list);
        } catch (RemoteException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    public int m2049j(String str, Bundle bundle) {
        int iMo193t;
        Bundle bundleM2041b = m2041b(bundle);
        synchronized (this.f3752a) {
            try {
                try {
                    iMo193t = this.f3753b.mo193t(this.f3754c, str, bundleM2041b);
                } catch (RemoteException unused) {
                    return -2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iMo193t;
    }

    /* JADX INFO: renamed from: k */
    public boolean m2050k(Uri uri) {
        return m2051l(uri, null, new Bundle());
    }

    /* JADX INFO: renamed from: l */
    public boolean m2051l(Uri uri, Uri uri2, Bundle bundle) {
        try {
            Bundle bundleM2043d = m2043d(uri2);
            if (bundleM2043d == null) {
                return this.f3753b.mo185Z(this.f3754c, uri);
            }
            bundle.putAll(bundleM2043d);
            return this.f3753b.mo183H(this.f3754c, uri, bundle);
        } catch (RemoteException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean m2052m(EngagementSignalsCallback engagementSignalsCallback, Bundle bundle) {
        try {
            return this.f3753b.mo189j(this.f3754c, m2042c(engagementSignalsCallback).asBinder(), m2041b(bundle));
        } catch (SecurityException e3) {
            throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e3);
        }
    }

    /* JADX INFO: renamed from: n */
    public boolean m2053n(int i3, Uri uri, Bundle bundle) {
        if (i3 >= 1 && i3 <= 2) {
            try {
                return this.f3753b.mo186b(this.f3754c, i3, uri, m2041b(bundle));
            } catch (RemoteException unused) {
            }
        }
        return false;
    }
}
