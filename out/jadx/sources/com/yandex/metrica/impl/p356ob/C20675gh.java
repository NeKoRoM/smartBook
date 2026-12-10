package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gh */
/* JADX INFO: loaded from: classes6.dex */
public class C20675gh extends C20594dh {

    /* JADX INFO: renamed from: m */
    @NonNull
    private String f147484m;

    /* JADX INFO: renamed from: n */
    @NonNull
    private String f147485n;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gh$a */
    /* JADX INFO: loaded from: classes2.dex */
    protected static abstract class a<T extends C20675gh, A extends C20594dh.a> extends C20594dh.b<T, A> {

        /* JADX INFO: renamed from: c */
        private final C20416Wn f147486c;

        protected a(@NonNull Context context, @NonNull String str) {
            this(context, str, new C20416Wn());
        }

        protected a(@NonNull Context context, @NonNull String str, @NonNull C20416Wn c20416Wn) {
            super(context, str);
            this.f147486c = c20416Wn;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public T m132187a(@NonNull C20594dh.c<A> cVar) {
            T tMo131595a = mo131595a();
            tMo131595a.m131949a(C20549c0.m131877a());
            C21092w2 c21092w2M133409a = C20219P0.m130902i().m130919p().m133409a();
            tMo131595a.m131952a(c21092w2M133409a);
            tMo131595a.m131948a(cVar.f147233a);
            String strM129979b = cVar.f147234b.f147228a;
            if (strM129979b == null) {
                strM129979b = c21092w2M133409a.m133305a() != null ? c21092w2M133409a.m133305a().m129979b() : null;
            }
            tMo131595a.m131957c(strM129979b);
            String str = this.f147232b;
            String strM131404a = cVar.f147234b.f147229b;
            Context context = this.f147231a;
            if (TextUtils.isEmpty(strM131404a)) {
                strM131404a = C20345U2.m131404a(context, str);
            }
            tMo131595a.m131955b(strM131404a);
            String str2 = this.f147232b;
            String strValueOf = cVar.f147234b.f147230c;
            Context context2 = this.f147231a;
            if (TextUtils.isEmpty(strValueOf)) {
                strValueOf = String.valueOf(C20345U2.m131422b(context2, str2));
            }
            tMo131595a.m131953a(strValueOf);
            tMo131595a.m131961e(this.f147232b);
            tMo131595a.m131950a(C20219P0.m130902i().m130923t().m132018a(this.f147231a));
            tMo131595a.m131951a(C20219P0.m130902i().m130906b().m132272a());
            List<String> listM132742a = C20902p1.m132740a(this.f147231a).m132742a();
            tMo131595a.m131959d(listM132742a.isEmpty() ? null : listM132742a.get(0));
            T t2 = tMo131595a;
            String packageName = this.f147231a.getPackageName();
            ApplicationInfo applicationInfoM131577a = this.f147486c.m131577a(this.f147231a, this.f147232b, 0);
            if (applicationInfoM131577a != null) {
                t2.m132185f((applicationInfoM131577a.flags & 2) != 0 ? "1" : "0");
                t2.m132186g((applicationInfoM131577a.flags & 1) == 0 ? "0" : "1");
            } else if (TextUtils.equals(packageName, this.f147232b)) {
                t2.m132185f((this.f147231a.getApplicationInfo().flags & 2) != 0 ? "1" : "0");
                t2.m132186g((this.f147231a.getApplicationInfo().flags & 1) == 0 ? "0" : "1");
            } else {
                t2.m132185f("0");
                t2.m132186g("0");
            }
            return t2;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: A */
    public String m132183A() {
        return this.f147484m;
    }

    /* JADX INFO: renamed from: B */
    public String m132184B() {
        return this.f147485n;
    }

    /* JADX INFO: renamed from: f */
    void m132185f(@NonNull String str) {
        this.f147484m = str;
    }

    /* JADX INFO: renamed from: g */
    void m132186g(@NonNull String str) {
        this.f147485n = str;
    }

    public String toString() {
        return "CoreRequestConfig{mAppDebuggable='" + this.f147484m + "', mAppSystem='" + this.f147485n + "'} " + super.toString();
    }
}
