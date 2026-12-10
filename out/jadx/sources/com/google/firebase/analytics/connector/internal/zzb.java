package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzjf;
import com.google.android.gms.measurement.internal.zzji;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzlh;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.mbridge.msdk.MBridgeConstans;

/* JADX INFO: loaded from: classes12.dex */
public final class zzb {

    /* JADX INFO: renamed from: a */
    private static final ImmutableSet f88839a = ImmutableSet.m80303F("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");

    /* JADX INFO: renamed from: b */
    private static final ImmutableList f88840b = ImmutableList.m80198E("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* JADX INFO: renamed from: c */
    private static final ImmutableList f88841c = ImmutableList.m80196C("auto", MBridgeConstans.DYNAMIC_VIEW_WX_APP, "am");

    /* JADX INFO: renamed from: d */
    private static final ImmutableList f88842d = ImmutableList.m80195B("_r", "_dbg");

    /* JADX INFO: renamed from: e */
    private static final ImmutableList f88843e = new ImmutableList.Builder().m80215j(zzjj.zza).m80215j(zzjj.zzb).m80218m();

    /* JADX INFO: renamed from: f */
    private static final ImmutableList f88844f = ImmutableList.m80195B("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    /* JADX INFO: renamed from: a */
    public static Bundle m82361a(AnalyticsConnector.ConditionalUserProperty conditionalUserProperty) {
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.f88819a;
        if (str != null) {
            bundle.putString("origin", str);
        }
        String str2 = conditionalUserProperty.f88820b;
        if (str2 != null) {
            bundle.putString("name", str2);
        }
        Object obj = conditionalUserProperty.f88821c;
        if (obj != null) {
            zzjf.zza(bundle, obj);
        }
        String str3 = conditionalUserProperty.f88822d;
        if (str3 != null) {
            bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, str3);
        }
        bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, conditionalUserProperty.f88823e);
        String str4 = conditionalUserProperty.f88824f;
        if (str4 != null) {
            bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, str4);
        }
        Bundle bundle2 = conditionalUserProperty.f88825g;
        if (bundle2 != null) {
            bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, bundle2);
        }
        String str5 = conditionalUserProperty.f88826h;
        if (str5 != null) {
            bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, str5);
        }
        Bundle bundle3 = conditionalUserProperty.f88827i;
        if (bundle3 != null) {
            bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, bundle3);
        }
        bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, conditionalUserProperty.f88828j);
        String str6 = conditionalUserProperty.f88829k;
        if (str6 != null) {
            bundle.putString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, str6);
        }
        Bundle bundle4 = conditionalUserProperty.f88830l;
        if (bundle4 != null) {
            bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, bundle4);
        }
        bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, conditionalUserProperty.f88831m);
        bundle.putBoolean(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, conditionalUserProperty.f88832n);
        bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, conditionalUserProperty.f88833o);
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static AnalyticsConnector.ConditionalUserProperty m82362b(Bundle bundle) {
        Preconditions.checkNotNull(bundle);
        AnalyticsConnector.ConditionalUserProperty conditionalUserProperty = new AnalyticsConnector.ConditionalUserProperty();
        conditionalUserProperty.f88819a = (String) Preconditions.checkNotNull((String) zzjf.zza(bundle, "origin", String.class, null));
        conditionalUserProperty.f88820b = (String) Preconditions.checkNotNull((String) zzjf.zza(bundle, "name", String.class, null));
        conditionalUserProperty.f88821c = zzjf.zza(bundle, "value", Object.class, null);
        conditionalUserProperty.f88822d = (String) zzjf.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, String.class, null);
        conditionalUserProperty.f88823e = ((Long) zzjf.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.class, 0L)).longValue();
        conditionalUserProperty.f88824f = (String) zzjf.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, String.class, null);
        conditionalUserProperty.f88825g = (Bundle) zzjf.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, Bundle.class, null);
        conditionalUserProperty.f88826h = (String) zzjf.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, String.class, null);
        conditionalUserProperty.f88827i = (Bundle) zzjf.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, Bundle.class, null);
        conditionalUserProperty.f88828j = ((Long) zzjf.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.class, 0L)).longValue();
        conditionalUserProperty.f88829k = (String) zzjf.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, String.class, null);
        conditionalUserProperty.f88830l = (Bundle) zzjf.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, Bundle.class, null);
        conditionalUserProperty.f88832n = ((Boolean) zzjf.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.ACTIVE, Boolean.class, Boolean.FALSE)).booleanValue();
        conditionalUserProperty.f88831m = ((Long) zzjf.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.class, 0L)).longValue();
        conditionalUserProperty.f88833o = ((Long) zzjf.zza(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, Long.class, 0L)).longValue();
        return conditionalUserProperty;
    }

    /* JADX INFO: renamed from: c */
    public static String m82363c(String str) {
        String strZza = zzji.zza(str);
        return strZza != null ? strZza : str;
    }

    /* JADX INFO: renamed from: d */
    public static void m82364d(String str, String str2, Bundle bundle) {
        if ("clx".equals(str) && "_ae".equals(str2)) {
            bundle.putLong("_r", 1L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static boolean m82365e(String str, Bundle bundle) {
        if (f88840b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        ImmutableList immutableList = f88842d;
        int size = immutableList.size();
        int i3 = 0;
        while (i3 < size) {
            E e3 = immutableList.get(i3);
            i3++;
            if (bundle.containsKey((String) e3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static boolean m82366f(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals(AppMeasurement.FCM_ORIGIN) || str.equals("frc");
        }
        if ("_ln".equals(str2)) {
            return str.equals(AppMeasurement.FCM_ORIGIN) || str.equals(AppMeasurement.FIAM_ORIGIN);
        }
        if (f88843e.contains(str2)) {
            return false;
        }
        ImmutableList immutableList = f88844f;
        int size = immutableList.size();
        int i3 = 0;
        while (i3 < size) {
            E e3 = immutableList.get(i3);
            i3++;
            if (str2.matches((String) e3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m82367g(AnalyticsConnector.ConditionalUserProperty conditionalUserProperty) {
        String str;
        if (conditionalUserProperty == null || (str = conditionalUserProperty.f88819a) == null || str.isEmpty()) {
            return false;
        }
        Object obj = conditionalUserProperty.f88821c;
        if ((obj != null && zzlh.zza(obj) == null) || !m82370j(str) || !m82366f(str, conditionalUserProperty.f88820b)) {
            return false;
        }
        String str2 = conditionalUserProperty.f88829k;
        if (str2 != null && (!m82365e(str2, conditionalUserProperty.f88830l) || !m82368h(str, conditionalUserProperty.f88829k, conditionalUserProperty.f88830l))) {
            return false;
        }
        String str3 = conditionalUserProperty.f88826h;
        if (str3 != null && (!m82365e(str3, conditionalUserProperty.f88827i) || !m82368h(str, conditionalUserProperty.f88826h, conditionalUserProperty.f88827i))) {
            return false;
        }
        String str4 = conditionalUserProperty.f88824f;
        if (str4 != null) {
            return m82365e(str4, conditionalUserProperty.f88825g) && m82368h(str, conditionalUserProperty.f88824f, conditionalUserProperty.f88825g);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static boolean m82368h(String str, String str2, Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!m82370j(str) || bundle == null) {
            return false;
        }
        ImmutableList immutableList = f88842d;
        int size = immutableList.size();
        int i3 = 0;
        while (i3 < size) {
            E e3 = immutableList.get(i3);
            i3++;
            if (bundle.containsKey((String) e3)) {
                return false;
            }
        }
        str.hashCode();
        switch (str) {
            case "fcm":
                bundle.putString("_cis", "fcm_integration");
                return true;
            case "fdl":
                bundle.putString("_cis", "fdl_integration");
                return true;
            case "fiam":
                bundle.putString("_cis", "fiam_integration");
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m82369i(String str) {
        return !f88839a.contains(str);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m82370j(String str) {
        return !f88841c.contains(str);
    }
}
