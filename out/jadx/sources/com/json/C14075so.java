package com.json;

import android.text.TextUtils;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.utils.IronSourceUtils;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.so */
/* JADX INFO: loaded from: classes2.dex */
public class C14075so {

    /* JADX INFO: renamed from: b */
    private static C14075so f103583b;

    /* JADX INFO: renamed from: a */
    private final ConcurrentHashMap<String, NetworkSettings> f103584a = new ConcurrentHashMap<>();

    private C14075so() {
    }

    /* JADX INFO: renamed from: c */
    public static synchronized C14075so m98262c() {
        try {
            if (f103583b == null) {
                f103583b = new C14075so();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f103583b;
    }

    /* JADX INFO: renamed from: a */
    public HashSet<String> m98263a(String str, String str2) {
        HashSet<String> hashSet = new HashSet<>();
        try {
            for (NetworkSettings networkSettings : this.f103584a.values()) {
                if (networkSettings.getProviderTypeForReflection().equals(str)) {
                    if (networkSettings.getRewardedVideoSettings() != null && networkSettings.getRewardedVideoSettings().length() > 0 && !TextUtils.isEmpty(networkSettings.getRewardedVideoSettings().optString(str2))) {
                        hashSet.add(networkSettings.getRewardedVideoSettings().optString(str2));
                    }
                    if (networkSettings.getInterstitialSettings() != null && networkSettings.getInterstitialSettings().length() > 0 && !TextUtils.isEmpty(networkSettings.getInterstitialSettings().optString(str2))) {
                        hashSet.add(networkSettings.getInterstitialSettings().optString(str2));
                    }
                    if (networkSettings.getBannerSettings() != null && networkSettings.getBannerSettings().length() > 0 && !TextUtils.isEmpty(networkSettings.getBannerSettings().optString(str2))) {
                        hashSet.add(networkSettings.getBannerSettings().optString(str2));
                    }
                    if (networkSettings.getNativeAdSettings() != null && networkSettings.getNativeAdSettings().length() > 0 && !TextUtils.isEmpty(networkSettings.getNativeAdSettings().optString(str2))) {
                        hashSet.add(networkSettings.getNativeAdSettings().optString(str2));
                    }
                }
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public void m98264a() {
        this.f103584a.clear();
    }

    /* JADX INFO: renamed from: a */
    public void m98265a(NetworkSettings networkSettings) {
        if (networkSettings == null || TextUtils.isEmpty(networkSettings.getProviderName())) {
            return;
        }
        this.f103584a.put(networkSettings.getProviderName(), networkSettings);
    }

    /* JADX INFO: renamed from: a */
    public boolean m98266a(String str) {
        return this.f103584a.containsKey(str);
    }

    /* JADX INFO: renamed from: b */
    public NetworkSettings m98267b(String str) {
        NetworkSettings networkSettings = this.f103584a.get(str);
        if (networkSettings != null) {
            return networkSettings;
        }
        NetworkSettings networkSettings2 = new NetworkSettings(str);
        m98265a(networkSettings2);
        return networkSettings2;
    }

    /* JADX INFO: renamed from: b */
    public void m98268b() {
        for (NetworkSettings networkSettings : this.f103584a.values()) {
            if (networkSettings.isMultipleInstances() && !TextUtils.isEmpty(networkSettings.getProviderTypeForReflection())) {
                NetworkSettings networkSettingsM98267b = m98267b(networkSettings.getProviderDefaultInstance());
                networkSettings.setApplicationSettings(IronSourceUtils.mergeJsons(networkSettings.getApplicationSettings(), networkSettingsM98267b.getApplicationSettings()));
                networkSettings.setInterstitialSettings(IronSourceUtils.mergeJsons(networkSettings.getInterstitialSettings(), networkSettingsM98267b.getInterstitialSettings()));
                networkSettings.setRewardedVideoSettings(IronSourceUtils.mergeJsons(networkSettings.getRewardedVideoSettings(), networkSettingsM98267b.getRewardedVideoSettings()));
                networkSettings.setBannerSettings(IronSourceUtils.mergeJsons(networkSettings.getBannerSettings(), networkSettingsM98267b.getBannerSettings()));
                networkSettings.setNativeAdSettings(IronSourceUtils.mergeJsons(networkSettings.getNativeAdSettings(), networkSettingsM98267b.getNativeAdSettings()));
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public NetworkSettings m98269c(String str) {
        for (NetworkSettings networkSettings : this.f103584a.values()) {
            if ("IronSource".equals(networkSettings.getProviderTypeForReflection()) && str.equalsIgnoreCase(networkSettings.getSubProviderId())) {
                return networkSettings;
            }
        }
        return new NetworkSettings(str);
    }

    /* JADX INFO: renamed from: d */
    public ConcurrentHashMap<String, NetworkSettings> m98270d() {
        return this.f103584a;
    }
}
