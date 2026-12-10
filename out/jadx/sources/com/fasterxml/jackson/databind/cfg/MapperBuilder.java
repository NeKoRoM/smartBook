package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.cfg.MapperBuilder;
import java.security.PrivilegedAction;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MapperBuilder<M extends ObjectMapper, B extends MapperBuilder<M, B>> {

    /* JADX INFO: renamed from: a */
    protected final ObjectMapper f70338a;

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.cfg.MapperBuilder$1 */
    /* JADX INFO: loaded from: classes12.dex */
    final class C94861 implements PrivilegedAction<ServiceLoader<Object>> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ClassLoader f70339a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Class f70340b;

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ServiceLoader run() {
            ClassLoader classLoader = this.f70339a;
            return classLoader == null ? ServiceLoader.load(this.f70340b) : ServiceLoader.load(this.f70340b, classLoader);
        }
    }

    /* JADX INFO: renamed from: a */
    protected final MapperBuilder m63491a() {
        return this;
    }

    /* JADX INFO: renamed from: b */
    public MapperBuilder m63492b(Module module) {
        this.f70338a.m63234S(module);
        return m63491a();
    }
}
