package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes9.dex */
final class zzi implements DynamiteModule.VersionPolicy {
    zzi() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b A[DONT_INVERT, PHI: r4
      0x001b: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:3:0x0014, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context context, String str, DynamiteModule.VersionPolicy.IVersions iVersions) throws DynamiteModule.LoadingException {
        DynamiteModule.VersionPolicy.SelectionResult selectionResult = new DynamiteModule.VersionPolicy.SelectionResult();
        selectionResult.localVersion = iVersions.zza(context, str);
        int i3 = 1;
        int iZzb = iVersions.zzb(context, str, true);
        selectionResult.remoteVersion = iZzb;
        int i4 = selectionResult.localVersion;
        if (i4 == 0) {
            i4 = 0;
            if (iZzb == 0) {
                i3 = 0;
            } else if (i4 >= iZzb) {
                i3 = -1;
            }
        } else if (i4 >= iZzb) {
            i3 = -1;
        }
        selectionResult.selection = i3;
        return selectionResult;
    }
}
