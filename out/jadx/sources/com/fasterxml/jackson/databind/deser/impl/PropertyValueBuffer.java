package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.deser.SettableAnyProperty;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import java.util.BitSet;

/* JADX INFO: loaded from: classes11.dex */
public class PropertyValueBuffer {

    /* JADX INFO: renamed from: a */
    protected final JsonParser f70573a;

    /* JADX INFO: renamed from: b */
    protected final DeserializationContext f70574b;

    /* JADX INFO: renamed from: c */
    protected final ObjectIdReader f70575c;

    /* JADX INFO: renamed from: d */
    protected final Object[] f70576d;

    /* JADX INFO: renamed from: e */
    protected int f70577e;

    /* JADX INFO: renamed from: f */
    protected int f70578f;

    /* JADX INFO: renamed from: g */
    protected final BitSet f70579g;

    /* JADX INFO: renamed from: h */
    protected PropertyValue f70580h;

    /* JADX INFO: renamed from: i */
    protected Object f70581i;

    public PropertyValueBuffer(JsonParser jsonParser, DeserializationContext deserializationContext, int i3, ObjectIdReader objectIdReader) {
        this.f70573a = jsonParser;
        this.f70574b = deserializationContext;
        this.f70577e = i3;
        this.f70575c = objectIdReader;
        this.f70576d = new Object[i3];
        if (i3 < 32) {
            this.f70579g = null;
        } else {
            this.f70579g = new BitSet();
        }
    }

    /* JADX INFO: renamed from: a */
    protected Object m64009a(SettableBeanProperty settableBeanProperty) throws DatabindException {
        if (settableBeanProperty.mo63779t() != null) {
            return this.f70574b.m63031K(settableBeanProperty.mo63779t(), settableBeanProperty, null);
        }
        if (settableBeanProperty.m64585f()) {
            this.f70574b.m63024G0(settableBeanProperty, "Missing required creator property '%s' (index %d)", settableBeanProperty.getName(), Integer.valueOf(settableBeanProperty.mo63778r()));
        }
        if (this.f70574b.m63081u0(DeserializationFeature.FAIL_ON_MISSING_CREATOR_PROPERTIES)) {
            this.f70574b.m63024G0(settableBeanProperty, "Missing creator property '%s' (index %d); `DeserializationFeature.FAIL_ON_MISSING_CREATOR_PROPERTIES` enabled", settableBeanProperty.getName(), Integer.valueOf(settableBeanProperty.mo63778r()));
        }
        try {
            Object absentValue = settableBeanProperty.m63851v().getAbsentValue(this.f70574b);
            return absentValue != null ? absentValue : settableBeanProperty.mo63853x().getAbsentValue(this.f70574b);
        } catch (DatabindException e3) {
            AnnotatedMember annotatedMemberMo62967a = settableBeanProperty.mo62967a();
            if (annotatedMemberMo62967a != null) {
                e3.mo62990e(annotatedMemberMo62967a.mo64450k(), settableBeanProperty.getName());
            }
            throw e3;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m64010b(SettableBeanProperty settableBeanProperty, Object obj) {
        int iMo63778r = settableBeanProperty.mo63778r();
        this.f70576d[iMo63778r] = obj;
        BitSet bitSet = this.f70579g;
        if (bitSet == null) {
            int i3 = this.f70578f;
            int i4 = (1 << iMo63778r) | i3;
            if (i3 != i4) {
                this.f70578f = i4;
                int i5 = this.f70577e - 1;
                this.f70577e = i5;
                if (i5 <= 0) {
                    return this.f70575c == null || this.f70581i != null;
                }
            }
        } else if (!bitSet.get(iMo63778r)) {
            this.f70579g.set(iMo63778r);
            this.f70577e--;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m64011c(SettableAnyProperty settableAnyProperty, String str, Object obj) {
        this.f70580h = new PropertyValue.Any(this.f70580h, obj, settableAnyProperty, str);
    }

    /* JADX INFO: renamed from: d */
    public void m64012d(Object obj, Object obj2) {
        this.f70580h = new PropertyValue.Map(this.f70580h, obj2, obj);
    }

    /* JADX INFO: renamed from: e */
    public void m64013e(SettableBeanProperty settableBeanProperty, Object obj) {
        this.f70580h = new PropertyValue.Regular(this.f70580h, obj, settableBeanProperty);
    }

    /* JADX INFO: renamed from: f */
    protected PropertyValue m64014f() {
        return this.f70580h;
    }

    /* JADX INFO: renamed from: g */
    public Object m64015g(SettableBeanProperty settableBeanProperty) throws DatabindException {
        Object obj;
        if (m64018j(settableBeanProperty)) {
            obj = this.f70576d[settableBeanProperty.mo63778r()];
        } else {
            Object[] objArr = this.f70576d;
            int iMo63778r = settableBeanProperty.mo63778r();
            Object objM64009a = m64009a(settableBeanProperty);
            objArr[iMo63778r] = objM64009a;
            obj = objM64009a;
        }
        return (obj == null && this.f70574b.m63081u0(DeserializationFeature.FAIL_ON_NULL_CREATOR_PROPERTIES)) ? this.f70574b.m63024G0(settableBeanProperty, "Null value for creator property '%s' (index %d); `DeserializationFeature.FAIL_ON_NULL_CREATOR_PROPERTIES` enabled", settableBeanProperty.getName(), Integer.valueOf(settableBeanProperty.mo63778r())) : obj;
    }

    /* JADX INFO: renamed from: h */
    public Object[] m64016h(SettableBeanProperty[] settableBeanPropertyArr) throws MismatchedInputException {
        if (this.f70577e > 0) {
            if (this.f70579g != null) {
                int length = this.f70576d.length;
                int i3 = 0;
                while (true) {
                    int iNextClearBit = this.f70579g.nextClearBit(i3);
                    if (iNextClearBit >= length) {
                        break;
                    }
                    this.f70576d[iNextClearBit] = m64009a(settableBeanPropertyArr[iNextClearBit]);
                    i3 = iNextClearBit + 1;
                }
            } else {
                int i4 = this.f70578f;
                int length2 = this.f70576d.length;
                int i5 = 0;
                while (i5 < length2) {
                    if ((i4 & 1) == 0) {
                        this.f70576d[i5] = m64009a(settableBeanPropertyArr[i5]);
                    }
                    i5++;
                    i4 >>= 1;
                }
            }
        }
        if (this.f70574b.m63081u0(DeserializationFeature.FAIL_ON_NULL_CREATOR_PROPERTIES)) {
            for (int i6 = 0; i6 < settableBeanPropertyArr.length; i6++) {
                if (this.f70576d[i6] == null) {
                    SettableBeanProperty settableBeanProperty = settableBeanPropertyArr[i6];
                    this.f70574b.m63024G0(settableBeanProperty, "Null value for creator property '%s' (index %d); `DeserializationFeature.FAIL_ON_NULL_CREATOR_PROPERTIES` enabled", settableBeanProperty.getName(), Integer.valueOf(settableBeanPropertyArr[i6].mo63778r()));
                }
            }
        }
        return this.f70576d;
    }

    /* JADX INFO: renamed from: i */
    public Object m64017i(DeserializationContext deserializationContext, Object obj) {
        ObjectIdReader objectIdReader = this.f70575c;
        if (objectIdReader != null) {
            Object obj2 = this.f70581i;
            if (obj2 != null) {
                deserializationContext.mo63037N(obj2, objectIdReader.f70554d, objectIdReader.f70555f).m64021b(obj);
                SettableBeanProperty settableBeanProperty = this.f70575c.f70557h;
                if (settableBeanProperty != null) {
                    return settableBeanProperty.mo63770G(obj, this.f70581i);
                }
            } else {
                deserializationContext.m63038N0(objectIdReader, obj);
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m64018j(SettableBeanProperty settableBeanProperty) {
        BitSet bitSet = this.f70579g;
        if (bitSet == null) {
            return ((this.f70578f >> settableBeanProperty.mo63778r()) & 1) == 1;
        }
        return bitSet.get(settableBeanProperty.mo63778r());
    }

    /* JADX INFO: renamed from: k */
    public boolean m64019k(String str) {
        ObjectIdReader objectIdReader = this.f70575c;
        if (objectIdReader == null || !str.equals(objectIdReader.f70553c.m63331c())) {
            return false;
        }
        this.f70581i = this.f70575c.m63999f(this.f70573a, this.f70574b);
        return true;
    }
}
