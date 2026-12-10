package com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl;

import android.content.Context;
import com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl;
import com.bytedance.sdk.component.p129vc.YFl.YFl.InterfaceC6170wN;
import com.bytedance.sdk.component.p129vc.YFl.qsH;

/* JADX INFO: loaded from: classes3.dex */
public class AlY extends YFl {
    public AlY(Context context, YFl yFl) {
        super(context, yFl);
    }

    /* JADX INFO: renamed from: tN */
    public static String m57631tN(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.YFl
    public byte AlY() {
        return (byte) 0;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.YFl, com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.AbstractC6162tN
    /* JADX INFO: renamed from: Sg */
    public String mo57632Sg() {
        InterfaceC6170wN interfaceC6170wNAlY = qsH.DSW().AlY();
        if (interfaceC6170wNAlY != null) {
            return interfaceC6170wNAlY.YFl();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.YFl
    /* JADX INFO: renamed from: tN */
    public byte mo57633tN() {
        return (byte) 1;
    }
}
