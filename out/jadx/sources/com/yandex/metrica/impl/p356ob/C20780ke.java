package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ke */
/* JADX INFO: loaded from: classes14.dex */
@TargetApi(16)
class C20780ke implements InterfaceC20699he {

    /* JADX INFO: renamed from: a */
    private final Context f147879a;

    /* JADX INFO: renamed from: b */
    private final C20416Wn f147880b;

    @VisibleForTesting
    public C20780ke(Context context, @NonNull C20416Wn c20416Wn) {
        this.f147879a = context;
        this.f147880b = c20416Wn;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20699he
    @NonNull
    /* JADX INFO: renamed from: a */
    public List<C20726ie> mo132228a() {
        ArrayList arrayList = new ArrayList();
        C20416Wn c20416Wn = this.f147880b;
        Context context = this.f147879a;
        PackageInfo packageInfoM131579b = c20416Wn.m131579b(context, context.getPackageName(), 4096);
        if (packageInfoM131579b == null) {
            return arrayList;
        }
        String[] strArr = packageInfoM131579b.requestedPermissions;
        int[] iArr = packageInfoM131579b.requestedPermissionsFlags;
        if (strArr == null) {
            return arrayList;
        }
        for (int i3 = 0; i3 < strArr.length; i3++) {
            String str = strArr[i3];
            if (iArr == null || iArr.length <= i3 || (iArr[i3] & 2) == 0) {
                arrayList.add(new C20726ie(str, false));
            } else {
                arrayList.add(new C20726ie(str, true));
            }
        }
        return arrayList;
    }
}
