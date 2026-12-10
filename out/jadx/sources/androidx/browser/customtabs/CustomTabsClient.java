package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class CustomTabsClient {

    /* JADX INFO: renamed from: a */
    private final ICustomTabsService f3696a;

    /* JADX INFO: renamed from: b */
    private final ComponentName f3697b;

    /* JADX INFO: renamed from: c */
    private final Context f3698c;

    /* JADX INFO: renamed from: androidx.browser.customtabs.CustomTabsClient$1 */
    /* JADX INFO: loaded from: classes4.dex */
    class C04861 extends CustomTabsServiceConnection {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f3699b;

        @Override // androidx.browser.customtabs.CustomTabsServiceConnection
        public final void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
            customTabsClient.m2002g(0L);
            this.f3699b.unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    CustomTabsClient(ICustomTabsService iCustomTabsService, ComponentName componentName, Context context) {
        this.f3696a = iCustomTabsService;
        this.f3697b = componentName;
        this.f3698c = context;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1996a(Context context, String str, CustomTabsServiceConnection customTabsServiceConnection) {
        customTabsServiceConnection.setApplicationContext(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, customTabsServiceConnection, 33);
    }

    /* JADX INFO: renamed from: b */
    private ICustomTabsCallback.Stub m1997b(final CustomTabsCallback customTabsCallback) {
        return new ICustomTabsCallback.Stub() { // from class: androidx.browser.customtabs.CustomTabsClient.2

            /* JADX INFO: renamed from: b */
            private Handler f3700b = new Handler(Looper.getMainLooper());

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: K */
            public void mo166K(final String str, final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f3700b.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.extraCallback(str, bundle);
                    }
                });
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: L */
            public void mo167L(final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f3700b.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.7
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onWarmupCompleted(bundle);
                    }
                });
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: S */
            public void mo168S(final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f3700b.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.9
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onMinimized(bundle);
                    }
                });
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: T */
            public void mo169T(final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f3700b.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.10
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onUnminimized(bundle);
                    }
                });
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: a0 */
            public void mo170a0(final String str, final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f3700b.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.4
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onPostMessage(str, bundle);
                    }
                });
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: c */
            public void mo171c(final int i3, final int i4, final int i5, final int i6, final int i7, final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f3700b.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.8
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onActivityLayout(i3, i4, i5, i6, i7, bundle);
                    }
                });
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: c0 */
            public void mo172c0(final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f3700b.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.3
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onMessageChannelReady(bundle);
                    }
                });
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: d0 */
            public void mo173d0(final int i3, final Uri uri, final boolean z2, final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f3700b.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.5
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onRelationshipValidationResult(i3, uri, z2, bundle);
                    }
                });
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: f */
            public Bundle mo174f(String str, Bundle bundle) {
                CustomTabsCallback customTabsCallback2 = customTabsCallback;
                if (customTabsCallback2 == null) {
                    return null;
                }
                return customTabsCallback2.extraCallbackWithResult(str, bundle);
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: s */
            public void mo175s(final int i3, final int i4, final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f3700b.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.6
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onActivityResized(i3, i4, bundle);
                    }
                });
            }

            @Override // android.support.customtabs.ICustomTabsCallback
            /* JADX INFO: renamed from: x */
            public void mo176x(final int i3, final Bundle bundle) {
                if (customTabsCallback == null) {
                    return;
                }
                this.f3700b.post(new Runnable() { // from class: androidx.browser.customtabs.CustomTabsClient.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        customTabsCallback.onNavigationEvent(i3, bundle);
                    }
                });
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static String m1998c(Context context, List list) {
        return m1999d(context, list, false);
    }

    /* JADX INFO: renamed from: d */
    public static String m1999d(Context context, List list, boolean z2) {
        ResolveInfo resolveInfoResolveActivity;
        PackageManager packageManager = context.getPackageManager();
        List<String> arrayList = list == null ? new ArrayList() : list;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if (!z2 && (resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
        for (String str2 : arrayList) {
            intent2.setPackage(str2);
            if (packageManager.resolveService(intent2, 0) != null) {
                return str2;
            }
        }
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    }

    /* JADX INFO: renamed from: f */
    private CustomTabsSession m2000f(CustomTabsCallback customTabsCallback, PendingIntent pendingIntent) {
        boolean zMo194v;
        ICustomTabsCallback.Stub stubM1997b = m1997b(customTabsCallback);
        try {
            if (pendingIntent != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                zMo194v = this.f3696a.mo184I(stubM1997b, bundle);
            } else {
                zMo194v = this.f3696a.mo194v(stubM1997b);
            }
            if (zMo194v) {
                return new CustomTabsSession(this.f3696a, stubM1997b, this.f3697b, pendingIntent);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public CustomTabsSession m2001e(CustomTabsCallback customTabsCallback) {
        return m2000f(customTabsCallback, null);
    }

    /* JADX INFO: renamed from: g */
    public boolean m2002g(long j3) {
        try {
            return this.f3696a.mo192q(j3);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
