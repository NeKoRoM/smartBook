package com.google.i18n.phonenumbers;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes14.dex */
final class SingleFileMetadataSourceImpl implements MetadataSource {

    /* JADX INFO: renamed from: a */
    private final String f93225a;

    /* JADX INFO: renamed from: b */
    private final MetadataLoader f93226b;

    /* JADX INFO: renamed from: c */
    private final AtomicReference f93227c;

    @Override // com.google.i18n.phonenumbers.MetadataSource
    /* JADX INFO: renamed from: a */
    public Phonemetadata.PhoneMetadata mo87488a(String str) {
        return MetadataManager.m87483e(this.f93227c, this.f93225a, this.f93226b).m87487b(str);
    }

    @Override // com.google.i18n.phonenumbers.MetadataSource
    /* JADX INFO: renamed from: b */
    public Phonemetadata.PhoneMetadata mo87489b(int i3) {
        return MetadataManager.m87483e(this.f93227c, this.f93225a, this.f93226b).m87486a(i3);
    }
}
