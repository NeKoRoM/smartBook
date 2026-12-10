package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.YFl.p154tN.InterfaceC6314Sg;
import com.bytedance.sdk.openadsdk.component.reward.YFl.C6508Sg;
import com.bytedance.sdk.openadsdk.core.C6679bZ;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg;
import com.bytedance.sdk.openadsdk.utils.YoT;

/* JADX INFO: loaded from: classes9.dex */
public class TTAdActivity extends TTBaseActivity {
    private C6328Sg YFl;

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C6328Sg c6328Sg = this.YFl;
        if (c6328Sg != null) {
            c6328Sg.YFl((Activity) this);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        C6328Sg c6328Sg = this.YFl;
        if (c6328Sg == null) {
            super.onBackPressed();
        } else {
            c6328Sg.AlY();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.YFl.p155wN.YFl yFlM59085tN = C6679bZ.YFl().m59085tN();
        InterfaceC6314Sg interfaceC6314SgAlY = C6679bZ.YFl().AlY();
        Wwa wwaYFl = C6508Sg.YFl(getIntent(), bundle, (InterfaceC6596Sg) null);
        if (wwaYFl == null) {
            finish();
            return;
        }
        C6328Sg c6328Sg = new C6328Sg(this, wwaYFl);
        this.YFl = c6328Sg;
        c6328Sg.YFl(this, bundle, yFlM59085tN, interfaceC6314SgAlY);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        C6328Sg c6328Sg = this.YFl;
        if (c6328Sg != null) {
            c6328Sg.m58076wN(this);
        }
        C6679bZ.YFl().YFl((com.bytedance.sdk.openadsdk.YFl.p155wN.YFl) null);
        C6679bZ.YFl().YFl((InterfaceC6314Sg) null);
        YoT.YFl();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        C6328Sg c6328Sg = this.YFl;
        if (c6328Sg != null) {
            c6328Sg.m58073tN(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        C6328Sg c6328Sg = this.YFl;
        if (c6328Sg != null) {
            c6328Sg.m58068Sg(this);
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        C6328Sg c6328Sg = this.YFl;
        if (c6328Sg != null) {
            c6328Sg.YFl(this, bundle);
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        C6328Sg c6328Sg = this.YFl;
        if (c6328Sg != null) {
            c6328Sg.YFl(this);
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        C6328Sg c6328Sg = this.YFl;
        if (c6328Sg != null) {
            c6328Sg.AlY(this);
        }
    }
}
