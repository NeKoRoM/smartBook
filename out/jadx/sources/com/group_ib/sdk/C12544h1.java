package com.group_ib.sdk;

import android.app.KeyguardManager;
import android.os.Build;
import android.provider.Settings;
import android.provider.Telephony;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

/* JADX INFO: renamed from: com.group_ib.sdk.h1 */
/* JADX INFO: loaded from: classes14.dex */
public final class C12544h1 extends AbstractC12595t0 {
    public C12544h1(MobileSdkService mobileSdkService) {
        super(mobileSdkService, Integer.MAX_VALUE, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
    }

    @Override // com.group_ib.sdk.AbstractC12595t0
    /* JADX INFO: renamed from: a */
    public final void mo88982a(C12568m1 c12568m1) {
        boolean zIsDeviceSecure;
        try {
            String defaultSmsPackage = Telephony.Sms.getDefaultSmsPackage(this.f94432a);
            if (defaultSmsPackage != null) {
                c12568m1.put("DefaultSMSApp", defaultSmsPackage);
            }
        } catch (Exception e3) {
            C12572n1.m89095i("ParamsRegular", "get default sms app failed", e3);
        }
        try {
            c12568m1.put("NonMarketAppsEnabled", m89040d() ? C13781a.f101796g : "false");
            c12568m1.put("DeveloperModeEnabled", m89039c() ? C13781a.f101796g : "false");
            KeyguardManager keyguardManager = (KeyguardManager) this.f94432a.getSystemService("keyguard");
            if (keyguardManager != null) {
                zIsDeviceSecure = Build.VERSION.SDK_INT >= 23 ? keyguardManager.isDeviceSecure() : keyguardManager.isKeyguardSecure();
            } else {
                zIsDeviceSecure = false;
            }
            c12568m1.put("IsDeviceSecured", zIsDeviceSecure ? C13781a.f101796g : "false");
        } catch (Exception e4) {
            C12572n1.m89095i("ParamsRegular", "get phone params failed", e4);
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m89039c() {
        try {
            return Settings.Secure.getInt(this.f94432a.getContentResolver(), "development_settings_enabled", 0) != 0;
        } catch (Exception e3) {
            C12572n1.m89095i("ParamsRegular", "detection of development mode enabled is failed", e3);
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m89040d() {
        try {
            return Settings.Secure.getInt(this.f94432a.getContentResolver(), "install_non_market_apps", 0) != 0;
        } catch (Exception e3) {
            C12572n1.m89095i("ParamsRegular", "detection of non market apps enabled is failed", e3);
            return false;
        }
    }
}
