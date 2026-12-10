package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/RegexDeserializer;", "Lcom/fasterxml/jackson/databind/deser/std/StdDeserializer;", "Lkotlin/text/Regex;", "<init>", "()V", "Lcom/fasterxml/jackson/core/JsonParser;", TtmlNode.TAG_P, "Lcom/fasterxml/jackson/databind/DeserializationContext;", "ctxt", "y0", "(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Lkotlin/text/Regex;", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class RegexDeserializer extends StdDeserializer<Regex> {

    /* JADX INFO: renamed from: g */
    public static final RegexDeserializer f71706g = new RegexDeserializer();

    private RegexDeserializer() {
        super(Regex.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public Regex deserialize(JsonParser p2, DeserializationContext ctxt) {
        Set setE;
        Intrinsics.m151744j(p2, "p");
        Intrinsics.m151744j(ctxt, "ctxt");
        JsonNode jsonNodeM63012A0 = ctxt.m63012A0(p2);
        if (jsonNodeM63012A0.m63156A()) {
            String strMo63159g = jsonNodeM63012A0.mo63159g();
            Intrinsics.m151743i(strMo63159g, "node.asText()");
            return new Regex(strMo63159g);
        }
        if (!jsonNodeM63012A0.mo63171y()) {
            throw new IllegalStateException(Intrinsics.m151753s("Expected a string or an object to deserialize a Regex, but type was ", jsonNodeM63012A0.mo63166s()));
        }
        String pattern = jsonNodeM63012A0.mo63165p("pattern").mo63159g();
        if (jsonNodeM63012A0.mo63167u("options")) {
            JsonNode jsonNodeMo63165p = jsonNodeM63012A0.mo63165p("options");
            if (!jsonNodeMo63165p.mo63168v()) {
                throw new IllegalStateException(Intrinsics.m151753s("Expected an array of strings for RegexOptions, but type was ", jsonNodeM63012A0.mo63166s()));
            }
            Iterator itMo63164o = jsonNodeMo63165p.mo63164o();
            Intrinsics.m151743i(itMo63164o, "optionsNode.elements()");
            setE = SequencesKt.m157809Q(SequencesKt.m157796D(SequencesKt.m157779c(itMo63164o), new Function1<JsonNode, RegexOption>() { // from class: com.fasterxml.jackson.module.kotlin.RegexDeserializer$deserialize$options$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final RegexOption invoke(JsonNode jsonNode) {
                    String strMo63159g2 = jsonNode.mo63159g();
                    Intrinsics.m151743i(strMo63159g2, "it.asText()");
                    return RegexOption.valueOf(strMo63159g2);
                }
            }));
        } else {
            setE = SetsKt.m151242e();
        }
        Intrinsics.m151743i(pattern, "pattern");
        return new Regex(pattern, setE);
    }
}
