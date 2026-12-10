package com.apm.insight.runtime;

import androidx.annotation.Nullable;
import com.apm.insight.C3944i;
import com.apm.insight.entity.Header;

/* JADX INFO: renamed from: com.apm.insight.runtime.f */
/* JADX INFO: loaded from: classes.dex */
public class C4016f {

    /* JADX INFO: renamed from: b */
    private static final C4016f f52382b = new C4016f() { // from class: com.apm.insight.runtime.f.1

        /* JADX INFO: renamed from: a */
        Header f52384a = null;

        @Override // com.apm.insight.runtime.C4016f
        @Nullable
        /* JADX INFO: renamed from: b */
        public Object mo45337b(String str) {
            if (this.f52384a == null) {
                this.f52384a = Header.m44559b(C3944i.m44756g());
            }
            return this.f52384a.m44578f().opt(str);
        }
    };

    /* JADX INFO: renamed from: a */
    private C4016f f52383a;

    C4016f() {
        this(f52382b);
    }

    C4016f(C4016f c4016f) {
        this.f52383a = c4016f;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo45202a(String str) {
        C4016f c4016f = this.f52383a;
        if (c4016f != null) {
            return c4016f.mo45202a(str);
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo45337b(String str) {
        C4016f c4016f = this.f52383a;
        if (c4016f != null) {
            return c4016f.mo45337b(str);
        }
        return null;
    }
}
