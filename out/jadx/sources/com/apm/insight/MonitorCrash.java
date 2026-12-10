package com.apm.insight;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.p028f.C3933b;
import com.apm.insight.p032j.C3949b;
import com.apm.insight.p034l.C3981p;
import com.apm.insight.runtime.C4025o;
import com.apm.insight.runtime.ConfigManager;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public class MonitorCrash {
    private static volatile boolean sAppMonitorCrashInit;
    Config mConfig;
    AttachUserData mCustomData;
    AttachUserData mCustomLongData;
    HeaderParams mParams;
    HashMap<String, String> mTagMap = new HashMap<>();

    /* JADX INFO: loaded from: classes9.dex */
    public class Config {
        String mAid;
        String mChannel;
        String mDeviceId;
        String[] mPackageName;
        String mSSID;
        String[] mSoList;
        String[] mThreadList;
        String mUID;
        long mVersionInt = -1;
        String mVersionStr;

        public Config() {
        }

        public Config setChannel(String str) {
            this.mChannel = str;
            C3949b.m44780d();
            return this;
        }

        public Config setDeviceId(String str) {
            this.mDeviceId = str;
            C3949b.m44780d();
            return this;
        }

        public Config setPackageName(String str) {
            return setPackageName(str);
        }

        public Config setPackageName(String... strArr) {
            this.mPackageName = strArr;
            C3949b.m44780d();
            return this;
        }

        public Config setSSID(String str) {
            this.mSSID = str;
            C3949b.m44780d();
            return this;
        }

        public Config setSoList(String[] strArr) {
            this.mSoList = strArr;
            C3949b.m44780d();
            return this;
        }

        public Config setThreadList(String[] strArr) {
            this.mThreadList = strArr;
            C3949b.m44780d();
            return this;
        }

        public Config setUID(String str) {
            this.mUID = str;
            C3949b.m44780d();
            return this;
        }
    }

    public interface HeaderParams {
        Map<String, Object> getCommonParams();
    }

    private MonitorCrash(Context context, String str, long j3, String str2) {
        Config config = new Config();
        this.mConfig = config;
        config.mAid = str;
        config.mVersionInt = j3;
        config.mVersionStr = str2;
        C3940h.m44702a(context, this);
    }

    private MonitorCrash(String str, long j3, String str2, String... strArr) {
        Config config = new Config();
        this.mConfig = config;
        config.mAid = str;
        config.mVersionInt = j3;
        config.mVersionStr = str2;
        config.mPackageName = strArr;
        C3940h.m44703a(this);
    }

    @Nullable
    public static MonitorCrash init(Context context, String str, long j3, String str2) {
        if (sAppMonitorCrashInit) {
            return null;
        }
        synchronized (MonitorCrash.class) {
            try {
                if (sAppMonitorCrashInit) {
                    return null;
                }
                sAppMonitorCrashInit = true;
                C4025o.m45370a(context, true, true, true, true, 0L);
                return new MonitorCrash(context, str, j3, str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static MonitorCrash initSDK(Context context, String str, long j3, String str2, String str3) {
        C4025o.m45370a(context, true, true, true, true, 0L);
        MonitorCrash monitorCrash = new MonitorCrash(str, j3, str2, str3);
        monitorCrash.config().setPackageName(str3);
        return monitorCrash;
    }

    public static MonitorCrash initSDK(Context context, String str, long j3, String str2, String str3, String[] strArr) {
        C4025o.m45370a(context, true, true, true, true, 0L);
        MonitorCrash monitorCrash = new MonitorCrash(str, j3, str2, str3);
        monitorCrash.config().setPackageName(str3).setSoList(strArr);
        return monitorCrash;
    }

    public static MonitorCrash initSDK(Context context, String str, long j3, String str2, String... strArr) {
        C4025o.m45370a(context, true, true, true, true, 0L);
        MonitorCrash monitorCrash = new MonitorCrash(str, j3, str2, strArr);
        monitorCrash.config().setPackageName(strArr);
        return monitorCrash;
    }

    public static MonitorCrash initSDK(Context context, String str, long j3, String str2, String[] strArr, String[] strArr2) {
        C4025o.m45370a(context, true, true, true, true, 0L);
        MonitorCrash monitorCrash = new MonitorCrash(str, j3, str2, strArr);
        monitorCrash.config().setPackageName(strArr).setSoList(strArr2);
        return monitorCrash;
    }

    public MonitorCrash addTags(String str, String str2) {
        this.mTagMap.put(str, str2);
        return this;
    }

    @NonNull
    public Config config() {
        return this.mConfig;
    }

    public void registerCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        if (this == C3940h.f52097b) {
            C4025o.m45371a(iCrashCallback, crashType);
        } else {
            C4025o.m45371a((ICrashCallback) new C3902b(this.mConfig.mAid, iCrashCallback), crashType);
        }
    }

    public void registerOOMCallback(IOOMCallback iOOMCallback) {
        if (this == C3940h.f52097b) {
            C4025o.m45372a(iOOMCallback);
        } else {
            C4025o.m45372a(new C3902b(this.mConfig.mAid, iOOMCallback));
        }
    }

    public void reportCustomErr(String str, String str2, Throwable th) {
        C3933b.m44654a(this, th, str, true, null, str2, "core_exception_monitor");
    }

    public MonitorCrash setCustomDataCallback(AttachUserData attachUserData) {
        this.mCustomData = attachUserData;
        return this;
    }

    public MonitorCrash setReportUrl(String str) {
        int i3;
        if (TextUtils.isEmpty(str)) {
            return this;
        }
        int iIndexOf = str.indexOf("://");
        if (iIndexOf < 0) {
            str = "https://" + str;
            i3 = 8;
        } else {
            i3 = iIndexOf + 3;
        }
        int iIndexOf2 = str.indexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, i3);
        if (iIndexOf2 >= 0) {
            str = str.substring(0, iIndexOf2);
        }
        C3981p.m45041a((Object) ("set url " + str));
        C3944i.m44758i().setLaunchCrashUrl(str + ConfigManager.EXCEPTION_URL_SUFFIX);
        C3944i.m44758i().setJavaCrashUploadUrl(str + ConfigManager.JAVA_URL_SUFFIX);
        C3944i.m44758i().setNativeCrashUrl(str + ConfigManager.NATIVE_URL_SUFFIX);
        C3944i.m44758i().setConfigUrl(str + ConfigManager.CONFIG_URL_SUFFIX);
        return this;
    }

    public MonitorCrash withOtherHeaders(@Nullable HeaderParams headerParams) {
        this.mParams = headerParams;
        return this;
    }
}
