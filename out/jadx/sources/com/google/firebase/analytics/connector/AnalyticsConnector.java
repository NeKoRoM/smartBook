package com.google.firebase.analytics.connector;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface AnalyticsConnector {

    @KeepForSdk
    public interface AnalyticsConnectorHandle {
    }

    @KeepForSdk
    public interface AnalyticsConnectorListener {
        /* JADX INFO: renamed from: a */
        void mo82357a(int i3, Bundle bundle);
    }

    /* JADX INFO: loaded from: classes12.dex */
    @KeepForSdk
    public static class ConditionalUserProperty {

        /* JADX INFO: renamed from: a */
        public String f88819a;

        /* JADX INFO: renamed from: b */
        public String f88820b;

        /* JADX INFO: renamed from: c */
        public Object f88821c;

        /* JADX INFO: renamed from: d */
        public String f88822d;

        /* JADX INFO: renamed from: e */
        public long f88823e;

        /* JADX INFO: renamed from: f */
        public String f88824f;

        /* JADX INFO: renamed from: g */
        public Bundle f88825g;

        /* JADX INFO: renamed from: h */
        public String f88826h;

        /* JADX INFO: renamed from: i */
        public Bundle f88827i;

        /* JADX INFO: renamed from: j */
        public long f88828j;

        /* JADX INFO: renamed from: k */
        public String f88829k;

        /* JADX INFO: renamed from: l */
        public Bundle f88830l;

        /* JADX INFO: renamed from: m */
        public long f88831m;

        /* JADX INFO: renamed from: n */
        public boolean f88832n;

        /* JADX INFO: renamed from: o */
        public long f88833o;
    }

    /* JADX INFO: renamed from: a */
    void mo82350a(String str, String str2, Bundle bundle);

    /* JADX INFO: renamed from: b */
    void mo82351b(String str, String str2, Object obj);

    /* JADX INFO: renamed from: c */
    int mo82352c(String str);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    /* JADX INFO: renamed from: d */
    List mo82353d(String str, String str2);

    /* JADX INFO: renamed from: e */
    AnalyticsConnectorHandle mo82354e(String str, AnalyticsConnectorListener analyticsConnectorListener);

    /* JADX INFO: renamed from: f */
    void mo82355f(ConditionalUserProperty conditionalUserProperty);

    /* JADX INFO: renamed from: g */
    Map mo82356g(boolean z2);
}
