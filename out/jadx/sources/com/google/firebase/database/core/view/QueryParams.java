package com.google.firebase.database.core.view;

import com.google.firebase.database.core.view.filter.IndexedFilter;
import com.google.firebase.database.core.view.filter.LimitedFilter;
import com.google.firebase.database.core.view.filter.NodeFilter;
import com.google.firebase.database.core.view.filter.RangedFilter;
import com.google.firebase.database.snapshot.BooleanNode;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.DoubleNode;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.LongNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;
import com.google.firebase.database.snapshot.PriorityIndex;
import com.google.firebase.database.snapshot.PriorityUtilities;
import com.google.firebase.database.snapshot.StringNode;
import com.google.firebase.database.util.JsonMapper;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class QueryParams {

    /* JADX INFO: renamed from: i */
    public static final QueryParams f90703i = new QueryParams();

    /* JADX INFO: renamed from: a */
    private Integer f90704a;

    /* JADX INFO: renamed from: b */
    private ViewFrom f90705b;

    /* JADX INFO: renamed from: c */
    private Node f90706c = null;

    /* JADX INFO: renamed from: d */
    private ChildKey f90707d = null;

    /* JADX INFO: renamed from: e */
    private Node f90708e = null;

    /* JADX INFO: renamed from: f */
    private ChildKey f90709f = null;

    /* JADX INFO: renamed from: g */
    private Index f90710g = PriorityIndex.m84873j();

    /* JADX INFO: renamed from: h */
    private String f90711h = null;

    /* JADX INFO: renamed from: com.google.firebase.database.core.view.QueryParams$1 */
    /* JADX INFO: loaded from: classes11.dex */
    static /* synthetic */ class C120161 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f90712a;

        static {
            int[] iArr = new int[ViewFrom.values().length];
            f90712a = iArr;
            try {
                iArr[ViewFrom.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90712a[ViewFrom.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private enum ViewFrom {
        LEFT,
        RIGHT
    }

    /* JADX INFO: renamed from: a */
    public static QueryParams m84671a(Map map) {
        QueryParams queryParams = new QueryParams();
        queryParams.f90704a = (Integer) map.get("l");
        if (map.containsKey("sp")) {
            queryParams.f90706c = m84672p(NodeUtilities.m84869a(map.get("sp")));
            String str = (String) map.get("sn");
            if (str != null) {
                queryParams.f90707d = ChildKey.m84775d(str);
            }
        }
        if (map.containsKey("ep")) {
            queryParams.f90708e = m84672p(NodeUtilities.m84869a(map.get("ep")));
            String str2 = (String) map.get("en");
            if (str2 != null) {
                queryParams.f90709f = ChildKey.m84775d(str2);
            }
        }
        String str3 = (String) map.get("vf");
        if (str3 != null) {
            queryParams.f90705b = str3.equals("l") ? ViewFrom.LEFT : ViewFrom.RIGHT;
        }
        String str4 = (String) map.get("i");
        if (str4 != null) {
            queryParams.f90710g = Index.m84836b(str4);
        }
        return queryParams;
    }

    /* JADX INFO: renamed from: p */
    private static Node m84672p(Node node) {
        if ((node instanceof StringNode) || (node instanceof BooleanNode) || (node instanceof DoubleNode) || (node instanceof EmptyNode)) {
            return node;
        }
        if (node instanceof LongNode) {
            return new DoubleNode(Double.valueOf(((Long) node.getValue()).doubleValue()), PriorityUtilities.m84875a());
        }
        throw new IllegalStateException("Unexpected value passed to normalizeValue: " + node.getValue());
    }

    /* JADX INFO: renamed from: b */
    public Index m84673b() {
        return this.f90710g;
    }

    /* JADX INFO: renamed from: c */
    public ChildKey m84674c() {
        if (!m84681j()) {
            throw new IllegalArgumentException("Cannot get index end name if start has not been set");
        }
        ChildKey childKey = this.f90709f;
        return childKey != null ? childKey : ChildKey.m84776e();
    }

    /* JADX INFO: renamed from: d */
    public Node m84675d() {
        if (m84681j()) {
            return this.f90708e;
        }
        throw new IllegalArgumentException("Cannot get index end value if start has not been set");
    }

    /* JADX INFO: renamed from: e */
    public ChildKey m84676e() {
        if (!m84683l()) {
            throw new IllegalArgumentException("Cannot get index start name if start has not been set");
        }
        ChildKey childKey = this.f90707d;
        return childKey != null ? childKey : ChildKey.m84777g();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || QueryParams.class != obj.getClass()) {
            return false;
        }
        QueryParams queryParams = (QueryParams) obj;
        Integer num = this.f90704a;
        if (num == null ? queryParams.f90704a != null : !num.equals(queryParams.f90704a)) {
            return false;
        }
        Index index = this.f90710g;
        if (index == null ? queryParams.f90710g != null : !index.equals(queryParams.f90710g)) {
            return false;
        }
        ChildKey childKey = this.f90709f;
        if (childKey == null ? queryParams.f90709f != null : !childKey.equals(queryParams.f90709f)) {
            return false;
        }
        Node node = this.f90708e;
        if (node == null ? queryParams.f90708e != null : !node.equals(queryParams.f90708e)) {
            return false;
        }
        ChildKey childKey2 = this.f90707d;
        if (childKey2 == null ? queryParams.f90707d != null : !childKey2.equals(queryParams.f90707d)) {
            return false;
        }
        Node node2 = this.f90706c;
        if (node2 == null ? queryParams.f90706c == null : node2.equals(queryParams.f90706c)) {
            return m84685n() == queryParams.m84685n();
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public Node m84677f() {
        if (m84683l()) {
            return this.f90706c;
        }
        throw new IllegalArgumentException("Cannot get index start value if start has not been set");
    }

    /* JADX INFO: renamed from: g */
    public int m84678g() {
        if (m84682k()) {
            return this.f90704a.intValue();
        }
        throw new IllegalArgumentException("Cannot get limit if limit has not been set");
    }

    /* JADX INFO: renamed from: h */
    public NodeFilter m84679h() {
        if (m84686o()) {
            return new IndexedFilter(m84673b());
        }
        return m84682k() ? new LimitedFilter(this) : new RangedFilter(this);
    }

    public int hashCode() {
        Integer num = this.f90704a;
        int iIntValue = (((num != null ? num.intValue() : 0) * 31) + (m84685n() ? 1231 : 1237)) * 31;
        Node node = this.f90706c;
        int iHashCode = (iIntValue + (node != null ? node.hashCode() : 0)) * 31;
        ChildKey childKey = this.f90707d;
        int iHashCode2 = (iHashCode + (childKey != null ? childKey.hashCode() : 0)) * 31;
        Node node2 = this.f90708e;
        int iHashCode3 = (iHashCode2 + (node2 != null ? node2.hashCode() : 0)) * 31;
        ChildKey childKey2 = this.f90709f;
        int iHashCode4 = (iHashCode3 + (childKey2 != null ? childKey2.hashCode() : 0)) * 31;
        Index index = this.f90710g;
        return iHashCode4 + (index != null ? index.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public Map m84680i() {
        HashMap map = new HashMap();
        if (m84683l()) {
            map.put("sp", this.f90706c.getValue());
            ChildKey childKey = this.f90707d;
            if (childKey != null) {
                map.put("sn", childKey.m84779b());
            }
        }
        if (m84681j()) {
            map.put("ep", this.f90708e.getValue());
            ChildKey childKey2 = this.f90709f;
            if (childKey2 != null) {
                map.put("en", childKey2.m84779b());
            }
        }
        Integer num = this.f90704a;
        if (num != null) {
            map.put("l", num);
            ViewFrom viewFrom = this.f90705b;
            if (viewFrom == null) {
                viewFrom = m84683l() ? ViewFrom.LEFT : ViewFrom.RIGHT;
            }
            int i3 = C120161.f90712a[viewFrom.ordinal()];
            if (i3 == 1) {
                map.put("vf", "l");
            } else if (i3 == 2) {
                map.put("vf", "r");
            }
        }
        if (!this.f90710g.equals(PriorityIndex.m84873j())) {
            map.put("i", this.f90710g.mo84838c());
        }
        return map;
    }

    /* JADX INFO: renamed from: j */
    public boolean m84681j() {
        return this.f90708e != null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m84682k() {
        return this.f90704a != null;
    }

    /* JADX INFO: renamed from: l */
    public boolean m84683l() {
        return this.f90706c != null;
    }

    /* JADX INFO: renamed from: m */
    public boolean m84684m() {
        return m84686o() && this.f90710g.equals(PriorityIndex.m84873j());
    }

    /* JADX INFO: renamed from: n */
    public boolean m84685n() {
        ViewFrom viewFrom = this.f90705b;
        if (viewFrom != null) {
            return viewFrom == ViewFrom.LEFT;
        }
        return m84683l();
    }

    /* JADX INFO: renamed from: o */
    public boolean m84686o() {
        return (m84683l() || m84681j() || m84682k()) ? false : true;
    }

    /* JADX INFO: renamed from: q */
    public String m84687q() {
        if (this.f90711h == null) {
            try {
                this.f90711h = JsonMapper.m84941c(m84680i());
            } catch (IOException e3) {
                throw new RuntimeException(e3);
            }
        }
        return this.f90711h;
    }

    public String toString() {
        return m84680i().toString();
    }
}
