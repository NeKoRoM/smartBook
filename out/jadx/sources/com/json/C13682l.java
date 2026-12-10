package com.json;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.ironsource.l */
/* JADX INFO: loaded from: classes4.dex */
public class C13682l implements InterfaceC13566hu {

    /* JADX INFO: renamed from: a */
    private WeakReference<Activity> f101027a;

    public C13682l(Activity activity) {
        this.f101027a = new WeakReference<>(activity);
    }

    @Override // com.json.InterfaceC13566hu
    /* JADX INFO: renamed from: a */
    public void mo95272a() {
        Activity activity = this.f101027a.get();
        if (activity == null) {
            return;
        }
        int i3 = Build.VERSION.SDK_INT;
        Window window = activity.getWindow();
        if (i3 < 30) {
            window.setFlags(1024, 1024);
            return;
        }
        WindowInsetsController windowInsetsController = window.getDecorView().getWindowInsetsController();
        if (windowInsetsController != null) {
            windowInsetsController.hide(WindowInsets.Type.statusBars());
        }
    }
}
