package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ni */
/* JADX INFO: loaded from: classes10.dex */
public final class C24321ni extends AbstractC24188ig {
    public C24321ni(@NotNull C24123g5 c24123g5) {
        super(c24123g5);
        c24123g5.mo143979b().m144805a();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    @Override // io.appmetrica.analytics.impl.AbstractC24188ig
    /* JADX INFO: renamed from: a */
    public final boolean mo144091a(@NotNull C23794T5 c23794t5) {
        Object objRemove;
        for (Map.Entry entry : c23794t5.f163873p.entrySet()) {
            C23641Mj c23641Mj = this.f165063a.f164859w;
            String str = (String) entry.getKey();
            byte[] bArr = (byte[]) entry.getValue();
            if (bArr != null) {
                c23641Mj.getClass();
                if (bArr.length == 0) {
                    objRemove = c23641Mj.f163585b.remove(str);
                } else {
                    objRemove = c23641Mj.f163585b.put(str, bArr);
                }
            } else {
                objRemove = c23641Mj.f163585b.remove(str);
            }
            C23737Qj c23737Qj = c23641Mj.f163584a;
            Map<String, byte[]> map = c23641Mj.f163585b;
            IBinaryDataHelper iBinaryDataHelper = c23737Qj.f163766d;
            String str2 = c23737Qj.f163763a;
            C23713Pj c23713Pj = c23737Qj.f163765c;
            C23665Nj c23665NjFromModel = c23737Qj.f163764b.fromModel(map);
            c23713Pj.getClass();
            iBinaryDataHelper.insert(str2, MessageNano.toByteArray(c23665NjFromModel));
        }
        return true;
    }
}
