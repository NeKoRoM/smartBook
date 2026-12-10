package com.p346my.target;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.p346my.target.common.MyTargetConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.n7 */
/* JADX INFO: loaded from: classes6.dex */
public class C17929n7 extends AbstractC17987q1 {
    /* JADX INFO: renamed from: a */
    public synchronized Map m117414a(MyTargetConfig myTargetConfig, Context context) {
        HashMap map;
        map = new HashMap();
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo != null) {
                map.put("connection", activeNetworkInfo.getTypeName());
                m117415a(map, activeNetworkInfo);
            }
        } catch (Throwable unused) {
            AbstractC17864ja.m117087a("NetworkInfoDataProvider: No permissions for access to network state");
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX INFO: renamed from: a */
    public final void m117415a(Map map, NetworkInfo networkInfo) {
        String typeName;
        if (networkInfo.getType() == 0) {
            if (networkInfo.getSubtypeName() != null) {
                typeName = networkInfo.getSubtypeName();
            } else {
                typeName = "";
            }
        } else if (networkInfo.getTypeName() != null) {
            typeName = networkInfo.getTypeName();
        } else {
            typeName = "";
        }
        map.put("connection_type", typeName);
    }
}
