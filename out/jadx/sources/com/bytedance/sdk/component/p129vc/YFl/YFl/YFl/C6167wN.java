package com.bytedance.sdk.component.p129vc.YFl.YFl.YFl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.component.p129vc.YFl.YFl.InterfaceC6170wN;

/* JADX INFO: renamed from: com.bytedance.sdk.component.vc.YFl.YFl.YFl.wN */
/* JADX INFO: loaded from: classes9.dex */
public class C6167wN implements InterfaceC6170wN {
    public static final C6167wN YFl = new C6167wN();

    /* JADX INFO: renamed from: Sg */
    private volatile SQLiteDatabase f64753Sg;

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
        if (this.f64753Sg == null) {
            synchronized (this) {
                try {
                    if (this.f64753Sg == null) {
                        this.f64753Sg = new AlY(context).getWritableDatabase();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f64753Sg;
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
