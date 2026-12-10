package com.mbridge.msdk.video.dynview.p321c;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.c.a */
/* JADX INFO: loaded from: classes9.dex */
public enum EnumC17253a {
    NOT_FOUND_VIEWOPTION(-1, "ViewOption is null"),
    NOT_FOUND_CONTEXT(-2, "Context is null"),
    NOT_FOUND_LAYOUTNAME(-3, "layout xml name is null"),
    CAMPAIGNEX_IS_NULL(-4, "Campaign size only one"),
    VIEW_CREATE_ERROR(-5, "view create error"),
    NOT_FOUND_ROOTVIEW(-6, "rootview is null");


    /* JADX INFO: renamed from: g */
    private int f126084g;

    /* JADX INFO: renamed from: h */
    private String f126085h;

    EnumC17253a(int i3, String str) {
        this.f126084g = i3;
        this.f126085h = str;
    }

    /* JADX INFO: renamed from: a */
    public final int m115167a() {
        return this.f126084g;
    }

    /* JADX INFO: renamed from: b */
    public final String m115168b() {
        return this.f126085h;
    }
}
