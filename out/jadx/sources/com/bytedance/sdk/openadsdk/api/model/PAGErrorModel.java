package com.bytedance.sdk.openadsdk.api.model;

/* JADX INFO: loaded from: classes11.dex */
public class PAGErrorModel {

    /* JADX INFO: renamed from: Sg */
    private final String f65591Sg;
    private final int YFl;

    public PAGErrorModel(int i3, String str) {
        this.YFl = i3;
        this.f65591Sg = str;
    }

    public int getErrorCode() {
        return this.YFl;
    }

    public String getErrorMessage() {
        return this.f65591Sg;
    }
}
