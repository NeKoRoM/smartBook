package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;

/* JADX INFO: loaded from: classes9.dex */
public enum lg0 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("definedByJavaScript"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("unspecified"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2(C14170v8.h.f104196r),
    /* JADX INFO: Fake field, exist only in values array */
    EF4("beginToRender"),
    /* JADX INFO: Fake field, exist only in values array */
    EF6("onePixel"),
    f155117c(MRAIDCommunicatorUtil.KEY_VIEWABLE),
    /* JADX INFO: Fake field, exist only in values array */
    EF69("audible"),
    /* JADX INFO: Fake field, exist only in values array */
    EF79("other");


    /* JADX INFO: renamed from: b */
    private final String f155119b;

    lg0(String str) {
        this.f155119b = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f155119b;
    }
}
