package com.fasterxml.jackson.annotation;

import com.json.C14170v8;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class SimpleObjectIdResolver implements ObjectIdResolver {

    /* JADX INFO: renamed from: a */
    protected Map f69355a;

    @Override // com.fasterxml.jackson.annotation.ObjectIdResolver
    /* JADX INFO: renamed from: a */
    public void mo61835a(ObjectIdGenerator.IdKey idKey, Object obj) {
        Map map = this.f69355a;
        if (map == null) {
            this.f69355a = new HashMap();
        } else {
            Object obj2 = map.get(idKey);
            if (obj2 != null) {
                if (obj2 == obj) {
                    return;
                }
                throw new IllegalStateException("Already had POJO for id (" + idKey.f69339d.getClass().getName() + ") [" + idKey + C14170v8.i.f104248e);
            }
        }
        this.f69355a.put(idKey, obj);
    }

    @Override // com.fasterxml.jackson.annotation.ObjectIdResolver
    /* JADX INFO: renamed from: b */
    public Object mo61836b(ObjectIdGenerator.IdKey idKey) {
        Map map = this.f69355a;
        if (map == null) {
            return null;
        }
        return map.get(idKey);
    }

    @Override // com.fasterxml.jackson.annotation.ObjectIdResolver
    /* JADX INFO: renamed from: c */
    public ObjectIdResolver mo61837c(Object obj) {
        return new SimpleObjectIdResolver();
    }

    @Override // com.fasterxml.jackson.annotation.ObjectIdResolver
    /* JADX INFO: renamed from: d */
    public boolean mo61838d(ObjectIdResolver objectIdResolver) {
        return objectIdResolver.getClass() == getClass();
    }
}
