package com.google.firebase.analytics.connector;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdy;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.DataCollectionDefaultChange;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.internal.zze;
import com.google.firebase.analytics.connector.internal.zzg;
import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Subscriber;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
public class AnalyticsConnectorImpl implements AnalyticsConnector {

    /* JADX INFO: renamed from: c */
    private static volatile AnalyticsConnector f88834c;

    /* JADX INFO: renamed from: a */
    private final AppMeasurementSdk f88835a;

    /* JADX INFO: renamed from: b */
    final Map f88836b;

    private AnalyticsConnectorImpl(AppMeasurementSdk appMeasurementSdk) {
        Preconditions.checkNotNull(appMeasurementSdk);
        this.f88835a = appMeasurementSdk;
        this.f88836b = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: h */
    public static AnalyticsConnector m82358h(FirebaseApp firebaseApp, Context context, Subscriber subscriber) {
        Preconditions.checkNotNull(firebaseApp);
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(subscriber);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (f88834c == null) {
            synchronized (AnalyticsConnectorImpl.class) {
                try {
                    if (f88834c == null) {
                        Bundle bundle = new Bundle(1);
                        if (firebaseApp.m82284u()) {
                            subscriber.mo82541b(DataCollectionDefaultChange.class, new Executor() { // from class: com.google.firebase.analytics.connector.zza
                                @Override // java.util.concurrent.Executor
                                public final void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new EventHandler() { // from class: com.google.firebase.analytics.connector.zzb
                                @Override // com.google.firebase.events.EventHandler
                                /* JADX INFO: renamed from: a */
                                public final void mo82373a(Event event) {
                                    AnalyticsConnectorImpl.m82359i(event);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", firebaseApp.m82283t());
                        }
                        f88834c = new AnalyticsConnectorImpl(zzdy.zza(context, (String) null, (String) null, (String) null, bundle).zzb());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f88834c;
    }

    /* JADX INFO: renamed from: i */
    static /* synthetic */ void m82359i(Event event) {
        boolean z2 = ((DataCollectionDefaultChange) event.m85028a()).f88750a;
        synchronized (AnalyticsConnectorImpl.class) {
            ((AnalyticsConnectorImpl) Preconditions.checkNotNull(f88834c)).f88835a.zza(z2);
        }
    }

    /* JADX INFO: renamed from: j */
    private final boolean m82360j(String str) {
        return (str.isEmpty() || !this.f88836b.containsKey(str) || this.f88836b.get(str) == null) ? false : true;
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    /* JADX INFO: renamed from: a */
    public void mo82350a(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (com.google.firebase.analytics.connector.internal.zzb.m82370j(str) && com.google.firebase.analytics.connector.internal.zzb.m82365e(str2, bundle) && com.google.firebase.analytics.connector.internal.zzb.m82368h(str, str2, bundle)) {
            com.google.firebase.analytics.connector.internal.zzb.m82364d(str, str2, bundle);
            this.f88835a.logEvent(str, str2, bundle);
        }
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    /* JADX INFO: renamed from: b */
    public void mo82351b(String str, String str2, Object obj) {
        if (com.google.firebase.analytics.connector.internal.zzb.m82370j(str) && com.google.firebase.analytics.connector.internal.zzb.m82366f(str, str2)) {
            this.f88835a.setUserProperty(str, str2, obj);
        }
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    /* JADX INFO: renamed from: c */
    public int mo82352c(String str) {
        return this.f88835a.getMaxUserProperties(str);
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        if (str2 == null || com.google.firebase.analytics.connector.internal.zzb.m82365e(str2, bundle)) {
            this.f88835a.clearConditionalUserProperty(str, str2, bundle);
        }
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    /* JADX INFO: renamed from: d */
    public List mo82353d(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Iterator<Bundle> it = this.f88835a.getConditionalUserProperties(str, str2).iterator();
        while (it.hasNext()) {
            arrayList.add(com.google.firebase.analytics.connector.internal.zzb.m82362b(it.next()));
        }
        return arrayList;
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    /* JADX INFO: renamed from: e */
    public AnalyticsConnector.AnalyticsConnectorHandle mo82354e(final String str, AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener) {
        com.google.firebase.analytics.connector.internal.zza zzgVar;
        Preconditions.checkNotNull(analyticsConnectorListener);
        if (!com.google.firebase.analytics.connector.internal.zzb.m82370j(str) || m82360j(str)) {
            return null;
        }
        AppMeasurementSdk appMeasurementSdk = this.f88835a;
        if (AppMeasurement.FIAM_ORIGIN.equals(str)) {
            zzgVar = new zze(appMeasurementSdk, analyticsConnectorListener);
        } else {
            zzgVar = "clx".equals(str) ? new zzg(appMeasurementSdk, analyticsConnectorListener) : null;
        }
        if (zzgVar == null) {
            return null;
        }
        this.f88836b.put(str, zzgVar);
        return new AnalyticsConnector.AnalyticsConnectorHandle(this) { // from class: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.1

            /* JADX INFO: renamed from: b */
            private final /* synthetic */ AnalyticsConnectorImpl f88838b;

            {
                this.f88838b = this;
            }
        };
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    /* JADX INFO: renamed from: f */
    public void mo82355f(AnalyticsConnector.ConditionalUserProperty conditionalUserProperty) {
        if (com.google.firebase.analytics.connector.internal.zzb.m82367g(conditionalUserProperty)) {
            this.f88835a.setConditionalUserProperty(com.google.firebase.analytics.connector.internal.zzb.m82361a(conditionalUserProperty));
        }
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    /* JADX INFO: renamed from: g */
    public Map mo82356g(boolean z2) {
        return this.f88835a.getUserProperties(null, null, z2);
    }
}
