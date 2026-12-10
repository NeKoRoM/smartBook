package com.applovin.impl.sdk.network;

import com.applovin.impl.AbstractC5207vi;
import com.applovin.impl.C5097sj;
import com.applovin.impl.sdk.C5018j;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.sdk.network.e */
/* JADX INFO: loaded from: classes13.dex */
public class C5056e extends C5052a {

    /* JADX INFO: renamed from: s */
    private String f58549s;

    /* JADX INFO: renamed from: t */
    private boolean f58550t;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.network.e$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a extends C5052a.a {

        /* JADX INFO: renamed from: r */
        private String f58551r;

        /* JADX INFO: renamed from: s */
        private boolean f58552s;

        public a(C5018j c5018j) {
            super(c5018j);
            this.f58498h = ((Integer) c5018j.m52027a(C5097sj.f58796K2)).intValue();
            this.f58499i = ((Integer) c5018j.m52027a(C5097sj.f58789J2)).intValue();
            this.f58500j = ((Integer) c5018j.m52027a(C5097sj.f58859T2)).intValue();
        }

        @Override // com.applovin.impl.sdk.network.C5052a.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a mo52282a(AbstractC5207vi.a aVar) {
            this.f58507q = aVar;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C5052a.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a mo52283a(Object obj) {
            this.f58497g = obj;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C5052a.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a mo52286a(JSONObject jSONObject) {
            this.f58496f = jSONObject;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C5052a.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C5056e mo52288a() {
            return new C5056e(this);
        }

        @Override // com.applovin.impl.sdk.network.C5052a.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public a mo52285a(Map map) {
            this.f58495e = map;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C5052a.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo52281a(int i3) {
            this.f58498h = i3;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C5052a.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo52284a(String str) {
            this.f58493c = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C5052a.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo52291b(Map map) {
            this.f58494d = map;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C5052a.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a mo52289b(int i3) {
            this.f58500j = i3;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m52382e(String str) {
            this.f58551r = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C5052a.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a mo52293c(int i3) {
            this.f58499i = i3;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C5052a.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a mo52290b(String str) {
            this.f58492b = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C5052a.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public a mo52294c(String str) {
            this.f58491a = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C5052a.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public a mo52287a(boolean z2) {
            this.f58504n = z2;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public a m52387h(boolean z2) {
            this.f58552s = z2;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C5052a.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a mo52292b(boolean z2) {
            this.f58506p = z2;
            return this;
        }
    }

    protected C5056e(a aVar) {
        super(aVar);
        this.f58549s = aVar.f58551r;
        this.f58550t = aVar.f58552s;
    }

    /* JADX INFO: renamed from: b */
    public static a m52367b(C5018j c5018j) {
        return new a(c5018j);
    }

    /* JADX INFO: renamed from: s */
    public String m52368s() {
        return this.f58549s;
    }

    /* JADX INFO: renamed from: t */
    public boolean m52369t() {
        return this.f58549s != null;
    }

    /* JADX INFO: renamed from: u */
    public boolean m52370u() {
        return this.f58550t;
    }
}
