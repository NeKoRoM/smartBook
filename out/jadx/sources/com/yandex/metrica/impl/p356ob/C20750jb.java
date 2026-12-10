package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jb */
/* JADX INFO: loaded from: classes9.dex */
public class C20750jb implements InterfaceC20614ea<List<String>, C21020tb<C20283Rf.d, InterfaceC19992Fn>> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20341Tn f147672a;

    public C20750jb() {
        this(new C20341Tn(20, 100));
    }

    @VisibleForTesting
    public C20750jb(@NonNull C20341Tn c20341Tn) {
        this.f147672a = c20341Tn;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C21020tb<C20283Rf.d, InterfaceC19992Fn> mo130024b(@NonNull List<String> list) {
        C20267Qn<List<Object>, C20042Hn> c20267QnMo131264a = this.f147672a.mo131264a((List<Object>) list);
        C20283Rf.d dVar = new C20283Rf.d();
        List<Object> list2 = c20267QnMo131264a.f146042a;
        int i3 = C20196O2.f145794a;
        byte[][] bArr = new byte[0][];
        if (list2 != null) {
            bArr = new byte[list2.size()][];
            for (int i4 = 0; i4 < list2.size(); i4++) {
                bArr[i4] = C20196O2.m130864c((String) list2.get(i4));
            }
        }
        dVar.f146101b = bArr;
        return new C21020tb<>(dVar, c20267QnMo131264a.f146043b);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public List<String> mo130023a(@NonNull C21020tb<C20283Rf.d, InterfaceC19992Fn> c21020tb) {
        throw new UnsupportedOperationException();
    }
}
