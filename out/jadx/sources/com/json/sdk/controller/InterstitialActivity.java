package com.json.sdk.controller;

import android.os.Bundle;
import com.json.C14170v8;
import com.json.sdk.utils.Logger;

/* JADX INFO: loaded from: classes12.dex */
public class InterstitialActivity extends ControllerActivity {

    /* JADX INFO: renamed from: r */
    private static final String f103016r = "InterstitialActivity";

    @Override // com.json.sdk.controller.ControllerActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logger.m98226i(f103016r, "onCreate");
    }

    @Override // com.json.sdk.controller.ControllerActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Logger.m98226i(f103016r, C14170v8.h.f104201t0);
    }

    @Override // com.json.sdk.controller.ControllerActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Logger.m98226i(f103016r, C14170v8.h.f104203u0);
    }
}
