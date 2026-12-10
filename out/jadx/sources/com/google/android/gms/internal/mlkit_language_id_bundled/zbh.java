package com.google.android.gms.internal.mlkit_language_id_bundled;

import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes7.dex */
final class zbh extends zbi {
    final transient int zba;
    final transient int zbb;
    final /* synthetic */ zbi zbc;

    zbh(zbi zbiVar, int i3, int i4) {
        this.zbc = zbiVar;
        this.zba = i3;
        this.zbb = i4;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        zbc.zba(i3, this.zbb, "index");
        return this.zbc.get(i3 + this.zba);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zbb;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_bundled.zbi, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i3, int i4) {
        return subList(i3, i4);
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_bundled.zbf
    final int zbb() {
        return this.zbc.zbc() + this.zba + this.zbb;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_bundled.zbf
    final int zbc() {
        return this.zbc.zbc() + this.zba;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_bundled.zbf
    @CheckForNull
    final Object[] zbe() {
        return this.zbc.zbe();
    }

    @Override // com.google.android.gms.internal.mlkit_language_id_bundled.zbi
    /* JADX INFO: renamed from: zbf */
    public final zbi subList(int i3, int i4) {
        zbc.zbc(i3, i4, this.zbb);
        int i5 = this.zba;
        return this.zbc.subList(i3 + i5, i4 + i5);
    }
}
