package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.ResultReceiver;
import android.text.TextUtils;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.AppMetricaConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Re */
/* JADX INFO: loaded from: classes12.dex */
public final class C23755Re implements Parcelable {

    /* JADX INFO: renamed from: a */
    public final ContentValues f163793a;

    /* JADX INFO: renamed from: b */
    public final ResultReceiver f163794b;

    /* JADX INFO: renamed from: c */
    public static final String f163792c = UUID.randomUUID().toString();
    public static final Parcelable.Creator<C23755Re> CREATOR = new C23732Qe();

    public C23755Re(ContentValues contentValues, ResultReceiver resultReceiver) {
        this.f163793a = contentValues == null ? new ContentValues() : contentValues;
        this.f163794b = resultReceiver;
    }

    public C23755Re(Context context, ResultReceiver resultReceiver) {
        ContentValues contentValues = new ContentValues();
        this.f163793a = contentValues;
        contentValues.put("PROCESS_CFG_PROCESS_ID", Integer.valueOf(Process.myPid()));
        contentValues.put("PROCESS_CFG_PROCESS_SESSION_ID", f163792c);
        contentValues.put("PROCESS_CFG_SDK_API_LEVEL", Integer.valueOf(AppMetrica.getLibraryApiLevel()));
        contentValues.put("PROCESS_CFG_PACKAGE_NAME", context.getPackageName());
        this.f163794b = resultReceiver;
    }

    public C23755Re(C23755Re c23755Re) {
        synchronized (c23755Re) {
            this.f163793a = new ContentValues(c23755Re.f163793a);
            this.f163794b = c23755Re.f163794b;
        }
    }

    /* JADX INFO: renamed from: a */
    public final HashMap m144512a() {
        return AbstractC23995bb.m144928c(this.f163793a.getAsString("PROCESS_CFG_CLIDS"));
    }

    /* JADX INFO: renamed from: a */
    public final void m144513a(AppMetricaConfig appMetricaConfig) {
        Object obj = appMetricaConfig.additionalConfig.get("YMM_clids");
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            HashMap mapM144228b = AbstractC23523Hl.m144228b(map);
            synchronized (this) {
                this.f163793a.put("PROCESS_CFG_CLIDS", AbstractC23995bb.m144926b(mapM144228b));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m144514b() {
        String asString = this.f163793a.getAsString("PROCESS_CFG_CUSTOM_HOSTS");
        if (TextUtils.isEmpty(asString)) {
            return null;
        }
        return AbstractC23995bb.m144927b(asString);
    }

    /* JADX INFO: renamed from: b */
    public final void m144515b(AppMetricaConfig appMetricaConfig) {
        List<String> list = appMetricaConfig.customHosts;
        if (list != null) {
            synchronized (this) {
                this.f163793a.put("PROCESS_CFG_CUSTOM_HOSTS", AbstractC24168hn.m145266a((Collection) list) ? null : new JSONArray((Collection) list).toString());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final ResultReceiver m144516c() {
        return this.f163794b;
    }

    /* JADX INFO: renamed from: c */
    public final void m144517c(AppMetricaConfig appMetricaConfig) {
        String str = (String) appMetricaConfig.additionalConfig.get("YMM_distributionReferrer");
        if (str != null) {
            synchronized (this) {
                this.f163793a.put("PROCESS_CFG_DISTRIBUTION_REFERRER", str);
            }
            m144525j();
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m144518d() {
        return this.f163793a.getAsString("PROCESS_CFG_DISTRIBUTION_REFERRER");
    }

    /* JADX INFO: renamed from: d */
    public final void m144519d(AppMetricaConfig appMetricaConfig) {
        if (appMetricaConfig != null) {
            synchronized (this) {
                m144515b(appMetricaConfig);
                m144513a(appMetricaConfig);
                m144517c(appMetricaConfig);
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final String m144520e() {
        return this.f163793a.getAsString("PROCESS_CFG_INSTALL_REFERRER_SOURCE");
    }

    /* JADX INFO: renamed from: f */
    public final String m144521f() {
        return this.f163793a.getAsString("PROCESS_CFG_PACKAGE_NAME");
    }

    /* JADX INFO: renamed from: g */
    public final Integer m144522g() {
        return this.f163793a.getAsInteger("PROCESS_CFG_PROCESS_ID");
    }

    /* JADX INFO: renamed from: h */
    public final String m144523h() {
        return this.f163793a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID");
    }

    /* JADX INFO: renamed from: i */
    public final boolean m144524i() {
        return this.f163793a.containsKey("PROCESS_CFG_CUSTOM_HOSTS");
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m144525j() {
        this.f163793a.put("PROCESS_CFG_INSTALL_REFERRER_SOURCE", "api");
    }

    public final String toString() {
        return "ProcessConfiguration{mParamsMapping=" + this.f163793a + ", mDataResultReceiver=" + this.f163794b + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("CFG_KEY_PROCESS_ENVIRONMENT", this.f163793a);
        bundle.putParcelable("CFG_KEY_PROCESS_ENVIRONMENT_RECEIVER", this.f163794b);
        parcel.writeBundle(bundle);
    }
}
