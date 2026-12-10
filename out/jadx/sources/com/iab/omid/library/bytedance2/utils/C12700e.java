package com.iab.omid.library.bytedance2.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.DeviceCategory;
import com.iab.omid.library.bytedance2.adsession.OutputDeviceStatus;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.utils.e */
/* JADX INFO: loaded from: classes2.dex */
public class C12700e {

    /* JADX INFO: renamed from: a */
    private static OutputDeviceStatus f94747a = OutputDeviceStatus.UNKNOWN;

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.utils.e$a */
    /* JADX INFO: loaded from: classes6.dex */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                int intExtra = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                if (intExtra == 0) {
                    OutputDeviceStatus unused = C12700e.f94747a = OutputDeviceStatus.NOT_DETECTED;
                } else if (intExtra == 1) {
                    OutputDeviceStatus unused2 = C12700e.f94747a = OutputDeviceStatus.UNKNOWN;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static OutputDeviceStatus m89602a() {
        return C12696a.m89573a() != DeviceCategory.CTV ? OutputDeviceStatus.UNKNOWN : f94747a;
    }

    /* JADX INFO: renamed from: a */
    public static void m89604a(@NonNull Context context) {
        context.registerReceiver(new a(), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
    }
}
