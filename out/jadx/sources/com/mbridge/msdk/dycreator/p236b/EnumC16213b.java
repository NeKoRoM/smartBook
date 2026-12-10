package com.mbridge.msdk.dycreator.p236b;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.b.b */
/* JADX INFO: loaded from: classes9.dex */
public enum EnumC16213b {
    NOT_FOUND_VIEWOPTION(-101, "ViewOption is null"),
    NOT_FOUND_CONTEXT(-102, "context is null"),
    FILE_CREATE_VIEW_FILE(-103, "file create view is null"),
    CAMPAIGNEX_IS_NULL(-104, "Campaign size only one"),
    NOT_FOUND_CAMPAIGN(-105, "campaign is null"),
    NOT_FOUND_DYNAMIC_FILE(-106, "dynamic file is not exits"),
    BIND_DATA_FILE_OR_DIR(-107, "data file or file dir is not exits "),
    NOT_FOUND_DYNAMIC_OPTION(-108, "dynamic_option is not exits");


    /* JADX INFO: renamed from: i */
    private int f122200i;

    /* JADX INFO: renamed from: j */
    private String f122201j;

    EnumC16213b(int i3, String str) {
        this.f122200i = i3;
        this.f122201j = str;
    }

    /* JADX INFO: renamed from: a */
    public final int m111734a() {
        return this.f122200i;
    }

    /* JADX INFO: renamed from: b */
    public final String m111735b() {
        return this.f122201j;
    }
}
