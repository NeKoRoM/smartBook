package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.exc.InputCoercionException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J(\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/UShortDeserializer;", "Lcom/fasterxml/jackson/databind/deser/std/StdDeserializer;", "Lkotlin/UShort;", "<init>", "()V", "Lcom/fasterxml/jackson/core/JsonParser;", TtmlNode.TAG_P, "Lcom/fasterxml/jackson/databind/DeserializationContext;", "ctxt", "y0", "(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)S", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class UShortDeserializer extends StdDeserializer<UShort> {

    /* JADX INFO: renamed from: g */
    public static final UShortDeserializer f71722g = new UShortDeserializer();

    private UShortDeserializer() {
        super(UShort.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        return UShort.m150775a(m65805y0(jsonParser, deserializationContext));
    }

    /* JADX INFO: renamed from: y0 */
    public short m65805y0(JsonParser p2, DeserializationContext ctxt) throws InputCoercionException {
        Intrinsics.m151744j(p2, "p");
        Intrinsics.m151744j(ctxt, "ctxt");
        UShort uShortM65811d = UnsignedNumbersKt.m65811d(p2.mo61990J());
        if (uShortM65811d != null) {
            return uShortM65811d.getData();
        }
        throw new InputCoercionException(p2, "Numeric value (" + ((Object) p2.mo62018j0()) + ") out of range of UShort (0 - 65535).", JsonToken.VALUE_NUMBER_INT, UShort.class);
    }
}
