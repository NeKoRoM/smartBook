package com.mbridge.msdk.foundation.controller.authoritycontroller;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.p246a.p247a.C16303a;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.authoritycontroller.a */
/* JADX INFO: loaded from: classes3.dex */
public class C16311a {
    /* JADX INFO: renamed from: a */
    protected final void m111999a(int i3) {
        C16303a.m111877a().m111882a(MBridgeConstans.AUTHORITY_GENERAL_DATA, String.valueOf(i3));
        C16303a.m111877a().m111882a(MBridgeConstans.AUTHORITY_DEVICE_ID, String.valueOf(i3));
        C16303a.m111877a().m111882a(MBridgeConstans.AUTHORITY_SERIAL_ID, String.valueOf(i3));
    }

    public void authDeviceIdStatus(int i3) {
        C16303a.m111877a().m111882a(MBridgeConstans.AUTHORITY_DEVICE_ID, String.valueOf(i3));
    }

    public void authGenDataStatus(int i3) {
        C16303a.m111877a().m111882a(MBridgeConstans.AUTHORITY_GENERAL_DATA, String.valueOf(i3));
    }

    public void authOther(int i3) {
        C16303a.m111877a().m111882a(MBridgeConstans.AUTHORITY_OTHER, String.valueOf(i3));
    }

    public void authSerialIdStatus(int i3) {
        C16303a.m111877a().m111882a(MBridgeConstans.AUTHORITY_SERIAL_ID, String.valueOf(i3));
    }

    public int getAuthDeviceIdStatus() {
        if (C16303a.m111877a().m111880a(MBridgeConstans.AUTHORITY_DEVICE_ID).equals("")) {
            return 1;
        }
        return Integer.parseInt(C16303a.m111877a().m111880a(MBridgeConstans.AUTHORITY_DEVICE_ID));
    }

    public int getAuthGenDataStatus() {
        if (C16303a.m111877a().m111880a(MBridgeConstans.AUTHORITY_GENERAL_DATA).equals("")) {
            return 1;
        }
        return Integer.parseInt(C16303a.m111877a().m111880a(MBridgeConstans.AUTHORITY_GENERAL_DATA));
    }

    public int getAuthSerialIdStatus() {
        if (C16303a.m111877a().m111880a(MBridgeConstans.AUTHORITY_SERIAL_ID).equals("")) {
            return 1;
        }
        return Integer.parseInt(C16303a.m111877a().m111880a(MBridgeConstans.AUTHORITY_SERIAL_ID));
    }
}
