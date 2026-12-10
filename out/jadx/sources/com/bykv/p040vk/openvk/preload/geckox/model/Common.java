package com.bykv.p040vk.openvk.preload.geckox.model;

import android.os.Build;
import com.bykv.p040vk.openvk.preload.p054a.p055a.InterfaceC5510c;
import com.json.C12918ad;
import com.json.C14107tj;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: loaded from: classes14.dex */
public class Common {

    /* JADX INFO: renamed from: ac */
    @InterfaceC5510c(m55780a = CampaignEx.KEY_ACTIVITY_PATH_AND_NAME)
    public String f62830ac;

    @InterfaceC5510c(m55780a = C14107tj.f103662b)
    public long aid;

    @InterfaceC5510c(m55780a = "app_name")
    public String appName;

    @InterfaceC5510c(m55780a = "app_version")
    public String appVersion;

    @InterfaceC5510c(m55780a = "device_id")
    public String deviceId;

    @InterfaceC5510c(m55780a = "device_model")
    public String deviceModel;

    @InterfaceC5510c(m55780a = "device_platform")
    public String devicePlatform;

    /* JADX INFO: renamed from: os */
    @InterfaceC5510c(m55780a = C12918ad.f95495y)
    public int f62831os = 0;

    @InterfaceC5510c(m55780a = CommonUrlParts.OS_VERSION)
    public String osVersion;

    @InterfaceC5510c(m55780a = TtmlNode.TAG_REGION)
    public String region;

    @InterfaceC5510c(m55780a = "sdk_version")
    public String sdkVersion;

    @InterfaceC5510c(m55780a = "uid")
    public String uid;

    public Common(long j3, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        sb.append(Build.VERSION.SDK_INT);
        this.osVersion = sb.toString();
        this.deviceModel = Build.MODEL;
        this.devicePlatform = "android";
        this.sdkVersion = "2.0.3-rc.9-pangle";
        this.aid = j3;
        this.appVersion = str;
        this.deviceId = str2;
        this.appName = str3;
        this.f62830ac = str4;
    }

    public Common(long j3, String str, String str2, String str3, String str4, String str5, String str6) {
        StringBuilder sb = new StringBuilder();
        sb.append(Build.VERSION.SDK_INT);
        this.osVersion = sb.toString();
        this.deviceModel = Build.MODEL;
        this.devicePlatform = "android";
        this.sdkVersion = "2.0.3-rc.9-pangle";
        this.aid = j3;
        this.appVersion = str;
        this.deviceId = str2;
        this.appName = str3;
        this.f62830ac = str4;
        this.uid = str5;
        this.region = str6;
    }
}
