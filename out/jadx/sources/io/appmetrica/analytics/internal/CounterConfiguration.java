package io.appmetrica.analytics.internal;

import android.content.ContentValues;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreutils.internal.LocationUtils;
import io.appmetrica.analytics.impl.AbstractC24168hn;

/* JADX INFO: loaded from: classes11.dex */
public class CounterConfiguration implements Parcelable {
    public static final Parcelable.Creator<CounterConfiguration> CREATOR = new C24641b();

    /* JADX INFO: renamed from: a */
    private final ContentValues f166089a;

    public CounterConfiguration() {
        this.f166089a = new ContentValues();
    }

    private CounterConfiguration(ContentValues contentValues) {
        this.f166089a = contentValues;
    }

    /* synthetic */ CounterConfiguration(ContentValues contentValues, int i3) {
        this(contentValues);
    }

    public CounterConfiguration(AppMetricaConfig appMetricaConfig, @NonNull CounterConfigurationReporterType counterConfigurationReporterType) {
        this();
        synchronized (this) {
            applyFromConfig(appMetricaConfig);
            setReporterType(counterConfigurationReporterType);
        }
    }

    public CounterConfiguration(@NonNull ReporterConfig reporterConfig) {
        this();
        synchronized (this) {
            m146008a(reporterConfig.apiKey);
            m146013d(reporterConfig.sessionTimeout);
            m146007a(reporterConfig.dispatchPeriodSeconds);
            m146010b(reporterConfig.maxReportsCount);
            m146009b(reporterConfig.logs);
            m146006a(reporterConfig.dataSendingEnabled);
            m146012c(reporterConfig.maxReportsInDatabaseCount);
            m146011b(reporterConfig.apiKey);
        }
    }

    public CounterConfiguration(@NonNull CounterConfiguration counterConfiguration) {
        synchronized (counterConfiguration) {
            this.f166089a = new ContentValues(counterConfiguration.f166089a);
        }
    }

    public CounterConfiguration(@NonNull CounterConfigurationReporterType counterConfigurationReporterType) {
        this();
        synchronized (this) {
            setReporterType(counterConfigurationReporterType);
        }
    }

    public CounterConfiguration(@NonNull String str) {
        this();
        synchronized (this) {
            setApiKey(str);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m146006a(Boolean bool) {
        if (AbstractC24168hn.m145264a(bool)) {
            setDataSendingEnabled(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m146007a(Integer num) {
        if (AbstractC24168hn.m145264a(num)) {
            setDispatchPeriod(num.intValue());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m146008a(String str) {
        if (AbstractC24168hn.m145264a(str)) {
            setApiKey(str);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m146009b(Boolean bool) {
        if (AbstractC24168hn.m145264a(bool)) {
            setLogEnabled(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m146010b(Integer num) {
        if (AbstractC24168hn.m145264a(num)) {
            setMaxReportsCount(num.intValue());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m146011b(String str) {
        if ("20799a27-fa80-4b36-b2db-0f8141f24180".equals(str)) {
            setReporterType(CounterConfigurationReporterType.SELF_SDK);
        } else {
            setReporterType(CounterConfigurationReporterType.MANUAL);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m146012c(Integer num) {
        if (AbstractC24168hn.m145264a(num)) {
            this.f166089a.put("MAX_REPORTS_IN_DB_COUNT", num);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m146013d(Integer num) {
        if (AbstractC24168hn.m145264a(num)) {
            setSessionTimeout(num.intValue());
        }
    }

    public static CounterConfiguration fromBundle(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        try {
            return (CounterConfiguration) bundle.getParcelable("COUNTER_CFG_OBJ");
        } catch (Throwable unused) {
            return null;
        }
    }

    public synchronized void applyFromConfig(@NonNull AppMetricaConfig appMetricaConfig) {
        try {
            m146008a(appMetricaConfig.apiKey);
            m146013d(appMetricaConfig.sessionTimeout);
            if (AbstractC24168hn.m145264a(appMetricaConfig.location)) {
                setManualLocation(appMetricaConfig.location);
            }
            if (AbstractC24168hn.m145264a(appMetricaConfig.locationTracking)) {
                setLocationTracking(appMetricaConfig.locationTracking.booleanValue());
            }
            if (AbstractC24168hn.m145264a(appMetricaConfig.deviceType)) {
                setDeviceType(appMetricaConfig.deviceType);
            }
            m146007a(appMetricaConfig.dispatchPeriodSeconds);
            m146010b(appMetricaConfig.maxReportsCount);
            m146009b(appMetricaConfig.logs);
            if (!TextUtils.isEmpty(appMetricaConfig.appVersion)) {
                setCustomAppVersion(appMetricaConfig.appVersion);
            }
            if (AbstractC24168hn.m145264a(appMetricaConfig.appBuildNumber)) {
                setAppBuildNumber(appMetricaConfig.appBuildNumber.intValue());
            }
            if (AbstractC24168hn.m145264a(appMetricaConfig.firstActivationAsUpdate)) {
                setFirstActivationAsUpdate(appMetricaConfig.firstActivationAsUpdate.booleanValue());
            }
            m146006a(appMetricaConfig.dataSendingEnabled);
            m146012c(appMetricaConfig.maxReportsInDatabaseCount);
            Boolean bool = appMetricaConfig.nativeCrashReporting;
            if (AbstractC24168hn.m145264a(bool)) {
                this.f166089a.put("CFG_NATIVE_CRASHES_ENABLED", bool);
            }
            if (AbstractC24168hn.m145264a(appMetricaConfig.revenueAutoTrackingEnabled)) {
                setRevenueAutoTrackingEnabled(appMetricaConfig.revenueAutoTrackingEnabled.booleanValue());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getApiKey() {
        return this.f166089a.getAsString("CFG_API_KEY");
    }

    public String getAppBuildNumber() {
        return this.f166089a.getAsString("CFG_APP_VERSION_CODE");
    }

    public String getAppVersion() {
        return this.f166089a.getAsString("CFG_APP_VERSION");
    }

    public Boolean getDataSendingEnabled() {
        return this.f166089a.getAsBoolean("CFG_DATA_SENDING_ENABLED");
    }

    @Nullable
    public String getDeviceType() {
        return this.f166089a.getAsString("CFG_DEVICE_SIZE_TYPE");
    }

    @Nullable
    public Integer getDispatchPeriod() {
        return this.f166089a.getAsInteger("CFG_DISPATCH_PERIOD");
    }

    public Location getManualLocation() {
        if (this.f166089a.containsKey("CFG_MANUAL_LOCATION")) {
            return LocationUtils.bytesToLocation(this.f166089a.getAsByteArray("CFG_MANUAL_LOCATION"));
        }
        return null;
    }

    @Nullable
    public Integer getMaxReportsCount() {
        return this.f166089a.getAsInteger("CFG_MAX_REPORTS_COUNT");
    }

    @Nullable
    public Integer getMaxReportsInDbCount() {
        return this.f166089a.getAsInteger("MAX_REPORTS_IN_DB_COUNT");
    }

    @Nullable
    public Boolean getReportNativeCrashesEnabled() {
        return this.f166089a.getAsBoolean("CFG_NATIVE_CRASHES_ENABLED");
    }

    @NonNull
    public CounterConfigurationReporterType getReporterType() {
        return CounterConfigurationReporterType.fromStringValue(this.f166089a.getAsString("CFG_REPORTER_TYPE"));
    }

    @Nullable
    public Integer getSessionTimeout() {
        return this.f166089a.getAsInteger("CFG_SESSION_TIMEOUT");
    }

    public String getUuid() {
        return this.f166089a.getAsString("CFG_UUID");
    }

    @Nullable
    public Boolean isFirstActivationAsUpdate() {
        return this.f166089a.getAsBoolean("CFG_IS_FIRST_ACTIVATION_AS_UPDATE");
    }

    @Nullable
    public Boolean isLocationTrackingEnabled() {
        return this.f166089a.getAsBoolean("CFG_LOCATION_TRACKING");
    }

    @Nullable
    public Boolean isLogEnabled() {
        return this.f166089a.getAsBoolean("CFG_IS_LOG_ENABLED");
    }

    @Nullable
    public synchronized Boolean isRevenueAutoTrackingEnabled() {
        return this.f166089a.getAsBoolean("CFG_REVENUE_AUTO_TRACKING_ENABLED");
    }

    @VisibleForTesting
    public synchronized void setApiKey(String str) {
        this.f166089a.put("CFG_API_KEY", str);
    }

    public synchronized void setAppBuildNumber(int i3) {
        this.f166089a.put("CFG_APP_VERSION_CODE", String.valueOf(i3));
    }

    public final synchronized void setCustomAppVersion(String str) {
        this.f166089a.put("CFG_APP_VERSION", str);
    }

    public final synchronized void setDataSendingEnabled(boolean z2) {
        this.f166089a.put("CFG_DATA_SENDING_ENABLED", Boolean.valueOf(z2));
    }

    public final synchronized void setDeviceType(@Nullable String str) {
        ContentValues contentValues = this.f166089a;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        contentValues.put("CFG_DEVICE_SIZE_TYPE", str);
    }

    @VisibleForTesting
    public synchronized void setDispatchPeriod(int i3) {
        this.f166089a.put("CFG_DISPATCH_PERIOD", Integer.valueOf(i3));
    }

    public final synchronized void setFirstActivationAsUpdate(boolean z2) {
        this.f166089a.put("CFG_IS_FIRST_ACTIVATION_AS_UPDATE", Boolean.valueOf(z2));
    }

    public synchronized void setLocationTracking(boolean z2) {
        this.f166089a.put("CFG_LOCATION_TRACKING", Boolean.valueOf(z2));
    }

    public synchronized void setLogEnabled(boolean z2) {
        this.f166089a.put("CFG_IS_LOG_ENABLED", Boolean.valueOf(z2));
    }

    public final synchronized void setManualLocation(@Nullable Location location) {
        this.f166089a.put("CFG_MANUAL_LOCATION", LocationUtils.locationToBytes(location));
    }

    @VisibleForTesting
    public synchronized void setMaxReportsCount(int i3) {
        ContentValues contentValues = this.f166089a;
        if (i3 <= 0) {
            i3 = Integer.MAX_VALUE;
        }
        contentValues.put("CFG_MAX_REPORTS_COUNT", Integer.valueOf(i3));
    }

    @VisibleForTesting
    public void setMaxReportsInDbCount(int i3) {
        this.f166089a.put("MAX_REPORTS_IN_DB_COUNT", Integer.valueOf(i3));
    }

    public synchronized void setReporterType(@NonNull CounterConfigurationReporterType counterConfigurationReporterType) {
        this.f166089a.put("CFG_REPORTER_TYPE", counterConfigurationReporterType.getStringValue());
    }

    public synchronized void setRevenueAutoTrackingEnabled(boolean z2) {
        this.f166089a.put("CFG_REVENUE_AUTO_TRACKING_ENABLED", Boolean.valueOf(z2));
    }

    @VisibleForTesting
    public synchronized void setSessionTimeout(int i3) {
        this.f166089a.put("CFG_SESSION_TIMEOUT", Integer.valueOf(i3));
    }

    public synchronized void setUuid(String str) {
        this.f166089a.put("CFG_UUID", str);
    }

    public synchronized void toBundle(Bundle bundle) {
        bundle.putParcelable("COUNTER_CFG_OBJ", this);
    }

    public synchronized String toString() {
        return "CounterConfiguration{mParamsMapping=" + this.f166089a + '}';
    }

    @Override // android.os.Parcelable
    public synchronized void writeToParcel(Parcel parcel, int i3) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("io.appmetrica.analytics.internal.CounterConfiguration.data", this.f166089a);
        parcel.writeBundle(bundle);
    }
}
