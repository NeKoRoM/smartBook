package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
class zzfyg extends zzfye implements List {
    final /* synthetic */ zzfyh zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfyg(zzfyh zzfyhVar, Object obj, @CheckForNull List list, zzfye zzfyeVar) {
        super(zzfyhVar, obj, list, zzfyeVar);
        this.zzf = zzfyhVar;
    }

    @Override // java.util.List
    public final void add(int i3, Object obj) {
        zzb();
        boolean zIsEmpty = this.zzb.isEmpty();
        ((List) this.zzb).add(i3, obj);
        this.zzf.zzb++;
        if (zIsEmpty) {
            zza();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i3, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.zzb).addAll(i3, collection);
        if (!zAddAll) {
            return zAddAll;
        }
        int size2 = this.zzb.size();
        this.zzf.zzb += size2 - size;
        if (size != 0) {
            return zAddAll;
        }
        zza();
        return true;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        zzb();
        return ((List) this.zzb).get(i3);
    }

    @Override // java.util.List
    public final int indexOf(@CheckForNull Object obj) {
        zzb();
        return ((List) this.zzb).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(@CheckForNull Object obj) {
        zzb();
        return ((List) this.zzb).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        zzb();
        return new zzfyf(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i3) {
        zzb();
        return new zzfyf(this, i3);
    }

    @Override // java.util.List
    public final Object remove(int i3) {
        zzb();
        Object objRemove = ((List) this.zzb).remove(i3);
        this.zzf.zzb--;
        zzc();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i3, Object obj) {
        zzb();
        return ((List) this.zzb).set(i3, obj);
    }

    @Override // java.util.List
    public final List subList(int i3, int i4) {
        zzb();
        List listSubList = ((List) this.zzb).subList(i3, i4);
        zzfye zzfyeVar = this.zzc;
        if (zzfyeVar == null) {
            zzfyeVar = this;
        }
        return this.zzf.zzh(this.zza, listSubList, zzfyeVar);
    }
}
