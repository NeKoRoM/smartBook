package com.p346my.target;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.p346my.target.common.MyTargetConfig;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.j0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C17854j0 extends AbstractC17987q1 {

    /* JADX INFO: renamed from: b */
    public static final int[] f128295b = AbstractC17716b0.m116477a(260, 272, 268, 276, IronSourceConstants.SDK_INIT_SUCCESS, IronSourceError.ERROR_NO_INTERNET_CONNECTION, 532, 528, IronSourceError.ERROR_PLACEMENT_CAPPED, 512, 264, 256, 280);

    /* JADX INFO: renamed from: a */
    public Method f128296a;

    public C17854j0() {
        try {
            this.f128296a = BluetoothDevice.class.getMethod("isConnected", null);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static List m117020a(BluetoothAdapter bluetoothAdapter, Method method) {
        ArrayList arrayList = new ArrayList();
        try {
            for (BluetoothDevice bluetoothDevice : bluetoothAdapter.getBondedDevices()) {
                if (Arrays.binarySearch(f128295b, bluetoothDevice.getBluetoothClass().getDeviceClass()) < 0 && ((Boolean) method.invoke(bluetoothDevice, null)).booleanValue()) {
                    String name = bluetoothDevice.getName();
                    if (TextUtils.isEmpty(name)) {
                        continue;
                    } else {
                        arrayList.add(new String(Base64.encode(name.getBytes(), 2), C16907C.UTF8_NAME));
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public Map m117021a(MyTargetConfig myTargetConfig, Context context) {
        BluetoothAdapter defaultAdapter;
        HashMap map = new HashMap();
        if (this.f128296a != null && AbstractC17987q1.m117617a("android.permission.BLUETOOTH", context) && (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) != null && defaultAdapter.isEnabled()) {
            List listM117020a = m117020a(defaultAdapter, this.f128296a);
            if (!listM117020a.isEmpty()) {
                map.put("bdn", AbstractC17716b0.m116474a(listM117020a));
            }
        }
        return map;
    }
}
