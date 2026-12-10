package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSink;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nb */
/* JADX INFO: loaded from: classes9.dex */
public class C20858nb implements InterfaceC20614ea<Map<String, String>, C21020tb<C20283Rf.i, InterfaceC19992Fn>> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20391Vn f148270a;

    public C20858nb() {
        this(new C20391Vn(CacheDataSink.DEFAULT_BUFFER_SIZE, 100, 1000));
    }

    @VisibleForTesting
    public C20858nb(@NonNull C20391Vn c20391Vn) {
        this.f148270a = c20391Vn;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C21020tb<C20283Rf.i, InterfaceC19992Fn> mo130024b(@NonNull Map<String, String> map) {
        C20267Qn<Map<String, String>, C20042Hn> c20267QnMo131264a = this.f148270a.mo131264a(map);
        C20283Rf.i iVar = new C20283Rf.i();
        iVar.f146114c = ((C20042Hn) c20267QnMo131264a.f146043b).f145339b;
        Map<String, String> map2 = c20267QnMo131264a.f146042a;
        if (map2 != null) {
            iVar.f146113b = new C20283Rf.i.a[map2.size()];
            int i3 = 0;
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                iVar.f146113b[i3] = new C20283Rf.i.a();
                iVar.f146113b[i3].f146116b = C20196O2.m130864c(entry.getKey());
                iVar.f146113b[i3].f146117c = C20196O2.m130864c(entry.getValue());
                i3++;
            }
        }
        return new C21020tb<>(iVar, c20267QnMo131264a.f146043b);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public Map<String, String> mo130023a(@NonNull C21020tb<C20283Rf.i, InterfaceC19992Fn> c21020tb) {
        throw new UnsupportedOperationException();
    }
}
