package com.google.android.gms.drive.metadata;

import android.os.Bundle;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* JADX INFO: loaded from: classes10.dex */
public interface MetadataField<T> {
    String getName();

    T zza(Bundle bundle);

    T zza(DataHolder dataHolder, int i3, int i4);

    void zza(DataHolder dataHolder, MetadataBundle metadataBundle, int i3, int i4);

    void zza(T t2, Bundle bundle);
}
