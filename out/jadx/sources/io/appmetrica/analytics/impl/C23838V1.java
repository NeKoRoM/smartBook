package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionState;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.V1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C23838V1 implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    public final C23382C2 f163936a;

    public C23838V1() {
        this(new C23382C2());
    }

    public C23838V1(C23382C2 c23382c2) {
        this.f163936a = c23382c2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23814U1 toModel(@NonNull C23910Y1 c23910y1) {
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            C23886X1[] c23886x1Arr = c23910y1.f164182a;
            if (i4 >= c23886x1Arr.length) {
                break;
            }
            C23886X1 c23886x1 = c23886x1Arr[i4];
            arrayList.add(new PermissionState(c23886x1.f164096a, c23886x1.f164097b));
            i4++;
        }
        C23862W1 c23862w1 = c23910y1.f164183b;
        C23432E2 model = c23862w1 != null ? this.f163936a.toModel(c23862w1) : null;
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            String[] strArr = c23910y1.f164184c;
            if (i3 >= strArr.length) {
                return new C23814U1(arrayList, model, arrayList2);
            }
            arrayList2.add(strArr[i3]);
            i3++;
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23910Y1 fromModel(@NonNull C23814U1 c23814u1) {
        C23910Y1 c23910y1 = new C23910Y1();
        c23910y1.f164182a = new C23886X1[c23814u1.f163896a.size()];
        int i3 = 0;
        int i4 = 0;
        for (PermissionState permissionState : c23814u1.f163896a) {
            C23886X1[] c23886x1Arr = c23910y1.f164182a;
            C23886X1 c23886x1 = new C23886X1();
            c23886x1.f164096a = permissionState.name;
            c23886x1.f164097b = permissionState.granted;
            c23886x1Arr[i4] = c23886x1;
            i4++;
        }
        C23432E2 c23432e2 = c23814u1.f163897b;
        if (c23432e2 != null) {
            c23910y1.f164183b = this.f163936a.fromModel(c23432e2);
        }
        c23910y1.f164184c = new String[c23814u1.f163898c.size()];
        Iterator it = c23814u1.f163898c.iterator();
        while (it.hasNext()) {
            c23910y1.f164184c[i3] = (String) it.next();
            i3++;
        }
        return c23910y1;
    }
}
