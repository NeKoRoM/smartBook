package com.google.android.gms.internal.mlkit_translate;

import java.nio.file.attribute.FileAttribute;

/* JADX INFO: loaded from: classes13.dex */
final class zzba implements FileAttribute {
    final /* synthetic */ zzt zza;

    zzba(zzt zztVar) {
        this.zza = zztVar;
    }

    @Override // java.nio.file.attribute.FileAttribute
    public final String name() {
        return "acl:acl";
    }

    @Override // java.nio.file.attribute.FileAttribute
    public final /* synthetic */ Object value() {
        return this.zza;
    }
}
