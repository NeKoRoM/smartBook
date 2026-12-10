package com.google.firebase.crashlytics;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.analytics.BlockingAnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.analytics.BreadcrumbAnalyticsEventReceiver;
import com.google.firebase.crashlytics.internal.analytics.CrashlyticsOriginAnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.analytics.UnavailableAnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource;
import com.google.firebase.crashlytics.internal.breadcrumbs.DisabledBreadcrumbSource;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class AnalyticsDeferredProxy {

    /* JADX INFO: renamed from: a */
    private final Deferred f89090a;

    /* JADX INFO: renamed from: b */
    private volatile AnalyticsEventLogger f89091b;

    /* JADX INFO: renamed from: c */
    private volatile BreadcrumbSource f89092c;

    /* JADX INFO: renamed from: d */
    private final List f89093d;

    public AnalyticsDeferredProxy(Deferred deferred) {
        this(deferred, new DisabledBreadcrumbSource(), new UnavailableAnalyticsEventLogger());
    }

    public AnalyticsDeferredProxy(Deferred deferred, BreadcrumbSource breadcrumbSource, AnalyticsEventLogger analyticsEventLogger) {
        this.f89090a = deferred;
        this.f89092c = breadcrumbSource;
        this.f89093d = new ArrayList();
        this.f89091b = analyticsEventLogger;
        m82653f();
    }

    /* JADX INFO: renamed from: f */
    private void m82653f() {
        this.f89090a.mo82556a(new Deferred.DeferredHandler() { // from class: com.google.firebase.crashlytics.c
            @Override // com.google.firebase.inject.Deferred.DeferredHandler
            /* JADX INFO: renamed from: a */
            public final void mo82570a(Provider provider) {
                this.f89101a.m82656i(provider);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void m82654g(String str, Bundle bundle) {
        this.f89091b.mo82675a(str, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public /* synthetic */ void m82655h(BreadcrumbHandler breadcrumbHandler) {
        synchronized (this) {
            try {
                if (this.f89092c instanceof DisabledBreadcrumbSource) {
                    this.f89093d.add(breadcrumbHandler);
                }
                this.f89092c.mo82674a(breadcrumbHandler);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m82656i(Provider provider) {
        Logger.m82701f().m82702b("AnalyticsConnector now available.");
        AnalyticsConnector analyticsConnector = (AnalyticsConnector) provider.get();
        CrashlyticsOriginAnalyticsEventLogger crashlyticsOriginAnalyticsEventLogger = new CrashlyticsOriginAnalyticsEventLogger(analyticsConnector);
        CrashlyticsAnalyticsListener crashlyticsAnalyticsListener = new CrashlyticsAnalyticsListener();
        if (m82657j(analyticsConnector, crashlyticsAnalyticsListener) == null) {
            Logger.m82701f().m82710k("Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        Logger.m82701f().m82702b("Registered Firebase Analytics listener.");
        BreadcrumbAnalyticsEventReceiver breadcrumbAnalyticsEventReceiver = new BreadcrumbAnalyticsEventReceiver();
        BlockingAnalyticsEventLogger blockingAnalyticsEventLogger = new BlockingAnalyticsEventLogger(crashlyticsOriginAnalyticsEventLogger, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, TimeUnit.MILLISECONDS);
        synchronized (this) {
            try {
                Iterator it = this.f89093d.iterator();
                while (it.hasNext()) {
                    breadcrumbAnalyticsEventReceiver.mo82674a((BreadcrumbHandler) it.next());
                }
                crashlyticsAnalyticsListener.m82662d(breadcrumbAnalyticsEventReceiver);
                crashlyticsAnalyticsListener.m82663e(blockingAnalyticsEventLogger);
                this.f89092c = breadcrumbAnalyticsEventReceiver;
                this.f89091b = blockingAnalyticsEventLogger;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private static AnalyticsConnector.AnalyticsConnectorHandle m82657j(AnalyticsConnector analyticsConnector, CrashlyticsAnalyticsListener crashlyticsAnalyticsListener) {
        AnalyticsConnector.AnalyticsConnectorHandle analyticsConnectorHandleMo82354e = analyticsConnector.mo82354e("clx", crashlyticsAnalyticsListener);
        if (analyticsConnectorHandleMo82354e == null) {
            Logger.m82701f().m82702b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
            analyticsConnectorHandleMo82354e = analyticsConnector.mo82354e(AppMeasurement.CRASH_ORIGIN, crashlyticsAnalyticsListener);
            if (analyticsConnectorHandleMo82354e != null) {
                Logger.m82701f().m82710k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
            }
        }
        return analyticsConnectorHandleMo82354e;
    }

    /* JADX INFO: renamed from: d */
    public AnalyticsEventLogger m82658d() {
        return new AnalyticsEventLogger() { // from class: com.google.firebase.crashlytics.b
            @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
            /* JADX INFO: renamed from: a */
            public final void mo82675a(String str, Bundle bundle) {
                this.f89100a.m82654g(str, bundle);
            }
        };
    }

    /* JADX INFO: renamed from: e */
    public BreadcrumbSource m82659e() {
        return new BreadcrumbSource() { // from class: com.google.firebase.crashlytics.a
            @Override // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource
            /* JADX INFO: renamed from: a */
            public final void mo82674a(BreadcrumbHandler breadcrumbHandler) {
                this.f89099a.m82655h(breadcrumbHandler);
            }
        };
    }
}
