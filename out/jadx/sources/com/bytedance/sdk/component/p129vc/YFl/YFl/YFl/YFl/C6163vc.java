package com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl;

import android.content.Context;
import com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg.YFl;
import com.bytedance.sdk.component.p129vc.YFl.qsH;

/* JADX INFO: renamed from: com.bytedance.sdk.component.vc.YFl.YFl.YFl.YFl.vc */
/* JADX INFO: loaded from: classes2.dex */
public class C6163vc extends DSW {
    public C6163vc(Context context, YFl yFl) {
        super(context, yFl);
    }

    public static String YFl(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.DSW, com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.AbstractC6162tN
    /* JADX INFO: renamed from: Sg */
    public String mo57632Sg() {
        return qsH.DSW().AlY().mo57648wN();
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.DSW
    public byte YFl() {
        return (byte) 1;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.YFl.YFl.DSW
    /* JADX INFO: renamed from: tN */
    public byte mo57638tN() {
        return (byte) 3;
    }
}
