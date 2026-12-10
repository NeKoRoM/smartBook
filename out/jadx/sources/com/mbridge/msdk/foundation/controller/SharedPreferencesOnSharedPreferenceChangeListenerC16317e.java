package com.mbridge.msdk.foundation.controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.e */
/* JADX INFO: loaded from: classes9.dex */
public final class SharedPreferencesOnSharedPreferenceChangeListenerC16317e implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a */
    private String f122769a;

    /* JADX INFO: renamed from: e */
    private int f122773e;

    /* JADX INFO: renamed from: g */
    private boolean f122775g;

    /* JADX INFO: renamed from: h */
    private boolean f122776h;

    /* JADX INFO: renamed from: i */
    private boolean f122777i;

    /* JADX INFO: renamed from: j */
    private boolean f122778j;

    /* JADX INFO: renamed from: k */
    private boolean f122779k;

    /* JADX INFO: renamed from: l */
    private a f122780l;

    /* JADX INFO: renamed from: m */
    private final SharedPreferences f122781m;

    /* JADX INFO: renamed from: b */
    private String f122770b = "";

    /* JADX INFO: renamed from: c */
    private String f122771c = "";

    /* JADX INFO: renamed from: d */
    private String f122772d = "";

    /* JADX INFO: renamed from: f */
    private boolean f122774f = false;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.e$a */
    /* JADX INFO: loaded from: classes7.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo112023a();
    }

    public SharedPreferencesOnSharedPreferenceChangeListenerC16317e(Context context) {
        this.f122769a = "";
        this.f122773e = 0;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context.getApplicationContext());
        this.f122781m = defaultSharedPreferences;
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        }
        if (defaultSharedPreferences != null) {
            this.f122769a = defaultSharedPreferences.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, "");
            this.f122773e = defaultSharedPreferences.getInt("IABTCF_gdprApplies", 0);
            m112042a(defaultSharedPreferences.getString("IABTCF_PurposeConsents", ""));
            m112044b(defaultSharedPreferences.getString("IABTCF_VendorConsents", ""));
            m112045c(defaultSharedPreferences.getString("IABTCF_AddtlConsent", ""));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m112042a(String str) {
        this.f122775g = m112043a(str, 1);
        this.f122776h = m112043a(str, 2);
        this.f122770b = str;
    }

    /* JADX INFO: renamed from: a */
    private boolean m112043a(String str, int i3) {
        return m112046d(str) && i3 <= str.length() && i3 >= 1 && '1' == str.charAt(i3 - 1);
    }

    /* JADX INFO: renamed from: b */
    private void m112044b(String str) {
        this.f122777i = m112043a(str, 867);
        this.f122771c = str;
    }

    /* JADX INFO: renamed from: c */
    private void m112045c(String str) {
        this.f122772d = str;
        if (TextUtils.isEmpty(str)) {
            this.f122778j = true;
            return;
        }
        if (MBridgeConstans.GOOGLE_ATP_ID == -1) {
            this.f122779k = false;
            return;
        }
        this.f122779k = true;
        try {
            String[] strArrSplit = str.split("~");
            if (strArrSplit.length > 1) {
                if (TextUtils.isEmpty(strArrSplit[1])) {
                    this.f122778j = false;
                } else {
                    this.f122778j = str.contains(String.valueOf(MBridgeConstans.GOOGLE_ATP_ID));
                }
            }
        } catch (Throwable th) {
            C16489af.m112967b("TCStringManager", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m112046d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("[01]+");
    }

    /* JADX INFO: renamed from: a */
    public final String m112047a() {
        return this.f122769a;
    }

    /* JADX INFO: renamed from: a */
    public final void m112048a(a aVar) {
        if (aVar != null) {
            this.f122780l = aVar;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m112049b() {
        boolean z2 = true;
        if (this.f122773e == 0) {
            this.f122774f = true;
            return true;
        }
        if (!m112046d(this.f122770b) || !m112046d(this.f122771c)) {
            this.f122774f = z2;
        } else if (MBridgeConstans.VERIFY_ATP_CONSENT) {
            this.f122774f = (this.f122777i || (this.f122779k && this.f122778j)) && this.f122775g && this.f122776h;
        } else {
            if (!this.f122777i || !this.f122775g || !this.f122776h) {
                z2 = false;
            }
            this.f122774f = z2;
        }
        return this.f122774f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        byte b3;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            switch (str) {
                case "IABTCF_PurposeConsents":
                    b3 = 2;
                    break;
                case "IABTCF_gdprApplies":
                    b3 = 1;
                    break;
                case "IABTCF_TCString":
                    b3 = 0;
                    break;
                case "IABTCF_AddtlConsent":
                    b3 = 4;
                    break;
                case "IABTCF_VendorConsents":
                    b3 = 3;
                    break;
                default:
                    b3 = -1;
                    break;
            }
            if (b3 == 0) {
                this.f122769a = sharedPreferences.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, "");
            } else if (b3 == 1) {
                this.f122773e = sharedPreferences.getInt("IABTCF_gdprApplies", 0);
            } else if (b3 == 2) {
                m112042a(sharedPreferences.getString("IABTCF_PurposeConsents", ""));
            } else if (b3 == 3) {
                m112044b(sharedPreferences.getString("IABTCF_VendorConsents", ""));
            } else if (b3 == 4) {
                m112045c(sharedPreferences.getString("IABTCF_AddtlConsent", ""));
            }
            a aVar = this.f122780l;
            if (aVar != null) {
                aVar.mo112023a();
            }
        } catch (Throwable th) {
            C16489af.m112967b("TCStringManager", th.getMessage());
        }
    }
}
