package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.exc.InputCoercionException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer;
import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/UShortKeyDeserializer;", "Lcom/fasterxml/jackson/databind/deser/std/StdKeyDeserializer;", "<init>", "()V", "", C14170v8.h.f104159W, "Lcom/fasterxml/jackson/databind/DeserializationContext;", "ctxt", "Lkotlin/UShort;", "i", "(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Lkotlin/UShort;", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class UShortKeyDeserializer extends StdKeyDeserializer {

    /* JADX INFO: renamed from: f */
    public static final UShortKeyDeserializer f71723f = new UShortKeyDeserializer();

    private UShortKeyDeserializer() {
        super(5, UShort.class);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer, com.fasterxml.jackson.databind.KeyDeserializer
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public UShort mo63183a(String key, DeserializationContext ctxt) throws InputCoercionException {
        Intrinsics.m151744j(ctxt, "ctxt");
        Object objMo63183a = super.mo63183a(key, ctxt);
        if (objMo63183a == null) {
            return null;
        }
        UShort uShortM65811d = UnsignedNumbersKt.m65811d(((Integer) objMo63183a).intValue());
        if (uShortM65811d != null) {
            return UShort.m150775a(uShortM65811d.getData());
        }
        throw new InputCoercionException(null, "Numeric value (" + ((Object) key) + ") out of range of UShort (0 - 65535).", JsonToken.VALUE_NUMBER_INT, UShort.class);
    }
}
