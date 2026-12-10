package com.bykv.p040vk.openvk.preload.falconx.statistic;

import android.os.Build;
import com.bykv.p040vk.openvk.preload.p054a.p055a.InterfaceC5510c;
import com.json.C12918ad;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes2.dex */
public class Common {

    @InterfaceC5510c(m55780a = "app_version")
    public String appVersion;

    @InterfaceC5510c(m55780a = "device_id")
    public String deviceId;

    @InterfaceC5510c(m55780a = TtmlNode.TAG_REGION)
    public String region;

    @InterfaceC5510c(m55780a = "sdk_version")
    public String sdkVersion = "2.0.3-rc.9-pangle";

    @InterfaceC5510c(m55780a = "device_model")
    public String deviceModel = Build.MODEL;

    /* JADX INFO: renamed from: os */
    @InterfaceC5510c(m55780a = C12918ad.f95495y)
    public int f62678os = 0;
}
