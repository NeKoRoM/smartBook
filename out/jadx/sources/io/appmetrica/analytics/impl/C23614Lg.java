package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Lg */
/* JADX INFO: loaded from: classes.dex */
public final class C23614Lg implements InterfaceC24273lm {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24154h9 f163546a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23686Og f163547b;

    public C23614Lg(C23686Og c23686Og, C24154h9 c24154h9) {
        this.f163547b = c23686Og;
        this.f163546a = c24154h9;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24273lm
    /* JADX INFO: renamed from: a */
    public final void mo144348a(Object obj) {
        List list = (List) obj;
        C24154h9 c24154h9 = this.f163546a;
        if (AbstractC24168hn.m145266a((Collection) list)) {
            return;
        }
        c24154h9.f164970d = new C24100f9[list.size()];
        for (int i3 = 0; i3 < list.size(); i3++) {
            C24219jk c24219jk = (C24219jk) list.get(i3);
            C24100f9[] c24100f9Arr = c24154h9.f164970d;
            Map map = AbstractC24079ef.f164711a;
            C24100f9 c24100f9 = new C24100f9();
            Integer num = c24219jk.f165114a;
            if (num != null) {
                c24100f9.f164788a = num.intValue();
            }
            Integer num2 = c24219jk.f165115b;
            if (num2 != null) {
                c24100f9.f164789b = num2.intValue();
            }
            if (!TextUtils.isEmpty(c24219jk.f165117d)) {
                c24100f9.f164790c = c24219jk.f165117d;
            }
            c24100f9.f164791d = c24219jk.f165116c;
            c24100f9Arr[i3] = c24100f9;
            this.f163547b.f163663g += CodedOutputByteBufferNano.computeMessageSizeNoTag(c24154h9.f164970d[i3]);
            this.f163547b.f163663g += CodedOutputByteBufferNano.computeTagSize(10);
        }
    }
}
