package com.applovin.impl;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.applovin.impl.l0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4567l0 {

    /* JADX INFO: renamed from: a */
    private static boolean f55927a = true;

    /* JADX INFO: renamed from: b */
    private static final Object f55928b = new Object();

    /* JADX INFO: renamed from: c */
    private static final Collection f55929c = new HashSet();

    /* JADX INFO: renamed from: d */
    private static boolean f55930d = false;

    /* JADX INFO: renamed from: e */
    private static a f55931e = null;

    /* JADX INFO: renamed from: com.applovin.impl.l0$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private boolean f55932a;

        /* JADX INFO: renamed from: b */
        private String f55933b = "";

        /* JADX INFO: renamed from: c */
        private EnumC28235a f55934c = EnumC28235a.NOT_SET;

        /* JADX INFO: renamed from: com.applovin.impl.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes10.dex */
        public enum EnumC28235a {
            NOT_SET("dnt_not_set"),
            ON("dnt_on"),
            OFF("dnt_off");


            /* JADX INFO: renamed from: a */
            private final String f55939a;

            EnumC28235a(String str) {
                this.f55939a = str;
            }

            /* JADX INFO: renamed from: b */
            public String m49355b() {
                return this.f55939a;
            }
        }

        /* JADX INFO: renamed from: a */
        public String m49347a() {
            return this.f55933b;
        }

        /* JADX INFO: renamed from: a */
        public void m49348a(EnumC28235a enumC28235a) {
            this.f55934c = enumC28235a;
        }

        /* JADX INFO: renamed from: a */
        public void m49349a(String str) {
            this.f55933b = str;
        }

        /* JADX INFO: renamed from: a */
        public void m49350a(boolean z2) {
            this.f55932a = z2;
        }

        /* JADX INFO: renamed from: a */
        protected boolean m49351a(Object obj) {
            return obj instanceof a;
        }

        /* JADX INFO: renamed from: b */
        public EnumC28235a m49352b() {
            return this.f55934c;
        }

        /* JADX INFO: renamed from: c */
        public boolean m49353c() {
            return this.f55932a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!aVar.m49351a(this) || m49353c() != aVar.m49353c()) {
                return false;
            }
            String strM49347a = m49347a();
            String strM49347a2 = aVar.m49347a();
            if (strM49347a != null ? !strM49347a.equals(strM49347a2) : strM49347a2 != null) {
                return false;
            }
            EnumC28235a enumC28235aM49352b = m49352b();
            EnumC28235a enumC28235aM49352b2 = aVar.m49352b();
            return enumC28235aM49352b != null ? enumC28235aM49352b.equals(enumC28235aM49352b2) : enumC28235aM49352b2 == null;
        }

        public int hashCode() {
            int i3 = m49353c() ? 79 : 97;
            String strM49347a = m49347a();
            int iHashCode = ((i3 + 59) * 59) + (strM49347a == null ? 43 : strM49347a.hashCode());
            EnumC28235a enumC28235aM49352b = m49352b();
            return (iHashCode * 59) + (enumC28235aM49352b != null ? enumC28235aM49352b.hashCode() : 43);
        }

        public String toString() {
            return "AdvertisingInfoCollector.AdvertisingIdInformation(adTrackingLimited=" + m49353c() + ", advertisingId=" + m49347a() + ", dntCode=" + m49352b() + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    private static a m49343a(Context context) {
        a aVar;
        HashSet hashSet;
        AbstractC5325yp.m54218a();
        Object obj = f55928b;
        synchronized (obj) {
            try {
                if (f55930d) {
                    return f55931e;
                }
                Collection collection = f55929c;
                boolean zIsEmpty = collection.isEmpty();
                CountDownLatch countDownLatch = new CountDownLatch(1);
                collection.add(countDownLatch);
                if (zIsEmpty) {
                    a aVarM49346c = m49346c(context);
                    synchronized (obj) {
                        f55930d = true;
                        f55931e = aVarM49346c;
                        hashSet = new HashSet(collection);
                        collection.clear();
                    }
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((CountDownLatch) it.next()).countDown();
                    }
                }
                try {
                    if (!countDownLatch.await(60L, TimeUnit.SECONDS)) {
                        C5030n.m52223h("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }: collection timeout");
                    }
                } catch (InterruptedException e3) {
                    C5030n.m52220c("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }", e3);
                }
                synchronized (f55928b) {
                    aVar = f55931e;
                }
                return aVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m49344a() {
        return AbstractC5325yp.m54238a("com.google.android.gms.ads.identifier.AdvertisingIdClient");
    }

    /* JADX INFO: renamed from: b */
    public static a m49345b(Context context) {
        return m49343a(context);
    }

    /* JADX INFO: renamed from: c */
    private static a m49346c(Context context) {
        a aVarCollectGoogleAdvertisingInfo = collectGoogleAdvertisingInfo(context);
        if (aVarCollectGoogleAdvertisingInfo == null) {
            aVarCollectGoogleAdvertisingInfo = collectFireOSAdvertisingInfo(context);
        }
        return aVarCollectGoogleAdvertisingInfo == null ? new a() : aVarCollectGoogleAdvertisingInfo;
    }

    @Nullable
    private static a collectFireOSAdvertisingInfo(Context context) {
        if (f55927a) {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                a aVar = new a();
                aVar.m49349a(StringUtils.emptyIfNull(Settings.Secure.getString(contentResolver, "advertising_id")));
                boolean z2 = Settings.Secure.getInt(contentResolver, CommonUrlParts.LIMIT_AD_TRACKING) != 0;
                aVar.m49350a(z2);
                aVar.m49348a(z2 ? a.EnumC28235a.ON : a.EnumC28235a.OFF);
                return aVar;
            } catch (Settings.SettingNotFoundException e3) {
                C5030n.m52220c("DataCollector", "Unable to determine if Fire OS limited ad tracking is turned on", e3);
            } catch (Throwable th) {
                C5030n.m52220c("DataCollector", "Unable to collect Fire OS IDFA", th);
            }
        }
        f55927a = false;
        return null;
    }

    @Nullable
    private static a collectGoogleAdvertisingInfo(Context context) {
        AbstractC5325yp.m54218a();
        if (!m49344a()) {
            if (AppLovinSdkUtils.isFireOS(context)) {
                return null;
            }
            C5030n.m52223h("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }");
            return null;
        }
        try {
            a aVar = new a();
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            boolean zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
            aVar.m49350a(zIsLimitAdTrackingEnabled);
            aVar.m49348a(zIsLimitAdTrackingEnabled ? a.EnumC28235a.ON : a.EnumC28235a.OFF);
            aVar.m49349a(advertisingIdInfo.getId());
            return aVar;
        } catch (Throwable th) {
            if (AppLovinSdkUtils.isFireOS(context)) {
                return null;
            }
            C5030n.m52220c("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }", th);
            return null;
        }
    }
}
