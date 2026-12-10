package com.bytedance.sdk.openadsdk.rkt.p187tN;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes6.dex */
public class YFl {
    private final SharedPreferences YFl;

    public YFl(Context context) {
        this.YFl = context.getSharedPreferences("pag_monitor_record", 0);
    }

    public long YFl() {
        return this.YFl.getLong("last_upload_time", 0L);
    }

    public void YFl(long j3) {
        SharedPreferences.Editor editorEdit = this.YFl.edit();
        editorEdit.putLong("last_upload_time", j3);
        editorEdit.apply();
    }
}
