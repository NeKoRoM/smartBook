package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import androidx.annotation.RestrictTo;
import androidx.collection.SimpleArrayMap;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes11.dex */
public abstract class CustomTabsService extends Service {

    /* JADX INFO: renamed from: b */
    final SimpleArrayMap f3748b;

    /* JADX INFO: renamed from: c */
    private ICustomTabsService.Stub f3749c;

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsService$1 */
    /* JADX INFO: loaded from: classes13.dex */
    class BinderC04881 extends ICustomTabsService.Stub {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CustomTabsService f3750b;

        /* JADX INFO: renamed from: j0 */
        private PendingIntent m2036j0(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
            bundle.remove("android.support.customtabs.extra.SESSION_ID");
            return pendingIntent;
        }

        /* JADX INFO: renamed from: k0 */
        private Uri m2037k0(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            return Build.VERSION.SDK_INT >= 33 ? (Uri) Api33Impl.m1992a(bundle, "target_origin", Uri.class) : (Uri) bundle.getParcelable("target_origin");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l0 */
        public /* synthetic */ void m2038l0(CustomTabsSessionToken customTabsSessionToken) {
            this.f3750b.m2022a(customTabsSessionToken);
        }

        /* JADX INFO: renamed from: m0 */
        private boolean m2039m0(ICustomTabsCallback iCustomTabsCallback, PendingIntent pendingIntent) {
            final CustomTabsSessionToken customTabsSessionToken = new CustomTabsSessionToken(iCustomTabsCallback, pendingIntent);
            try {
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: androidx.browser.customtabs.a
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        this.f3772a.m2038l0(customTabsSessionToken);
                    }
                };
                synchronized (this.f3750b.f3748b) {
                    iCustomTabsCallback.asBinder().linkToDeath(deathRecipient, 0);
                    this.f3750b.f3748b.put(iCustomTabsCallback.asBinder(), deathRecipient);
                }
                return this.f3750b.m2026e(customTabsSessionToken);
            } catch (RemoteException unused) {
                return false;
            }
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: E */
        public Bundle mo182E(String str, Bundle bundle) {
            return this.f3750b.m2023b(str, bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: H */
        public boolean mo183H(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle) {
            return this.f3750b.m2030i(new CustomTabsSessionToken(iCustomTabsCallback, m2036j0(bundle)), uri, m2037k0(bundle), bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: I */
        public boolean mo184I(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
            return m2039m0(iCustomTabsCallback, m2036j0(bundle));
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: Z */
        public boolean mo185Z(ICustomTabsCallback iCustomTabsCallback, Uri uri) {
            return this.f3750b.m2030i(new CustomTabsSessionToken(iCustomTabsCallback, null), uri, null, new Bundle());
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: b */
        public boolean mo186b(ICustomTabsCallback iCustomTabsCallback, int i3, Uri uri, Bundle bundle) {
            return this.f3750b.m2033l(new CustomTabsSessionToken(iCustomTabsCallback, m2036j0(bundle)), i3, uri, bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: e */
        public boolean mo187e(ICustomTabsCallback iCustomTabsCallback, Uri uri, int i3, Bundle bundle) {
            return this.f3750b.m2028g(new CustomTabsSessionToken(iCustomTabsCallback, m2036j0(bundle)), uri, i3, bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: e0 */
        public boolean mo188e0(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
            return this.f3750b.m2024c(new CustomTabsSessionToken(iCustomTabsCallback, m2036j0(bundle)), bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: j */
        public boolean mo189j(ICustomTabsCallback iCustomTabsCallback, IBinder iBinder, Bundle bundle) {
            return this.f3750b.m2031j(new CustomTabsSessionToken(iCustomTabsCallback, m2036j0(bundle)), EngagementSignalsCallbackRemote.m2069a(iBinder), bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: l */
        public boolean mo190l(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
            return this.f3750b.m2032k(new CustomTabsSessionToken(iCustomTabsCallback, m2036j0(bundle)), bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: p */
        public boolean mo191p(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle, List list) {
            return this.f3750b.m2025d(new CustomTabsSessionToken(iCustomTabsCallback, m2036j0(bundle)), uri, bundle, list);
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: q */
        public boolean mo192q(long j3) {
            return this.f3750b.m2034m(j3);
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: t */
        public int mo193t(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle) {
            return this.f3750b.m2027f(new CustomTabsSessionToken(iCustomTabsCallback, m2036j0(bundle)), str, bundle);
        }

        @Override // android.support.customtabs.ICustomTabsService
        /* JADX INFO: renamed from: v */
        public boolean mo194v(ICustomTabsCallback iCustomTabsCallback) {
            return m2039m0(iCustomTabsCallback, null);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FilePurpose {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Relation {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Result {
    }

    /* JADX INFO: renamed from: a */
    protected boolean m2022a(CustomTabsSessionToken customTabsSessionToken) {
        try {
            synchronized (this.f3748b) {
                try {
                    IBinder iBinderM2067a = customTabsSessionToken.m2067a();
                    if (iBinderM2067a == null) {
                        return false;
                    }
                    iBinderM2067a.unlinkToDeath((IBinder.DeathRecipient) this.f3748b.get(iBinderM2067a), 0);
                    this.f3748b.remove(iBinderM2067a);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (NoSuchElementException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    protected abstract Bundle m2023b(String str, Bundle bundle);

    /* JADX INFO: renamed from: c */
    protected boolean m2024c(CustomTabsSessionToken customTabsSessionToken, Bundle bundle) {
        return false;
    }

    /* JADX INFO: renamed from: d */
    protected abstract boolean m2025d(CustomTabsSessionToken customTabsSessionToken, Uri uri, Bundle bundle, List list);

    /* JADX INFO: renamed from: e */
    protected abstract boolean m2026e(CustomTabsSessionToken customTabsSessionToken);

    /* JADX INFO: renamed from: f */
    protected abstract int m2027f(CustomTabsSessionToken customTabsSessionToken, String str, Bundle bundle);

    /* JADX INFO: renamed from: g */
    protected abstract boolean m2028g(CustomTabsSessionToken customTabsSessionToken, Uri uri, int i3, Bundle bundle);

    /* JADX INFO: renamed from: h */
    protected abstract boolean m2029h(CustomTabsSessionToken customTabsSessionToken, Uri uri);

    /* JADX INFO: renamed from: i */
    protected boolean m2030i(CustomTabsSessionToken customTabsSessionToken, Uri uri, Uri uri2, Bundle bundle) {
        return m2029h(customTabsSessionToken, uri);
    }

    /* JADX INFO: renamed from: j */
    protected boolean m2031j(CustomTabsSessionToken customTabsSessionToken, EngagementSignalsCallback engagementSignalsCallback, Bundle bundle) {
        return false;
    }

    /* JADX INFO: renamed from: k */
    protected abstract boolean m2032k(CustomTabsSessionToken customTabsSessionToken, Bundle bundle);

    /* JADX INFO: renamed from: l */
    protected abstract boolean m2033l(CustomTabsSessionToken customTabsSessionToken, int i3, Uri uri, Bundle bundle);

    /* JADX INFO: renamed from: m */
    protected abstract boolean m2034m(long j3);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f3749c;
    }
}
