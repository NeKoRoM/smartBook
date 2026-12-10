package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.util.Log;

/* JADX INFO: loaded from: classes11.dex */
public class CustomTabsSessionToken {

    /* JADX INFO: renamed from: a */
    final ICustomTabsCallback f3762a;

    /* JADX INFO: renamed from: b */
    private final PendingIntent f3763b;

    /* JADX INFO: renamed from: c */
    private final CustomTabsCallback f3764c;

    /* JADX INFO: loaded from: classes4.dex */
    static class MockCallback extends ICustomTabsCallback.Stub {
        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: K */
        public void mo166K(String str, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: L */
        public void mo167L(Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: S */
        public void mo168S(Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: T */
        public void mo169T(Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: a0 */
        public void mo170a0(String str, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback.Stub, android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: c */
        public void mo171c(int i3, int i4, int i5, int i6, int i7, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: c0 */
        public void mo172c0(Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: d0 */
        public void mo173d0(int i3, Uri uri, boolean z2, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: f */
        public Bundle mo174f(String str, Bundle bundle) {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: s */
        public void mo175s(int i3, int i4, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        /* JADX INFO: renamed from: x */
        public void mo176x(int i3, Bundle bundle) {
        }
    }

    CustomTabsSessionToken(ICustomTabsCallback iCustomTabsCallback, PendingIntent pendingIntent) {
        if (iCustomTabsCallback == null && pendingIntent == null) {
            throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
        }
        this.f3762a = iCustomTabsCallback;
        this.f3763b = pendingIntent;
        this.f3764c = iCustomTabsCallback == null ? null : new CustomTabsCallback() { // from class: androidx.browser.customtabs.CustomTabsSessionToken.1
            @Override // androidx.browser.customtabs.CustomTabsCallback
            public void extraCallback(String str, Bundle bundle) {
                try {
                    CustomTabsSessionToken.this.f3762a.mo166K(str, bundle);
                } catch (RemoteException unused) {
                    Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
                }
            }

            @Override // androidx.browser.customtabs.CustomTabsCallback
            public Bundle extraCallbackWithResult(String str, Bundle bundle) {
                try {
                    return CustomTabsSessionToken.this.f3762a.mo174f(str, bundle);
                } catch (RemoteException unused) {
                    Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
                    return null;
                }
            }

            @Override // androidx.browser.customtabs.CustomTabsCallback
            public void onActivityLayout(int i3, int i4, int i5, int i6, int i7, Bundle bundle) {
                try {
                    CustomTabsSessionToken.this.f3762a.mo171c(i3, i4, i5, i6, i7, bundle);
                } catch (RemoteException unused) {
                    Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
                }
            }

            @Override // androidx.browser.customtabs.CustomTabsCallback
            public void onActivityResized(int i3, int i4, Bundle bundle) {
                try {
                    CustomTabsSessionToken.this.f3762a.mo175s(i3, i4, bundle);
                } catch (RemoteException unused) {
                    Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
                }
            }

            @Override // androidx.browser.customtabs.CustomTabsCallback
            public void onMessageChannelReady(Bundle bundle) {
                try {
                    CustomTabsSessionToken.this.f3762a.mo172c0(bundle);
                } catch (RemoteException unused) {
                    Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
                }
            }

            @Override // androidx.browser.customtabs.CustomTabsCallback
            public void onMinimized(Bundle bundle) {
                try {
                    CustomTabsSessionToken.this.f3762a.mo168S(bundle);
                } catch (RemoteException unused) {
                    Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
                }
            }

            @Override // androidx.browser.customtabs.CustomTabsCallback
            public void onNavigationEvent(int i3, Bundle bundle) {
                try {
                    CustomTabsSessionToken.this.f3762a.mo176x(i3, bundle);
                } catch (RemoteException unused) {
                    Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
                }
            }

            @Override // androidx.browser.customtabs.CustomTabsCallback
            public void onPostMessage(String str, Bundle bundle) {
                try {
                    CustomTabsSessionToken.this.f3762a.mo170a0(str, bundle);
                } catch (RemoteException unused) {
                    Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
                }
            }

            @Override // androidx.browser.customtabs.CustomTabsCallback
            public void onRelationshipValidationResult(int i3, Uri uri, boolean z2, Bundle bundle) {
                try {
                    CustomTabsSessionToken.this.f3762a.mo173d0(i3, uri, z2, bundle);
                } catch (RemoteException unused) {
                    Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
                }
            }

            @Override // androidx.browser.customtabs.CustomTabsCallback
            public void onUnminimized(Bundle bundle) {
                try {
                    CustomTabsSessionToken.this.f3762a.mo169T(bundle);
                } catch (RemoteException unused) {
                    Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
                }
            }

            @Override // androidx.browser.customtabs.CustomTabsCallback
            public void onWarmupCompleted(Bundle bundle) {
                try {
                    CustomTabsSessionToken.this.f3762a.mo167L(bundle);
                } catch (RemoteException unused) {
                    Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
                }
            }
        };
    }

    /* JADX INFO: renamed from: b */
    private IBinder m2066b() {
        ICustomTabsCallback iCustomTabsCallback = this.f3762a;
        if (iCustomTabsCallback != null) {
            return iCustomTabsCallback.asBinder();
        }
        throw new IllegalStateException("CustomTabSessionToken must have valid binder or pending session");
    }

    /* JADX INFO: renamed from: a */
    IBinder m2067a() {
        ICustomTabsCallback iCustomTabsCallback = this.f3762a;
        if (iCustomTabsCallback == null) {
            return null;
        }
        return iCustomTabsCallback.asBinder();
    }

    /* JADX INFO: renamed from: c */
    PendingIntent m2068c() {
        return this.f3763b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CustomTabsSessionToken)) {
            return false;
        }
        CustomTabsSessionToken customTabsSessionToken = (CustomTabsSessionToken) obj;
        PendingIntent pendingIntentM2068c = customTabsSessionToken.m2068c();
        PendingIntent pendingIntent = this.f3763b;
        if ((pendingIntent == null) != (pendingIntentM2068c == null)) {
            return false;
        }
        return pendingIntent != null ? pendingIntent.equals(pendingIntentM2068c) : m2066b().equals(customTabsSessionToken.m2066b());
    }

    public int hashCode() {
        PendingIntent pendingIntent = this.f3763b;
        return pendingIntent != null ? pendingIntent.hashCode() : m2066b().hashCode();
    }
}
