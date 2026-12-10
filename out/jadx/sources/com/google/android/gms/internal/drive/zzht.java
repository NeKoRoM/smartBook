package com.google.android.gms.internal.drive;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.util.GmsVersion;
import java.util.Collection;

/* JADX INFO: loaded from: classes10.dex */
final class zzht extends com.google.android.gms.drive.metadata.internal.zzb {
    zzht(String str, Collection collection, Collection collection2, int i3) {
        super(str, collection, collection2, GmsVersion.VERSION_ORLA);
    }

    @Override // com.google.android.gms.drive.metadata.internal.zzb, com.google.android.gms.drive.metadata.zza
    protected final /* synthetic */ Boolean zzc(DataHolder dataHolder, int i3, int i4) {
        return zzc(dataHolder, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.internal.zzb
    /* JADX INFO: renamed from: zze */
    public final Boolean zzc(DataHolder dataHolder, int i3, int i4) {
        return Boolean.valueOf(dataHolder.getInteger("trashed", i3, i4) == 2);
    }
}
