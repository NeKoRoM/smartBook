package com.mbridge.msdk.foundation.same.p255b;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.b.b */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC16398b {

    /* JADX INFO: renamed from: a */
    protected C16397a f123126a;

    public AbstractC16398b(String str) {
        C16397a c16397a = new C16397a();
        c16397a.m112494a(str);
        c16397a.m112492a(EnumC16399c.AD_ROOT);
        List<C16397a> listMo112500a = mo112500a();
        if (listMo112500a != null && listMo112500a.size() > 0) {
            c16397a.m112495a(listMo112500a);
        }
        this.f123126a = c16397a;
    }

    /* JADX INFO: renamed from: a */
    protected final C16397a m112499a(ArrayList<C16397a> arrayList, EnumC16399c enumC16399c, String str) {
        C16397a c16397a = new C16397a();
        c16397a.m112492a(enumC16399c);
        c16397a.m112494a(str);
        arrayList.add(c16397a);
        return c16397a;
    }

    /* JADX INFO: renamed from: a */
    protected abstract List<C16397a> mo112500a();

    /* JADX INFO: renamed from: b */
    public final C16397a m112501b() {
        return this.f123126a;
    }
}
