package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.Serializable;

/* JADX INFO: loaded from: classes12.dex */
public abstract class FilteredBeanPropertyWriter {

    /* JADX INFO: loaded from: classes13.dex */
    private static final class MultiView extends BeanPropertyWriter implements Serializable {

        /* JADX INFO: renamed from: w */
        protected final BeanPropertyWriter f71230w;

        /* JADX INFO: renamed from: x */
        protected final Class[] f71231x;

        protected MultiView(BeanPropertyWriter beanPropertyWriter, Class[] clsArr) {
            super(beanPropertyWriter);
            this.f71230w = beanPropertyWriter;
            this.f71231x = clsArr;
        }

        /* JADX INFO: renamed from: E */
        private final boolean m65081E(Class cls) {
            if (cls == null) {
                return true;
            }
            int length = this.f71231x.length;
            for (int i3 = 0; i3 < length; i3++) {
                if (this.f71231x[i3].isAssignableFrom(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public MultiView mo64982x(NameTransformer nameTransformer) {
            return new MultiView(this.f71230w.mo64982x(nameTransformer), this.f71231x);
        }

        @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter, com.fasterxml.jackson.databind.ser.PropertyWriter
        /* JADX INFO: renamed from: g */
        public void mo64967g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            if (m65081E(serializerProvider.m63382Y())) {
                this.f71230w.mo64967g(obj, jsonGenerator, serializerProvider);
            } else {
                this.f71230w.mo64968i(obj, jsonGenerator, serializerProvider);
            }
        }

        @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
        /* JADX INFO: renamed from: n */
        public void mo64972n(JsonSerializer jsonSerializer) {
            this.f71230w.mo64972n(jsonSerializer);
        }

        @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
        /* JADX INFO: renamed from: o */
        public void mo64973o(JsonSerializer jsonSerializer) {
            this.f71230w.mo64973o(jsonSerializer);
        }

        @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
        /* JADX INFO: renamed from: y */
        public void mo64983y(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            if (m65081E(serializerProvider.m63382Y())) {
                this.f71230w.mo64983y(obj, jsonGenerator, serializerProvider);
            } else {
                this.f71230w.m64984z(obj, jsonGenerator, serializerProvider);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class SingleView extends BeanPropertyWriter implements Serializable {

        /* JADX INFO: renamed from: w */
        protected final BeanPropertyWriter f71232w;

        /* JADX INFO: renamed from: x */
        protected final Class f71233x;

        protected SingleView(BeanPropertyWriter beanPropertyWriter, Class cls) {
            super(beanPropertyWriter);
            this.f71232w = beanPropertyWriter;
            this.f71233x = cls;
        }

        @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public SingleView mo64982x(NameTransformer nameTransformer) {
            return new SingleView(this.f71232w.mo64982x(nameTransformer), this.f71233x);
        }

        @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter, com.fasterxml.jackson.databind.ser.PropertyWriter
        /* JADX INFO: renamed from: g */
        public void mo64967g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            Class<?> clsM63382Y = serializerProvider.m63382Y();
            if (clsM63382Y == null || this.f71233x.isAssignableFrom(clsM63382Y)) {
                this.f71232w.mo64967g(obj, jsonGenerator, serializerProvider);
            } else {
                this.f71232w.mo64968i(obj, jsonGenerator, serializerProvider);
            }
        }

        @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
        /* JADX INFO: renamed from: n */
        public void mo64972n(JsonSerializer jsonSerializer) {
            this.f71232w.mo64972n(jsonSerializer);
        }

        @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
        /* JADX INFO: renamed from: o */
        public void mo64973o(JsonSerializer jsonSerializer) {
            this.f71232w.mo64973o(jsonSerializer);
        }

        @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter
        /* JADX INFO: renamed from: y */
        public void mo64983y(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) {
            Class<?> clsM63382Y = serializerProvider.m63382Y();
            if (clsM63382Y == null || this.f71233x.isAssignableFrom(clsM63382Y)) {
                this.f71232w.mo64983y(obj, jsonGenerator, serializerProvider);
            } else {
                this.f71232w.m64984z(obj, jsonGenerator, serializerProvider);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static BeanPropertyWriter m65080a(BeanPropertyWriter beanPropertyWriter, Class[] clsArr) {
        return clsArr.length == 1 ? new SingleView(beanPropertyWriter, clsArr[0]) : new MultiView(beanPropertyWriter, clsArr);
    }
}
