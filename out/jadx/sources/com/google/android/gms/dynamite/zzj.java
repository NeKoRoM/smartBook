package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: loaded from: classes14.dex */
final class zzj implements DynamiteModule.VersionPolicy {
    zzj() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.VersionPolicy
    public final DynamiteModule.VersionPolicy.SelectionResult selectModule(Context context, String str, DynamiteModule.VersionPolicy.IVersions iVersions) throws DynamiteModule.LoadingException {
        int iZzb;
        DynamiteModule.VersionPolicy.SelectionResult selectionResult = new DynamiteModule.VersionPolicy.SelectionResult();
        int iZza = iVersions.zza(context, str);
        selectionResult.localVersion = iZza;
        int i3 = 1;
        int i4 = 0;
        if (iZza != 0) {
            iZzb = iVersions.zzb(context, str, false);
            selectionResult.remoteVersion = iZzb;
        } else {
            iZzb = iVersions.zzb(context, str, true);
            selectionResult.remoteVersion = iZzb;
        }
        int i5 = selectionResult.localVersion;
        if (i5 == 0) {
            if (iZzb == 0) {
                i3 = 0;
            }
            selectionResult.selection = i3;
            return selectionResult;
        }
        i4 = i5;
        if (i4 >= iZzb) {
            i3 = -1;
        }
        selectionResult.selection = i3;
        return selectionResult;
    }
}
