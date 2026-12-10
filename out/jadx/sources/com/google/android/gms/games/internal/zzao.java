package com.google.android.gms.games.internal;

import com.google.android.gms.common.api.internal.DataHolderResult;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.games.GamesStatusCodes;

/* JADX INFO: loaded from: classes4.dex */
class zzao extends DataHolderResult {
    zzao(DataHolder dataHolder) {
        super(dataHolder, GamesStatusCodes.zza(dataHolder.getStatusCode()));
    }
}
