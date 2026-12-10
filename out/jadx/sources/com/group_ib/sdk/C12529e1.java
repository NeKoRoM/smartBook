package com.group_ib.sdk;

import android.app.admin.DevicePolicyManager;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.e1 */
/* JADX INFO: loaded from: classes11.dex */
public final class C12529e1 extends AbstractC12595t0 {

    /* JADX INFO: renamed from: e */
    public static final String[] f94224e = {"/mnt/windows/BstSharedFolder"};

    public C12529e1(MobileSdkService mobileSdkService) {
        super(mobileSdkService, 1, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00f1  */
    @Override // com.group_ib.sdk.AbstractC12595t0
    /* JADX INFO: renamed from: a */
    public final void mo88982a(C12568m1 c12568m1) {
        JSONArray jSONArray;
        Display defaultDisplay;
        String str;
        String str2;
        try {
            c12568m1.put("AndroidSDK", String.valueOf(Build.VERSION.SDK_INT));
            c12568m1.put("AndroidRelease", Build.VERSION.RELEASE);
            String str3 = Build.SERIAL;
            if (str3 != null) {
                c12568m1.put("Serial", str3);
            }
            String string = Settings.Secure.getString(this.f94432a.getContentResolver(), "android_id");
            if (string != null) {
                c12568m1.put("AndroidID", new C12568m1.a(string));
            }
        } catch (Exception e3) {
            C12572n1.m89095i("ParamsOnce", "get android profile failed", e3);
        }
        try {
            c12568m1.put("PhoneBoard", Build.BOARD);
            c12568m1.put("PhoneBootloader", Build.BOOTLOADER);
            c12568m1.put("PhoneBrand", Build.BRAND);
            c12568m1.put("PhoneDevice", Build.DEVICE);
            c12568m1.put("PhoneDisplay", Build.DISPLAY);
            c12568m1.put("PhoneFingerprint", Build.FINGERPRINT);
            c12568m1.put("PhoneHardware", Build.HARDWARE);
            c12568m1.put("PhoneHost", Build.HOST);
            c12568m1.put("PhoneID", Build.ID);
            c12568m1.put("PhoneManufacturerModel", Build.MANUFACTURER + " " + Build.MODEL);
            c12568m1.put("PhoneProduct", Build.PRODUCT);
            c12568m1.put("PhoneRadio", Build.getRadioVersion());
            if (Build.VERSION.SDK_INT >= 26 && C12548i0.m89048e(this.f94432a, "android.permission.READ_PHONE_STATE")) {
                try {
                    c12568m1.put("PhoneSerial", Build.getSerial());
                } catch (SecurityException unused) {
                    C12572n1.m89100n("ParamsOnce", "get serial number is not permitted");
                }
            }
            DevicePolicyManager devicePolicyManager = (DevicePolicyManager) this.f94432a.getSystemService("device_policy");
            if (devicePolicyManager != null) {
                int storageEncryptionStatus = devicePolicyManager.getStorageEncryptionStatus();
                if (Build.VERSION.SDK_INT < 24 ? storageEncryptionStatus != 3 : !(storageEncryptionStatus == 3 || storageEncryptionStatus == 5)) {
                    str2 = "false";
                } else {
                    str2 = C13781a.f101796g;
                }
            } else {
                str2 = "false";
            }
            c12568m1.put("DeviceEncrypted", str2);
        } catch (Exception e4) {
            C12572n1.m89095i("ParamsOnce", "get phone params failed", e4);
        }
        try {
            synchronized (C12610x.class) {
                str = C12610x.f94485g;
            }
            if (str != null) {
                c12568m1.put("AppVersion", this.f94432a.getPackageManager().getPackageInfo(C12610x.m89184l(), 0).versionName);
            } else {
                c12568m1.put("AppVersion", "N/A");
            }
        } catch (PackageManager.NameNotFoundException e5) {
            C12572n1.m89095i("ParamsOnce", "get app version failed", e5);
        }
        m89010c(c12568m1);
        WindowManager windowManager = (WindowManager) this.f94432a.getSystemService("window");
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            DisplayMetrics displayMetrics = this.f94432a.getResources().getDisplayMetrics();
            if (displayMetrics != null) {
                c12568m1.put("DisplayHeight", Integer.valueOf(point.y));
                c12568m1.put("DisplayWidth", Integer.valueOf(point.x));
                c12568m1.put("DisplayDensity", Float.valueOf(displayMetrics.density));
                c12568m1.put("DisplayDensityDpi", Integer.valueOf(displayMetrics.densityDpi));
                c12568m1.put("DisplayXDPI", Float.valueOf(displayMetrics.xdpi));
                c12568m1.put("DisplayYDPI", Float.valueOf(displayMetrics.ydpi));
            }
        }
        String str4 = f94224e[0];
        char[] cArr = C12548i0.f94288a;
        if (str4 != null ? new File(str4).exists() : false) {
            jSONArray = new JSONArray();
            jSONArray.put(str4);
        } else {
            jSONArray = null;
        }
        if (jSONArray != null) {
            c12568m1.put("FilesExists", jSONArray);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m89010c(C12568m1 c12568m1) {
        String str;
        String str2;
        try {
            PackageManager packageManager = this.f94432a.getPackageManager();
            synchronized (C12610x.class) {
                str2 = C12610x.f94485g;
            }
            str = packageManager.getPackageInfo(str2, 0).versionName;
        } catch (PackageManager.NameNotFoundException e3) {
            e3.printStackTrace();
            str = null;
        }
        HashMap map = new HashMap();
        map.put("as", "2.0.b302271022");
        map.put(TtmlNode.TAG_P, str);
        c12568m1.put(C14170v8.i.f104272q, new JSONObject(map).toString());
    }
}
