package androidx.constraintlayout.core.dsl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class Helper {

    /* JADX INFO: renamed from: d */
    protected static final Map f32005d;

    /* JADX INFO: renamed from: e */
    protected static final Map f32006e;

    /* JADX INFO: renamed from: a */
    protected final String f32007a;

    /* JADX INFO: renamed from: b */
    protected HelperType f32008b;

    /* JADX INFO: renamed from: c */
    protected Map f32009c;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class HelperType {

        /* JADX INFO: renamed from: a */
        final String f32010a;

        public String toString() {
            return this.f32010a;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public enum Type {
        VERTICAL_GUIDELINE,
        HORIZONTAL_GUIDELINE,
        VERTICAL_CHAIN,
        HORIZONTAL_CHAIN,
        BARRIER
    }

    static {
        HashMap map = new HashMap();
        f32005d = map;
        map.put(Constraint.Side.LEFT, "'left'");
        map.put(Constraint.Side.RIGHT, "'right'");
        map.put(Constraint.Side.TOP, "'top'");
        map.put(Constraint.Side.BOTTOM, "'bottom'");
        map.put(Constraint.Side.START, "'start'");
        map.put(Constraint.Side.END, "'end'");
        map.put(Constraint.Side.BASELINE, "'baseline'");
        HashMap map2 = new HashMap();
        f32006e = map2;
        map2.put(Type.VERTICAL_GUIDELINE, "vGuideline");
        map2.put(Type.HORIZONTAL_GUIDELINE, "hGuideline");
        map2.put(Type.VERTICAL_CHAIN, "vChain");
        map2.put(Type.HORIZONTAL_CHAIN, "hChain");
        map2.put(Type.BARRIER, "barrier");
    }

    /* JADX INFO: renamed from: a */
    public void m24477a(Map map, StringBuilder sb) {
        if (map.isEmpty()) {
            return;
        }
        for (String str : map.keySet()) {
            sb.append(str);
            sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb.append((String) map.get(str));
            sb.append(",\n");
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.f32007a + ":{\n");
        if (this.f32008b != null) {
            sb.append("type:'");
            sb.append(this.f32008b.toString());
            sb.append("',\n");
        }
        Map map = this.f32009c;
        if (map != null) {
            m24477a(map, sb);
        }
        sb.append("},\n");
        return sb.toString();
    }
}
