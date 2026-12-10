package com.bytedance.sdk.openadsdk.AlY.YFl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.component.p129vc.YFl.YFl.InterfaceC6170wN;
import com.bytedance.sdk.openadsdk.core.C6822wN;

/* JADX INFO: loaded from: classes5.dex */
public class qsH implements InterfaceC6170wN {
    public static final qsH YFl = new qsH();

    /* JADX INFO: renamed from: Sg */
    private volatile SQLiteDatabase f64990Sg;

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.InterfaceC6170wN
    public String AlY() {
        return "logstats";
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.InterfaceC6170wN
    /* JADX INFO: renamed from: Sg */
    public String mo57645Sg() {
        return "adevent";
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.InterfaceC6170wN
    public SQLiteDatabase YFl(Context context) {
        if (this.f64990Sg == null) {
            synchronized (this) {
                try {
                    if (this.f64990Sg == null) {
                        this.f64990Sg = C6822wN.YFl(context).YFl().YFl();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f64990Sg;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.InterfaceC6170wN
    public String YFl() {
        return "loghighpriority";
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.InterfaceC6170wN
    /* JADX INFO: renamed from: tN */
    public String mo57646tN() {
        return null;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.InterfaceC6170wN
    /* JADX INFO: renamed from: vc */
    public String mo57647vc() {
        return null;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.InterfaceC6170wN
    /* JADX INFO: renamed from: wN */
    public String mo57648wN() {
        return "logstatsbatch";
    }
}
