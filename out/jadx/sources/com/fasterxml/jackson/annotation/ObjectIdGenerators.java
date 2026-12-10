package com.fasterxml.jackson.annotation;

import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class ObjectIdGenerators {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    public static abstract class Base<T> extends ObjectIdGenerator<T> {

        /* JADX INFO: renamed from: b */
        protected final Class f69341b;

        protected Base(Class cls) {
            this.f69341b = cls;
        }

        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: a */
        public boolean mo61823a(ObjectIdGenerator objectIdGenerator) {
            return objectIdGenerator.getClass() == getClass() && objectIdGenerator.mo61826d() == this.f69341b;
        }

        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: d */
        public Class mo61826d() {
            return this.f69341b;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static final class IntSequenceGenerator extends Base<Integer> {

        /* JADX INFO: renamed from: c */
        protected transient int f69342c;

        public IntSequenceGenerator(Class cls, int i3) {
            super(cls);
            this.f69342c = i3;
        }

        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerators.Base, com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo61823a(ObjectIdGenerator objectIdGenerator) {
            return super.mo61823a(objectIdGenerator);
        }

        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: b */
        public ObjectIdGenerator mo61824b(Class cls) {
            return this.f69341b == cls ? this : new IntSequenceGenerator(cls, this.f69342c);
        }

        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: f */
        public ObjectIdGenerator.IdKey mo61828f(Object obj) {
            if (obj == null) {
                return null;
            }
            return new ObjectIdGenerator.IdKey(IntSequenceGenerator.class, this.f69341b, obj);
        }

        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: i */
        public ObjectIdGenerator mo61830i(Object obj) {
            return new IntSequenceGenerator(this.f69341b, m61832k());
        }

        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Integer mo61825c(Object obj) {
            if (obj == null) {
                return null;
            }
            int i3 = this.f69342c;
            this.f69342c = i3 + 1;
            return Integer.valueOf(i3);
        }

        /* JADX INFO: renamed from: k */
        protected int m61832k() {
            return 1;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static abstract class None extends ObjectIdGenerator<Object> {
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static abstract class PropertyGenerator extends Base<Object> {
        protected PropertyGenerator(Class cls) {
            super(cls);
        }

        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerators.Base, com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo61823a(ObjectIdGenerator objectIdGenerator) {
            return super.mo61823a(objectIdGenerator);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class StringIdGenerator extends Base<String> {
        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerators.Base, com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: a */
        public boolean mo61823a(ObjectIdGenerator objectIdGenerator) {
            return objectIdGenerator instanceof StringIdGenerator;
        }

        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: b */
        public ObjectIdGenerator mo61824b(Class cls) {
            return this;
        }

        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: f */
        public ObjectIdGenerator.IdKey mo61828f(Object obj) {
            if (obj == null) {
                return null;
            }
            return new ObjectIdGenerator.IdKey(StringIdGenerator.class, null, obj);
        }

        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: i */
        public ObjectIdGenerator mo61830i(Object obj) {
            return this;
        }

        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public String mo61825c(Object obj) {
            return UUID.randomUUID().toString();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class UUIDGenerator extends Base<UUID> {
        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerators.Base, com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: a */
        public boolean mo61823a(ObjectIdGenerator objectIdGenerator) {
            return objectIdGenerator.getClass() == UUIDGenerator.class;
        }

        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: b */
        public ObjectIdGenerator mo61824b(Class cls) {
            return this;
        }

        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: f */
        public ObjectIdGenerator.IdKey mo61828f(Object obj) {
            if (obj == null) {
                return null;
            }
            return new ObjectIdGenerator.IdKey(UUIDGenerator.class, null, obj);
        }

        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: i */
        public ObjectIdGenerator mo61830i(Object obj) {
            return this;
        }

        @Override // com.fasterxml.jackson.annotation.ObjectIdGenerator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public UUID mo61825c(Object obj) {
            return UUID.randomUUID();
        }
    }
}
