package com.google.android.gms.games;

import com.google.android.gms.common.data.DataBufferRef;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes14.dex */
public class zzq extends DataBufferRef {
    public zzq(DataHolder dataHolder, int i3) {
        super(dataHolder, i3);
    }

    protected final int zzq(String str, int i3) {
        return (!hasColumn(str) || hasNull(str)) ? i3 : getInteger(str);
    }

    protected final String zzr(String str, String str2) {
        if (!hasColumn(str) || hasNull(str)) {
            return null;
        }
        return getString(str);
    }
}
