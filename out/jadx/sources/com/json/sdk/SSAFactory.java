package com.json.sdk;

import android.app.Activity;
import android.content.Context;
import com.json.C13950qi;
import com.json.InterfaceC14261xp;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class SSAFactory {
    public static InterfaceC14261xp getPublisherInstance(Activity activity) throws Exception {
        return C13950qi.m97601a((Context) activity);
    }

    public static InterfaceC14261xp getPublisherTestInstance(Activity activity, int i3) throws Exception {
        return C13950qi.m97602a(activity, i3);
    }
}
