package com.bykv.p040vk.openvk.preload.falconx.statistic;

import android.os.SystemClock;
import com.bykv.p040vk.openvk.preload.p054a.p055a.InterfaceC5510c;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes4.dex */
public class InterceptorModel {

    /* JADX INFO: renamed from: ac */
    @InterfaceC5510c(m55780a = CampaignEx.KEY_ACTIVITY_PATH_AND_NAME)
    public String f62679ac;

    @InterfaceC5510c(m55780a = "access_key")
    public String accessKey;

    @InterfaceC5510c(m55780a = "channel")
    public String channel;

    @InterfaceC5510c(m55780a = "err_code")
    public String errCode;

    @InterfaceC5510c(m55780a = "err_msg")
    public String errMsg;

    @InterfaceC5510c(m55780a = "log_id")
    public String logId;

    @InterfaceC5510c(m55780a = "mime_type")
    public String mimeType;

    @InterfaceC5510c(m55780a = "offline_duration")
    public Long offlineDuration;

    @InterfaceC5510c(m55780a = "offline_rule")
    public String offlineRule;

    @InterfaceC5510c(m55780a = "offline_status")
    public Integer offlineStatus;

    @InterfaceC5510c(m55780a = "online_duration")
    public Long onlineDuration;

    @InterfaceC5510c(m55780a = "page_url")
    public String pageUrl;

    @InterfaceC5510c(m55780a = "pkg_version")
    public Long pkgVersion;

    @InterfaceC5510c(m55780a = "res_root_dir")
    public String resRootDir;
    public Long startTime = Long.valueOf(SystemClock.uptimeMillis());

    @InterfaceC5510c(m55780a = DownloadModel.RESOURCE_URL)
    public String url;

    public void loadFinish(boolean z2) {
        if (!z2) {
            this.offlineStatus = 0;
        } else {
            this.offlineDuration = Long.valueOf(SystemClock.uptimeMillis() - this.startTime.longValue());
            this.offlineStatus = 1;
        }
    }

    public void setErrorCode(String str) {
        this.errCode = str;
    }

    public void setErrorMsg(String str) {
        this.errMsg = str;
    }
}
