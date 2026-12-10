package com.p346my.target;

import android.content.Context;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.c7 */
/* JADX INFO: loaded from: classes10.dex */
public final class C17740c7 extends AbstractC17887l {

    /* JADX INFO: renamed from: com.my.target.c7$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static class a implements AbstractC17887l.a {
        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: a */
        public AbstractC18035t mo116604a() {
            return AbstractC18035t.m117941a();
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: b */
        public AbstractC17968p mo116605b() {
            return C17776e7.m116722a();
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: c */
        public boolean mo116606c() {
            return false;
        }

        @Override // com.p346my.target.AbstractC17887l.a
        /* JADX INFO: renamed from: d */
        public AbstractC17951o mo116607d() {
            return C17759d7.m116665a();
        }
    }

    /* JADX INFO: renamed from: com.my.target.c7$b */
    public interface b extends AbstractC17887l.b {
    }

    public C17740c7(C17853j c17853j, C18024s5.a aVar) {
        super(new a(), c17853j, aVar);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17887l m116602a(C17853j c17853j, C18024s5.a aVar) {
        return new C17740c7(c17853j, aVar);
    }

    @Override // com.p346my.target.AbstractC17887l
    /* JADX INFO: renamed from: a */
    public C18051u mo116603a(C18018s c18018s, C18117y1 c18117y1, Map map, Context context) {
        if (this.f128425b.getCachePeriod() > 0) {
            AbstractC17864ja.m117087a("NativeAppwallAdFactory: Check cached data");
            C17906m1 c17906m1M117291b = C17906m1.m117291b(context);
            String strM117299a = c17906m1M117291b != null ? c17906m1M117291b.m117299a(this.f128425b.getSlotId(), this.f128425b.getCachePeriod()) : null;
            if (strM117299a != null) {
                AbstractC17864ja.m117087a("NativeAppwallAdFactory: Cached data loaded successfully");
                c18018s.m117814a(true);
                return new C18051u(null, strM117299a);
            }
            AbstractC17864ja.m117087a("NativeAppwallAdFactory: No cached data");
        }
        return super.mo116603a(c18018s, c18117y1, map, context);
    }
}
