package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X4 */
/* JADX INFO: loaded from: classes13.dex */
public class C20422X4 extends C20675gh {

    /* JADX INFO: renamed from: o */
    @Nullable
    private List<String> f146726o;

    /* JADX INFO: renamed from: p */
    @NonNull
    private String f146727p;

    /* JADX INFO: renamed from: q */
    private Boolean f146728q;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X4$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a extends C20594dh.a<C20421X3.a, a> {

        /* JADX INFO: renamed from: d */
        @NonNull
        public final String f146729d;

        /* JADX INFO: renamed from: e */
        public final boolean f146730e;

        public a(@NonNull C20421X3.a aVar) {
            this(aVar.f146709a, aVar.f146710b, aVar.f146711c, aVar.f146712d, aVar.f146720l);
        }

        public a(@Nullable String str, @Nullable String str2, @Nullable String str3, @NonNull String str4, @Nullable Boolean bool) {
            super(str, str2, str3);
            this.f146729d = str4;
            this.f146730e = ((Boolean) C21166ym.m133468a(bool, Boolean.TRUE)).booleanValue();
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20566ch
        @NonNull
        /* JADX INFO: renamed from: a */
        public Object mo131587a(@NonNull Object obj) {
            C20421X3.a aVar = (C20421X3.a) obj;
            String str = aVar.f146709a;
            String str2 = this.f147228a;
            if (str != null) {
                str2 = str;
            }
            String str3 = aVar.f146710b;
            String str4 = this.f147229b;
            if (str3 != null) {
                str4 = str3;
            }
            String str5 = aVar.f146711c;
            String str6 = this.f147230c;
            if (str5 != null) {
                str6 = str5;
            }
            String str7 = aVar.f146712d;
            String str8 = this.f146729d;
            if (str7 != null) {
                str8 = str7;
            }
            Boolean bool = aVar.f146720l;
            return new a(str2, str4, str6, str8, bool == null ? Boolean.valueOf(this.f146730e) : bool);
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20566ch
        /* JADX INFO: renamed from: b */
        public boolean mo131588b(@NonNull Object obj) {
            String str;
            String str2;
            String str3;
            C20421X3.a aVar = (C20421X3.a) obj;
            String str4 = aVar.f146709a;
            return (str4 == null || str4.equals(this.f147228a)) && ((str = aVar.f146710b) == null || str.equals(this.f147229b)) && (((str2 = aVar.f146711c) == null || str2.equals(this.f147230c)) && ((str3 = aVar.f146712d) == null || str3.equals(this.f146729d)));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X4$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static class b extends C20675gh.a<C20422X4, a> {
        public b(@NonNull Context context, @NonNull String str) {
            super(context, str);
        }

        @Override // com.yandex.metrica.impl.p356ob.C20594dh.b
        @NonNull
        /* JADX INFO: renamed from: a */
        protected C20594dh mo131595a() {
            return new C20422X4();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yandex.metrica.impl.p356ob.C20594dh.d
        @NonNull
        /* JADX INFO: renamed from: a */
        public C20594dh mo130959a(@NonNull Object obj) {
            C20594dh.c cVar = (C20594dh.c) obj;
            C20422X4 c20422x4M132187a = m132187a(cVar);
            c20422x4M132187a.m131593a(cVar.f147233a.m131060l());
            c20422x4M132187a.m131594h(((a) cVar.f147234b).f146729d);
            c20422x4M132187a.m131592a(Boolean.valueOf(((a) cVar.f147234b).f146730e));
            return c20422x4M132187a;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: C */
    public String m131589C() {
        return this.f146727p;
    }

    @Nullable
    /* JADX INFO: renamed from: D */
    public List<String> m131590D() {
        return this.f146726o;
    }

    @Nullable
    /* JADX INFO: renamed from: E */
    public Boolean m131591E() {
        return this.f146728q;
    }

    /* JADX INFO: renamed from: a */
    public void m131592a(Boolean bool) {
        this.f146728q = bool;
    }

    /* JADX INFO: renamed from: a */
    public void m131593a(@Nullable List<String> list) {
        this.f146726o = list;
    }

    /* JADX INFO: renamed from: h */
    public void m131594h(@NonNull String str) {
        this.f146727p = str;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20675gh
    public String toString() {
        return "DiagnosticRequestConfig{mDiagnosticHosts=" + this.f146726o + ", mApiKey='" + this.f146727p + "', statisticsSending=" + this.f146728q + '}';
    }
}
