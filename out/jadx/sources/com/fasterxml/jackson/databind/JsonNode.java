package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.node.JsonNodeType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;

/* JADX INFO: loaded from: classes14.dex */
public abstract class JsonNode extends JsonSerializable.Base implements TreeNode, Iterable<JsonNode> {

    /* JADX INFO: renamed from: com.fasterxml.jackson.databind.JsonNode$1 */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class C94811 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f70057a;

        static {
            int[] iArr = new int[JsonNodeType.values().length];
            f70057a = iArr;
            try {
                iArr[JsonNodeType.ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70057a[JsonNodeType.OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70057a[JsonNodeType.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    protected JsonNode() {
    }

    /* JADX INFO: renamed from: A */
    public final boolean m63156A() {
        return mo63166s() == JsonNodeType.STRING;
    }

    /* JADX INFO: renamed from: B */
    public Number mo63157B() {
        return null;
    }

    /* JADX INFO: renamed from: C */
    public String mo63158C() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public abstract String mo63159g();

    @Override // java.lang.Iterable
    public final Iterator<JsonNode> iterator() {
        return mo63164o();
    }

    /* JADX INFO: renamed from: j */
    public BigInteger mo63160j() {
        return BigInteger.ZERO;
    }

    /* JADX INFO: renamed from: k */
    public byte[] mo63161k() {
        return null;
    }

    /* JADX INFO: renamed from: m */
    public BigDecimal mo63162m() {
        return BigDecimal.ZERO;
    }

    /* JADX INFO: renamed from: n */
    public double mo63163n() {
        return 0.0d;
    }

    /* JADX INFO: renamed from: o */
    public Iterator mo63164o() {
        return ClassUtil.m65534n();
    }

    /* JADX INFO: renamed from: p */
    public JsonNode mo63165p(String str) {
        return null;
    }

    /* JADX INFO: renamed from: s */
    public abstract JsonNodeType mo63166s();

    /* JADX INFO: renamed from: u */
    public boolean mo63167u(String str) {
        return mo63165p(str) != null;
    }

    /* JADX INFO: renamed from: v */
    public boolean mo63168v() {
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m63169w() {
        return mo63166s() == JsonNodeType.BINARY;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m63170x() {
        return mo63166s() == JsonNodeType.NUMBER;
    }

    /* JADX INFO: renamed from: y */
    public boolean mo63171y() {
        return false;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m63172z() {
        return mo63166s() == JsonNodeType.POJO;
    }
}
