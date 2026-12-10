package com.fasterxml.jackson.annotation;

/* JADX INFO: loaded from: classes5.dex */
public interface ObjectIdResolver {
    /* JADX INFO: renamed from: a */
    void mo61835a(ObjectIdGenerator.IdKey idKey, Object obj);

    /* JADX INFO: renamed from: b */
    Object mo61836b(ObjectIdGenerator.IdKey idKey);

    /* JADX INFO: renamed from: c */
    ObjectIdResolver mo61837c(Object obj);

    /* JADX INFO: renamed from: d */
    boolean mo61838d(ObjectIdResolver objectIdResolver);
}
