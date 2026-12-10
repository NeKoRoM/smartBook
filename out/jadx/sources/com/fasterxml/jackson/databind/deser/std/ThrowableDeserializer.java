package com.fasterxml.jackson.databind.deser.std;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.BeanDeserializer;
import com.fasterxml.jackson.databind.deser.SettableAnyProperty;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.IOException;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
public class ThrowableDeserializer extends BeanDeserializer {
    public ThrowableDeserializer(BeanDeserializer beanDeserializer) {
        super(beanDeserializer);
        this.f70405n = false;
    }

    protected ThrowableDeserializer(BeanDeserializer beanDeserializer, NameTransformer nameTransformer) {
        super(beanDeserializer, nameTransformer);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cf  */
    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializer, com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    /* JADX INFO: renamed from: Q0 */
    public Object mo63635Q0(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Set set;
        SettableAnyProperty settableAnyProperty;
        if (this.f70403l != null) {
            return mo63633A0(jsonParser, deserializationContext);
        }
        JsonDeserializer jsonDeserializer = this.f70401j;
        if (jsonDeserializer != null) {
            return this.f70400i.mo63863A(deserializationContext, jsonDeserializer.deserialize(jsonParser, deserializationContext));
        }
        if (this.f70398g.mo63097B()) {
            return deserializationContext.m63063c0(handledType(), mo63687q0(), jsonParser, "abstract type (need to add/enable type information?)", new Object[0]);
        }
        boolean zMo63878i = this.f70400i.mo63878i();
        boolean zMo63880k = this.f70400i.mo63880k();
        if (!zMo63878i && !zMo63880k) {
            return deserializationContext.m63063c0(handledType(), mo63687q0(), jsonParser, "Throwable needs a default constructor, a single-String-arg constructor; or explicit @JsonCreator", new Object[0]);
        }
        Throwable th = null;
        Object[] objArr = null;
        Throwable[] thArr = null;
        int i3 = 0;
        while (!jsonParser.mo61993L0(JsonToken.END_OBJECT)) {
            String strMo62011h = jsonParser.mo62011h();
            SettableBeanProperty settableBeanPropertyM63917o = this.f70406o.m63917o(strMo62011h);
            jsonParser.mo62019j1();
            if (settableBeanPropertyM63917o != null) {
                if (th != null) {
                    settableBeanPropertyM63917o.mo63775n(jsonParser, deserializationContext, th);
                } else {
                    if (objArr == null) {
                        int size = this.f70406o.size();
                        objArr = new Object[size + size];
                    }
                    int i4 = i3 + 1;
                    objArr[i3] = settableBeanPropertyM63917o;
                    i3 += 2;
                    objArr[i4] = settableBeanPropertyM63917o.m63847m(jsonParser, deserializationContext);
                }
            } else if (PglCryptUtils.KEY_MESSAGE.equals(strMo62011h)) {
                if (zMo63878i) {
                    th = (Throwable) this.f70400i.mo63892x(deserializationContext, jsonParser.mo61987F0());
                } else {
                    set = this.f70409r;
                    if (set == null && set.contains(strMo62011h)) {
                        jsonParser.mo61985B1();
                    } else {
                        settableAnyProperty = this.f70408q;
                        if (settableAnyProperty != null) {
                            settableAnyProperty.m63829c(jsonParser, deserializationContext, th, strMo62011h);
                        } else {
                            mo63689v0(jsonParser, deserializationContext, th, strMo62011h);
                        }
                    }
                }
            } else if ("suppressed".equals(strMo62011h)) {
                thArr = (Throwable[]) deserializationContext.m63016C0(jsonParser, Throwable[].class);
            } else {
                set = this.f70409r;
                if (set == null) {
                    settableAnyProperty = this.f70408q;
                    if (settableAnyProperty != null) {
                        settableAnyProperty.m63829c(jsonParser, deserializationContext, th, strMo62011h);
                    } else {
                        mo63689v0(jsonParser, deserializationContext, th, strMo62011h);
                    }
                } else {
                    settableAnyProperty = this.f70408q;
                    if (settableAnyProperty != null) {
                        settableAnyProperty.m63829c(jsonParser, deserializationContext, th, strMo62011h);
                    } else {
                        mo63689v0(jsonParser, deserializationContext, th, strMo62011h);
                    }
                }
            }
            jsonParser.mo62019j1();
        }
        if (th == null) {
            th = zMo63878i ? (Throwable) this.f70400i.mo63892x(deserializationContext, null) : (Throwable) this.f70400i.mo63894z(deserializationContext);
        }
        if (objArr != null) {
            for (int i5 = 0; i5 < i3; i5 += 2) {
                ((SettableBeanProperty) objArr[i5]).mo63769F(th, objArr[i5 + 1]);
            }
        }
        if (thArr != null) {
            for (Throwable th2 : thArr) {
                th.addSuppressed(th2);
            }
        }
        return th;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializer, com.fasterxml.jackson.databind.deser.BeanDeserializerBase, com.fasterxml.jackson.databind.JsonDeserializer
    public JsonDeserializer unwrappingDeserializer(NameTransformer nameTransformer) {
        return getClass() != ThrowableDeserializer.class ? this : new ThrowableDeserializer(this, nameTransformer);
    }
}
