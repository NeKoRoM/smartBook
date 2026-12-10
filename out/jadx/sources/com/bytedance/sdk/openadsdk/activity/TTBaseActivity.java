package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Build;
import com.bytedance.sdk.component.utils.YoT;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
public class TTBaseActivity extends Activity {
    protected boolean DSW = false;

    /* JADX INFO: renamed from: Sg */
    public void m58111Sg(boolean z2) {
        this.DSW = z2;
    }

    @Override // android.app.Activity
    public void finish() {
        try {
            super.finish();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 > 28 || i3 < 24) {
            super.onResume();
            return;
        }
        try {
            super.onResume();
        } catch (IllegalArgumentException e3) {
            YoT.YFl("TTBaseActivity", "super.onResume() run fail", e3);
            try {
                Field declaredField = Activity.class.getDeclaredField("mCalled");
                declaredField.setAccessible(true);
                declaredField.set(this, Boolean.TRUE);
            } catch (Exception e4) {
                YoT.YFl("TTBaseActivity", "onResume set mCalled fail", e4);
            }
        }
    }
}
