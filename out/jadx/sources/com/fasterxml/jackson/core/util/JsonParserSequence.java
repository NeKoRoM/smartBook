package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class JsonParserSequence extends JsonParserDelegate {

    /* JADX INFO: renamed from: g */
    protected final JsonParser[] f69948g;

    /* JADX INFO: renamed from: h */
    protected final boolean f69949h;

    /* JADX INFO: renamed from: i */
    protected int f69950i;

    /* JADX INFO: renamed from: j */
    protected boolean f69951j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected JsonParserSequence(boolean z2, JsonParser[] jsonParserArr) {
        super(jsonParserArr[0]);
        boolean z3 = false;
        this.f69949h = z2;
        if (z2 && this.f69947f.mo61989H0()) {
            z3 = true;
        }
        this.f69951j = z3;
        this.f69948g = jsonParserArr;
        this.f69950i = 1;
    }

    /* JADX INFO: renamed from: H1 */
    public static JsonParserSequence m62809H1(boolean z2, JsonParser jsonParser, JsonParser jsonParser2) {
        boolean z3 = jsonParser instanceof JsonParserSequence;
        if (!z3 && !(jsonParser2 instanceof JsonParserSequence)) {
            return new JsonParserSequence(z2, new JsonParser[]{jsonParser, jsonParser2});
        }
        ArrayList arrayList = new ArrayList();
        if (z3) {
            ((JsonParserSequence) jsonParser).m62810C1(arrayList);
        } else {
            arrayList.add(jsonParser);
        }
        if (jsonParser2 instanceof JsonParserSequence) {
            ((JsonParserSequence) jsonParser2).m62810C1(arrayList);
        } else {
            arrayList.add(jsonParser2);
        }
        return new JsonParserSequence(z2, (JsonParser[]) arrayList.toArray(new JsonParser[arrayList.size()]));
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: B1 */
    public JsonParser mo61985B1() {
        if (this.f69947f.mo62014i() != JsonToken.START_OBJECT && this.f69947f.mo62014i() != JsonToken.START_ARRAY) {
            return this;
        }
        int i3 = 1;
        while (true) {
            JsonToken jsonTokenMo62019j1 = mo62019j1();
            if (jsonTokenMo62019j1 == null) {
                return this;
            }
            if (jsonTokenMo62019j1.m62072i()) {
                i3++;
            } else if (jsonTokenMo62019j1.m62071g() && (i3 = i3 - 1) == 0) {
                return this;
            }
        }
    }

    /* JADX INFO: renamed from: C1 */
    protected void m62810C1(List list) {
        int length = this.f69948g.length;
        for (int i3 = this.f69950i - 1; i3 < length; i3++) {
            JsonParser jsonParser = this.f69948g[i3];
            if (jsonParser instanceof JsonParserSequence) {
                ((JsonParserSequence) jsonParser).m62810C1(list);
            } else {
                list.add(jsonParser);
            }
        }
    }

    /* JADX INFO: renamed from: K1 */
    protected JsonToken m62811K1() {
        JsonToken jsonTokenMo62019j1;
        do {
            int i3 = this.f69950i;
            JsonParser[] jsonParserArr = this.f69948g;
            if (i3 >= jsonParserArr.length) {
                return null;
            }
            this.f69950i = i3 + 1;
            JsonParser jsonParser = jsonParserArr[i3];
            this.f69947f = jsonParser;
            if (this.f69949h && jsonParser.mo61989H0()) {
                return this.f69947f.mo62034s();
            }
            jsonTokenMo62019j1 = this.f69947f.mo62019j1();
        } while (jsonTokenMo62019j1 == null);
        return jsonTokenMo62019j1;
    }

    /* JADX INFO: renamed from: O1 */
    protected boolean m62812O1() {
        int i3 = this.f69950i;
        JsonParser[] jsonParserArr = this.f69948g;
        if (i3 >= jsonParserArr.length) {
            return false;
        }
        this.f69950i = i3 + 1;
        this.f69947f = jsonParserArr[i3];
        return true;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        do {
            this.f69947f.close();
        } while (m62812O1());
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    /* JADX INFO: renamed from: j1 */
    public JsonToken mo62019j1() {
        JsonParser jsonParser = this.f69947f;
        if (jsonParser == null) {
            return null;
        }
        if (this.f69951j) {
            this.f69951j = false;
            return jsonParser.mo62014i();
        }
        JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
        return jsonTokenMo62019j1 == null ? m62811K1() : jsonTokenMo62019j1;
    }
}
