package com.bykv.p040vk.openvk.preload.geckox.statistic.model;

import com.bykv.p040vk.openvk.preload.geckox.model.Common;
import com.bykv.p040vk.openvk.preload.p054a.p055a.InterfaceC5510c;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public class StatisticModel {

    @InterfaceC5510c(m55780a = "common")
    public Common common;

    @InterfaceC5510c(m55780a = "packages")
    public List<PackageStatisticModel> packages = new ArrayList();

    /* JADX INFO: loaded from: classes5.dex */
    public static class PackageStatisticModel {

        /* JADX INFO: renamed from: ac */
        @InterfaceC5510c(m55780a = CampaignEx.KEY_ACTIVITY_PATH_AND_NAME)
        public String f62845ac;

        @InterfaceC5510c(m55780a = "access_key")
        public String accessKey;

        @InterfaceC5510c(m55780a = "active_check_duration")
        public Long activeCheckDuration;

        @InterfaceC5510c(m55780a = "apply_duration")
        public Long applyDuration;

        @InterfaceC5510c(m55780a = "channel")
        public String channel;

        @InterfaceC5510c(m55780a = "clean_duration")
        public Long cleanDuration;

        @InterfaceC5510c(m55780a = "clean_strategy")
        public Integer cleanStrategy;

        @InterfaceC5510c(m55780a = "clean_type")
        public Integer cleanType;

        @InterfaceC5510c(m55780a = "download_duration")
        public Long downloadDuration;

        @InterfaceC5510c(m55780a = "download_fail_records")
        public List<DownloadFailRecords> downloadFailRecords;

        @InterfaceC5510c(m55780a = "download_retry_times")
        public Integer downloadRetryTimes;

        @InterfaceC5510c(m55780a = DownloadModel.DOWNLOAD_URL)
        public String downloadUrl;

        @InterfaceC5510c(m55780a = "err_code")
        public String errCode;

        @InterfaceC5510c(m55780a = "err_msg")
        public String errMsg;

        @InterfaceC5510c(m55780a = "group_name")
        public String groupName;

        /* JADX INFO: renamed from: id */
        @InterfaceC5510c(m55780a = "id")
        public Long f62846id;

        @InterfaceC5510c(m55780a = "log_id")
        public String logId;

        @InterfaceC5510c(m55780a = "patch_id")
        public Long patchId;

        @InterfaceC5510c(m55780a = "stats_type")
        public Integer statsType;

        /* JADX INFO: loaded from: classes14.dex */
        public static class DownloadFailRecords {

            @InterfaceC5510c(m55780a = C14170v8.i.f104218D)
            public String domain;

            @InterfaceC5510c(m55780a = "reason")
            public String reason;

            public DownloadFailRecords(String str, String str2) {
                this.domain = str;
                this.reason = str2;
            }
        }
    }
}
