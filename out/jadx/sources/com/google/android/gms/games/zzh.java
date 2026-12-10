package com.google.android.gms.games;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
final class zzh extends zzl {
    zzh() {
        super(null);
    }

    @Override // com.google.android.gms.common.api.Api.BaseClientBuilder
    public final /* synthetic */ List getImpliedScopes(Object obj) {
        return Collections.singletonList(Games.zzb);
    }
}
