package com.bytedance.sdk.openadsdk.core.act;

import android.content.ComponentName;
import androidx.annotation.NonNull;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsServiceConnection;

/* JADX INFO: loaded from: classes4.dex */
public class ActServiceConnection extends CustomTabsServiceConnection {
    private InterfaceC6676Sg mConnectionCallback;

    public ActServiceConnection(InterfaceC6676Sg interfaceC6676Sg) {
        this.mConnectionCallback = interfaceC6676Sg;
    }

    @Override // androidx.browser.customtabs.CustomTabsServiceConnection
    public void onCustomTabsServiceConnected(@NonNull ComponentName componentName, @NonNull CustomTabsClient customTabsClient) {
        InterfaceC6676Sg interfaceC6676Sg = this.mConnectionCallback;
        if (interfaceC6676Sg != null) {
            interfaceC6676Sg.YFl(customTabsClient);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        InterfaceC6676Sg interfaceC6676Sg = this.mConnectionCallback;
        if (interfaceC6676Sg != null) {
            interfaceC6676Sg.YFl();
        }
    }
}
