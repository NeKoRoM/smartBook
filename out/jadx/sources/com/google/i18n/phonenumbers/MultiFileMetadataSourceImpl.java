package com.google.i18n.phonenumbers;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
final class MultiFileMetadataSourceImpl implements MetadataSource {

    /* JADX INFO: renamed from: a */
    private final String f92999a;

    /* JADX INFO: renamed from: b */
    private final MetadataLoader f93000b;

    /* JADX INFO: renamed from: c */
    private final ConcurrentHashMap f93001c;

    /* JADX INFO: renamed from: d */
    private final ConcurrentHashMap f93002d;

    MultiFileMetadataSourceImpl(MetadataLoader metadataLoader) {
        this("/com/google/i18n/phonenumbers/data/PhoneNumberMetadataProto", metadataLoader);
    }

    MultiFileMetadataSourceImpl(String str, MetadataLoader metadataLoader) {
        this.f93001c = new ConcurrentHashMap();
        this.f93002d = new ConcurrentHashMap();
        this.f92999a = str;
        this.f93000b = metadataLoader;
    }

    /* JADX INFO: renamed from: c */
    private boolean m87490c(int i3) {
        List list = (List) CountryCodeToRegionCodeMap.m87477a().get(Integer.valueOf(i3));
        return list.size() == 1 && "001".equals(list.get(0));
    }

    @Override // com.google.i18n.phonenumbers.MetadataSource
    /* JADX INFO: renamed from: a */
    public Phonemetadata.PhoneMetadata mo87488a(String str) {
        return MetadataManager.m87481c(str, this.f93001c, this.f92999a, this.f93000b);
    }

    @Override // com.google.i18n.phonenumbers.MetadataSource
    /* JADX INFO: renamed from: b */
    public Phonemetadata.PhoneMetadata mo87489b(int i3) {
        if (m87490c(i3)) {
            return MetadataManager.m87481c(Integer.valueOf(i3), this.f93002d, this.f92999a, this.f93000b);
        }
        return null;
    }
}
