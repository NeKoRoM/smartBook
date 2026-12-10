package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import com.json.mediationsdk.IronSourceSegment;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u000b\u001a\u00020\n2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/SequenceSerializer;", "Lcom/fasterxml/jackson/databind/ser/std/StdSerializer;", "Lkotlin/sequences/Sequence;", "<init>", "()V", "value", "Lcom/fasterxml/jackson/core/JsonGenerator;", IronSourceSegment.GENDER, "Lcom/fasterxml/jackson/databind/SerializerProvider;", IronSourceConstants.EVENTS_PROVIDER, "", "x", "(Lkotlin/sequences/Sequence;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SequenceSerializer extends StdSerializer<Sequence<?>> {

    /* JADX INFO: renamed from: d */
    public static final SequenceSerializer f71709d = new SequenceSerializer();

    private SequenceSerializer() {
        super(Sequence.class);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo63179f(Sequence value, JsonGenerator gen, SerializerProvider provider) {
        Intrinsics.m151744j(value, "value");
        Intrinsics.m151744j(gen, "gen");
        Intrinsics.m151744j(provider, "provider");
        provider.m63365H(SequencesKt.m157807O(value), gen);
    }
}
