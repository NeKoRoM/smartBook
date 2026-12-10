package com.json.sdk.service.Connectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.json.C13582i9;
import com.json.C14014s8;
import com.json.InterfaceC14286yd;
import com.json.InterfaceC14323zd;
import com.json.mediationsdk.logger.IronLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class BroadcastReceiverStrategy implements InterfaceC14286yd {

    /* JADX INFO: renamed from: a */
    private final InterfaceC14323zd f103552a;

    /* JADX INFO: renamed from: b */
    private BroadcastReceiver f103553b = new BroadcastReceiver() { // from class: com.ironsource.sdk.service.Connectivity.BroadcastReceiverStrategy.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String strM97836b = C14014s8.m97836b(context);
            if (strM97836b.equals("none")) {
                BroadcastReceiverStrategy.this.f103552a.mo97384a();
            } else {
                BroadcastReceiverStrategy.this.f103552a.mo97385a(strM97836b, new JSONObject());
            }
        }
    };

    public BroadcastReceiverStrategy(InterfaceC14323zd interfaceC14323zd) {
        this.f103552a = interfaceC14323zd;
    }

    @Override // com.json.InterfaceC14286yd
    /* JADX INFO: renamed from: a */
    public void mo93752a() {
        this.f103553b = null;
    }

    @Override // com.json.InterfaceC14286yd
    /* JADX INFO: renamed from: a */
    public void mo93753a(Context context) {
        try {
            context.unregisterReceiver(this.f103553b);
        } catch (IllegalArgumentException e3) {
            C13582i9.m95343d().m95345a(e3);
        } catch (Exception e4) {
            C13582i9.m95343d().m95345a(e4);
            Log.e("ContentValues", "unregisterConnectionReceiver - " + e4);
        }
    }

    @Override // com.json.InterfaceC14286yd
    /* JADX INFO: renamed from: b */
    public void mo93754b(Context context) {
        try {
            context.registerReceiver(this.f103553b, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    @Override // com.json.InterfaceC14286yd
    /* JADX INFO: renamed from: c */
    public JSONObject mo93755c(Context context) {
        return new JSONObject();
    }
}
