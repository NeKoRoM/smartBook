package com.p346my.tracker;

import android.content.pm.PackageInfo;
import com.p346my.tracker.config.AntiFraudConfig;
import com.p346my.tracker.obfuscated.C18153a1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes14.dex */
public final class MyTrackerConfig {
    private final C18153a1 trackerConfig;

    public interface InstalledPackagesProvider {
        List<PackageInfo> getInstalledPackages();
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface OkHttpClientProvider {
        OkHttpClient getOkHttpClient();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Region {

        /* JADX INFO: renamed from: EU */
        public static final int f129685EU = 1;

        /* JADX INFO: renamed from: RU */
        public static final int f129686RU = 0;
    }

    private MyTrackerConfig(C18153a1 c18153a1) {
        this.trackerConfig = c18153a1;
    }

    static MyTrackerConfig newConfig(C18153a1 c18153a1) {
        return new MyTrackerConfig(c18153a1);
    }

    public AntiFraudConfig getAntiFraudConfig() {
        return this.trackerConfig.m118445a();
    }

    public String getApkPreinstallParams() {
        return this.trackerConfig.m118454b();
    }

    public int getBufferingPeriod() {
        return this.trackerConfig.m118466e();
    }

    public int getForcingPeriod() {
        return this.trackerConfig.m118468f();
    }

    public String getId() {
        return this.trackerConfig.m118470g();
    }

    public int getLaunchTimeout() {
        return this.trackerConfig.m118472i();
    }

    @Deprecated
    public String getVendorAppPackage() {
        return this.trackerConfig.m118476m();
    }

    public boolean isAutotrackingPurchaseEnabled() {
        return this.trackerConfig.m118477n();
    }

    public boolean isTrackingEnvironmentEnabled() {
        return this.trackerConfig.m118478o();
    }

    public boolean isTrackingLaunchEnabled() {
        return this.trackerConfig.m118479p();
    }

    public boolean isTrackingLocationEnabled() {
        return this.trackerConfig.m118480q();
    }

    public boolean isTrackingPreinstallEnabled() {
        return this.trackerConfig.m118481r();
    }

    public boolean isTrackingPreinstallThirdPartyEnabled() {
        return this.trackerConfig.m118482s();
    }

    public void setAntiFraudConfig(AntiFraudConfig antiFraudConfig) {
        this.trackerConfig.m118450a(antiFraudConfig);
    }

    public MyTrackerConfig setApkPreinstallParams(String str) {
        this.trackerConfig.m118452a(str);
        return this;
    }

    public MyTrackerConfig setAutotrackingPurchaseEnabled(boolean z2) {
        this.trackerConfig.m118453a(z2);
        return this;
    }

    public MyTrackerConfig setBufferingPeriod(int i3) {
        this.trackerConfig.m118446a(i3);
        return this;
    }

    @Deprecated
    public MyTrackerConfig setDefaultVendorAppPackage() {
        this.trackerConfig.m118483u();
        return this;
    }

    public MyTrackerConfig setForcingPeriod(int i3) {
        this.trackerConfig.m118455b(i3);
        return this;
    }

    public MyTrackerConfig setInstalledPackagesProvider(InstalledPackagesProvider installedPackagesProvider) {
        this.trackerConfig.m118448a(installedPackagesProvider);
        return this;
    }

    public MyTrackerConfig setLaunchTimeout(int i3) {
        this.trackerConfig.m118459c(i3);
        return this;
    }

    public MyTrackerConfig setOkHttpClientProvider(OkHttpClientProvider okHttpClientProvider) {
        this.trackerConfig.m118449a(okHttpClientProvider);
        return this;
    }

    public MyTrackerConfig setProxyHost(String str) {
        this.trackerConfig.m118460c(str);
        return this;
    }

    public MyTrackerConfig setRegion(int i3) {
        this.trackerConfig.m118463d(i3);
        return this;
    }

    public MyTrackerConfig setTrackingEnvironmentEnabled(boolean z2) {
        this.trackerConfig.m118457b(z2);
        return this;
    }

    public MyTrackerConfig setTrackingLaunchEnabled(boolean z2) {
        this.trackerConfig.m118461c(z2);
        return this;
    }

    public MyTrackerConfig setTrackingLocationEnabled(boolean z2) {
        this.trackerConfig.m118465d(z2);
        return this;
    }

    public MyTrackerConfig setTrackingPreinstallEnabled(boolean z2) {
        this.trackerConfig.m118467e(z2);
        return this;
    }

    public MyTrackerConfig setTrackingPreinstallThirdPartyEnabled(boolean z2) {
        this.trackerConfig.m118469f(z2);
        return this;
    }

    @Deprecated
    public MyTrackerConfig setVendorAppPackage(String str) {
        this.trackerConfig.m118464d(str);
        return this;
    }
}
