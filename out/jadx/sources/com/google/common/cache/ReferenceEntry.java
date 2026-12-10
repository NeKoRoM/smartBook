package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;

/* JADX INFO: loaded from: classes7.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
interface ReferenceEntry<K, V> {
    /* JADX INFO: renamed from: a */
    ReferenceEntry mo79472a();

    /* JADX INFO: renamed from: b */
    LocalCache.ValueReference mo79473b();

    /* JADX INFO: renamed from: c */
    void mo79474c(ReferenceEntry referenceEntry);

    /* JADX INFO: renamed from: d */
    ReferenceEntry mo79475d();

    /* JADX INFO: renamed from: e */
    void mo79476e(LocalCache.ValueReference valueReference);

    /* JADX INFO: renamed from: g */
    long mo79477g();

    int getHash();

    Object getKey();

    /* JADX INFO: renamed from: i */
    void mo79478i(long j3);

    /* JADX INFO: renamed from: j */
    void mo79479j(long j3);

    /* JADX INFO: renamed from: k */
    ReferenceEntry mo79480k();

    /* JADX INFO: renamed from: m */
    ReferenceEntry mo79481m();

    /* JADX INFO: renamed from: n */
    ReferenceEntry mo79482n();

    /* JADX INFO: renamed from: p */
    long mo79483p();

    /* JADX INFO: renamed from: q */
    void mo79484q(ReferenceEntry referenceEntry);

    /* JADX INFO: renamed from: r */
    void mo79485r(ReferenceEntry referenceEntry);

    /* JADX INFO: renamed from: s */
    void mo79486s(ReferenceEntry referenceEntry);
}
