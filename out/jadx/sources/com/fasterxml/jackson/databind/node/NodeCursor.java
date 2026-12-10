package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
abstract class NodeCursor extends JsonStreamContext {

    /* JADX INFO: renamed from: c */
    protected final NodeCursor f71156c;

    /* JADX INFO: renamed from: d */
    protected String f71157d;

    /* JADX INFO: renamed from: e */
    protected Object f71158e;

    /* JADX INFO: loaded from: classes8.dex */
    protected static final class ArrayCursor extends NodeCursor {

        /* JADX INFO: renamed from: f */
        protected Iterator f71159f;

        /* JADX INFO: renamed from: g */
        protected JsonNode f71160g;

        public ArrayCursor(JsonNode jsonNode, NodeCursor nodeCursor) {
            super(1, nodeCursor);
            this.f71159f = jsonNode.mo63164o();
        }

        @Override // com.fasterxml.jackson.databind.node.NodeCursor, com.fasterxml.jackson.core.JsonStreamContext
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ JsonStreamContext mo62060e() {
            return super.mo62060e();
        }

        @Override // com.fasterxml.jackson.databind.node.NodeCursor
        /* JADX INFO: renamed from: k */
        public JsonNode mo64904k() {
            return this.f71160g;
        }

        @Override // com.fasterxml.jackson.databind.node.NodeCursor
        /* JADX INFO: renamed from: m */
        public JsonToken mo64906m() {
            if (!this.f71159f.hasNext()) {
                this.f71160g = null;
                return JsonToken.END_ARRAY;
            }
            this.f69463b++;
            JsonNode jsonNode = (JsonNode) this.f71159f.next();
            this.f71160g = jsonNode;
            return jsonNode.mo62097d();
        }

        @Override // com.fasterxml.jackson.databind.node.NodeCursor
        /* JADX INFO: renamed from: n */
        public NodeCursor mo64907n() {
            return new ArrayCursor(this.f71160g, this);
        }

        @Override // com.fasterxml.jackson.databind.node.NodeCursor
        /* JADX INFO: renamed from: o */
        public NodeCursor mo64908o() {
            return new ObjectCursor(this.f71160g, this);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    protected static final class ObjectCursor extends NodeCursor {

        /* JADX INFO: renamed from: f */
        protected Iterator f71161f;

        /* JADX INFO: renamed from: g */
        protected Map.Entry f71162g;

        /* JADX INFO: renamed from: h */
        protected boolean f71163h;

        public ObjectCursor(JsonNode jsonNode, NodeCursor nodeCursor) {
            super(2, nodeCursor);
            this.f71161f = ((ObjectNode) jsonNode).m64912F();
            this.f71163h = true;
        }

        @Override // com.fasterxml.jackson.databind.node.NodeCursor, com.fasterxml.jackson.core.JsonStreamContext
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ JsonStreamContext mo62060e() {
            return super.mo62060e();
        }

        @Override // com.fasterxml.jackson.databind.node.NodeCursor
        /* JADX INFO: renamed from: k */
        public JsonNode mo64904k() {
            Map.Entry entry = this.f71162g;
            if (entry == null) {
                return null;
            }
            return (JsonNode) entry.getValue();
        }

        @Override // com.fasterxml.jackson.databind.node.NodeCursor
        /* JADX INFO: renamed from: m */
        public JsonToken mo64906m() {
            if (!this.f71163h) {
                this.f71163h = true;
                return ((JsonNode) this.f71162g.getValue()).mo62097d();
            }
            if (!this.f71161f.hasNext()) {
                this.f71157d = null;
                this.f71162g = null;
                return JsonToken.END_OBJECT;
            }
            this.f69463b++;
            this.f71163h = false;
            Map.Entry entry = (Map.Entry) this.f71161f.next();
            this.f71162g = entry;
            this.f71157d = entry != null ? (String) entry.getKey() : null;
            return JsonToken.FIELD_NAME;
        }

        @Override // com.fasterxml.jackson.databind.node.NodeCursor
        /* JADX INFO: renamed from: n */
        public NodeCursor mo64907n() {
            return new ArrayCursor(mo64904k(), this);
        }

        @Override // com.fasterxml.jackson.databind.node.NodeCursor
        /* JADX INFO: renamed from: o */
        public NodeCursor mo64908o() {
            return new ObjectCursor(mo64904k(), this);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    protected static final class RootCursor extends NodeCursor {

        /* JADX INFO: renamed from: f */
        protected JsonNode f71164f;

        /* JADX INFO: renamed from: g */
        protected boolean f71165g;

        public RootCursor(JsonNode jsonNode, NodeCursor nodeCursor) {
            super(0, nodeCursor);
            this.f71165g = false;
            this.f71164f = jsonNode;
        }

        @Override // com.fasterxml.jackson.databind.node.NodeCursor, com.fasterxml.jackson.core.JsonStreamContext
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ JsonStreamContext mo62060e() {
            return super.mo62060e();
        }

        @Override // com.fasterxml.jackson.databind.node.NodeCursor
        /* JADX INFO: renamed from: k */
        public JsonNode mo64904k() {
            if (this.f71165g) {
                return this.f71164f;
            }
            return null;
        }

        @Override // com.fasterxml.jackson.databind.node.NodeCursor
        /* JADX INFO: renamed from: m */
        public JsonToken mo64906m() {
            if (this.f71165g) {
                this.f71164f = null;
                return null;
            }
            this.f69463b++;
            this.f71165g = true;
            return this.f71164f.mo62097d();
        }

        @Override // com.fasterxml.jackson.databind.node.NodeCursor
        /* JADX INFO: renamed from: n */
        public NodeCursor mo64907n() {
            return new ArrayCursor(this.f71164f, this);
        }

        @Override // com.fasterxml.jackson.databind.node.NodeCursor
        /* JADX INFO: renamed from: o */
        public NodeCursor mo64908o() {
            return new ObjectCursor(this.f71164f, this);
        }
    }

    public NodeCursor(int i3, NodeCursor nodeCursor) {
        this.f69462a = i3;
        this.f69463b = -1;
        this.f71156c = nodeCursor;
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: b */
    public final String mo62057b() {
        return this.f71157d;
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: c */
    public Object mo62058c() {
        return this.f71158e;
    }

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: i */
    public void mo62064i(Object obj) {
        this.f71158e = obj;
    }

    /* JADX INFO: renamed from: k */
    public abstract JsonNode mo64904k();

    @Override // com.fasterxml.jackson.core.JsonStreamContext
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final NodeCursor mo62060e() {
        return this.f71156c;
    }

    /* JADX INFO: renamed from: m */
    public abstract JsonToken mo64906m();

    /* JADX INFO: renamed from: n */
    public abstract NodeCursor mo64907n();

    /* JADX INFO: renamed from: o */
    public abstract NodeCursor mo64908o();
}
