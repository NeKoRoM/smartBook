package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.type.ClassKey;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public class SimpleMixInResolver implements ClassIntrospector.MixInResolver, Serializable {

    /* JADX INFO: renamed from: b */
    protected final ClassIntrospector.MixInResolver f70975b;

    /* JADX INFO: renamed from: c */
    protected Map f70976c;

    public SimpleMixInResolver(ClassIntrospector.MixInResolver mixInResolver) {
        this.f70975b = mixInResolver;
    }

    @Override // com.fasterxml.jackson.databind.introspect.ClassIntrospector.MixInResolver
    /* JADX INFO: renamed from: a */
    public Class mo63541a(Class cls) {
        Map map;
        ClassIntrospector.MixInResolver mixInResolver = this.f70975b;
        Class clsMo63541a = mixInResolver == null ? null : mixInResolver.mo63541a(cls);
        return (clsMo63541a != null || (map = this.f70976c) == null) ? clsMo63541a : (Class) map.get(new ClassKey(cls));
    }

    /* JADX INFO: renamed from: b */
    public void m64720b(Class cls, Class cls2) {
        if (this.f70976c == null) {
            this.f70976c = new HashMap();
        }
        this.f70976c.put(new ClassKey(cls), cls2);
    }

    /* JADX INFO: renamed from: c */
    public boolean m64721c() {
        if (this.f70976c != null) {
            return true;
        }
        ClassIntrospector.MixInResolver mixInResolver = this.f70975b;
        if (mixInResolver == null) {
            return false;
        }
        if (mixInResolver instanceof SimpleMixInResolver) {
            return ((SimpleMixInResolver) mixInResolver).m64721c();
        }
        return true;
    }
}
