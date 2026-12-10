package com.unity3d.scar.adapter.common.requests;

import android.os.Bundle;

/* JADX INFO: loaded from: classes10.dex */
public class RequestExtras {

    /* JADX INFO: renamed from: b */
    public static String f131336b = "query_info_type";

    /* JADX INFO: renamed from: c */
    public static String f131337c = "requester_type_5";

    /* JADX INFO: renamed from: d */
    public static String f131338d = "UnityScar";

    /* JADX INFO: renamed from: a */
    private String f131339a;

    public RequestExtras(String str) {
        this.f131339a = f131338d + str;
    }

    /* JADX INFO: renamed from: a */
    public Bundle m119763a() {
        Bundle bundle = new Bundle();
        bundle.putString(f131336b, f131337c);
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public String m119764b() {
        return this.f131339a;
    }
}
