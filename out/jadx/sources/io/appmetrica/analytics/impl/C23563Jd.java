package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Jd */
/* JADX INFO: loaded from: classes3.dex */
public final class C23563Jd implements InterfaceC23940Z7 {

    /* JADX INFO: renamed from: a */
    public final C23635Md f163459a;

    /* JADX INFO: renamed from: b */
    public final C23333A3 f163460b;

    /* JADX INFO: renamed from: c */
    public final C24365pa f163461c;

    /* JADX INFO: renamed from: d */
    public final C23923Ye f163462d;

    public C23563Jd() {
        this(new C23635Md(), new C23333A3(), new C24365pa(100), new C23923Ye());
    }

    public C23563Jd(C23635Md c23635Md, C23333A3 c23333a3, C24365pa c24365pa, C23923Ye c23923Ye) {
        this.f163459a = c23635Md;
        this.f163460b = c23333a3;
        this.f163461c = c24365pa;
        this.f163462d = c23923Ye;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C23539Id m144281a(@NonNull List<C23806Th> list) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C23806Th> fromModel(@NonNull C23539Id c23539Id) {
        C23806Th c23806ThFromModel;
        C24441s8 c24441s8 = new C24441s8();
        c24441s8.f165684a = c23539Id.f163382a;
        c24441s8.f165689f = new C24153h8();
        C23587Kd c23587Kd = c23539Id.f163383b;
        C24099f8 c24099f8 = new C24099f8();
        c24099f8.f164782a = StringUtils.getUTF8Bytes(c23587Kd.f163497a);
        C23548Im c23548ImMo144270a = this.f163461c.mo144270a(c23587Kd.f163498b);
        c24099f8.f164783b = StringUtils.getUTF8Bytes((String) c23548ImMo144270a.f163420a);
        c24099f8.f164786e = c23587Kd.f163499c.size();
        Map<String, String> map = c23587Kd.f163500d;
        if (map != null) {
            c23806ThFromModel = this.f163459a.fromModel(map);
            c24099f8.f164784c = (C24207j8) c23806ThFromModel.f163885a;
        } else {
            c23806ThFromModel = null;
        }
        c24441s8.f165689f.f164962a = c24099f8;
        C24410r3 c24410r3 = new C24410r3(C24410r3.m145761b(c23548ImMo144270a, c23806ThFromModel));
        List list = c23587Kd.f163499c;
        ArrayList arrayList = new ArrayList();
        this.f163462d.getClass();
        int iComputeInt32Size = c24441s8.f165684a != new C24441s8().f165684a ? CodedOutputByteBufferNano.computeInt32Size(1, c24441s8.f165684a) : 0;
        C24415r8 c24415r8 = c24441s8.f165685b;
        if (c24415r8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(2, c24415r8);
        }
        C24363p8 c24363p8 = c24441s8.f165686c;
        if (c24363p8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(3, c24363p8);
        }
        C24389q8 c24389q8 = c24441s8.f165687d;
        int i3 = 4;
        if (c24389q8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(4, c24389q8);
        }
        C23992b8 c23992b8 = c24441s8.f165688e;
        if (c23992b8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(5, c23992b8);
        }
        C24153h8 c24153h8 = c24441s8.f165689f;
        if (c24153h8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(6, c24153h8);
        }
        ArrayList arrayList2 = new ArrayList();
        C24441s8 c24441s9 = new C24441s8();
        c24441s9.f165684a = c24441s8.f165684a;
        C24153h8 c24153h9 = new C24153h8();
        c24441s9.f165689f = c24153h9;
        c24153h9.f164962a = new C24099f8();
        C24099f8 c24099f9 = c24441s9.f165689f.f164962a;
        C24099f8 c24099f10 = c24441s8.f165689f.f164962a;
        c24099f9.f164783b = c24099f10.f164783b;
        c24099f9.f164782a = c24099f10.f164782a;
        c24099f9.f164786e = c24099f10.f164786e;
        c24099f9.f164784c = c24099f10.f164784c;
        C24410r3 c24410r4 = c24410r3;
        int i4 = iComputeInt32Size;
        int i5 = 0;
        while (i5 < list.size()) {
            C23358B3 c23358b3 = (C23358B3) list.get(i5);
            C24126g8 c24126g8 = new C24126g8();
            c24126g8.f164866a = i5;
            C23806Th c23806ThFromModel2 = this.f163460b.fromModel(c23358b3);
            c24126g8.f164867b = (C24019c8) c23806ThFromModel2.f163885a;
            c23806ThFromModel2.f163886b.getBytesTruncated();
            C23806Th c23806Th = new C23806Th(c24126g8, c23806ThFromModel2);
            C23923Ye c23923Ye = this.f163462d;
            C24126g8 c24126g9 = (C24126g8) c23806Th.f163885a;
            c23923Ye.getClass();
            int iComputeTagSize = CodedOutputByteBufferNano.computeTagSize(i3);
            int iComputeMessageSizeNoTag = CodedOutputByteBufferNano.computeMessageSizeNoTag(c24126g9);
            int iComputeRawVarint32Size = iComputeTagSize + iComputeMessageSizeNoTag + ((iComputeMessageSizeNoTag & (-128)) == 0 ? 0 : CodedOutputByteBufferNano.computeRawVarint32Size(iComputeMessageSizeNoTag));
            if (arrayList2.size() != 0 && i4 + iComputeRawVarint32Size > 204800) {
                c24441s9.f165689f.f164962a.f164785d = (C24126g8[]) arrayList2.toArray(new C24126g8[arrayList2.size()]);
                ArrayList arrayList3 = new ArrayList();
                arrayList.add(new C23806Th(c24441s9, c24410r4));
                C24441s8 c24441s10 = new C24441s8();
                c24441s10.f165684a = c24441s8.f165684a;
                C24153h8 c24153h10 = new C24153h8();
                c24441s10.f165689f = c24153h10;
                c24153h10.f164962a = new C24099f8();
                C24099f8 c24099f11 = c24441s10.f165689f.f164962a;
                C24099f8 c24099f12 = c24441s8.f165689f.f164962a;
                c24099f11.f164783b = c24099f12.f164783b;
                c24099f11.f164782a = c24099f12.f164782a;
                c24099f11.f164786e = c24099f12.f164786e;
                c24099f11.f164784c = c24099f12.f164784c;
                c24410r4 = c24410r3;
                i4 = iComputeInt32Size;
                c24441s9 = c24441s10;
                arrayList2 = arrayList3;
            }
            arrayList2.add((C24126g8) c23806Th.f163885a);
            c24410r4 = new C24410r3(C24410r3.m145761b(c24410r4, c23806Th.f163886b));
            i4 += iComputeRawVarint32Size;
            i5++;
            i3 = 4;
        }
        c24441s9.f165689f.f164962a.f164785d = (C24126g8[]) arrayList2.toArray(new C24126g8[arrayList2.size()]);
        arrayList.add(new C23806Th(c24441s9, c24410r4));
        return arrayList;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
