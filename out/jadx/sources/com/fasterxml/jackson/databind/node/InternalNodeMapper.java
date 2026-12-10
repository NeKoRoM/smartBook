package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.json.JsonMapper;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
final class InternalNodeMapper {

    /* JADX INFO: renamed from: a */
    private static final JsonMapper f71136a;

    /* JADX INFO: renamed from: b */
    private static final ObjectWriter f71137b;

    /* JADX INFO: renamed from: c */
    private static final ObjectWriter f71138c;

    /* JADX INFO: renamed from: d */
    private static final ObjectReader f71139d;

    static {
        JsonMapper jsonMapper = new JsonMapper();
        f71136a = jsonMapper;
        f71137b = jsonMapper.m63246d0();
        f71138c = jsonMapper.m63246d0().m63309m();
        f71139d = jsonMapper.m63233R(JsonNode.class);
    }

    /* JADX INFO: renamed from: a */
    public static String m64886a(JsonNode jsonNode) {
        try {
            return f71137b.m63311o(jsonNode);
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }
}
