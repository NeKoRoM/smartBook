package com.mbridge.msdk.foundation.download;

/* JADX INFO: loaded from: classes6.dex */
public enum DownloadResourceType {
    DOWNLOAD_RESOURCE_TYPE_VIDEO(0),
    DOWNLOAD_RESOURCE_TYPE_ZIP(1),
    DOWNLOAD_RESOURCE_TYPE_IMAGE(2),
    DOWNLOAD_RESOURCE_TYPE_HTML(3),
    DOWNLOAD_RESOURCE_TYPE_OTHER(4),
    DOWNLOAD_RESOURCE_TYPE_APK(5);

    public int resourceType;

    DownloadResourceType(int i3) {
        this.resourceType = i3;
    }

    public static DownloadResourceType getDownloadResourceType(int i3) {
        if (i3 == 0) {
            return DOWNLOAD_RESOURCE_TYPE_VIDEO;
        }
        if (i3 == 1) {
            return DOWNLOAD_RESOURCE_TYPE_ZIP;
        }
        if (i3 == 2) {
            return DOWNLOAD_RESOURCE_TYPE_IMAGE;
        }
        if (i3 == 3) {
            return DOWNLOAD_RESOURCE_TYPE_HTML;
        }
        if (i3 == 4) {
            return DOWNLOAD_RESOURCE_TYPE_OTHER;
        }
        if (i3 != 5) {
            return null;
        }
        return DOWNLOAD_RESOURCE_TYPE_APK;
    }
}
